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

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.world.MaterialType;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.VersionRange;
import com.github.retrooper.packetevents.util.mappings.TypesBuilder;
import com.github.retrooper.packetevents.util.mappings.TypesBuilderData;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StateTypeVersionedOverridesTest extends BaseDummyAPITest {

    private static TypesBuilderData dummyData(String name) {
        return new TypesBuilderData(new ResourceLocation(name), new int[]{0}, new TypesBuilder("", true), VersionRange.ALL_VERSIONS);
    }

    @Test
    @DisplayName("Sort and select across multiple out-of-order version thresholds")
    @SuppressWarnings("deprecation")
    public void testMultiThresholdSortingAndLookup() {
        StateType.VersionedFloat[] hardnessOverrides = StateType.sortFloatOverrides(Arrays.asList(
                new StateType.VersionedFloat(ClientVersion.V_1_21_4, 5.0f),
                new StateType.VersionedFloat(ClientVersion.V_1_16, 1.0f),
                new StateType.VersionedFloat(ClientVersion.V_1_20_5, 3.0f)
        ));
        StateType.VersionedBoolean[] toolOverrides = StateType.sortBooleanOverrides(Arrays.asList(
                new StateType.VersionedBoolean(ClientVersion.V_1_21_4, false),
                new StateType.VersionedBoolean(ClientVersion.V_1_16, false),
                new StateType.VersionedBoolean(ClientVersion.V_1_20_5, true)
        ));

        StateType type = new StateType(
                dummyData("synthetic_block"),
                10.0f, 10.0f, true, true, false, true, false, MaterialType.STONE,
                hardnessOverrides, hardnessOverrides, toolOverrides
        );

        assertEquals(1.0f, type.getHardness(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
        assertEquals(1.0f, type.getHardness(ClientVersion.V_1_8));
        assertEquals(1.0f, type.getHardness(ClientVersion.V_1_15_2));
        assertEquals(3.0f, type.getHardness(ClientVersion.V_1_16));
        assertEquals(3.0f, type.getHardness(ClientVersion.V_1_20_3));
        assertEquals(5.0f, type.getHardness(ClientVersion.V_1_20_5));
        assertEquals(5.0f, type.getHardness(ClientVersion.V_1_21_2));
        assertEquals(10.0f, type.getHardness(ClientVersion.V_1_21_4));
        assertEquals(10.0f, type.getHardness(ClientVersion.V_26_3));
        assertEquals(10.0f, type.getHardness(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
        assertEquals(10.0f, type.getHardness(ClientVersion.UNKNOWN));
        assertEquals(10.0f, type.getHardness(null));
        assertEquals(10.0f, type.getHardness());

        assertFalse(type.isRequiresCorrectTool(ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS));
        assertFalse(type.isRequiresCorrectTool(ClientVersion.V_1_15_2));
        assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_16));
        assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_20_3));
        assertFalse(type.isRequiresCorrectTool(ClientVersion.V_1_20_5));
        assertFalse(type.isRequiresCorrectTool(ClientVersion.V_1_21_2));
        assertTrue(type.isRequiresCorrectTool(ClientVersion.V_1_21_4));
        assertTrue(type.isRequiresCorrectTool(ClientVersion.V_26_3));
        assertTrue(type.isRequiresCorrectTool(ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS));
        assertTrue(type.isRequiresCorrectTool(ClientVersion.UNKNOWN));
        assertTrue(type.isRequiresCorrectTool(null));
        assertTrue(type.isRequiresCorrectTool());
    }

    @Test
    @DisplayName("Reject invalid and duplicate override thresholds")
    @SuppressWarnings("deprecation")
    public void testThresholdValidation() {
        assertNull(StateType.sortFloatOverrides(null));
        assertNull(StateType.sortFloatOverrides(Collections.emptyList()));
        assertNull(StateType.sortBooleanOverrides(null));
        assertNull(StateType.sortBooleanOverrides(Collections.emptyList()));

        assertThrows(NullPointerException.class, () -> new StateType.VersionedFloat(null, 1.0f));
        assertThrows(NullPointerException.class, () -> new StateType.VersionedBoolean(null, true));

        ClientVersion[] unsupported = new ClientVersion[]{
                ClientVersion.UNKNOWN,
                ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS,
                ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS,
        };
        for (ClientVersion invalid : unsupported) {
            assertThrows(IllegalArgumentException.class, () -> new StateType.VersionedFloat(invalid, 1.0f));
            assertThrows(IllegalArgumentException.class, () -> new StateType.VersionedBoolean(invalid, true));
        }

        assertThrows(IllegalArgumentException.class, () -> StateType.sortFloatOverrides(Arrays.asList(
                new StateType.VersionedFloat(ClientVersion.V_1_21_4, 1.0f),
                new StateType.VersionedFloat(ClientVersion.V_1_21_4, 2.0f)
        )));
        assertThrows(IllegalArgumentException.class, () -> StateType.sortBooleanOverrides(Arrays.asList(
                new StateType.VersionedBoolean(ClientVersion.V_1_21_4, true),
                new StateType.VersionedBoolean(ClientVersion.V_1_21_4, false)
        )));
    }

    @Test
    @DisplayName("Include versioned overrides in equals and hashCode")
    public void testEqualsAndHashCodeIncludeOverrides() {
        StateType.VersionedBoolean[] overrideA = StateType.sortBooleanOverrides(
                Collections.singletonList(new StateType.VersionedBoolean(ClientVersion.V_1_21_4, true))
        );
        StateType.VersionedBoolean[] overrideB = StateType.sortBooleanOverrides(
                Collections.singletonList(new StateType.VersionedBoolean(ClientVersion.V_1_21_4, true))
        );
        StateType.VersionedBoolean[] overrideDifferent = StateType.sortBooleanOverrides(
                Collections.singletonList(new StateType.VersionedBoolean(ClientVersion.V_1_21, true))
        );

        StateType base = new StateType(
                dummyData("synthetic_block"),
                3.0f, 3.0f, true, true, false, false, false, MaterialType.METAL,
                null, null, null
        );
        StateType withA = new StateType(
                dummyData("synthetic_block"),
                3.0f, 3.0f, true, true, false, false, false, MaterialType.METAL,
                null, null, overrideA
        );
        StateType withB = new StateType(
                dummyData("synthetic_block"),
                3.0f, 3.0f, true, true, false, false, false, MaterialType.METAL,
                null, null, overrideB
        );
        StateType withDifferent = new StateType(
                dummyData("synthetic_block"),
                3.0f, 3.0f, true, true, false, false, false, MaterialType.METAL,
                null, null, overrideDifferent
        );

        assertEquals(withA, withB);
        assertEquals(withA.hashCode(), withB.hashCode());
        assertNotEquals(base, withA);
        assertNotEquals(withA, withDifferent);
    }
}
