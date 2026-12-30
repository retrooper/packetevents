package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.world.chunk.NetworkChunkData;
import com.github.retrooper.packetevents.protocol.world.chunk.impl.v1_7.Chunk_v1_7;
import com.github.retrooper.packetevents.protocol.world.chunk.reader.impl.ChunkReader_v1_7;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LegacyChunkExtendedIdsTest {

    @Test
    void keepsExtendedIdsSeparateFromTheLowByteAndMetadata() {
        Chunk_v1_7 section = new Chunk_v1_7(true, true);
        section.set(0, 0, 0, (0x123 << 4) | 5);
        section.set(1, 0, 0, (0xab << 4) | 7);

        assertEquals(0x23, section.getBlocks().get(0, 0, 0));
        assertEquals(1, section.getExtendedBlocks().get(0, 0, 0));
        assertEquals(0, section.getExtendedBlocks().get(1, 0, 0));
        assertEquals((0x123 << 4) | 5, section.getBlockId(0, 0, 0));
        assertEquals((0xab << 4) | 7, section.getBlockId(1, 0, 0));
    }

    @Test
    void includesSectionsWithOnlyHighIdBitsInFullChunks() {
        Chunk_v1_7[] sections = new Chunk_v1_7[16];
        sections[2] = new Chunk_v1_7(true, true);
        sections[2].set(1, 0, 0, 0x100 << 4);

        NetworkChunkData data = ChunkReader_v1_7.chunksToData(sections, new byte[256]);
        assertEquals(1 << 2, data.getMask());
        assertEquals(1 << 2, data.getExtendedChunkMask());

        sections[2].set(1, 0, 0, 0);
        assertTrue(sections[2].isEmpty());
    }
}
