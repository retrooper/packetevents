/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2024 retrooper and contributors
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

package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.component.ComponentTypes;
import com.github.retrooper.packetevents.protocol.component.StaticComponentMap;
import com.github.retrooper.packetevents.protocol.item.type.ItemTypes;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import net.kyori.adventure.text.Component;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ItemBaseComponentTest extends BaseDummyAPITest {

    @Test
    @DisplayName("Test loading of item component data")
    public void testItemLoading() {
        assertDoesNotThrow(ItemTypes::getRegistry);
    }

    @Test
    @DisplayName("Test loaded item component data")
    public void testItemComponents() {
        StaticComponentMap stoneComponents = ItemTypes.STONE.getComponents(ClientVersion.V_1_21_11);
        assertEquals(64, stoneComponents.get(ComponentTypes.MAX_STACK_SIZE));

        StaticComponentMap oakBoatComponents = ItemTypes.OAK_BOAT.getComponents(ClientVersion.V_1_21_11);
        assertEquals(1, oakBoatComponents.get(ComponentTypes.MAX_STACK_SIZE));

        StaticComponentMap airComponents = ItemTypes.AIR.getComponents(ClientVersion.V_1_21_11);
        assertEquals(Component.translatable("block.minecraft.air"),
                airComponents.get(ComponentTypes.ITEM_NAME));

        StaticComponentMap stoneComponentsLatest = ItemTypes.STONE.getComponents(ClientVersion.V_26_3);
        assertEquals(64, stoneComponentsLatest.get(ComponentTypes.MAX_STACK_SIZE));
    }
}
