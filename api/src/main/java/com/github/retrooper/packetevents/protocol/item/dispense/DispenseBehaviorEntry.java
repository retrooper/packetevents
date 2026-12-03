/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2026 retrooper and contributors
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

package com.github.retrooper.packetevents.protocol.item.dispense;

import com.github.retrooper.packetevents.protocol.mapper.CopyableEntity;
import com.github.retrooper.packetevents.protocol.mapper.DeepComparableEntity;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntity;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTString;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtCodecs;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.NullMarked;

import java.util.List;

/**
 * @versions 26.4+
 */
@NullMarked
public interface DispenseBehaviorEntry extends MappedEntity, CopyableEntity<DispenseBehaviorEntry>, DeepComparableEntity {

    NbtCodec<DispenseBehaviorEntry> DIRECT_CODEC = DispenseBehavior.DIRECT_CODEC.applyList()
            .apply(StaticDispenseBehaviorEntry::new, DispenseBehaviorEntry::getBehaviors);
    NbtCodec<DispenseBehaviorEntry> CODEC = new NbtCodec<DispenseBehaviorEntry>() {
        private @MonotonicNonNull NbtCodec<DispenseBehaviorEntry> registryCodec;

        // resolve lazily to fix class loading order
        private NbtCodec<DispenseBehaviorEntry> registryCodec() {
            NbtCodec<DispenseBehaviorEntry> codec = this.registryCodec;
            if (codec == null) {
                codec = NbtCodecs.forRegistry(DispenseBehaviors.getRegistry());
                this.registryCodec = codec;
            }
            return codec;
        }

        @Override
        public DispenseBehaviorEntry decode(NBT nbt, PacketWrapper<?> wrapper) throws NbtCodecException {
            if (nbt instanceof NBTString) {
                return this.registryCodec().decode(nbt, wrapper);
            }
            return DIRECT_CODEC.decode(nbt, wrapper);
        }

        @Override
        public NBT encode(PacketWrapper<?> wrapper, DispenseBehaviorEntry value) throws NbtCodecException {
            if (value.isRegistered()) {
                return this.registryCodec().encode(wrapper, value);
            }
            return DIRECT_CODEC.encode(wrapper, value);
        }
    };

    static DispenseBehaviorEntry read(PacketWrapper<?> wrapper) {
        return CODEC.decode(wrapper.readNBTRaw(), wrapper);
    }

    static void write(PacketWrapper<?> wrapper, DispenseBehaviorEntry entry) {
        wrapper.writeNBTRaw(CODEC.encode(wrapper, entry));
    }

    List<DispenseBehavior> getBehaviors();
}
