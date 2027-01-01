package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.Vector3i;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerMultiBlockChange;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerMultiBlockChange.EncodedBlock;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultiBlockChangeTest extends BaseDummyAPITest {

    private static final String CHUNK_FORMAT = "00000003fffffffe0157404b";
    private static final String SECTION_FORMAT = "00000fffffe000040001f0ea12";

    @ParameterizedTest
    @EnumSource(value = ServerVersion.class, names = {"V_1_15_2", "V_1_16", "V_1_16_1"})
    public void testChunkFormat(ServerVersion version) {
        assertWrite(CHUNK_FORMAT, version, 0);
        assertRead(CHUNK_FORMAT, version, 0);
    }

    @ParameterizedTest
    @EnumSource(value = ServerVersion.class, names = {"V_1_16_2", "V_1_16_5", "V_1_19_4"})
    public void testSectionFormat(ServerVersion version) {
        assertWrite(SECTION_FORMAT, version, 4);
        assertRead(SECTION_FORMAT, version, 4);
    }

    private static void assertWrite(String expected, ServerVersion version, int sectionY) {
        EncodedBlock block = new EncodedBlock(75, 53, 64, -25);
        WrapperPlayServerMultiBlockChange wrapper = new WrapperPlayServerMultiBlockChange(
                new Vector3i(3, sectionY, -2), false, new EncodedBlock[]{block});
        ByteBuf buffer = Unpooled.buffer();
        wrapper.setServerVersion(version);
        wrapper.buffer = buffer;
        wrapper.write();
        assertEquals(expected, ByteBufUtil.hexDump(buffer));
    }

    private static void assertRead(String data, ServerVersion version, int sectionY) {
        WrapperPlayServerMultiBlockChange wrapper = new WrapperPlayServerMultiBlockChange(
                new Vector3i(0, 0, 0), null, new EncodedBlock[0]);
        ByteBuf buffer = Unpooled.wrappedBuffer(ByteBufUtil.decodeHexDump(data));
        wrapper.setServerVersion(version);
        wrapper.buffer = buffer;
        wrapper.read();
        assertEquals(new Vector3i(3, sectionY, -2), wrapper.getChunkPosition());
        assertEquals(1, wrapper.getBlocks().length);
        EncodedBlock block = wrapper.getBlocks()[0];
        assertEquals(75, block.getBlockId());
        assertEquals(53, block.getX());
        assertEquals(64, block.getY());
        assertEquals(-25, block.getZ());
        assertEquals(0, buffer.readableBytes());
    }
}
