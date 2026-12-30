/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2025 retrooper and contributors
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

package com.github.retrooper.packetevents.protocol.component.builtin.item;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.item.trimmaterial.TrimMaterial;
import com.github.retrooper.packetevents.protocol.item.trimmaterial.TrimMaterials;
import com.github.retrooper.packetevents.protocol.mapper.MaybeMappedEntity;
import com.github.retrooper.packetevents.util.Copyable;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * @versions 1.21.5+
 */
public class ItemProvidesTrimMaterial implements Copyable<ItemProvidesTrimMaterial> {

    private MaybeMappedEntity<TrimMaterial> material;

    public ItemProvidesTrimMaterial(TrimMaterial material) {
        this(new MaybeMappedEntity<>(material));
    }

    /**
     * @versions 1.21.5-1.21.11
     */
    @ApiStatus.Obsolete
    public ItemProvidesTrimMaterial(MaybeMappedEntity<TrimMaterial> material) {
        this.material = material;
    }

    public static ItemProvidesTrimMaterial read(PacketWrapper<?> wrapper) {
        if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_1)) {
            return new ItemProvidesTrimMaterial(TrimMaterial.read(wrapper));
        }
        MaybeMappedEntity<TrimMaterial> material = MaybeMappedEntity.read(wrapper, TrimMaterials.getRegistry(), TrimMaterial::read);
        return new ItemProvidesTrimMaterial(material);
    }

    public static void write(PacketWrapper<?> wrapper, ItemProvidesTrimMaterial material) {
        if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_1)) {
            TrimMaterial.write(wrapper, material.material.getValueOrThrow());
        } else {
            MaybeMappedEntity.write(wrapper, material.material, TrimMaterial::write);
        }
    }

    public MaybeMappedEntity<TrimMaterial> getMaterial() {
        return this.material;
    }

    public void setMaterial(MaybeMappedEntity<TrimMaterial> material) {
        this.material = material;
    }

    @Override
    public @NotNull ItemProvidesTrimMaterial copy() {
        return new ItemProvidesTrimMaterial(this.material);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ItemProvidesTrimMaterial)) return false;
        ItemProvidesTrimMaterial that = (ItemProvidesTrimMaterial) obj;
        return this.material.equals(that.material);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.material);
    }
}