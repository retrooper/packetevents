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

import com.github.retrooper.packetevents.protocol.mapper.AbstractMappedEntity;
import com.github.retrooper.packetevents.protocol.sound.Sound;
import com.github.retrooper.packetevents.util.mappings.TypesBuilderData;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

@NullMarked
@ApiStatus.Internal
final class StaticBlockSoundSet extends AbstractMappedEntity implements BlockSoundSet {

    private final float volume;
    private final float pitch;
    private final @Nullable Sound breakSound;
    private final @Nullable Sound stepSound;
    private final @Nullable Sound placeSound;
    private final @Nullable Sound hitSound;
    private final @Nullable Sound fallSound;

    @ApiStatus.Internal
    public StaticBlockSoundSet(
            @Nullable TypesBuilderData data, float volume, float pitch,
            @Nullable Sound breakSound, @Nullable Sound stepSound, @Nullable Sound placeSound,
            @Nullable Sound hitSound, @Nullable Sound fallSound
    ) {
        super(data);
        this.volume = volume;
        this.pitch = pitch;
        this.breakSound = breakSound;
        this.stepSound = stepSound;
        this.placeSound = placeSound;
        this.hitSound = hitSound;
        this.fallSound = fallSound;
    }

    @Override
    public BlockSoundSet copy(@Nullable TypesBuilderData newData) {
        return new StaticBlockSoundSet(newData, this.volume, this.pitch,
                this.breakSound, this.stepSound, this.placeSound, this.hitSound, this.fallSound);
    }

    @Override
    public float getVolume() {
        return this.volume;
    }

    @Override
    public float getPitch() {
        return this.pitch;
    }

    @Override
    public @Nullable Sound getBreakSound() {
        return this.breakSound;
    }

    @Override
    public @Nullable Sound getStepSound() {
        return this.stepSound;
    }

    @Override
    public @Nullable Sound getPlaceSound() {
        return this.placeSound;
    }

    @Override
    public @Nullable Sound getHitSound() {
        return this.hitSound;
    }

    @Override
    public @Nullable Sound getFallSound() {
        return this.fallSound;
    }

    @Override
    public boolean deepEquals(@Nullable Object obj) {
        if (obj == null || this.getClass() != obj.getClass()) return false;
        StaticBlockSoundSet that = (StaticBlockSoundSet) obj;
        if (Float.compare(this.volume, that.volume) != 0) return false;
        if (Float.compare(this.pitch, that.pitch) != 0) return false;
        if (!Objects.equals(this.breakSound, that.breakSound)) return false;
        if (!Objects.equals(this.stepSound, that.stepSound)) return false;
        if (!Objects.equals(this.placeSound, that.placeSound)) return false;
        if (!Objects.equals(this.hitSound, that.hitSound)) return false;
        return Objects.equals(this.fallSound, that.fallSound);
    }

    @Override
    public int deepHashCode() {
        return Objects.hash(this.volume, this.pitch, this.breakSound, this.stepSound,
                this.placeSound, this.hitSound, this.fallSound);
    }
}
