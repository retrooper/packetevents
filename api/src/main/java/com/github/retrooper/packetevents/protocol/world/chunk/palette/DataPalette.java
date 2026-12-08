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
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.stream.NetStreamInput;
import com.github.retrooper.packetevents.protocol.stream.NetStreamOutput;
import com.github.retrooper.packetevents.protocol.world.biome.Biome;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.BaseStorage;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.BitStorage;
import com.github.retrooper.packetevents.protocol.world.chunk.storage.LegacyFlexibleStorage;
import com.github.retrooper.packetevents.util.mappings.IRegistry;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public class DataPalette {

    public final PaletteType paletteType;
    public Palette palette;
    public BaseStorage storage;

    private final @Nullable ClientVersion version;
    private final @Nullable IRegistry<Biome> biomeRegistry;

    public DataPalette(Palette palette, BaseStorage storage, PaletteType paletteType) {
        this(palette, storage, paletteType, null, null);
    }

    DataPalette(
            Palette palette, @Nullable BaseStorage storage, PaletteType paletteType,
            @Nullable ClientVersion version, @Nullable IRegistry<Biome> biomeRegistry
    ) {
        this.palette = palette;
        this.storage = storage;
        this.paletteType = paletteType;
        this.version = version;
        this.biomeRegistry = biomeRegistry;
    }

    /**
     * @deprecated use {@link PaletteType#create()} instead
     */
    @Deprecated
    public static DataPalette createForChunk() {
        return PaletteType.CHUNK.create();
    }

    /**
     * @deprecated use {@link PaletteType#create()} instead
     */
    @Deprecated
    public static DataPalette createForBiome() {
        return PaletteType.BIOME.create();
    }

    /**
     * @deprecated use {@link PaletteType#create()} instead
     */
    @Deprecated
    public static DataPalette createEmpty(PaletteType paletteType) {
        return paletteType.create();
    }

    /**
     * @deprecated use {@link PaletteType#read(PacketWrapper)} instead
     */
    @Deprecated
    public static DataPalette read(NetStreamInput in, PaletteType paletteType) {
        return read(in, paletteType, true);
    }

    /**
     * @deprecated use {@link PaletteType#read(PacketWrapper)} instead
     */
    @Deprecated
    public static DataPalette read(NetStreamInput in, PaletteType paletteType, boolean allowSingletonPalette) {
        return read(in, paletteType, allowSingletonPalette, true);
    }

    public static DataPalette read(PacketWrapper<?> wrapper, PaletteType paletteType) {
        int bitsPerEntry = wrapper.readByte();
        Palette palette = readPalette(paletteType, bitsPerEntry, wrapper);
        BitStorage storage;
        if (!(palette instanceof SingletonPalette)) {
            if (wrapper.getServerVersion().isOlderThan(ServerVersion.V_1_21_5)) {
                long[] data = wrapper.readLongArray();
                storage = new BitStorage(bitsPerEntry, paletteType.getStorageSize(), data);
            } else {
                storage = new BitStorage(bitsPerEntry, paletteType.getStorageSize());
                wrapper.readLongArray(storage.getData());
            }
        } else {
            if (wrapper.getServerVersion().isOlderThan(ServerVersion.V_1_21_5)) {
                ByteBufHelper.skipBytes(wrapper.buffer, wrapper.readVarInt() * Long.BYTES);
            }
            storage = null;
        }

        IRegistry<Biome> biomeRegistry = palette instanceof GlobalPalette ? null : paletteType.getBiomeRegistry(wrapper);
        return new DataPalette(palette, storage, paletteType, wrapper.getServerVersion().toClientVersion(), biomeRegistry);
    }

    /**
     * @deprecated use {@link PaletteType#read(PacketWrapper)} instead
     */
    @Deprecated
    public static DataPalette read(
            NetStreamInput in, PaletteType paletteType,
            boolean allowSingletonPalette, boolean lengthPrefix
    ) {
        return read(in, paletteType, allowSingletonPalette, lengthPrefix, null);
    }

    @ApiStatus.Internal
    public static DataPalette read(
            NetStreamInput in, PaletteType paletteType, boolean allowSingletonPalette,
            boolean lengthPrefix, @Nullable ClientVersion version
    ) {
        int bitsPerEntry = in.readByte();
        Palette palette = readPalette(paletteType, bitsPerEntry, in, allowSingletonPalette);
        BitStorage storage;
        if (!(palette instanceof SingletonPalette)) {
            long[] data = lengthPrefix ? in.readLongs(in.readVarInt()) : null;
            storage = new BitStorage(bitsPerEntry, paletteType.getStorageSize(), data);
            if (!lengthPrefix) {
                // TODO what happens if "bitsPerEntry" != "palette.getBits()"?
                in.readLongs(storage.getData());
            }
        } else {
            if (lengthPrefix) {
                in.readLongs(in.readVarInt());
            }
            storage = null;
        }

        return new DataPalette(palette, storage, paletteType, version, null);
    }

    /**
     * @deprecated use {@link PaletteType#write(PacketWrapper, DataPalette)} instead
     */
    @Deprecated
    public static void write(NetStreamOutput out, DataPalette palette) {
        write(out, palette, true);
    }

    /**
     * @deprecated use {@link PaletteType#write(PacketWrapper, DataPalette)} instead
     */
    @Deprecated
    public static void write(NetStreamOutput out, DataPalette palette, boolean lengthPrefix) {
        if (palette.palette instanceof SingletonPalette) {
            out.writeByte(0); // Bits per entry
            out.writeVarInt(palette.palette.idToState(0)); // data value
            if (lengthPrefix) {
                out.writeVarInt(0); // Data length
            }
            return;
        }

        out.writeByte(palette.storage.getBitsPerEntry());

        if (!(palette.palette instanceof GlobalPalette)) {
            int paletteLength = palette.palette.size();
            out.writeVarInt(paletteLength);
            for (int i = 0; i < paletteLength; i++) {
                out.writeVarInt(palette.palette.idToState(i));
            }
        }

        long[] data = palette.storage.getData();
        if (lengthPrefix) {
            out.writeVarInt(data.length);
        }
        out.writeLongs(data);
    }

    /**
     * @deprecated use {@link PaletteType#read(PacketWrapper)} instead
     */
    @Deprecated
    public static DataPalette readLegacy(NetStreamInput in) {
        return readLegacy(in, null);
    }

    @ApiStatus.Internal
    public static DataPalette readLegacy(NetStreamInput in, @Nullable ClientVersion version) {
        int bitsPerEntry = Math.max(4, in.readByte() & 0xff);
        Palette palette = readPalette(PaletteType.CHUNK, bitsPerEntry, in, false);
        BaseStorage storage = new LegacyFlexibleStorage(bitsPerEntry, in.readLongs(in.readVarInt()));
        return new DataPalette(palette, storage, PaletteType.CHUNK, version, null);
    }

    public int get(int x, int y, int z) {
        if (storage != null) {
            int id = this.storage.get(index(this.paletteType, x, y, z));
            return this.palette.idToState(id);
        } else {
            return this.palette.idToState(0);
        }
    }

    public int getAndSet(int x, int y, int z, int state) {
        // access palette after potential resize
        int curr = this.set(x, y, z, state);
        return this.palette.idToState(curr);
    }

    /**
     * It's recommended to use {@link #getAndSet(int, int, int, int)} instead if you want to use the return value.
     *
     * @return the old value present in the storage.
     * <strong>WARNING</strong>: For legacy reasons, the return value is NOT remapped
     * by the palette and thus pretty much unusable.
     */
    public int set(int x, int y, int z, int state) {
        int id = this.palette.stateToId(state);
        if (id == -1) {
            this.resizeOneUp();
            id = this.palette.stateToId(state);
        }

        if (this.storage != null) {
            int index = index(this.paletteType, x, y, z);
            int curr = this.storage.get(index);

            this.storage.set(index, id);
            return curr;
        } else {
            // Singleton palette and the block has not changed because the palette hasn't resized
            return state;
        }
    }

    @Deprecated
    private static Palette readPalette(
            PaletteType paletteType,
            int bitsPerEntry,
            NetStreamInput in,
            boolean allowSingletonPalette
    ) {
        if (bitsPerEntry == 0 && allowSingletonPalette) {
            return new SingletonPalette(in);
        } else if (bitsPerEntry <= paletteType.getMaxBitsPerEntryForList()) {
            // vanilla forces a blockstate-list-palette to always be the maximum size
            int bits = paletteType.isForceMaxListPaletteSize() ? paletteType.getMaxBitsPerEntryForList() : bitsPerEntry;
            return new ListPalette(bits, in);
        } else if (bitsPerEntry <= paletteType.getMaxBitsPerEntryForMap()) {
            return new MapPalette(bitsPerEntry, in);
        } else {
            return GlobalPalette.INSTANCE;
        }
    }

    private static Palette readPalette(PaletteType paletteType, int bitsPerEntry, PacketWrapper<?> wrapper) {
        if (bitsPerEntry == 0 && wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_18)) {
            return new SingletonPalette(wrapper);
        } else if (bitsPerEntry <= paletteType.getMaxBitsPerEntryForList()) {
            // vanilla forces a blockstate-list-palette to always be the maximum size
            int bits = paletteType.isForceMaxListPaletteSize() ? paletteType.getMaxBitsPerEntryForList() : bitsPerEntry;
            return new ListPalette(bits, wrapper);
        } else if (bitsPerEntry <= paletteType.getMaxBitsPerEntryForMap()) {
            return new MapPalette(bitsPerEntry, wrapper);
        } else {
            return GlobalPalette.INSTANCE;
        }
    }

    private void resizeOneUp() {
        Palette oldPalette = this.palette;
        BaseStorage oldData = this.storage;

        int prevBitsPerEntry = oldData != null ? oldData.getBitsPerEntry() : 0;
        Palette newPalette = createPalette(prevBitsPerEntry + 1, this.paletteType);
        int bits = newPalette instanceof GlobalPalette
                ? this.paletteType.getDirectBits(this.version, this.biomeRegistry) : newPalette.getBits();
        int size = this.paletteType.getStorageSize();
        BaseStorage newData = oldData instanceof LegacyFlexibleStorage
                ? new LegacyFlexibleStorage(bits, size) : new BitStorage(bits, size);

        if (oldData != null) {
            for (int i = 0; i < size; ++i) {
                newData.set(i, newPalette.stateToId(oldPalette.idToState(oldData.get(i))));
            }
        } else {
            newPalette.stateToId(oldPalette.idToState(0));
        }

        this.palette = newPalette;
        this.storage = newData;
    }

    private static Palette createPalette(int bitsPerEntry, PaletteType paletteType) {
        if (bitsPerEntry <= paletteType.getMaxBitsPerEntryForList()) {
            int bits = paletteType.isForceMaxListPaletteSize() ? paletteType.getMaxBitsPerEntryForList() : bitsPerEntry;
            return new ListPalette(bits);
        } else if (bitsPerEntry <= paletteType.getMaxBitsPerEntryForMap()) {
            return new MapPalette(bitsPerEntry);
        } else {
            return GlobalPalette.INSTANCE;
        }
    }

    private static int index(PaletteType paletteType, int x, int y, int z) {
        return (y << paletteType.getBitShift() | z) << paletteType.getBitShift() | x;
    }
}
