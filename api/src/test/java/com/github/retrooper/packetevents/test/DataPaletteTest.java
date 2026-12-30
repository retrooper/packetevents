package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.world.chunk.palette.DataPalette;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.ListPalette;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.PaletteType;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.BitStorage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class DataPaletteTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    public void testNarrowChunkStorageGrowsOnFirstOverflow(int bits) {
        BitStorage storage = new BitStorage(bits, PaletteType.CHUNK.getStorageSize());
        DataPalette data = new DataPalette(new ListPalette(4), storage, PaletteType.CHUNK);
        int capacity = 1 << bits;
        for (int i = 0; i < capacity; i++) {
            data.set(i, 0, 0, 100 + i);
        }
        data.set(15, 15, 15, 101);
        assertSame(storage, data.storage);

        assertEquals(101, data.getAndSet(1, 0, 0, 200));
        assertEquals(4, data.storage.getBitsPerEntry());
        assertEquals(200, data.get(1, 0, 0));
        assertEquals(101, data.get(15, 15, 15));
    }
}
