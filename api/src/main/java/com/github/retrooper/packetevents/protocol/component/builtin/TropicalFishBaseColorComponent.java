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

import com.github.retrooper.packetevents.protocol.color.DyeColor;
import com.github.retrooper.packetevents.util.Copyable;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class TropicalFishBaseColorComponent implements Copyable<TropicalFishBaseColorComponent> {

    private DyeColor color;

    public TropicalFishBaseColorComponent(DyeColor color) {
        this.color = color;
    }

    public static TropicalFishBaseColorComponent read(PacketWrapper<?> wrapper) {
        DyeColor type = DyeColor.read(wrapper);
        return new TropicalFishBaseColorComponent(type);
    }

    public static void write(PacketWrapper<?> wrapper, TropicalFishBaseColorComponent component) {
        DyeColor.write(wrapper, component.color);
    }

    public DyeColor getDyeColor() {
        return this.color;
    }

    public void setDyeColor(DyeColor color) {
        this.color = color;
    }

    @Override
    public @NotNull TropicalFishBaseColorComponent copy() {
        return new TropicalFishBaseColorComponent(this.color);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof TropicalFishBaseColorComponent)) return false;
        TropicalFishBaseColorComponent that = (TropicalFishBaseColorComponent) obj;
        return this.color.equals(that.color);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.color);
    }
}