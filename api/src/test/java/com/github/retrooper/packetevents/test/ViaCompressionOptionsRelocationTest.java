package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import io.github.retrooper.packetevents.injector.SpigotChannelInjector.PreViaState;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation.Slot;
import io.github.retrooper.packetevents.util.viaversion.ViaVersionAccessor;
import io.github.retrooper.packetevents.util.viaversion.ViaVersionUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

// ViaVersion 5.13+ adds via-compression-options right in front of its encoder while a 26.4+ client logs into an older
// server, the same addBefore the pre-via encoder uses, and until the client acks it frames the server's packets itself
class ViaCompressionOptionsRelocationTest extends BaseDummyAPITest {

    private static final String VIA_COMPRESSION_OPTIONS = "via-compression-options";

    // stands in for a loaded ViaVersion, only the handler names matter here
    private static final ViaVersionAccessor VIA = new ViaVersionAccessor() {
        @Override
        public int getProtocolVersion(Player player) {
            return UNKNOWN_PROTOCOL_VERSION;
        }

        @Override
        public int getProtocolVersion(User user) {
            return UNKNOWN_PROTOCOL_VERSION;
        }

        @Override
        public Class<?> getUserConnectionClass() {
            return null;
        }

        @Override
        public Class<?> getBukkitDecodeHandlerClass() {
            return null;
        }

        @Override
        public Class<?> getBukkitEncodeHandlerClass() {
            return null;
        }

        @Override
        public String getEncoderName() {
            return "via-encoder";
        }

        @Override
        public String getDecoderName() {
            return "via-decoder";
        }
    };

    @BeforeEach
    void loadVia() throws ReflectiveOperationException {
        setViaAccessor(VIA);
    }

    @AfterEach
    void unloadVia() throws ReflectiveOperationException {
        setViaAccessor(null);
    }

    @Test
    void preViaEncoderMovesBackNextToViaEncoderOnTheCompressionPacket() {
        PacketEvents.getAPI().load();
        EmbeddedChannel channel = new EmbeddedChannel();
        channel.pipeline().addLast("via-decoder", new ChannelInboundHandlerAdapter());
        channel.pipeline().addLast("via-encoder", new ChannelOutboundHandlerAdapter());
        channel.pipeline().addLast("decoder", new ChannelInboundHandlerAdapter());
        channel.pipeline().addLast("encoder", new ChannelOutboundHandlerAdapter());
        User user = new User(channel, ConnectionState.LOGIN, ClientVersion.V_26_4, new UserProfile(null, null));
        ProtocolManager.USERS.put(channel.pipeline(), user);
        try {
            PacketHandlerRelocation.inject(channel, user, Slot.PRE_VIA, PreViaState.PRE_VIA);
            // what Via does while it translates Set Compression for a 26.4 client
            channel.pipeline().addBefore("via-encoder", VIA_COMPRESSION_OPTIONS, new ChannelOutboundHandlerAdapter());

            // Via passes the compression packet itself on unframed, everything after it gets framed
            ByteBuf setCompression = Unpooled.buffer();
            ByteBufHelper.writeVarInt(setCompression, PacketType.Login.Server.SET_COMPRESSION.getId(ClientVersion.V_26_4));
            ByteBufHelper.writeVarInt(setCompression, 256);
            assertTrue(channel.writeOutbound(setCompression));

            List<String> names = channel.pipeline().names();
            int options = names.indexOf(VIA_COMPRESSION_OPTIONS);
            int encoder = names.indexOf(Slot.PRE_VIA.encoderName());
            assertTrue(options < encoder && encoder < names.indexOf("via-encoder"),
                    "pre-via encoder has to sit between via-compression-options and via-encoder: " + names);
            ByteBuf written = channel.readOutbound();
            assertNotNull(written);
            written.release();
        } finally {
            ProtocolManager.USERS.remove(channel.pipeline());
            channel.finishAndReleaseAll();
        }
    }

    @Test
    void noRebuildOnceViaMovedItsEncoderPastItsHandler() {
        PacketEvents.getAPI().load();
        EmbeddedChannel channel = new EmbeddedChannel();
        // after Paper's compression event Via moves its encoder right after compress, past its own handler,
        // which by then just passes packets on
        channel.pipeline().addLast("via-decoder", new ChannelInboundHandlerAdapter());
        channel.pipeline().addLast("compress", new ChannelOutboundHandlerAdapter());
        channel.pipeline().addLast("via-encoder", new ChannelOutboundHandlerAdapter());
        channel.pipeline().addLast(VIA_COMPRESSION_OPTIONS, new ChannelOutboundHandlerAdapter());
        channel.pipeline().addLast("decoder", new ChannelInboundHandlerAdapter());
        channel.pipeline().addLast("encoder", new ChannelOutboundHandlerAdapter());
        User user = new User(channel, ConnectionState.LOGIN, ClientVersion.V_26_4, new UserProfile(null, null));
        ProtocolManager.USERS.put(channel.pipeline(), user);
        try {
            PacketHandlerRelocation.inject(channel, user, Slot.PRE_VIA, PreViaState.PRE_VIA);
            ChannelHandler placed = channel.pipeline().get(Slot.PRE_VIA.encoderName());

            PacketHandlerRelocation.inject(channel, user, Slot.PRE_VIA);
            assertSame(placed, channel.pipeline().get(Slot.PRE_VIA.encoderName()),
                    "pre-via encoder got rebuilt: " + channel.pipeline().names());
        } finally {
            ProtocolManager.USERS.remove(channel.pipeline());
            channel.finishAndReleaseAll();
        }
    }

    private static void setViaAccessor(ViaVersionAccessor accessor) throws ReflectiveOperationException {
        Field field = ViaVersionUtil.class.getDeclaredField("viaVersionAccessor");
        field.setAccessible(true);
        field.set(null, accessor);
    }
}
