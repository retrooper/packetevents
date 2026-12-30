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

import com.github.retrooper.packetevents.protocol.entity.llama.LlamaVariant;
import com.github.retrooper.packetevents.protocol.entity.llama.LlamaVariants;
import com.github.retrooper.packetevents.util.Copyable;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class LlamaVariantComponent implements Copyable<LlamaVariantComponent> {

    private LlamaVariant variant;

    public LlamaVariantComponent(LlamaVariant variant) {
        this.variant = variant;
    }

    public static LlamaVariantComponent read(PacketWrapper<?> wrapper) {
        LlamaVariant type = wrapper.readMappedEntity(LlamaVariants.getRegistry());
        return new LlamaVariantComponent(type);
    }

    public static void write(PacketWrapper<?> wrapper, LlamaVariantComponent component) {
        wrapper.writeMappedEntity(component.variant);
    }

    public LlamaVariant getVariant() {
        return this.variant;
    }

    public void setVariant(LlamaVariant variant) {
        this.variant = variant;
    }

    @Override
    public @NotNull LlamaVariantComponent copy() {
        return new LlamaVariantComponent(this.variant);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof LlamaVariantComponent)) return false;
        LlamaVariantComponent that = (LlamaVariantComponent) obj;
        return this.variant.equals(that.variant);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.variant);
    }
}