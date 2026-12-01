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

package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.world.states.type.StateType;
import com.github.retrooper.packetevents.protocol.world.states.type.StateTypes;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StateTypePropertiesTest extends BaseDummyAPITest {

    @Test
    @DisplayName("Verify 1.21.4 requiresCorrectTool property changes across client versions")
    @SuppressWarnings("deprecation")
    public void testVersionedRequiresCorrectTool() {
        StateType[] changedIn1214 = new StateType[]{
                StateTypes.BELL,
                StateTypes.BREWING_STAND,
                StateTypes.ENDER_CHEST,
                StateTypes.IRON_DOOR,
                StateTypes.LANTERN,
                StateTypes.SOUL_LANTERN,
                StateTypes.STONE_PRESSURE_PLATE,
                StateTypes.POLISHED_BLACKSTONE_PRESSURE_PLATE,
                StateTypes.LIGHT_WEIGHTED_PRESSURE_PLATE,
                StateTypes.HEAVY_WEIGHTED_PRESSURE_PLATE,
                StateTypes.COPPER_DOOR,
                StateTypes.EXPOSED_COPPER_DOOR,
                StateTypes.WEATHERED_COPPER_DOOR,
                StateTypes.OXIDIZED_COPPER_DOOR,
                StateTypes.WAXED_COPPER_DOOR,
                StateTypes.WAXED_EXPOSED_COPPER_DOOR,
                StateTypes.WAXED_WEATHERED_COPPER_DOOR,
                StateTypes.WAXED_OXIDIZED_COPPER_DOOR,
        };

        for (StateType type : changedIn1214) {
            assertFalse(type.isRequiresCorrectTool(), type.getName() + " default should reflect latest MC");
            assertTrue(type.isRequiresCorrectTool(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS), type.getName() + " older sentinel should match pre-1.21.4");
            assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_16), type.getName() + " required tool in 1.16");
            assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_21), type.getName() + " required tool before 1.21.4");
            assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_21_2), type.getName() + " required tool before 1.21.4");
            assertFalse(type.isRequiresCorrectTool(ClientVersion.V_1_21_4), type.getName() + " stopped requiring tool in 1.21.4");
            assertFalse(type.isRequiresCorrectTool(ClientVersion.V_26_3), type.getName() + " does not require tool in 26.3");
            assertFalse(type.isRequiresCorrectTool(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS), type.getName() + " newer sentinel should reflect latest");
            assertFalse(type.isRequiresCorrectTool(ClientVersion.UNKNOWN), type.getName() + " UNKNOWN should fall back to latest");
            assertFalse(type.isRequiresCorrectTool(null), type.getName() + " null version should fall back to latest");
        }

        StateType[] changedIn121 = new StateType[]{
                StateTypes.TRIAL_SPAWNER,
                StateTypes.VAULT,
        };
        for (StateType type : changedIn121) {
            assertFalse(type.isRequiresCorrectTool(), type.getName() + " default should reflect latest MC");
            assertTrue(type.isRequiresCorrectTool(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
            assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_20_3));
            assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_20_5));
            assertFalse(type.isRequiresCorrectTool(ClientVersion.V_1_21));
            assertFalse(type.isRequiresCorrectTool(ClientVersion.V_1_21_4));
            assertFalse(type.isRequiresCorrectTool(ClientVersion.V_26_3));
            assertFalse(type.isRequiresCorrectTool(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
            assertFalse(type.isRequiresCorrectTool(ClientVersion.UNKNOWN));
            assertFalse(type.isRequiresCorrectTool(null));
        }

        assertTrue(StateTypes.STONE.isRequiresCorrectTool());
        assertTrue(StateTypes.STONE.isRequiresCorrectTool(ClientVersion.V_1_16));
        assertTrue(StateTypes.STONE.isRequiresCorrectTool(ClientVersion.V_1_21_4));
        assertTrue(StateTypes.IRON_TRAPDOOR.isRequiresCorrectTool(ClientVersion.V_26_3));
    }

    @Test
    @DisplayName("Verify versioned hardness and blast resistance across client versions")
    @SuppressWarnings("deprecation")
    public void testVersionedStrengthProperties() {
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getHardness());
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getBlastResistance());
        assertEquals(5.0f, StateTypes.CREAKING_HEART.getHardness(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
        assertEquals(5.0f, StateTypes.CREAKING_HEART.getHardness(ClientVersion.V_1_21_2));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getHardness(ClientVersion.V_1_21_4));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getHardness(ClientVersion.V_26_3));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getHardness(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getHardness(ClientVersion.UNKNOWN));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getHardness(null));

        assertEquals(5.0f, StateTypes.CREAKING_HEART.getBlastResistance(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
        assertEquals(5.0f, StateTypes.CREAKING_HEART.getBlastResistance(ClientVersion.V_1_21_2));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getBlastResistance(ClientVersion.V_1_21_4));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getBlastResistance(ClientVersion.V_26_3));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getBlastResistance(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getBlastResistance(ClientVersion.UNKNOWN));
        assertEquals(10.0f, StateTypes.CREAKING_HEART.getBlastResistance(null));

        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getHardness());
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getBlastResistance());
        assertEquals(0.1f, StateTypes.PALE_HANGING_MOSS.getHardness(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
        assertEquals(0.1f, StateTypes.PALE_HANGING_MOSS.getHardness(ClientVersion.V_1_21_2));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getHardness(ClientVersion.V_1_21_4));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getHardness(ClientVersion.V_26_3));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getHardness(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getHardness(ClientVersion.UNKNOWN));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getHardness(null));

        assertEquals(0.1f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
        assertEquals(0.1f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(ClientVersion.V_1_21_2));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(ClientVersion.V_1_21_4));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(ClientVersion.V_26_3));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(ClientVersion.UNKNOWN));
        assertEquals(0.0f, StateTypes.PALE_HANGING_MOSS.getBlastResistance(null));

        StateType[] slabsChangedIn263 = new StateType[]{
                StateTypes.QUARTZ_SLAB,
                StateTypes.RED_SANDSTONE_SLAB,
                StateTypes.CUT_RED_SANDSTONE_SLAB,
        };
        for (StateType slab : slabsChangedIn263) {
            assertEquals(0.8f, slab.getBlastResistance());
            assertEquals(6.0f, slab.getBlastResistance(ClientVersion.V_1_16));
            assertEquals(6.0f, slab.getBlastResistance(ClientVersion.V_26_2));
            assertEquals(0.8f, slab.getBlastResistance(ClientVersion.V_26_3));
            assertEquals(0.8f, slab.getBlastResistance(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
            assertEquals(0.8f, slab.getBlastResistance(ClientVersion.UNKNOWN));
            assertEquals(0.8f, slab.getBlastResistance(null));
            assertEquals(2.0f, slab.getHardness(ClientVersion.V_26_3));
        }
    }
}
