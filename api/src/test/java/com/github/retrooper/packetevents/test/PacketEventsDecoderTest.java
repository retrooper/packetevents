package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.injector.ChannelInjector;
import com.github.retrooper.packetevents.manager.player.PlayerManager;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.manager.server.ServerManager;
import com.github.retrooper.packetevents.netty.NettyManager;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.settings.PacketEventsSettings;
import com.github.retrooper.packetevents.util.LogManager;
import io.github.retrooper.packetevents.impl.netty.NettyManagerImpl;
import io.github.retrooper.packetevents.injector.SpigotChannelInjector.PreViaState;
import io.github.retrooper.packetevents.injector.handlers.PacketEventsDecoder;
import io.netty.channel.embedded.EmbeddedChannel;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PacketEventsDecoderTest {

    private TestAPI api;

    @BeforeEach
    void setUp() {
        PacketType.prepare();
        api = new TestAPI();
        PacketEvents.setAPI(api);
    }

    @AfterEach
    void tearDown() {
        PacketEvents.setAPI(null);
    }

    @Test
    void doesNotLogDisconnectWithoutUsername() {
        User user = new User(null, ConnectionState.HANDSHAKING, ClientVersion.getLatest(),
                new UserProfile(UUID.randomUUID(), null));
        EmbeddedChannel channel = fireInvalidPacket(user);

        assertFalse(channel.isOpen());
        assertTrue(api.logManager.messages.stream().noneMatch(message -> message.contains("Disconnected")));
    }

    @Test
    void logsDisconnectWithUsername() {
        User user = new User(null, ConnectionState.PLAY, ClientVersion.getLatest(),
                new UserProfile(UUID.randomUUID(), "TestPlayer"));
        EmbeddedChannel channel = fireInvalidPacket(user);

        assertFalse(channel.isOpen());
        assertTrue(api.logManager.messages.stream()
                .anyMatch(message -> message.contains("Disconnected TestPlayer due to an invalid packet!")));
    }

    private static EmbeddedChannel fireInvalidPacket(User user) {
        PacketEventsDecoder decoder = new PacketEventsDecoder(user, PreViaState.NORMAL);
        EmbeddedChannel channel = new EmbeddedChannel(decoder);
        channel.pipeline().fireExceptionCaught(new PacketProcessException("invalid packet"));
        return channel;
    }

    private static final class TestAPI extends PacketEventsAPI<Object> {

        private final PacketEventsSettings settings = new PacketEventsSettings()
                .debug(true)
                .fullStackTrace(false)
                .kickOnPacketException(true);
        private final RecordingLogManager logManager = new RecordingLogManager(this);
        private final NettyManager nettyManager = new NettyManagerImpl();

        @Override
        public LogManager getLogManager() {
            return logManager;
        }

        @Override
        public PacketEventsSettings getSettings() {
            return settings;
        }

        @Override
        public void load() {
        }

        @Override
        public boolean isLoaded() {
            return true;
        }

        @Override
        public void init() {
        }

        @Override
        public boolean isInitialized() {
            return true;
        }

        @Override
        public boolean isTerminated() {
            return false;
        }

        @Override
        public Object getPlugin() {
            return null;
        }

        @Override
        public ServerManager getServerManager() {
            return null;
        }

        @Override
        public PlayerManager getPlayerManager() {
            return null;
        }

        @Override
        public ProtocolManager getProtocolManager() {
            return null;
        }

        @Override
        public NettyManager getNettyManager() {
            return nettyManager;
        }

        @Override
        public ChannelInjector getInjector() {
            return null;
        }
    }

    private static final class RecordingLogManager extends LogManager {

        private final List<String> messages = new ArrayList<>();

        private RecordingLogManager(PacketEventsAPI<?> packetEvents) {
            super(packetEvents);
        }

        @Override
        public void log(Level level, ComponentLike component, Throwable error) {
            if (level.intValue() >= Level.WARNING.intValue()) {
                messages.add(LegacyComponentSerializer.legacySection().serialize(component.asComponent()));
            }
        }
    }
}