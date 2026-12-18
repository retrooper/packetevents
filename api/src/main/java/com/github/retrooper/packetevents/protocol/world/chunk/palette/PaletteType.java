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

package com.github.retrooper.packetevents.protocol.world.chunk.palette;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.stream.NetStreamInputWrapper;
import com.github.retrooper.packetevents.protocol.stream.NetStreamOutputWrapper;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.BitStorage;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

public enum PaletteType {

    /**
     * Added with 1.18:
     * <ul>
     * <li>0 bits → {@link SingletonPalette}</li>
     * <li>1, 2 or 3 bits → {@link ListPalette}</li>
     * <li>else → {@link GlobalPalette}</li>
     * </ul>
     */
    BIOME(3, 3, false, 2),
    /**
     * Added with 26.4 (resolution increased):
     * <ul>
     * <li>0 bits → {@link SingletonPalette}</li>
     * <li>1, 2, 3 or 4 bits → {@link ListPalette}</li>
     * <li>5, 6, 7 or 8 bits → {@link MapPalette}</li>
     * <li>else → {@link GlobalPalette}</li>
     * </ul>
     *
     * @versions 26.4+
     */
    BIOME_26_4(4, 8, false, 4),
    /**
     * <ul>
     * <li>0, 1, 2, 3 or 4 bits → {@link ListPalette}</li>
     * <li>5, 6, 7 or 8 bits → {@link MapPalette}</li>
     * <li>else → {@link GlobalPalette}</li>
     * </ul>
     * Changed with 1.18:
     * <ul>
     * <li>0 bits → {@link SingletonPalette}</li>
     * <li>1, 2, 3 or 4 bits → {@link ListPalette}</li>
     * <li>5, 6, 7 or 8 bits → {@link MapPalette}</li>
     * <li>else → {@link GlobalPalette}</li>
     * </ul>
     *
     * @versions -26.3
     */
    CHUNK(4, 8, true, 4);

    private final int maxBitsPerEntryForList;
    private final int maxBitsPerEntryForMap;
    private final boolean forceMaxListPaletteSize;
    private final int bitShift;
    private final int storageSize;

    PaletteType(
            int maxBitsPerEntryForList,
            int maxBitsPerEntryForMap,
            boolean forceMaxListPaletteSize,
            int bitShift
    ) {
        this.maxBitsPerEntryForList = maxBitsPerEntryForList;
        this.maxBitsPerEntryForMap = maxBitsPerEntryForMap;
        this.forceMaxListPaletteSize = forceMaxListPaletteSize;
        this.bitShift = bitShift;
        this.storageSize = 1 << bitShift * 3;
    }

    public static void write(PacketWrapper<?> wrapper, DataPalette palette) {
        boolean lengthPrefix = wrapper.getServerVersion().isOlderThan(ServerVersion.V_1_21_5);
        DataPalette.write(new NetStreamOutputWrapper(wrapper), palette, lengthPrefix);
    }

    /**
     * @return the palette type used for biomes on the given client version
     */
    public static PaletteType getBiomePaletteType(ClientVersion version) {
        return version.isNewerThanOrEquals(ClientVersion.V_26_4) ? BIOME_26_4 : BIOME;
    }

    public DataPalette read(PacketWrapper<?> wrapper) {
        if (wrapper.getServerVersion().isOlderThan(ServerVersion.V_1_16)) {
            return DataPalette.readLegacy(new NetStreamInputWrapper(wrapper));
        }
        return DataPalette.read(wrapper, this);
    }

    public DataPalette create() {
        int bitsPerEntry = this.getMaxBitsPerEntryForList();
        Palette palette = new ListPalette(bitsPerEntry);
        BitStorage storage = new BitStorage(bitsPerEntry, this.getStorageSize());
        return new DataPalette(palette, storage, this);
    }

    public int getMaxBitsPerEntryForList() {
        return this.maxBitsPerEntryForList;
    }

    public int getMaxBitsPerEntryForMap() {
        return this.maxBitsPerEntryForMap;
    }

    public boolean isForceMaxListPaletteSize() {
        return this.forceMaxListPaletteSize;
    }

    public int getBitShift() {
        return this.bitShift;
    }

    public int getStorageSize() {
        return this.storageSize;
    }

    @Deprecated
    public int getMaxBitsPerEntry() {
        return this.maxBitsPerEntryForMap;
    }

    @Deprecated
    public int getMinBitsPerEntry() {
        return this.maxBitsPerEntryForList;
    }
}
