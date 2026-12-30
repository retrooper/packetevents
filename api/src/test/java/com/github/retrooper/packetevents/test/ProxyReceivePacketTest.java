package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.protobuf.ProtobufVarint32FrameDecoder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProxyReceivePacketTest extends BaseDummyAPITest {
    private final EmbeddedChannel channel = new EmbeddedChannel();
    private final List<String> visited = new ArrayList<>();

    @AfterEach
    public void closeChannel() {
        channel.finishAndReleaseAll();
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"compression-decoder", "decompress"})
    public void testReceiveKeepsDownstreamTranslation(String decompressor) {
        PacketEvents.getAPI().load();
        channel.pipeline().addLast("frame-decoder", new ProtobufVarint32FrameDecoder());
        if (decompressor != null) recordReads(decompressor);
        recordReads(PacketEvents.DECODER_NAME);
        recordReads("via-decoder");

        ProtocolManager manager = PacketEvents.getAPI().getProtocolManager();
        manager.receivePacket(channel, Unpooled.wrappedBuffer(new byte[]{2, 7, 8}));
        channel.checkException();
        assertEquals(Arrays.asList(PacketEvents.DECODER_NAME, "via-decoder"), visited);

        visited.clear();
        manager.receivePacketSilently(channel, Unpooled.wrappedBuffer(new byte[]{2, 9, 10}));
        channel.checkException();
        assertEquals(Collections.singletonList("via-decoder"), visited);
        assertEquals(2, channel.inboundMessages().size());
        Object[] received = channel.inboundMessages().toArray();
        assertEquals("020708", ByteBufUtil.hexDump((ByteBuf) received[0]));
        assertEquals("02090a", ByteBufUtil.hexDump((ByteBuf) received[1]));
    }

    @Test
    public void testMissingSilentDecoderReleasesPacket() {
        PacketEvents.getAPI().load();
        ByteBuf packet = Unpooled.buffer().writeByte(2);
        try {
            assertThrows(RuntimeException.class, () ->
                    PacketEvents.getAPI().getProtocolManager().receivePacketSilently(channel, packet));
            assertEquals(0, packet.refCnt());
        } finally {
            if (packet.refCnt() > 0) packet.release();
        }
    }

    private void recordReads(String name) {
        channel.pipeline().addLast(name, new ChannelInboundHandlerAdapter() {
            @Override
            public void channelRead(ChannelHandlerContext ctx, Object msg) {
                visited.add(ctx.name());
                ctx.fireChannelRead(msg);
            }
        });
    }
}
