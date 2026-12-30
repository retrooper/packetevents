package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import io.github.retrooper.packetevents.manager.protocol.ProtocolManagerImpl;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.protobuf.ProtobufVarint32FrameDecoder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReceivePacketTest extends BaseDummyAPITest {

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"decompress", "via-decoder", "via-encoder"})
    public void testReceiveAfterSplitter(String extraHandler) {
        EmbeddedChannel channel = new EmbeddedChannel();
        ByteBuf packet = Unpooled.wrappedBuffer(new byte[]{2, 7, 8});
        try {
            channel.pipeline().addLast("decrypt", new ChannelInboundHandlerAdapter());
            channel.pipeline().addLast("splitter", new ProtobufVarint32FrameDecoder());
            if ("via-encoder".equals(extraHandler)) {
                channel.pipeline().addLast(extraHandler, new ChannelOutboundHandlerAdapter());
            } else if (extraHandler != null) {
                channel.pipeline().addLast(extraHandler, new ChannelInboundHandlerAdapter() {
                    @Override
                    public void channelRead(ChannelHandlerContext ctx, Object msg) {
                        throw new AssertionError("Already decoded packet reached " + ctx.name());
                    }
                });
            }

            // A second framing pass would consume the ID (2) as a length.
            new ProtocolManagerImpl().receivePacket(channel, packet);
            channel.checkException();
            assertEquals(1, channel.inboundMessages().size());
            assertEquals("020708", ByteBufUtil.hexDump((ByteBuf) channel.inboundMessages().peek()));
        } finally {
            channel.finishAndReleaseAll();
            if (packet.refCnt() > 0) packet.release();
        }
    }
}
