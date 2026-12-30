package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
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
import io.github.retrooper.packetevents.injector.handlers.PacketEventsDecoder;
import io.github.retrooper.packetevents.util.viaversion.ViaVersionAccessor;
import io.github.retrooper.packetevents.util.viaversion.ViaVersionUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.MessageToMessageDecoder;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Servers that add their decompressor in front of "decoder" put it behind our decoder if compression gets enabled
// while a packet is being read, so the next packet reaches us before it got decompressed
class InboundDecompressionRelocationTest extends BaseDummyAPITest {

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
    void decoderMovesBehindDecompressorBeforeReadingCompressedPacket() {
        PacketEvents.getAPI().load();
        List<PacketTypeCommon> received = new ArrayList<>();
        PacketEvents.getAPI().getEventManager().registerListener(new PacketListener() {
            @Override
            public void onPacketReceive(PacketReceiveEvent event) {
                received.add(event.getPacketType());
            }
        }, PacketListenerPriority.NORMAL);

        ClientVersion version = PacketEvents.getAPI().getServerManager().getVersion().toClientVersion();
        int packetId = PacketType.Login.Client.LOGIN_PLUGIN_RESPONSE.getId(version);
        List<ByteBuf> decoded = new ArrayList<>();
        EmbeddedChannel channel = new EmbeddedChannel();
        channel.pipeline().addLast("splitter", new ChannelInboundHandlerAdapter());
        channel.pipeline().addLast("decoder", new ChannelInboundHandlerAdapter() {
            @Override
            public void channelRead(ChannelHandlerContext ctx, Object msg) {
                decoded.add((ByteBuf) msg);
            }
        });
        channel.pipeline().addLast("encoder", new ChannelOutboundHandlerAdapter());
        User user = new User(channel, ConnectionState.LOGIN, version, new UserProfile(null, null));
        ProtocolManager.USERS.put(channel.pipeline(), user);
        try {
            PacketHandlerRelocation.inject(channel, user, Slot.NORMAL);
            channel.pipeline().addBefore("decoder", "via-decoder", new ViaDecoder());
            // the server enables compression while it reads a packet
            channel.pipeline().addBefore("decoder", "decompress", new UncompressedFrameDecoder());
            PacketEventsDecoder decoder = (PacketEventsDecoder) channel.pipeline().get(Slot.NORMAL.decoderName());
            decoder.relocateOnCompression = true;
            decoder.compressionHandled = false;

            // a packet below the threshold, framed with a data length of 0
            ByteBuf frame = Unpooled.buffer();
            ByteBufHelper.writeVarInt(frame, 0);
            ByteBufHelper.writeVarInt(frame, packetId);
            frame.writeBoolean(false);
            channel.writeInbound(frame);

            List<String> names = channel.pipeline().names();
            int decompress = names.indexOf("decompress");
            int via = names.indexOf("via-decoder");
            assertTrue(decompress < via && via < names.indexOf(Slot.NORMAL.decoderName()),
                    "via and our decoder have to sit behind the decompressor: " + names);
            assertEquals(Collections.singletonList(PacketType.Login.Client.LOGIN_PLUGIN_RESPONSE), received);
            assertEquals(1, decoded.size());
            ByteBuf packet = decoded.remove(0);
            assertEquals(packetId, ByteBufHelper.readVarInt(packet));
            assertEquals(1, packet.readableBytes());
            packet.release();
            assertEquals(0, frame.refCnt());
        } finally {
            decoded.forEach(ByteBuf::release);
            ProtocolManager.USERS.remove(channel.pipeline());
            channel.finishAndReleaseAll();
        }
    }

    private static void setViaAccessor(ViaVersionAccessor accessor) throws ReflectiveOperationException {
        Field field = ViaVersionUtil.class.getDeclaredField("viaVersionAccessor");
        field.setAccessible(true);
        field.set(null, accessor);
    }

    // Via's handlers are sharable, Via moves them behind the compression handlers itself
    @ChannelHandler.Sharable
    private static final class ViaDecoder extends ChannelInboundHandlerAdapter {
    }

    // stands in for the server's decompressor, only handles packets below the threshold
    private static final class UncompressedFrameDecoder extends MessageToMessageDecoder<ByteBuf> {

        @Override
        protected void decode(ChannelHandlerContext ctx, ByteBuf msg, List<Object> out) {
            assertEquals(0, ByteBufHelper.readVarInt(msg));
            out.add(msg.retainedSlice());
        }
    }
}
