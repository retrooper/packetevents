/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2022 retrooper and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.world.chunk.palette.DataPalette;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.ListPalette;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.PaletteType;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.BitStorage;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.LegacyFlexibleStorage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class DataPaletteLegacyResizeTest {

    @Test
    void legacyFlexibleStoragePreservedOnResize() {
        LegacyFlexibleStorage initialStorage = new LegacyFlexibleStorage(4, PaletteType.CHUNK.getStorageSize());
        DataPalette palette = new DataPalette(new ListPalette(4), initialStorage, PaletteType.CHUNK);

        // Fill 16 distinct states (0..15) so the 4-bit palette is full
        for (int i = 0; i < 16; i++) {
            palette.set(i, 0, 0, i + 100);
        }
        assertEquals(4, palette.storage.getBitsPerEntry());

        // Adding a 17th distinct state triggers resizeOneUp() to 5 bits
        palette.set(0, 1, 0, 200);

        assertInstanceOf(LegacyFlexibleStorage.class, palette.storage);
        assertEquals(5, palette.storage.getBitsPerEntry());
        // 4096 * 5 / 64 == 320 longs (spanning format), not 342 (padded 1.16+ format)
        assertEquals(320, palette.storage.getData().length);

        for (int i = 0; i < 16; i++) {
            assertEquals(i + 100, palette.get(i, 0, 0));
        }
        assertEquals(200, palette.get(0, 1, 0));
    }

    @Test
    void modernBitStoragePreservedOnResize() {
        BitStorage initialStorage = new BitStorage(4, PaletteType.CHUNK.getStorageSize());
        DataPalette palette = new DataPalette(new ListPalette(4), initialStorage, PaletteType.CHUNK);

        for (int i = 0; i < 16; i++) {
            palette.set(i, 0, 0, i + 100);
        }
        palette.set(0, 1, 0, 200);

        assertInstanceOf(BitStorage.class, palette.storage);
        assertEquals(5, palette.storage.getBitsPerEntry());
        // ceil(4096 / floor(64 / 5)) == 342 longs (1.16+ padded format)
        assertEquals(342, palette.storage.getData().length);
        assertEquals(200, palette.get(0, 1, 0));
    }
}
