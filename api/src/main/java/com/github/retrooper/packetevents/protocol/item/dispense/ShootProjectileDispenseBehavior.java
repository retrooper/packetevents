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
import com.github.retrooper.packetevents.protocol.sound.Sound;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtCodecs;
import com.github.retrooper.packetevents.protocol.util.NbtMapCodec;
import com.github.retrooper.packetevents.protocol.valueproviders.floats.FloatProvider;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

/**
 * @versions 26.4+
 */
@NullMarked
public final class ShootProjectileDispenseBehavior implements DispenseBehavior {

    public static final NbtMapCodec<ShootProjectileDispenseBehavior> MAP_CODEC = new NbtMapCodec<ShootProjectileDispenseBehavior>() {
        @Override
        public ShootProjectileDispenseBehavior decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            Vector3d offset = tag.getOrThrow("offset", Vector3d.CODEC, wrapper);
            double scale = tag.getOrThrow("scale", NbtCodecs.DOUBLE, wrapper);
            float uncertainty = tag.getOrThrow("uncertainty", NbtCodecs.FLOAT, wrapper);
            float power = tag.getOrThrow("power", NbtCodecs.FLOAT, wrapper);
            DispenseSound sound = tag.getOrNull("sound", DispenseSound.CODEC, wrapper);
            return new ShootProjectileDispenseBehavior(offset, scale, uncertainty, power, sound);
        }

        @Override
        public void encode(NBTCompound tag, PacketWrapper<?> wrapper, ShootProjectileDispenseBehavior value) throws NbtCodecException {
            tag.set("offset", value.offset, Vector3d.CODEC, wrapper);
            tag.set("scale", value.scale, NbtCodecs.DOUBLE, wrapper);
            tag.set("uncertainty", value.uncertainty, NbtCodecs.FLOAT, wrapper);
            tag.set("power", value.power, NbtCodecs.FLOAT, wrapper);
            if (value.sound != null) {
                tag.set("sound", value.sound, DispenseSound.CODEC, wrapper);
            }
        }
    };

    private final Vector3d offset;
    private final double scale;
    private final float uncertainty;
    private final float power;
    private final @Nullable DispenseSound sound;

    public ShootProjectileDispenseBehavior(
            Vector3d offset,
            double scale,
            float uncertainty,
            float power,
            @Nullable DispenseSound sound
    ) {
        this.offset = offset;
        this.scale = scale;
        this.uncertainty = uncertainty;
        this.power = power;
        this.sound = sound;
    }

    public Vector3d getOffset() {
        return this.offset;
    }

    public double getScale() {
        return this.scale;
    }

    public float getUncertainty() {
        return this.uncertainty;
    }

    public float getPower() {
        return this.power;
    }

    public @Nullable DispenseSound getSound() {
        return this.sound;
    }

    @Override
    public DispenseBehaviorType<?> getType() {
        return DispenseBehaviorTypes.SHOOT_PROJECTILE;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ShootProjectileDispenseBehavior)) return false;
        ShootProjectileDispenseBehavior that = (ShootProjectileDispenseBehavior) obj;
        if (Double.compare(this.scale, that.scale) != 0) return false;
        if (Float.compare(this.uncertainty, that.uncertainty) != 0) return false;
        if (Float.compare(this.power, that.power) != 0) return false;
        if (!this.offset.equals(that.offset)) return false;
        return Objects.equals(this.sound, that.sound);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.offset, this.scale, this.uncertainty, this.power, this.sound);
    }

    public static final class DispenseSound {

        public static final NbtCodec<DispenseSound> CODEC = new NbtMapCodec<DispenseSound>() {
            @Override
            public DispenseSound decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
                Sound sound = tag.getOrThrow("sound", Sound.CODEC, wrapper);
                FloatProvider volume = tag.getOrThrow("volume", FloatProvider.CODEC, wrapper);
                FloatProvider pitch = tag.getOrThrow("pitch", FloatProvider.CODEC, wrapper);
                return new DispenseSound(sound, volume, pitch);
            }

            @Override
            public void encode(NBTCompound tag, PacketWrapper<?> wrapper, DispenseSound value) throws NbtCodecException {
                tag.set("sound", value.sound, Sound.CODEC, wrapper);
                tag.set("volume", value.volume, FloatProvider.CODEC, wrapper);
                tag.set("pitch", value.pitch, FloatProvider.CODEC, wrapper);
            }
        }.codec();

        private final Sound sound;
        private final FloatProvider volume;
        private final FloatProvider pitch;

        public DispenseSound(Sound sound, FloatProvider volume, FloatProvider pitch) {
            this.sound = sound;
            this.volume = volume;
            this.pitch = pitch;
        }

        public Sound getSound() {
            return this.sound;
        }

        public FloatProvider getVolume() {
            return this.volume;
        }

        public FloatProvider getPitch() {
            return this.pitch;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof DispenseSound)) return false;
            DispenseSound that = (DispenseSound) obj;
            return this.sound.equals(that.sound) && this.volume.equals(that.volume) && this.pitch.equals(that.pitch);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.sound, this.volume, this.pitch);
        }
    }
}
