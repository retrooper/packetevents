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

package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.attribute.Attributes;
import com.github.retrooper.packetevents.protocol.item.enchantment.type.EnchantmentTypes;
import com.github.retrooper.packetevents.protocol.item.type.ItemTypes;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.sound.Sounds;
import com.github.retrooper.packetevents.protocol.sound.StaticSound;
import com.github.retrooper.packetevents.protocol.world.biome.Biomes;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionType;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionTypes;
import com.github.retrooper.packetevents.protocol.world.states.WrappedBlockState;
import com.github.retrooper.packetevents.protocol.world.states.enums.Axis;
import com.github.retrooper.packetevents.protocol.world.states.type.StateTypes;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.mappings.VersionedRegistry;
import org.jspecify.annotations.NullMarked;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@NullMarked
public class MappingIntegrityTest extends BaseDummyAPITest {

    @Test
    @DisplayName("Test attribute mapping")
    public void testAttributeMapping() {
        assertEquals(14, Attributes.GRAVITY.getId(ClientVersion.V_1_21_11));
        assertEquals(13, Attributes.FOLLOW_RANGE.getId(ClientVersion.V_1_21_11));
    }

    @Test
    @DisplayName("Test enchantment mapping")
    public void testEnchantmentMapping() {
        assertEquals(35, EnchantmentTypes.SMITE.getId(ClientVersion.V_1_21_11));
    }

    @Test
    @DisplayName("Test biome mapping")
    public void testBiomeMapping() {
        assertEquals(49, Biomes.SOUL_SAND_VALLEY.getId(ClientVersion.V_1_21_11));
        assertEquals(35, Biomes.OCEAN.getId(ClientVersion.V_1_21_11));
    }

    @Test
    @DisplayName("Test state type mapping")
    public void testStateTypeMapping() {
        assertEquals(1, StateTypes.STONE.getMapped().getId(ClientVersion.V_1_21_11));
        assertEquals(1157, StateTypes.HEAVY_CORE.getMapped().getId(ClientVersion.V_1_21_11));
    }

    @Test
    @DisplayName("Test item type mapping")
    public void testItemTypeMapping() {
        assertNotNull(ItemTypes.getByName("minecraft:piglin_head"));
        assertNotNull(ItemTypes.getByName("piglin_head"));
    }

    @Test
    @DisplayName("Test dimension type mappings")
    public void testDimensionTypeMapping() {
        VersionedRegistry<DimensionType> registry = DimensionTypes.getRegistry();
        assertEquals(384, registry.getByNameOrThrow(ClientVersion.V_1_21_11, "overworld").getHeight());
        assertEquals(384, registry.getByNameOrThrow(ClientVersion.V_26_3, "overworld").getHeight());
    }

    @Test
    @DisplayName("Test block state mapping")
    public void testBlockStateMapping() {
        assertEquals(1, StateTypes.STONE.createBlockState(ClientVersion.V_1_21_11).getGlobalId());

        assertEquals(29500, StateTypes.HEAVY_CORE.createBlockState(ClientVersion.V_1_21_11).getGlobalId());
        WrappedBlockState heavyCoreState = StateTypes.HEAVY_CORE.createBlockState(ClientVersion.V_1_21_11);
        heavyCoreState.setWaterlogged(true);
        assertEquals(29499, heavyCoreState.getGlobalId());

        assertEquals(158, StateTypes.PALE_OAK_LOG.createBlockState(ClientVersion.V_1_21_11).getGlobalId());
        WrappedBlockState state = StateTypes.PALE_OAK_LOG.createBlockState(ClientVersion.V_1_21_11);
        state.setAxis(Axis.Z);
        assertEquals(159, state.getGlobalId());

        assertEquals("stone", StateTypes.STONE.createBlockState().toString());
        assertEquals("acacia_log[axis=y]", StateTypes.ACACIA_LOG.createBlockState().toString());
    }

    @Test
    @DisplayName("Test equality of registry values")
    public void testEquality() {
        // we check AbstractMappedEntity#equals works properly
        // noinspection AssertBetweenInconvertibleTypes
        assertNotEquals(ItemTypes.STONE, StateTypes.STONE.getMapped());
        assertNotEquals(ItemTypes.STONE.hashCode(), StateTypes.STONE.getMapped().hashCode());
        assertEquals(ItemTypes.STONE, ItemTypes.STONE);
        assertEquals(DimensionTypes.THE_END, DimensionTypes.THE_END_PRE_1_21_9);
        // check deep comparing works for static instances
        assertEquals(Sounds.AMBIENT_CAVE, new StaticSound(ResourceLocation.minecraft("ambient.cave"), null));
    }
}
