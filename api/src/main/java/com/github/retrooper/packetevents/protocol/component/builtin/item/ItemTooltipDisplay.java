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
import com.github.retrooper.packetevents.protocol.component.ComponentType;
import com.github.retrooper.packetevents.protocol.component.ComponentTypes;
import com.github.retrooper.packetevents.util.Copyable;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class ItemTooltipDisplay implements Copyable<ItemTooltipDisplay> {

    /**
     * @versions 26.4+
     */
    private boolean splitLines;
    private boolean hideTooltip;
    private Set<ComponentType<?>> hiddenComponents;

    public ItemTooltipDisplay(boolean hideTooltip, Set<ComponentType<?>> hiddenComponents) {
        this(true, hideTooltip, hiddenComponents);
    }

    /**
     * @versions 26.4+
     */
    public ItemTooltipDisplay(boolean splitLines, boolean hideTooltip, Set<ComponentType<?>> hiddenComponents) {
        this.splitLines = splitLines;
        this.hideTooltip = hideTooltip;
        this.hiddenComponents = hiddenComponents;
    }

    public static ItemTooltipDisplay read(PacketWrapper<?> wrapper) {
        boolean splitLines = !wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_4)
                || wrapper.readBoolean();
        boolean hideTooltip = wrapper.readBoolean();
        Set<ComponentType<?>> hiddenComponents = wrapper.readCollection(LinkedHashSet::new,
                ew -> ew.readMappedEntity(ComponentTypes.getRegistry()));
        return new ItemTooltipDisplay(splitLines, hideTooltip, hiddenComponents);
    }

    public static void write(PacketWrapper<?> wrapper, ItemTooltipDisplay tooltipDisplay) {
        if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_4)) {
            wrapper.writeBoolean(tooltipDisplay.splitLines);
        }
        wrapper.writeBoolean(tooltipDisplay.hideTooltip);
        wrapper.writeCollection(tooltipDisplay.hiddenComponents, PacketWrapper::writeMappedEntity);
    }

    /**
     * @versions 26.4+
     */
    public boolean isSplitLines() {
        return this.splitLines;
    }

    /**
     * @versions 26.4+
     */
    public void setSplitLines(boolean splitLines) {
        this.splitLines = splitLines;
    }

    public boolean isHideTooltip() {
        return this.hideTooltip;
    }

    public void setHideTooltip(boolean hideTooltip) {
        this.hideTooltip = hideTooltip;
    }

    public Set<ComponentType<?>> getHiddenComponents() {
        return this.hiddenComponents;
    }

    public void setHiddenComponents(Set<ComponentType<?>> hiddenComponents) {
        this.hiddenComponents = hiddenComponents;
    }

    @Override
    public @NotNull ItemTooltipDisplay copy() {
        return new ItemTooltipDisplay(this.hideTooltip, new HashSet<>(this.hiddenComponents));
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ItemTooltipDisplay)) return false;
        ItemTooltipDisplay that = (ItemTooltipDisplay) obj;
        if (this.splitLines != that.splitLines) return false;
        if (this.hideTooltip != that.hideTooltip) return false;
        return this.hiddenComponents.equals(that.hiddenComponents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.splitLines, this.hideTooltip, this.hiddenComponents);
    }
}
