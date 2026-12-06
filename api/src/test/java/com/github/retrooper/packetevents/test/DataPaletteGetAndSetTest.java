package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.world.chunk.impl.v_1_18.Chunk_v1_18;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.DataPalette;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.PaletteType;
import com.github.retrooper.packetevents.protocol.world.chunk.palette.SingletonPalette;
import com.github.retrooper.packetevents.protocol.world.states.WrappedBlockState;
import com.github.retrooper.packetevents.protocol.world.states.type.StateTypes;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataPaletteGetAndSetTest extends BaseDummyAPITest {

    @Test
    @DisplayName("getAndSet returns the previous state across every palette resize")
    public void testPreviousStateAcrossResizes() {
        DataPalette palette = PaletteType.CHUNK.create();
        palette.set(0, 0, 0, 0); // palette id 0 is air
        // cell 0 is set first, so a resize rebuilds the palette in a different order than it was filled
        for (int i = 0; i < 300; i++) {
            int x = i & 15, y = i >> 8, z = (i >> 4) & 15;
            assertEquals(0, palette.getAndSet(x, y, z, 1000 + i), "cell " + i);
        }
        for (int i = 0; i < 300; i++) {
            int x = i & 15, y = i >> 8, z = (i >> 4) & 15;
            assertEquals(1000 + i, palette.getAndSet(x, y, z, 1000 + i), "cell " + i);
        }
    }

    @Test
    @DisplayName("getAndSet on a singleton section returns its state")
    public void testSingleton() {
        DataPalette palette = new DataPalette(new SingletonPalette(1), null, PaletteType.CHUNK);
        assertEquals(1, palette.getAndSet(3, 3, 3, 1)); // unchanged, no storage yet
        assertEquals(1, palette.getAndSet(3, 3, 3, 2)); // resizes to a list palette
        assertEquals(2, palette.getAndSet(3, 3, 3, 2));
        assertEquals(1, palette.get(4, 4, 4));
    }

    @Test
    @DisplayName("The section block count survives palette resizes")
    public void testBlockCountAcrossResizes() {
        ClientVersion version = ClientVersion.V_26_3;
        Chunk_v1_18 section = new Chunk_v1_18(version);
        section.set(0, 0, 0, WrappedBlockState.getDefaultState(version, StateTypes.AIR));
        for (int i = 0; i < 300; i++) {
            section.set(i & 15, i >> 8, (i >> 4) & 15, 1000 + i);
        }
        assertEquals(300, section.getBlockCount());
    }
}
