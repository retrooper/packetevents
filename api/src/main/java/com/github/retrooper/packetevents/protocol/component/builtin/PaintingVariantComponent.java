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

package com.github.retrooper.packetevents.protocol.component.builtin;

import com.github.retrooper.packetevents.protocol.world.painting.PaintingVariant;
import com.github.retrooper.packetevents.util.Copyable;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class PaintingVariantComponent implements Copyable<PaintingVariantComponent> {

    private PaintingVariant variant;

    public PaintingVariantComponent(PaintingVariant variant) {
        this.variant = variant;
    }

    public static PaintingVariantComponent read(PacketWrapper<?> wrapper) {
        PaintingVariant variant = PaintingVariant.read(wrapper);
        return new PaintingVariantComponent(variant);
    }

    public static void write(PacketWrapper<?> wrapper, PaintingVariantComponent component) {
        PaintingVariant.write(wrapper, component.variant);
    }

    public PaintingVariant getVariant() {
        return this.variant;
    }

    public void setVariant(PaintingVariant variant) {
        this.variant = variant;
    }

    @Override
    public @NotNull PaintingVariantComponent copy() {
        return new PaintingVariantComponent(this.variant);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof PaintingVariantComponent)) return false;
        PaintingVariantComponent that = (PaintingVariantComponent) obj;
        return this.variant.equals(that.variant);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.variant);
    }
}