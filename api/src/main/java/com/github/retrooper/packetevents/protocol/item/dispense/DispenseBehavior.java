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

import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtMapCodec;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jspecify.annotations.NullMarked;

import java.util.List;

/**
 * @versions 26.4+
 */
@NullMarked
public interface DispenseBehavior {

    NbtCodec<DispenseBehavior> DIRECT_CODEC = new NbtMapCodec<DispenseBehavior>() {
        @Override
        public DispenseBehavior decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            DispenseBehaviorType<?> type = tag.getOrThrow("type", DispenseBehaviorType.CODEC, wrapper);
            return type.getCodec().decode(tag, wrapper);
        }

        @Override
        @SuppressWarnings("unchecked") // not unchecked
        public void encode(NBTCompound tag, PacketWrapper<?> wrapper, DispenseBehavior value) throws NbtCodecException {
            ((DispenseBehaviorType<DispenseBehavior>) value.getType()).getCodec().encode(tag, wrapper, value);
            tag.set("type", value.getType(), DispenseBehaviorType.CODEC, wrapper);
        }
    }.codec();

    DispenseBehaviorType<?> getType();
}
