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

package com.github.retrooper.packetevents.protocol.world.states.type;

import com.github.retrooper.packetevents.protocol.mapper.CopyableEntity;
import com.github.retrooper.packetevents.protocol.mapper.DeepComparableEntity;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntity;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.sound.Sound;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtCodecs;
import com.github.retrooper.packetevents.protocol.util.NbtMapCodec;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

/**
 * @versions 26.4+
 */
@NullMarked
public interface BlockSoundSet extends MappedEntity, CopyableEntity<BlockSoundSet>, DeepComparableEntity {

    NbtCodec<BlockSoundSet> DIRECT_CODEC = new NbtMapCodec<BlockSoundSet>() {
        @Override
        public BlockSoundSet decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            float volume = tag.getOr("volume", NbtCodecs.FLOAT, 1.0f, wrapper);
            float pitch = tag.getOr("pitch", NbtCodecs.FLOAT, 1.0f, wrapper);
            Sound breakSound = tag.getOrNull("break_sound", Sound.CODEC, wrapper);
            Sound stepSound = tag.getOrNull("step_sound", Sound.CODEC, wrapper);
            Sound placeSound = tag.getOrNull("place_sound", Sound.CODEC, wrapper);
            Sound hitSound = tag.getOrNull("hit_sound", Sound.CODEC, wrapper);
            Sound fallSound = tag.getOrNull("fall_sound", Sound.CODEC, wrapper);
            return new StaticBlockSoundSet(null, volume, pitch,
                    breakSound, stepSound, placeSound, hitSound, fallSound);
        }

        @Override
        public void encode(NBTCompound tag, PacketWrapper<?> wrapper, BlockSoundSet value) throws NbtCodecException {
            if (value.getVolume() != 1.0f) {
                tag.set("volume", value.getVolume(), NbtCodecs.FLOAT, wrapper);
            }
            if (value.getPitch() != 1.0f) {
                tag.set("pitch", value.getPitch(), NbtCodecs.FLOAT, wrapper);
            }
            if (value.getBreakSound() != null) {
                tag.set("break_sound", value.getBreakSound(), Sound.CODEC, wrapper);
            }
            if (value.getStepSound() != null) {
                tag.set("step_sound", value.getStepSound(), Sound.CODEC, wrapper);
            }
            if (value.getPlaceSound() != null) {
                tag.set("place_sound", value.getPlaceSound(), Sound.CODEC, wrapper);
            }
            if (value.getHitSound() != null) {
                tag.set("hit_sound", value.getHitSound(), Sound.CODEC, wrapper);
            }
            if (value.getFallSound() != null) {
                tag.set("fall_sound", value.getFallSound(), Sound.CODEC, wrapper);
            }
        }
    }.codec();

    float getVolume();

    float getPitch();

    @Nullable Sound getBreakSound();

    @Nullable Sound getStepSound();

    @Nullable Sound getPlaceSound();

    @Nullable Sound getHitSound();

    @Nullable Sound getFallSound();
}
