package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation.Slot;
import io.github.retrooper.packetevents.injector.handlers.PacketEventsEncoder;
import io.github.retrooper.packetevents.util.viaversion.ViaVersionAccessor;
import io.github.retrooper.packetevents.util.viaversion.ViaVersionUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// ViaVersion can move behind the compressor before our encoder does, which then sees packets of the client's version
class TranslatedPacketRelocationTest extends BaseDummyAPITest {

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

    // the first packet Via sends after it moved behind the compressor is in the client's format, reading it as a packet
    // of the server destroys it
    @Test
    void encoderPassesOnTranslatedPacketsWhenViaMovedFirst() {
        PacketEvents.getAPI().load();
        List<PacketTypeCommon> sent = new ArrayList<>();
        PacketEvents.getAPI().getEventManager().registerListener(new PacketListener() {
            @Override
            public void onPacketSend(PacketSendEvent event) {
                sent.add(event.getPacketType());
                event.setCancelled(true);
            }
        }, PacketListenerPriority.NORMAL);

        ClientVersion version = PacketEvents.getAPI().getServerManager().getVersion().toClientVersion();
        EmbeddedChannel channel = new EmbeddedChannel();
        channel.pipeline().addLast("decoder", new ChannelInboundHandlerAdapter());
        channel.pipeline().addLast("encoder", new ChannelOutboundHandlerAdapter());
        User user = new User(channel, ConnectionState.LOGIN, version, new UserProfile(null, null));
        ProtocolManager.USERS.put(channel.pipeline(), user);
        try {
            PacketHandlerRelocation.inject(channel, user, Slot.NORMAL);
            channel.pipeline().addBefore("encoder", "compress", new ChannelOutboundHandlerAdapter());
            channel.pipeline().addBefore("encoder", "via-encoder", new ChannelOutboundHandlerAdapter());
            PacketEventsEncoder encoder = (PacketEventsEncoder) channel.pipeline().get(Slot.NORMAL.encoderName());
            encoder.relocateOnCompression = true;
            encoder.compressionHandled = false;

            ByteBuf packet = Unpooled.buffer();
            ByteBufHelper.writeVarInt(packet, 0);
            ByteBufHelper.writeVarInt(packet, PacketType.Login.Server.LOGIN_PLUGIN_REQUEST.getId(version));
            packet.writeInt(1337);
            ByteBuf expected = packet.copy();
            channel.pipeline().context("via-encoder").writeAndFlush(packet);

            ByteBuf written = channel.readOutbound();
            assertEquals(expected, written);
            assertTrue(sent.isEmpty());
            expected.release();
            written.release();

            List<String> names = channel.pipeline().names();
            assertTrue(names.indexOf("via-encoder") < names.indexOf(Slot.NORMAL.encoderName()),
                    "our encoder has to sit behind via's: " + names);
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
