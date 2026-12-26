package io.github.retrooper.packetevents.sponge.injector;

import com.github.retrooper.packetevents.PacketEvents;
import io.github.retrooper.packetevents.sponge.injector.connection.ServerChannelHandler;
import io.github.retrooper.packetevents.sponge.util.SpongeReflectionUtil;
import io.netty.channel.ChannelFuture;
import io.netty.channel.embedded.EmbeddedChannel;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpongeChannelInjectorTest {
    private static final class Connection {}

    private final SpongeChannelInjector injector = new SpongeChannelInjector();
    private final EmbeddedChannel channel = new EmbeddedChannel();
    private final Class<?> previousType = SpongeReflectionUtil.NETWORK_MANAGER_CLASS;
    private final String previousName = PacketEvents.CONNECTION_HANDLER_NAME;
    private Field listener;
    private Object previousListener;

    @BeforeEach
    void setUp() throws ReflectiveOperationException {
        listener = SpongeReflectionUtil.class.getDeclaredField("MINECRAFT_SERVER_CONNECTION_INSTANCE");
        listener.setAccessible(true);
        previousListener = listener.get(null);
        SpongeReflectionUtil.NETWORK_MANAGER_CLASS = Connection.class;
        PacketEvents.CONNECTION_HANDLER_NAME = "pe-test";
    }

    @AfterEach
    void tearDown() throws IllegalAccessException {
        listener.set(null, previousListener);
        SpongeReflectionUtil.NETWORK_MANAGER_CLASS = previousType;
        PacketEvents.CONNECTION_HANDLER_NAME = previousName;
        channel.finishAndReleaseAll();
    }

    @Test
    void hookFirstBindAndRestoreOriginalList() throws IllegalAccessException {
        class Server {
            static final List<ChannelFuture> unrelated = new ArrayList<>();
            final List<Connection> connections = new ArrayList<>();
            final List<ChannelFuture> channels = new ArrayList<>();
        }
        Server server = new Server();
        listener.set(null, server);
        List<ChannelFuture> original = server.channels;

        assertFalse(injector.isServerBound());
        injector.inject();
        server.channels.add(channel.newSucceededFuture());
        assertTrue(injector.isServerBound());
        Object handler = channel.pipeline().get("pe-test");
        assertInstanceOf(ServerChannelHandler.class, handler);
        injector.inject();
        assertSame(handler, channel.pipeline().get("pe-test"));

        injector.uninject();
        assertSame(original, server.channels);
        assertSame(channel, original.get(0).channel());
        assertNull(channel.pipeline().get("pe-test"));
    }

    @Test
    void identifyReversedListsAfterBindWithoutGenericTypes() throws IllegalAccessException {
        class Server {
            final List<Object> connections = new ArrayList<>();
            final List<Object> channels = new ArrayList<>();
        }
        Server server = new Server();
        listener.set(null, server);
        List<Object> original = server.channels;
        assertFalse(injector.isServerBound());
        server.channels.add(channel.newSucceededFuture());
        assertTrue(injector.isServerBound());

        injector.inject();
        assertSame(server.connections, injector.networkManagers);
        assertInstanceOf(ServerChannelHandler.class, channel.pipeline().get("pe-test"));
        assertTrue(channel.isOpen());
        injector.uninject();
        assertSame(original, server.channels);
    }
}
