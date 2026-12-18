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

package com.github.retrooper.packetevents.protocol.particle.data;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.nbt.NBTFloat;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

/**
 * @versions 26.4+
 */
@NullMarked
public class ParticleBubbleColumnUpData extends ParticleData {

    private float popChance;

    public ParticleBubbleColumnUpData(float popChance) {
        this.popChance = popChance;
    }

    public static ParticleBubbleColumnUpData read(PacketWrapper<?> wrapper) {
        float popChance = wrapper.getServerVersion().isOlderThan(ServerVersion.V_26_4)
                ? 0f : wrapper.readFloat();
        return new ParticleBubbleColumnUpData(popChance);
    }

    public static void write(PacketWrapper<?> wrapper, ParticleBubbleColumnUpData data) {
        if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_4)) {
            wrapper.writeFloat(data.popChance);
        }
    }

    public static ParticleBubbleColumnUpData decode(NBTCompound tag, ClientVersion version) {
        float popChance = version.isNewerThanOrEquals(ClientVersion.V_26_4)
                ? tag.getNumberTagValueOrDefault("pop_chance", 0f).floatValue() : 0f;
        return new ParticleBubbleColumnUpData(popChance);
    }

    public static void encode(ParticleBubbleColumnUpData data, ClientVersion version, NBTCompound tag) {
        if (version.isNewerThanOrEquals(ClientVersion.V_26_4) && data.popChance != 0f) {
            tag.setTag("pop_chance", new NBTFloat(data.popChance));
        }
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    public float getPopChance() {
        return this.popChance;
    }

    public void setPopChance(float popChance) {
        this.popChance = popChance;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj == null || this.getClass() != obj.getClass()) return false;
        ParticleBubbleColumnUpData that = (ParticleBubbleColumnUpData) obj;
        return Float.compare(that.popChance, this.popChance) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.popChance);
    }
}
