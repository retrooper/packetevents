/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2022 retrooper and contributors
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

package com.github.retrooper.packetevents.protocol.item.type;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.protocol.component.ComponentTypes;
import com.github.retrooper.packetevents.protocol.component.StaticComponentMap;
import com.github.retrooper.packetevents.protocol.item.type.ItemTypes.ItemAttribute;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntity;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.world.states.type.StateType;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public interface ItemType extends MappedEntity {

    int getMaxAmount();

    default int getMaxAmount(@Nullable ClientVersion clientVersion) {
        if (clientVersion == null || clientVersion == ClientVersion.UNKNOWN) {
            return this.getMaxAmount();
        }
        StaticComponentMap components = this.getComponents(clientVersion);
        if (components.isEmpty()) {
            return this.getMaxAmount();
        }
        Integer maxStackSize = components.get(ComponentTypes.MAX_STACK_SIZE);
        return maxStackSize != null ? maxStackSize : this.getMaxAmount();
    }

    int getMaxDurability();

    default int getMaxDurability(@Nullable ClientVersion clientVersion) {
        if (clientVersion == null || clientVersion == ClientVersion.UNKNOWN) {
            return this.getMaxDurability();
        }
        StaticComponentMap components = this.getComponents(clientVersion);
        if (components.isEmpty()) {
            return this.getMaxDurability();
        }
        Integer maxDamage = components.get(ComponentTypes.MAX_DAMAGE);
        return maxDamage != null ? maxDamage : 0;
    }

    default boolean isMusicDisc() {
        return this.hasAttribute(ItemAttribute.MUSIC_DISC);
    }

    ItemType getCraftRemainder();

    @Nullable
    StateType getPlacedType();

    Set<ItemAttribute> getAttributes();

    default boolean hasAttribute(ItemAttribute attribute) {
        return this.getAttributes().contains(attribute);
    }

    @Deprecated
    default StaticComponentMap getComponents() {
        return this.getComponents(PacketEvents.getAPI().getServerManager().getVersion().toClientVersion());
    }

    default StaticComponentMap getComponents(ClientVersion clientVersion) {
        return StaticComponentMap.EMPTY;
    }
}
