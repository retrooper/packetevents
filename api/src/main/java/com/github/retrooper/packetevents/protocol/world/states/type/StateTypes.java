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

package com.github.retrooper.packetevents.protocol.world.states.type;

import com.github.retrooper.packetevents.annotations.RuntimeObsolete;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.world.MaterialType;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.util.mappings.VersionedRegistry;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public final class StateTypes {

    private static final VersionedRegistry<StateType.Mapped> REGISTRY = new VersionedRegistry<>("block");
    private static final List<StateType> STATE_TYPE_VALUES;

    private StateTypes() {
    }

    public static VersionedRegistry<StateType.Mapped> getRegistry() {
        return REGISTRY;
    }

    public static Collection<StateType> values() {
        return STATE_TYPE_VALUES;
    }

    public static @Nullable StateType getByName(String blockString) {
        StateType.Mapped mapped = getMappedByName(blockString);
        return mapped == null ? null : mapped.getStateType();
    }

    public static StateType.@Nullable Mapped getMappedByName(String blockString) {
        return REGISTRY.getByName(blockString);
    }

    public static @Nullable StateType getByName(ResourceLocation blockKey) {
        StateType.Mapped mapped = getMappedByName(blockKey);
        return mapped == null ? null : mapped.getStateType();
    }

    public static StateType.@Nullable Mapped getMappedByName(ResourceLocation blockKey) {
        return REGISTRY.getByName(blockKey);
    }

    public static StateType getById(ClientVersion version, int id) {
        return getMappedById(version, id).getStateType();
    }

    public static StateType.Mapped getMappedById(ClientVersion version, int id) {
        return REGISTRY.getById(version, id);
    }

    // <editor-fold desc="state type definitions" defaultstate="collapsed">
    public static StateType AIR = StateTypes.builder().name("AIR").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).isAir(true).setMaterial(MaterialType.AIR).build();
    public static StateType STONE = StateTypes.builder().name("STONE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRANITE = StateTypes.builder().name("GRANITE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_GRANITE = StateTypes.builder().name("POLISHED_GRANITE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DIORITE = StateTypes.builder().name("DIORITE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DIORITE = StateTypes.builder().name("POLISHED_DIORITE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ANDESITE = StateTypes.builder().name("ANDESITE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_ANDESITE = StateTypes.builder().name("POLISHED_ANDESITE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE = StateTypes.builder().name("DEEPSLATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBBLED_DEEPSLATE = StateTypes.builder().name("COBBLED_DEEPSLATE").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DEEPSLATE = StateTypes.builder().name("POLISHED_DEEPSLATE").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CALCITE = StateTypes.builder().name("CALCITE").blastResistance(0.75f).hardness(0.75f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF = StateTypes.builder().name("TUFF").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DRIPSTONE_BLOCK = StateTypes.builder().name("DRIPSTONE_BLOCK").blastResistance(1.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRASS_BLOCK = StateTypes.builder().name("GRASS_BLOCK").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType DIRT = StateTypes.builder().name("DIRT").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType COARSE_DIRT = StateTypes.builder().name("COARSE_DIRT").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType PODZOL = StateTypes.builder().name("PODZOL").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType ROOTED_DIRT = StateTypes.builder().name("ROOTED_DIRT").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType MUD = StateTypes.builder().name("MUD").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType CRIMSON_NYLIUM = StateTypes.builder().name("CRIMSON_NYLIUM").blastResistance(0.4f).hardness(0.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType WARPED_NYLIUM = StateTypes.builder().name("WARPED_NYLIUM").blastResistance(0.4f).hardness(0.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBBLESTONE = StateTypes.builder().name("COBBLESTONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType OAK_PLANKS = StateTypes.builder().name("OAK_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_PLANKS = StateTypes.builder().name("SPRUCE_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_PLANKS = StateTypes.builder().name("BIRCH_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_PLANKS = StateTypes.builder().name("JUNGLE_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_PLANKS = StateTypes.builder().name("ACACIA_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_PLANKS = StateTypes.builder().name("CHERRY_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_PLANKS = StateTypes.builder().name("DARK_OAK_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_PLANKS = StateTypes.builder().name("MANGROVE_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_PLANKS = StateTypes.builder().name("BAMBOO_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_PLANKS = StateTypes.builder().name("CRIMSON_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_PLANKS = StateTypes.builder().name("WARPED_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType BAMBOO_MOSAIC = StateTypes.builder().name("BAMBOO_MOSAIC").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType OAK_SAPLING = StateTypes.builder().name("OAK_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPRUCE_SAPLING = StateTypes.builder().name("SPRUCE_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIRCH_SAPLING = StateTypes.builder().name("BIRCH_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType JUNGLE_SAPLING = StateTypes.builder().name("JUNGLE_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType ACACIA_SAPLING = StateTypes.builder().name("ACACIA_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CHERRY_SAPLING = StateTypes.builder().name("CHERRY_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType DARK_OAK_SAPLING = StateTypes.builder().name("DARK_OAK_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType MANGROVE_PROPAGULE = StateTypes.builder().name("MANGROVE_PROPAGULE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BEDROCK = StateTypes.builder().name("BEDROCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SAND = StateTypes.builder().name("SAND").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType SUSPICIOUS_SAND = StateTypes.builder().name("SUSPICIOUS_SAND").blastResistance(0.25f).hardness(0.25f)
            .isBlocking(true)
            .requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_SAND = StateTypes.builder().name("RED_SAND").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType GRAVEL = StateTypes.builder().name("GRAVEL").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType COAL_ORE = StateTypes.builder().name("COAL_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_COAL_ORE = StateTypes.builder().name("DEEPSLATE_COAL_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType IRON_ORE = StateTypes.builder().name("IRON_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_IRON_ORE = StateTypes.builder().name("DEEPSLATE_IRON_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COPPER_ORE = StateTypes.builder().name("COPPER_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_COPPER_ORE = StateTypes.builder().name("DEEPSLATE_COPPER_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GOLD_ORE = StateTypes.builder().name("GOLD_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_GOLD_ORE = StateTypes.builder().name("DEEPSLATE_GOLD_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType REDSTONE_ORE = StateTypes.builder().name("REDSTONE_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_REDSTONE_ORE = StateTypes.builder().name("DEEPSLATE_REDSTONE_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType EMERALD_ORE = StateTypes.builder().name("EMERALD_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_EMERALD_ORE = StateTypes.builder().name("DEEPSLATE_EMERALD_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LAPIS_ORE = StateTypes.builder().name("LAPIS_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_LAPIS_ORE = StateTypes.builder().name("DEEPSLATE_LAPIS_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DIAMOND_ORE = StateTypes.builder().name("DIAMOND_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_DIAMOND_ORE = StateTypes.builder().name("DEEPSLATE_DIAMOND_ORE").blastResistance(3.0f).hardness(4.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_GOLD_ORE = StateTypes.builder().name("NETHER_GOLD_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_QUARTZ_ORE = StateTypes.builder().name("NETHER_QUARTZ_ORE").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ANCIENT_DEBRIS = StateTypes.builder().name("ANCIENT_DEBRIS").blastResistance(1200.0f).hardness(30.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType COAL_BLOCK = StateTypes.builder().name("COAL_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RAW_IRON_BLOCK = StateTypes.builder().name("RAW_IRON_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RAW_COPPER_BLOCK = StateTypes.builder().name("RAW_COPPER_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RAW_GOLD_BLOCK = StateTypes.builder().name("RAW_GOLD_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType AMETHYST_BLOCK = StateTypes.builder().name("AMETHYST_BLOCK").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.AMETHYST).build();
    public static StateType BUDDING_AMETHYST = StateTypes.builder().name("BUDDING_AMETHYST").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.AMETHYST).pushReaction(PushReaction.DESTROY).build();
    public static StateType IRON_BLOCK = StateTypes.builder().name("IRON_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType COPPER_BLOCK = StateTypes.builder().name("COPPER_BLOCK").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType GOLD_BLOCK = StateTypes.builder().name("GOLD_BLOCK").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType DIAMOND_BLOCK = StateTypes.builder().name("DIAMOND_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType NETHERITE_BLOCK = StateTypes.builder().name("NETHERITE_BLOCK").blastResistance(1200.0f).hardness(50.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_COPPER = StateTypes.builder().name("EXPOSED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_COPPER = StateTypes.builder().name("WEATHERED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_COPPER = StateTypes.builder().name("OXIDIZED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CUT_COPPER = StateTypes.builder().name("CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_CUT_COPPER = StateTypes.builder().name("EXPOSED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_CUT_COPPER = StateTypes.builder().name("WEATHERED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_CUT_COPPER = StateTypes.builder().name("OXIDIZED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CUT_COPPER_STAIRS = StateTypes.builder().name("CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_CUT_COPPER_STAIRS = StateTypes.builder().name("EXPOSED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_CUT_COPPER_STAIRS = StateTypes.builder().name("WEATHERED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_CUT_COPPER_STAIRS = StateTypes.builder().name("OXIDIZED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CUT_COPPER_SLAB = StateTypes.builder().name("CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_CUT_COPPER_SLAB = StateTypes.builder().name("EXPOSED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_CUT_COPPER_SLAB = StateTypes.builder().name("WEATHERED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_CUT_COPPER_SLAB = StateTypes.builder().name("OXIDIZED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_COPPER_BLOCK = StateTypes.builder().name("WAXED_COPPER_BLOCK").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_COPPER = StateTypes.builder().name("WAXED_EXPOSED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_COPPER = StateTypes.builder().name("WAXED_WEATHERED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_COPPER = StateTypes.builder().name("WAXED_OXIDIZED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_CUT_COPPER = StateTypes.builder().name("WAXED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_CUT_COPPER = StateTypes.builder().name("WAXED_EXPOSED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_CUT_COPPER = StateTypes.builder().name("WAXED_WEATHERED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_CUT_COPPER = StateTypes.builder().name("WAXED_OXIDIZED_CUT_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_CUT_COPPER_STAIRS = StateTypes.builder().name("WAXED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_CUT_COPPER_STAIRS = StateTypes.builder().name("WAXED_EXPOSED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_CUT_COPPER_STAIRS = StateTypes.builder().name("WAXED_WEATHERED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_CUT_COPPER_STAIRS = StateTypes.builder().name("WAXED_OXIDIZED_CUT_COPPER_STAIRS").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_CUT_COPPER_SLAB = StateTypes.builder().name("WAXED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_CUT_COPPER_SLAB = StateTypes.builder().name("WAXED_EXPOSED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_CUT_COPPER_SLAB = StateTypes.builder().name("WAXED_WEATHERED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_CUT_COPPER_SLAB = StateTypes.builder().name("WAXED_OXIDIZED_CUT_COPPER_SLAB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OAK_LOG = StateTypes.builder().name("OAK_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_LOG = StateTypes.builder().name("SPRUCE_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_LOG = StateTypes.builder().name("BIRCH_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_LOG = StateTypes.builder().name("JUNGLE_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_LOG = StateTypes.builder().name("ACACIA_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_LOG = StateTypes.builder().name("CHERRY_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_LOG = StateTypes.builder().name("DARK_OAK_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_LOG = StateTypes.builder().name("MANGROVE_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_ROOTS = StateTypes.builder().name("MANGROVE_ROOTS").blastResistance(0.7f).hardness(0.7f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MUDDY_MANGROVE_ROOTS = StateTypes.builder().name("MUDDY_MANGROVE_ROOTS").blastResistance(0.7f).hardness(0.7f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType CRIMSON_STEM = StateTypes.builder().name("CRIMSON_STEM").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_STEM = StateTypes.builder().name("WARPED_STEM").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType BAMBOO_BLOCK = StateTypes.builder().name("BAMBOO_BLOCK").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_OAK_LOG = StateTypes.builder().name("STRIPPED_OAK_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_SPRUCE_LOG = StateTypes.builder().name("STRIPPED_SPRUCE_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_BIRCH_LOG = StateTypes.builder().name("STRIPPED_BIRCH_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_JUNGLE_LOG = StateTypes.builder().name("STRIPPED_JUNGLE_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_ACACIA_LOG = StateTypes.builder().name("STRIPPED_ACACIA_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_CHERRY_LOG = StateTypes.builder().name("STRIPPED_CHERRY_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_DARK_OAK_LOG = StateTypes.builder().name("STRIPPED_DARK_OAK_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_MANGROVE_LOG = StateTypes.builder().name("STRIPPED_MANGROVE_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_CRIMSON_STEM = StateTypes.builder().name("STRIPPED_CRIMSON_STEM").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType STRIPPED_WARPED_STEM = StateTypes.builder().name("STRIPPED_WARPED_STEM").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType STRIPPED_OAK_WOOD = StateTypes.builder().name("STRIPPED_OAK_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_SPRUCE_WOOD = StateTypes.builder().name("STRIPPED_SPRUCE_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_BIRCH_WOOD = StateTypes.builder().name("STRIPPED_BIRCH_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_JUNGLE_WOOD = StateTypes.builder().name("STRIPPED_JUNGLE_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_ACACIA_WOOD = StateTypes.builder().name("STRIPPED_ACACIA_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_CHERRY_WOOD = StateTypes.builder().name("STRIPPED_CHERRY_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_DARK_OAK_WOOD = StateTypes.builder().name("STRIPPED_DARK_OAK_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_MANGROVE_WOOD = StateTypes.builder().name("STRIPPED_MANGROVE_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_CRIMSON_HYPHAE = StateTypes.builder().name("STRIPPED_CRIMSON_HYPHAE").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType STRIPPED_WARPED_HYPHAE = StateTypes.builder().name("STRIPPED_WARPED_HYPHAE").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType STRIPPED_BAMBOO_BLOCK = StateTypes.builder().name("STRIPPED_BAMBOO_BLOCK").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType OAK_WOOD = StateTypes.builder().name("OAK_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_WOOD = StateTypes.builder().name("SPRUCE_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_WOOD = StateTypes.builder().name("BIRCH_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_WOOD = StateTypes.builder().name("JUNGLE_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_WOOD = StateTypes.builder().name("ACACIA_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_WOOD = StateTypes.builder().name("CHERRY_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_WOOD = StateTypes.builder().name("DARK_OAK_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_WOOD = StateTypes.builder().name("MANGROVE_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_HYPHAE = StateTypes.builder().name("CRIMSON_HYPHAE").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_HYPHAE = StateTypes.builder().name("WARPED_HYPHAE").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType OAK_LEAVES = StateTypes.builder().name("OAK_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPRUCE_LEAVES = StateTypes.builder().name("SPRUCE_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIRCH_LEAVES = StateTypes.builder().name("BIRCH_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType JUNGLE_LEAVES = StateTypes.builder().name("JUNGLE_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType ACACIA_LEAVES = StateTypes.builder().name("ACACIA_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType CHERRY_LEAVES = StateTypes.builder().name("CHERRY_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType DARK_OAK_LEAVES = StateTypes.builder().name("DARK_OAK_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType MANGROVE_LEAVES = StateTypes.builder().name("MANGROVE_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType AZALEA_LEAVES = StateTypes.builder().name("AZALEA_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType FLOWERING_AZALEA_LEAVES = StateTypes.builder().name("FLOWERING_AZALEA_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPONGE = StateTypes.builder().name("SPONGE").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SPONGE).build();
    public static StateType WET_SPONGE = StateTypes.builder().name("WET_SPONGE").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SPONGE).build();
    public static StateType GLASS = StateTypes.builder().name("GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType TINTED_GLASS = StateTypes.builder().name("TINTED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LAPIS_BLOCK = StateTypes.builder().name("LAPIS_BLOCK").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType SANDSTONE = StateTypes.builder().name("SANDSTONE").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_SANDSTONE = StateTypes.builder().name("CHISELED_SANDSTONE").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CUT_SANDSTONE = StateTypes.builder().name("CUT_SANDSTONE").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBWEB = StateTypes.builder().name("COBWEB").blastResistance(4.0f).hardness(4.0f).isBlocking(false).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.WEB).pushReaction(PushReaction.DESTROY).build();
    public static StateType SHORT_GRASS = StateTypes.builder().name("SHORT_GRASS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();

    /**
     * This is short grass.
     *
     * @deprecated Please use SHORT_GRASS instead of GRASS, this is now deprecated.
     */
    @Deprecated
    public static StateType GRASS = SHORT_GRASS;

    public static StateType FERN = StateTypes.builder().name("FERN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType AZALEA = StateTypes.builder().name("AZALEA").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType FLOWERING_AZALEA = StateTypes.builder().name("FLOWERING_AZALEA").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType DEAD_BUSH = StateTypes.builder().name("DEAD_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SEAGRASS = StateTypes.builder().name("SEAGRASS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SEA_PICKLE = StateTypes.builder().name("SEA_PICKLE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_WOOL = StateTypes.builder().name("WHITE_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType ORANGE_WOOL = StateTypes.builder().name("ORANGE_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType MAGENTA_WOOL = StateTypes.builder().name("MAGENTA_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType LIGHT_BLUE_WOOL = StateTypes.builder().name("LIGHT_BLUE_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType YELLOW_WOOL = StateTypes.builder().name("YELLOW_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType LIME_WOOL = StateTypes.builder().name("LIME_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType PINK_WOOL = StateTypes.builder().name("PINK_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType GRAY_WOOL = StateTypes.builder().name("GRAY_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType LIGHT_GRAY_WOOL = StateTypes.builder().name("LIGHT_GRAY_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType CYAN_WOOL = StateTypes.builder().name("CYAN_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType PURPLE_WOOL = StateTypes.builder().name("PURPLE_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType BLUE_WOOL = StateTypes.builder().name("BLUE_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType BROWN_WOOL = StateTypes.builder().name("BROWN_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType GREEN_WOOL = StateTypes.builder().name("GREEN_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType RED_WOOL = StateTypes.builder().name("RED_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType BLACK_WOOL = StateTypes.builder().name("BLACK_WOOL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    public static StateType DANDELION = StateTypes.builder().name("DANDELION").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType POPPY = StateTypes.builder().name("POPPY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLUE_ORCHID = StateTypes.builder().name("BLUE_ORCHID").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType ALLIUM = StateTypes.builder().name("ALLIUM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType AZURE_BLUET = StateTypes.builder().name("AZURE_BLUET").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_TULIP = StateTypes.builder().name("RED_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType ORANGE_TULIP = StateTypes.builder().name("ORANGE_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_TULIP = StateTypes.builder().name("WHITE_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PINK_TULIP = StateTypes.builder().name("PINK_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType OXEYE_DAISY = StateTypes.builder().name("OXEYE_DAISY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CORNFLOWER = StateTypes.builder().name("CORNFLOWER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType LILY_OF_THE_VALLEY = StateTypes.builder().name("LILY_OF_THE_VALLEY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WITHER_ROSE = StateTypes.builder().name("WITHER_ROSE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TORCHFLOWER = StateTypes.builder().name("TORCHFLOWER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPORE_BLOSSOM = StateTypes.builder().name("SPORE_BLOSSOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BROWN_MUSHROOM = StateTypes.builder().name("BROWN_MUSHROOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_MUSHROOM = StateTypes.builder().name("RED_MUSHROOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CRIMSON_FUNGUS = StateTypes.builder().name("CRIMSON_FUNGUS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WARPED_FUNGUS = StateTypes.builder().name("WARPED_FUNGUS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CRIMSON_ROOTS = StateTypes.builder().name("CRIMSON_ROOTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_FIREPROOF_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WARPED_ROOTS = StateTypes.builder().name("WARPED_ROOTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_FIREPROOF_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType NETHER_SPROUTS = StateTypes.builder().name("NETHER_SPROUTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_FIREPROOF_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WEEPING_VINES = StateTypes.builder().name("WEEPING_VINES").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TWISTING_VINES = StateTypes.builder().name("TWISTING_VINES").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SUGAR_CANE = StateTypes.builder().name("SUGAR_CANE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType KELP = StateTypes.builder().name("KELP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType MOSS_CARPET = StateTypes.builder().name("MOSS_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PINK_PETALS = StateTypes.builder().name("PINK_PETALS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType MOSS_BLOCK = StateTypes.builder().name("MOSS_BLOCK").blastResistance(0.1f).hardness(0.1f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.MOSS).pushReaction(PushReaction.DESTROY).build();
    public static StateType HANGING_ROOTS = StateTypes.builder().name("HANGING_ROOTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIG_DRIPLEAF = StateTypes.builder().name("BIG_DRIPLEAF").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SMALL_DRIPLEAF = StateTypes.builder().name("SMALL_DRIPLEAF").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BAMBOO = StateTypes.builder().name("BAMBOO").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.BAMBOO).pushReaction(PushReaction.DESTROY).build();
    public static StateType OAK_SLAB = StateTypes.builder().name("OAK_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_SLAB = StateTypes.builder().name("SPRUCE_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_SLAB = StateTypes.builder().name("BIRCH_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_SLAB = StateTypes.builder().name("JUNGLE_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_SLAB = StateTypes.builder().name("ACACIA_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_SLAB = StateTypes.builder().name("CHERRY_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_SLAB = StateTypes.builder().name("DARK_OAK_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_SLAB = StateTypes.builder().name("MANGROVE_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_SLAB = StateTypes.builder().name("BAMBOO_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_MOSAIC_SLAB = StateTypes.builder().name("BAMBOO_MOSAIC_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_SLAB = StateTypes.builder().name("CRIMSON_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_SLAB = StateTypes.builder().name("WARPED_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType STONE_SLAB = StateTypes.builder().name("STONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_STONE_SLAB = StateTypes.builder().name("SMOOTH_STONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SANDSTONE_SLAB = StateTypes.builder().name("SANDSTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CUT_SANDSTONE_SLAB = StateTypes.builder().name("CUT_SANDSTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PETRIFIED_OAK_SLAB = StateTypes.builder().name("PETRIFIED_OAK_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBBLESTONE_SLAB = StateTypes.builder().name("COBBLESTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BRICK_SLAB = StateTypes.builder().name("BRICK_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType STONE_BRICK_SLAB = StateTypes.builder().name("STONE_BRICK_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MUD_BRICK_SLAB = StateTypes.builder().name("MUD_BRICK_SLAB").blastResistance(3.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_BRICK_SLAB = StateTypes.builder().name("NETHER_BRICK_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType QUARTZ_SLAB = StateTypes.builder().name("QUARTZ_SLAB").blastResistance(0.8f).blastResistanceBefore(ClientVersion.V_26_3, 6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_SANDSTONE_SLAB = StateTypes.builder().name("RED_SANDSTONE_SLAB").blastResistance(0.8f).blastResistanceBefore(ClientVersion.V_26_3, 6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CUT_RED_SANDSTONE_SLAB = StateTypes.builder().name("CUT_RED_SANDSTONE_SLAB").blastResistance(0.8f).blastResistanceBefore(ClientVersion.V_26_3, 6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PURPUR_SLAB = StateTypes.builder().name("PURPUR_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PRISMARINE_SLAB = StateTypes.builder().name("PRISMARINE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PRISMARINE_BRICK_SLAB = StateTypes.builder().name("PRISMARINE_BRICK_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DARK_PRISMARINE_SLAB = StateTypes.builder().name("DARK_PRISMARINE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_QUARTZ = StateTypes.builder().name("SMOOTH_QUARTZ").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_RED_SANDSTONE = StateTypes.builder().name("SMOOTH_RED_SANDSTONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_SANDSTONE = StateTypes.builder().name("SMOOTH_SANDSTONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_STONE = StateTypes.builder().name("SMOOTH_STONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BRICKS = StateTypes.builder().name("BRICKS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BOOKSHELF = StateTypes.builder().name("BOOKSHELF").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHISELED_BOOKSHELF = StateTypes.builder().name("CHISELED_BOOKSHELF").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DECORATED_POT = StateTypes.builder().name("DECORATED_POT").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATED_POT).pushReaction(PushReaction.DESTROY).build();
    public static StateType MOSSY_COBBLESTONE = StateTypes.builder().name("MOSSY_COBBLESTONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType OBSIDIAN = StateTypes.builder().name("OBSIDIAN").blastResistance(1200.0f).hardness(50.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.BLOCK).pushReactionBefore(ClientVersion.V_26_3, PushReaction.NORMAL).build();
    public static StateType TORCH = StateTypes.builder().name("TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType END_ROD = StateTypes.builder().name("END_ROD").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).build();
    public static StateType CHORUS_PLANT = StateTypes.builder().name("CHORUS_PLANT").blastResistance(0.4f).hardness(0.4f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CHORUS_FLOWER = StateTypes.builder().name("CHORUS_FLOWER").blastResistance(0.4f).hardness(0.4f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PURPUR_BLOCK = StateTypes.builder().name("PURPUR_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PURPUR_PILLAR = StateTypes.builder().name("PURPUR_PILLAR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PURPUR_STAIRS = StateTypes.builder().name("PURPUR_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SPAWNER = StateTypes.builder().name("SPAWNER").blastResistance(5.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHEST = StateTypes.builder().name("CHEST").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRAFTING_TABLE = StateTypes.builder().name("CRAFTING_TABLE").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType FARMLAND = StateTypes.builder().name("FARMLAND").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType FURNACE = StateTypes.builder().name("FURNACE").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LADDER = StateTypes.builder().name("LADDER").blastResistance(0.4f).hardness(0.4f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType COBBLESTONE_STAIRS = StateTypes.builder().name("COBBLESTONE_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SNOW = StateTypes.builder().name("SNOW").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.TOP_SNOW).pushReaction(PushReaction.DESTROY).build();
    public static StateType ICE = StateTypes.builder().name("ICE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.ICE).friction(0.98f).build();
    public static StateType SNOW_BLOCK = StateTypes.builder().name("SNOW_BLOCK").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SNOW).build();
    public static StateType CACTUS = StateTypes.builder().name("CACTUS").blastResistance(0.4f).hardness(0.4f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CACTUS).pushReaction(PushReaction.DESTROY).build();
    public static StateType CLAY = StateTypes.builder().name("CLAY").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType JUKEBOX = StateTypes.builder().name("JUKEBOX").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType OAK_FENCE = StateTypes.builder().name("OAK_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_FENCE = StateTypes.builder().name("SPRUCE_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_FENCE = StateTypes.builder().name("BIRCH_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_FENCE = StateTypes.builder().name("JUNGLE_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_FENCE = StateTypes.builder().name("ACACIA_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_FENCE = StateTypes.builder().name("CHERRY_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_FENCE = StateTypes.builder().name("DARK_OAK_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_FENCE = StateTypes.builder().name("MANGROVE_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_FENCE = StateTypes.builder().name("BAMBOO_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_FENCE = StateTypes.builder().name("CRIMSON_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_FENCE = StateTypes.builder().name("WARPED_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType PUMPKIN = StateTypes.builder().name("PUMPKIN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.VEGETABLE).pushReaction(PushReaction.DESTROY).build();
    public static StateType CARVED_PUMPKIN = StateTypes.builder().name("CARVED_PUMPKIN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.VEGETABLE).pushReaction(PushReaction.DESTROY).build();
    public static StateType JACK_O_LANTERN = StateTypes.builder().name("JACK_O_LANTERN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.VEGETABLE).pushReaction(PushReaction.DESTROY).build();
    public static StateType NETHERRACK = StateTypes.builder().name("NETHERRACK").blastResistance(0.4f).hardness(0.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SOUL_SAND = StateTypes.builder().name("SOUL_SAND").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).speedFactor(0.4f).build();
    public static StateType SOUL_SOIL = StateTypes.builder().name("SOUL_SOIL").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType BASALT = StateTypes.builder().name("BASALT").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BASALT = StateTypes.builder().name("POLISHED_BASALT").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_BASALT = StateTypes.builder().name("SMOOTH_BASALT").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SOUL_TORCH = StateTypes.builder().name("SOUL_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType GLOWSTONE = StateTypes.builder().name("GLOWSTONE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType INFESTED_STONE = StateTypes.builder().name("INFESTED_STONE").blastResistance(0.75f).hardness(0.75f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType INFESTED_COBBLESTONE = StateTypes.builder().name("INFESTED_COBBLESTONE").blastResistance(0.75f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType INFESTED_STONE_BRICKS = StateTypes.builder().name("INFESTED_STONE_BRICKS").blastResistance(0.75f).hardness(0.75f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType INFESTED_MOSSY_STONE_BRICKS = StateTypes.builder().name("INFESTED_MOSSY_STONE_BRICKS").blastResistance(0.75f).hardness(0.75f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType INFESTED_CRACKED_STONE_BRICKS = StateTypes.builder().name("INFESTED_CRACKED_STONE_BRICKS").blastResistance(0.75f).hardness(0.75f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType INFESTED_CHISELED_STONE_BRICKS = StateTypes.builder().name("INFESTED_CHISELED_STONE_BRICKS").blastResistance(0.75f).hardness(0.75f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType INFESTED_DEEPSLATE = StateTypes.builder().name("INFESTED_DEEPSLATE").blastResistance(0.75f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType STONE_BRICKS = StateTypes.builder().name("STONE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_STONE_BRICKS = StateTypes.builder().name("MOSSY_STONE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CRACKED_STONE_BRICKS = StateTypes.builder().name("CRACKED_STONE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_STONE_BRICKS = StateTypes.builder().name("CHISELED_STONE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PACKED_MUD = StateTypes.builder().name("PACKED_MUD").blastResistance(3.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType MUD_BRICKS = StateTypes.builder().name("MUD_BRICKS").blastResistance(3.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_BRICKS = StateTypes.builder().name("DEEPSLATE_BRICKS").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CRACKED_DEEPSLATE_BRICKS = StateTypes.builder().name("CRACKED_DEEPSLATE_BRICKS").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_TILES = StateTypes.builder().name("DEEPSLATE_TILES").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CRACKED_DEEPSLATE_TILES = StateTypes.builder().name("CRACKED_DEEPSLATE_TILES").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_DEEPSLATE = StateTypes.builder().name("CHISELED_DEEPSLATE").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType REINFORCED_DEEPSLATE = StateTypes.builder().name("REINFORCED_DEEPSLATE").blastResistance(1200.0f).hardness(55.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.BLOCK).pushReactionBefore(ClientVersion.V_26_3, PushReaction.NORMAL).build();
    public static StateType BROWN_MUSHROOM_BLOCK = StateTypes.builder().name("BROWN_MUSHROOM_BLOCK").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType RED_MUSHROOM_BLOCK = StateTypes.builder().name("RED_MUSHROOM_BLOCK").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MUSHROOM_STEM = StateTypes.builder().name("MUSHROOM_STEM").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType IRON_BARS = StateTypes.builder().name("IRON_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.6-1.21.8
     */
    @ApiStatus.Obsolete
    @RuntimeObsolete(since = "2.11.1", reason = "Removed and replaced with different chain types in 1.21.9")
    public static StateType CHAIN = StateTypes.builder().name("CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType GLASS_PANE = StateTypes.builder().name("GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType MELON = StateTypes.builder().name("MELON").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.VEGETABLE).pushReaction(PushReaction.DESTROY).build();
    public static StateType VINE = StateTypes.builder().name("VINE").blastResistance(0.2f).hardness(0.2f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType GLOW_LICHEN = StateTypes.builder().name("GLOW_LICHEN").blastResistance(0.2f).hardness(0.2f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BRICK_STAIRS = StateTypes.builder().name("BRICK_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType STONE_BRICK_STAIRS = StateTypes.builder().name("STONE_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MUD_BRICK_STAIRS = StateTypes.builder().name("MUD_BRICK_STAIRS").blastResistance(3.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MYCELIUM = StateTypes.builder().name("MYCELIUM").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType LILY_PAD = StateTypes.builder().name("LILY_PAD").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType NETHER_BRICKS = StateTypes.builder().name("NETHER_BRICKS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CRACKED_NETHER_BRICKS = StateTypes.builder().name("CRACKED_NETHER_BRICKS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_NETHER_BRICKS = StateTypes.builder().name("CHISELED_NETHER_BRICKS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_BRICK_FENCE = StateTypes.builder().name("NETHER_BRICK_FENCE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_BRICK_STAIRS = StateTypes.builder().name("NETHER_BRICK_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SCULK = StateTypes.builder().name("SCULK").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SCULK).build();
    public static StateType SCULK_VEIN = StateTypes.builder().name("SCULK_VEIN").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.SCULK).pushReaction(PushReaction.DESTROY).build();
    public static StateType SCULK_CATALYST = StateTypes.builder().name("SCULK_CATALYST").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SCULK).build();
    public static StateType SCULK_SHRIEKER = StateTypes.builder().name("SCULK_SHRIEKER").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SCULK).build();
    public static StateType ENCHANTING_TABLE = StateTypes.builder().name("ENCHANTING_TABLE").blastResistance(1200.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType END_PORTAL_FRAME = StateTypes.builder().name("END_PORTAL_FRAME").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType END_STONE = StateTypes.builder().name("END_STONE").blastResistance(9.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType END_STONE_BRICKS = StateTypes.builder().name("END_STONE_BRICKS").blastResistance(9.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DRAGON_EGG = StateTypes.builder().name("DRAGON_EGG").blastResistance(9.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.EGG).pushReaction(PushReaction.DESTROY).build();
    public static StateType SANDSTONE_STAIRS = StateTypes.builder().name("SANDSTONE_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ENDER_CHEST = StateTypes.builder().name("ENDER_CHEST").blastResistance(600.0f).hardness(22.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType EMERALD_BLOCK = StateTypes.builder().name("EMERALD_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OAK_STAIRS = StateTypes.builder().name("OAK_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_STAIRS = StateTypes.builder().name("SPRUCE_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_STAIRS = StateTypes.builder().name("BIRCH_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_STAIRS = StateTypes.builder().name("JUNGLE_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_STAIRS = StateTypes.builder().name("ACACIA_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_STAIRS = StateTypes.builder().name("CHERRY_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_STAIRS = StateTypes.builder().name("DARK_OAK_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_STAIRS = StateTypes.builder().name("MANGROVE_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_STAIRS = StateTypes.builder().name("BAMBOO_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_MOSAIC_STAIRS = StateTypes.builder().name("BAMBOO_MOSAIC_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_STAIRS = StateTypes.builder().name("CRIMSON_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_STAIRS = StateTypes.builder().name("WARPED_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType COMMAND_BLOCK = StateTypes.builder().name("COMMAND_BLOCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType BEACON = StateTypes.builder().name("BEACON").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType COBBLESTONE_WALL = StateTypes.builder().name("COBBLESTONE_WALL").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_COBBLESTONE_WALL = StateTypes.builder().name("MOSSY_COBBLESTONE_WALL").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType BRICK_WALL = StateTypes.builder().name("BRICK_WALL").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType PRISMARINE_WALL = StateTypes.builder().name("PRISMARINE_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_SANDSTONE_WALL = StateTypes.builder().name("RED_SANDSTONE_WALL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_STONE_BRICK_WALL = StateTypes.builder().name("MOSSY_STONE_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRANITE_WALL = StateTypes.builder().name("GRANITE_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType STONE_BRICK_WALL = StateTypes.builder().name("STONE_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType MUD_BRICK_WALL = StateTypes.builder().name("MUD_BRICK_WALL").blastResistance(3.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_BRICK_WALL = StateTypes.builder().name("NETHER_BRICK_WALL").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType ANDESITE_WALL = StateTypes.builder().name("ANDESITE_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_NETHER_BRICK_WALL = StateTypes.builder().name("RED_NETHER_BRICK_WALL").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType SANDSTONE_WALL = StateTypes.builder().name("SANDSTONE_WALL").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType END_STONE_BRICK_WALL = StateTypes.builder().name("END_STONE_BRICK_WALL").blastResistance(9.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType DIORITE_WALL = StateTypes.builder().name("DIORITE_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLACKSTONE_WALL = StateTypes.builder().name("BLACKSTONE_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_WALL = StateTypes.builder().name("POLISHED_BLACKSTONE_WALL").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_BRICK_WALL = StateTypes.builder().name("POLISHED_BLACKSTONE_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBBLED_DEEPSLATE_WALL = StateTypes.builder().name("COBBLED_DEEPSLATE_WALL").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DEEPSLATE_WALL = StateTypes.builder().name("POLISHED_DEEPSLATE_WALL").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_BRICK_WALL = StateTypes.builder().name("DEEPSLATE_BRICK_WALL").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_TILE_WALL = StateTypes.builder().name("DEEPSLATE_TILE_WALL").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType ANVIL = StateTypes.builder().name("ANVIL").blastResistance(1200.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.HEAVY_METAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType CHIPPED_ANVIL = StateTypes.builder().name("CHIPPED_ANVIL").blastResistance(1200.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.HEAVY_METAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType DAMAGED_ANVIL = StateTypes.builder().name("DAMAGED_ANVIL").blastResistance(1200.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.HEAVY_METAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType CHISELED_QUARTZ_BLOCK = StateTypes.builder().name("CHISELED_QUARTZ_BLOCK").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType QUARTZ_BLOCK = StateTypes.builder().name("QUARTZ_BLOCK").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType QUARTZ_BRICKS = StateTypes.builder().name("QUARTZ_BRICKS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType QUARTZ_PILLAR = StateTypes.builder().name("QUARTZ_PILLAR").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType QUARTZ_STAIRS = StateTypes.builder().name("QUARTZ_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType WHITE_TERRACOTTA = StateTypes.builder().name("WHITE_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ORANGE_TERRACOTTA = StateTypes.builder().name("ORANGE_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MAGENTA_TERRACOTTA = StateTypes.builder().name("MAGENTA_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LIGHT_BLUE_TERRACOTTA = StateTypes.builder().name("LIGHT_BLUE_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType YELLOW_TERRACOTTA = StateTypes.builder().name("YELLOW_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LIME_TERRACOTTA = StateTypes.builder().name("LIME_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PINK_TERRACOTTA = StateTypes.builder().name("PINK_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRAY_TERRACOTTA = StateTypes.builder().name("GRAY_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LIGHT_GRAY_TERRACOTTA = StateTypes.builder().name("LIGHT_GRAY_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CYAN_TERRACOTTA = StateTypes.builder().name("CYAN_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PURPLE_TERRACOTTA = StateTypes.builder().name("PURPLE_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLUE_TERRACOTTA = StateTypes.builder().name("BLUE_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BROWN_TERRACOTTA = StateTypes.builder().name("BROWN_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GREEN_TERRACOTTA = StateTypes.builder().name("GREEN_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_TERRACOTTA = StateTypes.builder().name("RED_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLACK_TERRACOTTA = StateTypes.builder().name("BLACK_TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BARRIER = StateTypes.builder().name("BARRIER").blastResistance(3600000.8f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.BARRIER).pushReaction(PushReaction.BLOCK).build();
    public static StateType LIGHT = StateTypes.builder().name("LIGHT").blastResistance(3600000.8f).hardness(-1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.AIR).build();
    public static StateType HAY_BLOCK = StateTypes.builder().name("HAY_BLOCK").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType WHITE_CARPET = StateTypes.builder().name("WHITE_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType ORANGE_CARPET = StateTypes.builder().name("ORANGE_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType MAGENTA_CARPET = StateTypes.builder().name("MAGENTA_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType LIGHT_BLUE_CARPET = StateTypes.builder().name("LIGHT_BLUE_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType YELLOW_CARPET = StateTypes.builder().name("YELLOW_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType LIME_CARPET = StateTypes.builder().name("LIME_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType PINK_CARPET = StateTypes.builder().name("PINK_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType GRAY_CARPET = StateTypes.builder().name("GRAY_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType LIGHT_GRAY_CARPET = StateTypes.builder().name("LIGHT_GRAY_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType CYAN_CARPET = StateTypes.builder().name("CYAN_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType PURPLE_CARPET = StateTypes.builder().name("PURPLE_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType BLUE_CARPET = StateTypes.builder().name("BLUE_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType BROWN_CARPET = StateTypes.builder().name("BROWN_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType GREEN_CARPET = StateTypes.builder().name("GREEN_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType RED_CARPET = StateTypes.builder().name("RED_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType BLACK_CARPET = StateTypes.builder().name("BLACK_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLOTH_DECORATION).build();
    public static StateType TERRACOTTA = StateTypes.builder().name("TERRACOTTA").blastResistance(4.2f).hardness(1.25f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PACKED_ICE = StateTypes.builder().name("PACKED_ICE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.ICE_SOLID).friction(0.98f).build();
    public static StateType DIRT_PATH = StateTypes.builder().name("DIRT_PATH").blastResistance(0.65f).hardness(0.65f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    @ApiStatus.Obsolete
    @RuntimeObsolete(since = "2.9.0", reason = "Renamed to DIRT_PATH in 1.17")
    public static StateType GRASS_PATH = StateTypes.builder().name("GRASS_PATH").blastResistance(0.65f).hardness(0.65f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DIRT).build();
    public static StateType SUNFLOWER = StateTypes.builder().name("SUNFLOWER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType LILAC = StateTypes.builder().name("LILAC").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType ROSE_BUSH = StateTypes.builder().name("ROSE_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PEONY = StateTypes.builder().name("PEONY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TALL_GRASS = StateTypes.builder().name("TALL_GRASS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType LARGE_FERN = StateTypes.builder().name("LARGE_FERN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_STAINED_GLASS = StateTypes.builder().name("WHITE_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType ORANGE_STAINED_GLASS = StateTypes.builder().name("ORANGE_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType MAGENTA_STAINED_GLASS = StateTypes.builder().name("MAGENTA_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LIGHT_BLUE_STAINED_GLASS = StateTypes.builder().name("LIGHT_BLUE_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType YELLOW_STAINED_GLASS = StateTypes.builder().name("YELLOW_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LIME_STAINED_GLASS = StateTypes.builder().name("LIME_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType PINK_STAINED_GLASS = StateTypes.builder().name("PINK_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType GRAY_STAINED_GLASS = StateTypes.builder().name("GRAY_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LIGHT_GRAY_STAINED_GLASS = StateTypes.builder().name("LIGHT_GRAY_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType CYAN_STAINED_GLASS = StateTypes.builder().name("CYAN_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType PURPLE_STAINED_GLASS = StateTypes.builder().name("PURPLE_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType BLUE_STAINED_GLASS = StateTypes.builder().name("BLUE_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType BROWN_STAINED_GLASS = StateTypes.builder().name("BROWN_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType GREEN_STAINED_GLASS = StateTypes.builder().name("GREEN_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType RED_STAINED_GLASS = StateTypes.builder().name("RED_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType BLACK_STAINED_GLASS = StateTypes.builder().name("BLACK_STAINED_GLASS").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType WHITE_STAINED_GLASS_PANE = StateTypes.builder().name("WHITE_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType ORANGE_STAINED_GLASS_PANE = StateTypes.builder().name("ORANGE_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType MAGENTA_STAINED_GLASS_PANE = StateTypes.builder().name("MAGENTA_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LIGHT_BLUE_STAINED_GLASS_PANE = StateTypes.builder().name("LIGHT_BLUE_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType YELLOW_STAINED_GLASS_PANE = StateTypes.builder().name("YELLOW_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LIME_STAINED_GLASS_PANE = StateTypes.builder().name("LIME_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType PINK_STAINED_GLASS_PANE = StateTypes.builder().name("PINK_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType GRAY_STAINED_GLASS_PANE = StateTypes.builder().name("GRAY_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType LIGHT_GRAY_STAINED_GLASS_PANE = StateTypes.builder().name("LIGHT_GRAY_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType CYAN_STAINED_GLASS_PANE = StateTypes.builder().name("CYAN_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType PURPLE_STAINED_GLASS_PANE = StateTypes.builder().name("PURPLE_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType BLUE_STAINED_GLASS_PANE = StateTypes.builder().name("BLUE_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType BROWN_STAINED_GLASS_PANE = StateTypes.builder().name("BROWN_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType GREEN_STAINED_GLASS_PANE = StateTypes.builder().name("GREEN_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType RED_STAINED_GLASS_PANE = StateTypes.builder().name("RED_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType BLACK_STAINED_GLASS_PANE = StateTypes.builder().name("BLACK_STAINED_GLASS_PANE").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType PRISMARINE = StateTypes.builder().name("PRISMARINE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PRISMARINE_BRICKS = StateTypes.builder().name("PRISMARINE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DARK_PRISMARINE = StateTypes.builder().name("DARK_PRISMARINE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PRISMARINE_STAIRS = StateTypes.builder().name("PRISMARINE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PRISMARINE_BRICK_STAIRS = StateTypes.builder().name("PRISMARINE_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DARK_PRISMARINE_STAIRS = StateTypes.builder().name("DARK_PRISMARINE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SEA_LANTERN = StateTypes.builder().name("SEA_LANTERN").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType RED_SANDSTONE = StateTypes.builder().name("RED_SANDSTONE").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_RED_SANDSTONE = StateTypes.builder().name("CHISELED_RED_SANDSTONE").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CUT_RED_SANDSTONE = StateTypes.builder().name("CUT_RED_SANDSTONE").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_SANDSTONE_STAIRS = StateTypes.builder().name("RED_SANDSTONE_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType REPEATING_COMMAND_BLOCK = StateTypes.builder().name("REPEATING_COMMAND_BLOCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CHAIN_COMMAND_BLOCK = StateTypes.builder().name("CHAIN_COMMAND_BLOCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType MAGMA_BLOCK = StateTypes.builder().name("MAGMA_BLOCK").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType NETHER_WART_BLOCK = StateTypes.builder().name("NETHER_WART_BLOCK").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType WARPED_WART_BLOCK = StateTypes.builder().name("WARPED_WART_BLOCK").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType RED_NETHER_BRICKS = StateTypes.builder().name("RED_NETHER_BRICKS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BONE_BLOCK = StateTypes.builder().name("BONE_BLOCK").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType STRUCTURE_VOID = StateTypes.builder().name("STRUCTURE_VOID").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.STRUCTURAL_AIR).pushReaction(PushReaction.DESTROY).build();
    public static StateType SHULKER_BOX = StateTypes.builder().name("SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_SHULKER_BOX = StateTypes.builder().name("WHITE_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType ORANGE_SHULKER_BOX = StateTypes.builder().name("ORANGE_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType MAGENTA_SHULKER_BOX = StateTypes.builder().name("MAGENTA_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_BLUE_SHULKER_BOX = StateTypes.builder().name("LIGHT_BLUE_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType YELLOW_SHULKER_BOX = StateTypes.builder().name("YELLOW_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIME_SHULKER_BOX = StateTypes.builder().name("LIME_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType PINK_SHULKER_BOX = StateTypes.builder().name("PINK_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType GRAY_SHULKER_BOX = StateTypes.builder().name("GRAY_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_GRAY_SHULKER_BOX = StateTypes.builder().name("LIGHT_GRAY_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType CYAN_SHULKER_BOX = StateTypes.builder().name("CYAN_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType PURPLE_SHULKER_BOX = StateTypes.builder().name("PURPLE_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLUE_SHULKER_BOX = StateTypes.builder().name("BLUE_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType BROWN_SHULKER_BOX = StateTypes.builder().name("BROWN_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType GREEN_SHULKER_BOX = StateTypes.builder().name("GREEN_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_SHULKER_BOX = StateTypes.builder().name("RED_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLACK_SHULKER_BOX = StateTypes.builder().name("BLACK_SHULKER_BOX").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.SHULKER_SHELL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_GLAZED_TERRACOTTA = StateTypes.builder().name("WHITE_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType ORANGE_GLAZED_TERRACOTTA = StateTypes.builder().name("ORANGE_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType MAGENTA_GLAZED_TERRACOTTA = StateTypes.builder().name("MAGENTA_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType LIGHT_BLUE_GLAZED_TERRACOTTA = StateTypes.builder().name("LIGHT_BLUE_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType YELLOW_GLAZED_TERRACOTTA = StateTypes.builder().name("YELLOW_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType LIME_GLAZED_TERRACOTTA = StateTypes.builder().name("LIME_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType PINK_GLAZED_TERRACOTTA = StateTypes.builder().name("PINK_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType GRAY_GLAZED_TERRACOTTA = StateTypes.builder().name("GRAY_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType LIGHT_GRAY_GLAZED_TERRACOTTA = StateTypes.builder().name("LIGHT_GRAY_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType CYAN_GLAZED_TERRACOTTA = StateTypes.builder().name("CYAN_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType PURPLE_GLAZED_TERRACOTTA = StateTypes.builder().name("PURPLE_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType BLUE_GLAZED_TERRACOTTA = StateTypes.builder().name("BLUE_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType BROWN_GLAZED_TERRACOTTA = StateTypes.builder().name("BROWN_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType GREEN_GLAZED_TERRACOTTA = StateTypes.builder().name("GREEN_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType RED_GLAZED_TERRACOTTA = StateTypes.builder().name("RED_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType BLACK_GLAZED_TERRACOTTA = StateTypes.builder().name("BLACK_GLAZED_TERRACOTTA").blastResistance(1.4f).hardness(1.4f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.PUSH_ONLY).build();
    public static StateType WHITE_CONCRETE = StateTypes.builder().name("WHITE_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ORANGE_CONCRETE = StateTypes.builder().name("ORANGE_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MAGENTA_CONCRETE = StateTypes.builder().name("MAGENTA_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LIGHT_BLUE_CONCRETE = StateTypes.builder().name("LIGHT_BLUE_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType YELLOW_CONCRETE = StateTypes.builder().name("YELLOW_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LIME_CONCRETE = StateTypes.builder().name("LIME_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PINK_CONCRETE = StateTypes.builder().name("PINK_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRAY_CONCRETE = StateTypes.builder().name("GRAY_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LIGHT_GRAY_CONCRETE = StateTypes.builder().name("LIGHT_GRAY_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CYAN_CONCRETE = StateTypes.builder().name("CYAN_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType PURPLE_CONCRETE = StateTypes.builder().name("PURPLE_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLUE_CONCRETE = StateTypes.builder().name("BLUE_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BROWN_CONCRETE = StateTypes.builder().name("BROWN_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GREEN_CONCRETE = StateTypes.builder().name("GREEN_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_CONCRETE = StateTypes.builder().name("RED_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLACK_CONCRETE = StateTypes.builder().name("BLACK_CONCRETE").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType WHITE_CONCRETE_POWDER = StateTypes.builder().name("WHITE_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType ORANGE_CONCRETE_POWDER = StateTypes.builder().name("ORANGE_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType MAGENTA_CONCRETE_POWDER = StateTypes.builder().name("MAGENTA_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType LIGHT_BLUE_CONCRETE_POWDER = StateTypes.builder().name("LIGHT_BLUE_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType YELLOW_CONCRETE_POWDER = StateTypes.builder().name("YELLOW_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType LIME_CONCRETE_POWDER = StateTypes.builder().name("LIME_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType PINK_CONCRETE_POWDER = StateTypes.builder().name("PINK_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType GRAY_CONCRETE_POWDER = StateTypes.builder().name("GRAY_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType LIGHT_GRAY_CONCRETE_POWDER = StateTypes.builder().name("LIGHT_GRAY_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType CYAN_CONCRETE_POWDER = StateTypes.builder().name("CYAN_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType PURPLE_CONCRETE_POWDER = StateTypes.builder().name("PURPLE_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType BLUE_CONCRETE_POWDER = StateTypes.builder().name("BLUE_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType BROWN_CONCRETE_POWDER = StateTypes.builder().name("BROWN_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType GREEN_CONCRETE_POWDER = StateTypes.builder().name("GREEN_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType RED_CONCRETE_POWDER = StateTypes.builder().name("RED_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType BLACK_CONCRETE_POWDER = StateTypes.builder().name("BLACK_CONCRETE_POWDER").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SAND).build();
    public static StateType TURTLE_EGG = StateTypes.builder().name("TURTLE_EGG").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.EGG).pushReaction(PushReaction.DESTROY).build();
    public static StateType DEAD_TUBE_CORAL_BLOCK = StateTypes.builder().name("DEAD_TUBE_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BRAIN_CORAL_BLOCK = StateTypes.builder().name("DEAD_BRAIN_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BUBBLE_CORAL_BLOCK = StateTypes.builder().name("DEAD_BUBBLE_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_FIRE_CORAL_BLOCK = StateTypes.builder().name("DEAD_FIRE_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_HORN_CORAL_BLOCK = StateTypes.builder().name("DEAD_HORN_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUBE_CORAL_BLOCK = StateTypes.builder().name("TUBE_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BRAIN_CORAL_BLOCK = StateTypes.builder().name("BRAIN_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BUBBLE_CORAL_BLOCK = StateTypes.builder().name("BUBBLE_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType FIRE_CORAL_BLOCK = StateTypes.builder().name("FIRE_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType HORN_CORAL_BLOCK = StateTypes.builder().name("HORN_CORAL_BLOCK").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUBE_CORAL = StateTypes.builder().name("TUBE_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BRAIN_CORAL = StateTypes.builder().name("BRAIN_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BUBBLE_CORAL = StateTypes.builder().name("BUBBLE_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType FIRE_CORAL = StateTypes.builder().name("FIRE_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType HORN_CORAL = StateTypes.builder().name("HORN_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType DEAD_BRAIN_CORAL = StateTypes.builder().name("DEAD_BRAIN_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BUBBLE_CORAL = StateTypes.builder().name("DEAD_BUBBLE_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_FIRE_CORAL = StateTypes.builder().name("DEAD_FIRE_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_HORN_CORAL = StateTypes.builder().name("DEAD_HORN_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_TUBE_CORAL = StateTypes.builder().name("DEAD_TUBE_CORAL").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType TUBE_CORAL_FAN = StateTypes.builder().name("TUBE_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BRAIN_CORAL_FAN = StateTypes.builder().name("BRAIN_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BUBBLE_CORAL_FAN = StateTypes.builder().name("BUBBLE_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType FIRE_CORAL_FAN = StateTypes.builder().name("FIRE_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType HORN_CORAL_FAN = StateTypes.builder().name("HORN_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType DEAD_TUBE_CORAL_FAN = StateTypes.builder().name("DEAD_TUBE_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BRAIN_CORAL_FAN = StateTypes.builder().name("DEAD_BRAIN_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BUBBLE_CORAL_FAN = StateTypes.builder().name("DEAD_BUBBLE_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_FIRE_CORAL_FAN = StateTypes.builder().name("DEAD_FIRE_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_HORN_CORAL_FAN = StateTypes.builder().name("DEAD_HORN_CORAL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType BLUE_ICE = StateTypes.builder().name("BLUE_ICE").blastResistance(2.8f).hardness(2.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.ICE_SOLID).friction(0.989f).build();
    public static StateType CONDUIT = StateTypes.builder().name("CONDUIT").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GLASS).build();
    public static StateType POLISHED_GRANITE_STAIRS = StateTypes.builder().name("POLISHED_GRANITE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_RED_SANDSTONE_STAIRS = StateTypes.builder().name("SMOOTH_RED_SANDSTONE_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_STONE_BRICK_STAIRS = StateTypes.builder().name("MOSSY_STONE_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DIORITE_STAIRS = StateTypes.builder().name("POLISHED_DIORITE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_COBBLESTONE_STAIRS = StateTypes.builder().name("MOSSY_COBBLESTONE_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType END_STONE_BRICK_STAIRS = StateTypes.builder().name("END_STONE_BRICK_STAIRS").blastResistance(9.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType STONE_STAIRS = StateTypes.builder().name("STONE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_SANDSTONE_STAIRS = StateTypes.builder().name("SMOOTH_SANDSTONE_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_QUARTZ_STAIRS = StateTypes.builder().name("SMOOTH_QUARTZ_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRANITE_STAIRS = StateTypes.builder().name("GRANITE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ANDESITE_STAIRS = StateTypes.builder().name("ANDESITE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_NETHER_BRICK_STAIRS = StateTypes.builder().name("RED_NETHER_BRICK_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_ANDESITE_STAIRS = StateTypes.builder().name("POLISHED_ANDESITE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DIORITE_STAIRS = StateTypes.builder().name("DIORITE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBBLED_DEEPSLATE_STAIRS = StateTypes.builder().name("COBBLED_DEEPSLATE_STAIRS").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DEEPSLATE_STAIRS = StateTypes.builder().name("POLISHED_DEEPSLATE_STAIRS").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_BRICK_STAIRS = StateTypes.builder().name("DEEPSLATE_BRICK_STAIRS").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_TILE_STAIRS = StateTypes.builder().name("DEEPSLATE_TILE_STAIRS").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_GRANITE_SLAB = StateTypes.builder().name("POLISHED_GRANITE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_RED_SANDSTONE_SLAB = StateTypes.builder().name("SMOOTH_RED_SANDSTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_STONE_BRICK_SLAB = StateTypes.builder().name("MOSSY_STONE_BRICK_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DIORITE_SLAB = StateTypes.builder().name("POLISHED_DIORITE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType MOSSY_COBBLESTONE_SLAB = StateTypes.builder().name("MOSSY_COBBLESTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType END_STONE_BRICK_SLAB = StateTypes.builder().name("END_STONE_BRICK_SLAB").blastResistance(9.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_SANDSTONE_SLAB = StateTypes.builder().name("SMOOTH_SANDSTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SMOOTH_QUARTZ_SLAB = StateTypes.builder().name("SMOOTH_QUARTZ_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GRANITE_SLAB = StateTypes.builder().name("GRANITE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType ANDESITE_SLAB = StateTypes.builder().name("ANDESITE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RED_NETHER_BRICK_SLAB = StateTypes.builder().name("RED_NETHER_BRICK_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_ANDESITE_SLAB = StateTypes.builder().name("POLISHED_ANDESITE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DIORITE_SLAB = StateTypes.builder().name("DIORITE_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType COBBLED_DEEPSLATE_SLAB = StateTypes.builder().name("COBBLED_DEEPSLATE_SLAB").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_DEEPSLATE_SLAB = StateTypes.builder().name("POLISHED_DEEPSLATE_SLAB").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_BRICK_SLAB = StateTypes.builder().name("DEEPSLATE_BRICK_SLAB").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DEEPSLATE_TILE_SLAB = StateTypes.builder().name("DEEPSLATE_TILE_SLAB").blastResistance(6.0f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType SCAFFOLDING = StateTypes.builder().name("SCAFFOLDING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).isShapeExceedsCube(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType REDSTONE_TORCH = StateTypes.builder().name("REDSTONE_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType REDSTONE_BLOCK = StateTypes.builder().name("REDSTONE_BLOCK").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType REPEATER = StateTypes.builder().name("REPEATER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType COMPARATOR = StateTypes.builder().name("COMPARATOR").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PISTON = StateTypes.builder().name("PISTON").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PISTON).pushReaction(PushReaction.BLOCK).build();
    public static StateType STICKY_PISTON = StateTypes.builder().name("STICKY_PISTON").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PISTON).pushReaction(PushReaction.BLOCK).build();
    public static StateType SLIME_BLOCK = StateTypes.builder().name("SLIME_BLOCK").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).friction(0.8f).build();
    public static StateType HONEY_BLOCK = StateTypes.builder().name("HONEY_BLOCK").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).speedFactor(0.4f).jumpFactor(0.5f).build();
    public static StateType OBSERVER = StateTypes.builder().name("OBSERVER").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType HOPPER = StateTypes.builder().name("HOPPER").blastResistance(4.8f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType DISPENSER = StateTypes.builder().name("DISPENSER").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType DROPPER = StateTypes.builder().name("DROPPER").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType LECTERN = StateTypes.builder().name("LECTERN").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType TARGET = StateTypes.builder().name("TARGET").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType LEVER = StateTypes.builder().name("LEVER").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHTNING_ROD = StateTypes.builder().name("LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType DAYLIGHT_DETECTOR = StateTypes.builder().name("DAYLIGHT_DETECTOR").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SCULK_SENSOR = StateTypes.builder().name("SCULK_SENSOR").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SCULK).build();
    public static StateType TRIPWIRE_HOOK = StateTypes.builder().name("TRIPWIRE_HOOK").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType TRAPPED_CHEST = StateTypes.builder().name("TRAPPED_CHEST").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType TNT = StateTypes.builder().name("TNT").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.EXPLOSIVE).build();
    public static StateType REDSTONE_LAMP = StateTypes.builder().name("REDSTONE_LAMP").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.BUILDABLE_GLASS).build();
    public static StateType NOTE_BLOCK = StateTypes.builder().name("NOTE_BLOCK").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STONE_BUTTON = StateTypes.builder().name("STONE_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POLISHED_BLACKSTONE_BUTTON = StateTypes.builder().name("POLISHED_BLACKSTONE_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType OAK_BUTTON = StateTypes.builder().name("OAK_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPRUCE_BUTTON = StateTypes.builder().name("SPRUCE_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIRCH_BUTTON = StateTypes.builder().name("BIRCH_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType JUNGLE_BUTTON = StateTypes.builder().name("JUNGLE_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType ACACIA_BUTTON = StateTypes.builder().name("ACACIA_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CHERRY_BUTTON = StateTypes.builder().name("CHERRY_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType DARK_OAK_BUTTON = StateTypes.builder().name("DARK_OAK_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType MANGROVE_BUTTON = StateTypes.builder().name("MANGROVE_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType BAMBOO_BUTTON = StateTypes.builder().name("BAMBOO_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CRIMSON_BUTTON = StateTypes.builder().name("CRIMSON_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType WARPED_BUTTON = StateTypes.builder().name("WARPED_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType STONE_PRESSURE_PLATE = StateTypes.builder().name("STONE_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.STONE).pushReaction(PushReaction.DESTROY).build();
    public static StateType POLISHED_BLACKSTONE_PRESSURE_PLATE = StateTypes.builder().name("POLISHED_BLACKSTONE_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.STONE).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_WEIGHTED_PRESSURE_PLATE = StateTypes.builder().name("LIGHT_WEIGHTED_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType HEAVY_WEIGHTED_PRESSURE_PLATE = StateTypes.builder().name("HEAVY_WEIGHTED_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType OAK_PRESSURE_PLATE = StateTypes.builder().name("OAK_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPRUCE_PRESSURE_PLATE = StateTypes.builder().name("SPRUCE_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIRCH_PRESSURE_PLATE = StateTypes.builder().name("BIRCH_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType JUNGLE_PRESSURE_PLATE = StateTypes.builder().name("JUNGLE_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType ACACIA_PRESSURE_PLATE = StateTypes.builder().name("ACACIA_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType CHERRY_PRESSURE_PLATE = StateTypes.builder().name("CHERRY_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType DARK_OAK_PRESSURE_PLATE = StateTypes.builder().name("DARK_OAK_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType MANGROVE_PRESSURE_PLATE = StateTypes.builder().name("MANGROVE_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType BAMBOO_PRESSURE_PLATE = StateTypes.builder().name("BAMBOO_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType CRIMSON_PRESSURE_PLATE = StateTypes.builder().name("CRIMSON_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.NETHER_WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType WARPED_PRESSURE_PLATE = StateTypes.builder().name("WARPED_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.NETHER_WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType IRON_DOOR = StateTypes.builder().name("IRON_DOOR").blastResistance(5.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType OAK_DOOR = StateTypes.builder().name("OAK_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType SPRUCE_DOOR = StateTypes.builder().name("SPRUCE_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIRCH_DOOR = StateTypes.builder().name("BIRCH_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType JUNGLE_DOOR = StateTypes.builder().name("JUNGLE_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType ACACIA_DOOR = StateTypes.builder().name("ACACIA_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType CHERRY_DOOR = StateTypes.builder().name("CHERRY_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType DARK_OAK_DOOR = StateTypes.builder().name("DARK_OAK_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType MANGROVE_DOOR = StateTypes.builder().name("MANGROVE_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType BAMBOO_DOOR = StateTypes.builder().name("BAMBOO_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType CRIMSON_DOOR = StateTypes.builder().name("CRIMSON_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType WARPED_DOOR = StateTypes.builder().name("WARPED_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType IRON_TRAPDOOR = StateTypes.builder().name("IRON_TRAPDOOR").blastResistance(5.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OAK_TRAPDOOR = StateTypes.builder().name("OAK_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_TRAPDOOR = StateTypes.builder().name("SPRUCE_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_TRAPDOOR = StateTypes.builder().name("BIRCH_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_TRAPDOOR = StateTypes.builder().name("JUNGLE_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_TRAPDOOR = StateTypes.builder().name("ACACIA_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_TRAPDOOR = StateTypes.builder().name("CHERRY_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_TRAPDOOR = StateTypes.builder().name("DARK_OAK_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_TRAPDOOR = StateTypes.builder().name("MANGROVE_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_TRAPDOOR = StateTypes.builder().name("BAMBOO_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_TRAPDOOR = StateTypes.builder().name("CRIMSON_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_TRAPDOOR = StateTypes.builder().name("WARPED_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType OAK_FENCE_GATE = StateTypes.builder().name("OAK_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_FENCE_GATE = StateTypes.builder().name("SPRUCE_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_FENCE_GATE = StateTypes.builder().name("BIRCH_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_FENCE_GATE = StateTypes.builder().name("JUNGLE_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_FENCE_GATE = StateTypes.builder().name("ACACIA_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_FENCE_GATE = StateTypes.builder().name("CHERRY_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_FENCE_GATE = StateTypes.builder().name("DARK_OAK_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_FENCE_GATE = StateTypes.builder().name("MANGROVE_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_FENCE_GATE = StateTypes.builder().name("BAMBOO_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_FENCE_GATE = StateTypes.builder().name("CRIMSON_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_FENCE_GATE = StateTypes.builder().name("WARPED_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType POWERED_RAIL = StateTypes.builder().name("POWERED_RAIL").blastResistance(0.7f).hardness(0.7f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).build();
    public static StateType DETECTOR_RAIL = StateTypes.builder().name("DETECTOR_RAIL").blastResistance(0.7f).hardness(0.7f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).build();
    public static StateType RAIL = StateTypes.builder().name("RAIL").blastResistance(0.7f).hardness(0.7f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).build();
    public static StateType ACTIVATOR_RAIL = StateTypes.builder().name("ACTIVATOR_RAIL").blastResistance(0.7f).hardness(0.7f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).build();
    public static StateType STRUCTURE_BLOCK = StateTypes.builder().name("STRUCTURE_BLOCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType JIGSAW = StateTypes.builder().name("JIGSAW").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WHEAT = StateTypes.builder().name("WHEAT").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType OAK_SIGN = StateTypes.builder().name("OAK_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_SIGN = StateTypes.builder().name("SPRUCE_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_SIGN = StateTypes.builder().name("BIRCH_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_SIGN = StateTypes.builder().name("JUNGLE_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_SIGN = StateTypes.builder().name("ACACIA_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_SIGN = StateTypes.builder().name("CHERRY_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_SIGN = StateTypes.builder().name("DARK_OAK_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_SIGN = StateTypes.builder().name("MANGROVE_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_SIGN = StateTypes.builder().name("BAMBOO_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_SIGN = StateTypes.builder().name("CRIMSON_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_SIGN = StateTypes.builder().name("WARPED_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType OAK_HANGING_SIGN = StateTypes.builder().name("OAK_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_HANGING_SIGN = StateTypes.builder().name("SPRUCE_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_HANGING_SIGN = StateTypes.builder().name("BIRCH_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_HANGING_SIGN = StateTypes.builder().name("JUNGLE_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_HANGING_SIGN = StateTypes.builder().name("ACACIA_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_HANGING_SIGN = StateTypes.builder().name("CHERRY_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_HANGING_SIGN = StateTypes.builder().name("DARK_OAK_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_HANGING_SIGN = StateTypes.builder().name("MANGROVE_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_HANGING_SIGN = StateTypes.builder().name("BAMBOO_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_HANGING_SIGN = StateTypes.builder().name("CRIMSON_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType WARPED_HANGING_SIGN = StateTypes.builder().name("WARPED_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType DRIED_KELP_BLOCK = StateTypes.builder().name("DRIED_KELP_BLOCK").blastResistance(2.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType CAKE = StateTypes.builder().name("CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_BED = StateTypes.builder().name("WHITE_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType ORANGE_BED = StateTypes.builder().name("ORANGE_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType MAGENTA_BED = StateTypes.builder().name("MAGENTA_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_BLUE_BED = StateTypes.builder().name("LIGHT_BLUE_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType YELLOW_BED = StateTypes.builder().name("YELLOW_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIME_BED = StateTypes.builder().name("LIME_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType PINK_BED = StateTypes.builder().name("PINK_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType GRAY_BED = StateTypes.builder().name("GRAY_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_GRAY_BED = StateTypes.builder().name("LIGHT_GRAY_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType CYAN_BED = StateTypes.builder().name("CYAN_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType PURPLE_BED = StateTypes.builder().name("PURPLE_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLUE_BED = StateTypes.builder().name("BLUE_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType BROWN_BED = StateTypes.builder().name("BROWN_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType GREEN_BED = StateTypes.builder().name("GREEN_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_BED = StateTypes.builder().name("RED_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLACK_BED = StateTypes.builder().name("BLACK_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    public static StateType NETHER_WART = StateTypes.builder().name("NETHER_WART").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BREWING_STAND = StateTypes.builder().name("BREWING_STAND").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CAULDRON = StateTypes.builder().name("CAULDRON").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType FLOWER_POT = StateTypes.builder().name("FLOWER_POT").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType SKELETON_SKULL = StateTypes.builder().name("SKELETON_SKULL").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType WITHER_SKELETON_SKULL = StateTypes.builder().name("WITHER_SKELETON_SKULL").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PLAYER_HEAD = StateTypes.builder().name("PLAYER_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType ZOMBIE_HEAD = StateTypes.builder().name("ZOMBIE_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CREEPER_HEAD = StateTypes.builder().name("CREEPER_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType DRAGON_HEAD = StateTypes.builder().name("DRAGON_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PIGLIN_HEAD = StateTypes.builder().name("PIGLIN_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_BANNER = StateTypes.builder().name("WHITE_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType ORANGE_BANNER = StateTypes.builder().name("ORANGE_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType MAGENTA_BANNER = StateTypes.builder().name("MAGENTA_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LIGHT_BLUE_BANNER = StateTypes.builder().name("LIGHT_BLUE_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType YELLOW_BANNER = StateTypes.builder().name("YELLOW_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LIME_BANNER = StateTypes.builder().name("LIME_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PINK_BANNER = StateTypes.builder().name("PINK_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType GRAY_BANNER = StateTypes.builder().name("GRAY_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LIGHT_GRAY_BANNER = StateTypes.builder().name("LIGHT_GRAY_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CYAN_BANNER = StateTypes.builder().name("CYAN_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PURPLE_BANNER = StateTypes.builder().name("PURPLE_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BLUE_BANNER = StateTypes.builder().name("BLUE_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BROWN_BANNER = StateTypes.builder().name("BROWN_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType GREEN_BANNER = StateTypes.builder().name("GREEN_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType RED_BANNER = StateTypes.builder().name("RED_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BLACK_BANNER = StateTypes.builder().name("BLACK_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LOOM = StateTypes.builder().name("LOOM").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType COMPOSTER = StateTypes.builder().name("COMPOSTER").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BARREL = StateTypes.builder().name("BARREL").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SMOKER = StateTypes.builder().name("SMOKER").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLAST_FURNACE = StateTypes.builder().name("BLAST_FURNACE").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CARTOGRAPHY_TABLE = StateTypes.builder().name("CARTOGRAPHY_TABLE").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType FLETCHING_TABLE = StateTypes.builder().name("FLETCHING_TABLE").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType GRINDSTONE = StateTypes.builder().name("GRINDSTONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.HEAVY_METAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType SMITHING_TABLE = StateTypes.builder().name("SMITHING_TABLE").blastResistance(2.5f).hardness(2.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STONECUTTER = StateTypes.builder().name("STONECUTTER").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BELL = StateTypes.builder().name("BELL").blastResistance(5.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType LANTERN = StateTypes.builder().name("LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType SOUL_LANTERN = StateTypes.builder().name("SOUL_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType CAMPFIRE = StateTypes.builder().name("CAMPFIRE").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SOUL_CAMPFIRE = StateTypes.builder().name("SOUL_CAMPFIRE").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType SHROOMLIGHT = StateTypes.builder().name("SHROOMLIGHT").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.GRASS).build();
    public static StateType BEE_NEST = StateTypes.builder().name("BEE_NEST").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType BEEHIVE = StateTypes.builder().name("BEEHIVE").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType HONEYCOMB_BLOCK = StateTypes.builder().name("HONEYCOMB_BLOCK").blastResistance(0.6f).hardness(0.6f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CLAY).build();
    public static StateType LODESTONE = StateTypes.builder().name("LODESTONE").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.HEAVY_METAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType CRYING_OBSIDIAN = StateTypes.builder().name("CRYING_OBSIDIAN").blastResistance(1200.0f).hardness(50.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.BLOCK).pushReactionBefore(ClientVersion.V_26_3, PushReaction.NORMAL).build();
    public static StateType BLACKSTONE = StateTypes.builder().name("BLACKSTONE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLACKSTONE_SLAB = StateTypes.builder().name("BLACKSTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType BLACKSTONE_STAIRS = StateTypes.builder().name("BLACKSTONE_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType GILDED_BLACKSTONE = StateTypes.builder().name("GILDED_BLACKSTONE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE = StateTypes.builder().name("POLISHED_BLACKSTONE").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_SLAB = StateTypes.builder().name("POLISHED_BLACKSTONE_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_STAIRS = StateTypes.builder().name("POLISHED_BLACKSTONE_STAIRS").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_POLISHED_BLACKSTONE = StateTypes.builder().name("CHISELED_POLISHED_BLACKSTONE").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_BRICKS = StateTypes.builder().name("POLISHED_BLACKSTONE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_BRICK_SLAB = StateTypes.builder().name("POLISHED_BLACKSTONE_BRICK_SLAB").blastResistance(6.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_BLACKSTONE_BRICK_STAIRS = StateTypes.builder().name("POLISHED_BLACKSTONE_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType CRACKED_POLISHED_BLACKSTONE_BRICKS = StateTypes.builder().name("CRACKED_POLISHED_BLACKSTONE_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType RESPAWN_ANCHOR = StateTypes.builder().name("RESPAWN_ANCHOR").blastResistance(1200.0f).hardness(50.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.BLOCK).pushReactionBefore(ClientVersion.V_26_3, PushReaction.NORMAL).build();
    public static StateType CANDLE = StateTypes.builder().name("CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_CANDLE = StateTypes.builder().name("WHITE_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType ORANGE_CANDLE = StateTypes.builder().name("ORANGE_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType MAGENTA_CANDLE = StateTypes.builder().name("MAGENTA_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_BLUE_CANDLE = StateTypes.builder().name("LIGHT_BLUE_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType YELLOW_CANDLE = StateTypes.builder().name("YELLOW_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIME_CANDLE = StateTypes.builder().name("LIME_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PINK_CANDLE = StateTypes.builder().name("PINK_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType GRAY_CANDLE = StateTypes.builder().name("GRAY_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_GRAY_CANDLE = StateTypes.builder().name("LIGHT_GRAY_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CYAN_CANDLE = StateTypes.builder().name("CYAN_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PURPLE_CANDLE = StateTypes.builder().name("PURPLE_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLUE_CANDLE = StateTypes.builder().name("BLUE_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType BROWN_CANDLE = StateTypes.builder().name("BROWN_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType GREEN_CANDLE = StateTypes.builder().name("GREEN_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_CANDLE = StateTypes.builder().name("RED_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLACK_CANDLE = StateTypes.builder().name("BLACK_CANDLE").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType SMALL_AMETHYST_BUD = StateTypes.builder().name("SMALL_AMETHYST_BUD").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.AMETHYST).pushReaction(PushReaction.DESTROY).build();
    public static StateType MEDIUM_AMETHYST_BUD = StateTypes.builder().name("MEDIUM_AMETHYST_BUD").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.AMETHYST).pushReaction(PushReaction.DESTROY).build();
    public static StateType LARGE_AMETHYST_BUD = StateTypes.builder().name("LARGE_AMETHYST_BUD").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.AMETHYST).pushReaction(PushReaction.DESTROY).build();
    public static StateType AMETHYST_CLUSTER = StateTypes.builder().name("AMETHYST_CLUSTER").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.AMETHYST).pushReaction(PushReaction.DESTROY).build();
    public static StateType POINTED_DRIPSTONE = StateTypes.builder().name("POINTED_DRIPSTONE").blastResistance(3.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).pushReaction(PushReaction.DESTROY).build();
    public static StateType OCHRE_FROGLIGHT = StateTypes.builder().name("OCHRE_FROGLIGHT").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.FROGLIGHT).build();
    public static StateType VERDANT_FROGLIGHT = StateTypes.builder().name("VERDANT_FROGLIGHT").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.FROGLIGHT).build();
    public static StateType PEARLESCENT_FROGLIGHT = StateTypes.builder().name("PEARLESCENT_FROGLIGHT").blastResistance(0.3f).hardness(0.3f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.FROGLIGHT).build();
    public static StateType FROGSPAWN = StateTypes.builder().name("FROGSPAWN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.FROGSPAWN).pushReaction(PushReaction.DESTROY).build();
    public static StateType WATER = StateTypes.builder().name("WATER").blastResistance(100.0f).hardness(100.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER).pushReaction(PushReaction.DESTROY).build();
    public static StateType LAVA = StateTypes.builder().name("LAVA").blastResistance(100.0f).hardness(100.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.LAVA).pushReaction(PushReaction.DESTROY).build();
    public static StateType TALL_SEAGRASS = StateTypes.builder().name("TALL_SEAGRASS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PISTON_HEAD = StateTypes.builder().name("PISTON_HEAD").blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.PISTON).pushReaction(PushReaction.BLOCK).build();
    public static StateType MOVING_PISTON = StateTypes.builder().name("MOVING_PISTON").blastResistance(0.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.PISTON).pushReaction(PushReaction.BLOCK).build();
    public static StateType WALL_TORCH = StateTypes.builder().name("WALL_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType FIRE = StateTypes.builder().name("FIRE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.FIRE).pushReaction(PushReaction.DESTROY).build();
    public static StateType SOUL_FIRE = StateTypes.builder().name("SOUL_FIRE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.FIRE).pushReaction(PushReaction.DESTROY).build();
    public static StateType REDSTONE_WIRE = StateTypes.builder().name("REDSTONE_WIRE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType OAK_WALL_SIGN = StateTypes.builder().name("OAK_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_WALL_SIGN = StateTypes.builder().name("SPRUCE_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_WALL_SIGN = StateTypes.builder().name("BIRCH_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType ACACIA_WALL_SIGN = StateTypes.builder().name("ACACIA_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_WALL_SIGN = StateTypes.builder().name("CHERRY_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_WALL_SIGN = StateTypes.builder().name("JUNGLE_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_WALL_SIGN = StateTypes.builder().name("DARK_OAK_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_WALL_SIGN = StateTypes.builder().name("MANGROVE_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_WALL_SIGN = StateTypes.builder().name("BAMBOO_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType OAK_WALL_HANGING_SIGN = StateTypes.builder().name("OAK_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType SPRUCE_WALL_HANGING_SIGN = StateTypes.builder().name("SPRUCE_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BIRCH_WALL_HANGING_SIGN = StateTypes.builder().name("BIRCH_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.SAND).build();
    public static StateType ACACIA_WALL_HANGING_SIGN = StateTypes.builder().name("ACACIA_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CHERRY_WALL_HANGING_SIGN = StateTypes.builder().name("CHERRY_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType JUNGLE_WALL_HANGING_SIGN = StateTypes.builder().name("JUNGLE_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType DARK_OAK_WALL_HANGING_SIGN = StateTypes.builder().name("DARK_OAK_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType MANGROVE_WALL_HANGING_SIGN = StateTypes.builder().name("MANGROVE_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CRIMSON_WALL_HANGING_SIGN = StateTypes.builder().name("CRIMSON_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType WARPED_WALL_HANGING_SIGN = StateTypes.builder().name("WARPED_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BAMBOO_WALL_HANGING_SIGN = StateTypes.builder().name("BAMBOO_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType REDSTONE_WALL_TORCH = StateTypes.builder().name("REDSTONE_WALL_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType SOUL_WALL_TORCH = StateTypes.builder().name("SOUL_WALL_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType NETHER_PORTAL = StateTypes.builder().name("NETHER_PORTAL").blastResistance(0.0f).hardness(-1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PORTAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType ATTACHED_PUMPKIN_STEM = StateTypes.builder().name("ATTACHED_PUMPKIN_STEM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType ATTACHED_MELON_STEM = StateTypes.builder().name("ATTACHED_MELON_STEM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PUMPKIN_STEM = StateTypes.builder().name("PUMPKIN_STEM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType MELON_STEM = StateTypes.builder().name("MELON_STEM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WATER_CAULDRON = StateTypes.builder().name("WATER_CAULDRON").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType LAVA_CAULDRON = StateTypes.builder().name("LAVA_CAULDRON").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType POWDER_SNOW_CAULDRON = StateTypes.builder().name("POWDER_SNOW_CAULDRON").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType END_PORTAL = StateTypes.builder().name("END_PORTAL").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PORTAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType COCOA = StateTypes.builder().name("COCOA").blastResistance(3.0f).hardness(0.2f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TRIPWIRE = StateTypes.builder().name("TRIPWIRE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_TORCHFLOWER = StateTypes.builder().name("POTTED_TORCHFLOWER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_OAK_SAPLING = StateTypes.builder().name("POTTED_OAK_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_SPRUCE_SAPLING = StateTypes.builder().name("POTTED_SPRUCE_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_BIRCH_SAPLING = StateTypes.builder().name("POTTED_BIRCH_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_JUNGLE_SAPLING = StateTypes.builder().name("POTTED_JUNGLE_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_ACACIA_SAPLING = StateTypes.builder().name("POTTED_ACACIA_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_CHERRY_SAPLING = StateTypes.builder().name("POTTED_CHERRY_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_DARK_OAK_SAPLING = StateTypes.builder().name("POTTED_DARK_OAK_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_MANGROVE_PROPAGULE = StateTypes.builder().name("POTTED_MANGROVE_PROPAGULE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_FERN = StateTypes.builder().name("POTTED_FERN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_DANDELION = StateTypes.builder().name("POTTED_DANDELION").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_POPPY = StateTypes.builder().name("POTTED_POPPY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_BLUE_ORCHID = StateTypes.builder().name("POTTED_BLUE_ORCHID").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_ALLIUM = StateTypes.builder().name("POTTED_ALLIUM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_AZURE_BLUET = StateTypes.builder().name("POTTED_AZURE_BLUET").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_RED_TULIP = StateTypes.builder().name("POTTED_RED_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_ORANGE_TULIP = StateTypes.builder().name("POTTED_ORANGE_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_WHITE_TULIP = StateTypes.builder().name("POTTED_WHITE_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_PINK_TULIP = StateTypes.builder().name("POTTED_PINK_TULIP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_OXEYE_DAISY = StateTypes.builder().name("POTTED_OXEYE_DAISY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_CORNFLOWER = StateTypes.builder().name("POTTED_CORNFLOWER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_LILY_OF_THE_VALLEY = StateTypes.builder().name("POTTED_LILY_OF_THE_VALLEY").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_WITHER_ROSE = StateTypes.builder().name("POTTED_WITHER_ROSE").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_RED_MUSHROOM = StateTypes.builder().name("POTTED_RED_MUSHROOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_BROWN_MUSHROOM = StateTypes.builder().name("POTTED_BROWN_MUSHROOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_DEAD_BUSH = StateTypes.builder().name("POTTED_DEAD_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_CACTUS = StateTypes.builder().name("POTTED_CACTUS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CARROTS = StateTypes.builder().name("CARROTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTATOES = StateTypes.builder().name("POTATOES").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SKELETON_WALL_SKULL = StateTypes.builder().name("SKELETON_WALL_SKULL").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType WITHER_SKELETON_WALL_SKULL = StateTypes.builder().name("WITHER_SKELETON_WALL_SKULL").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType ZOMBIE_WALL_HEAD = StateTypes.builder().name("ZOMBIE_WALL_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PLAYER_WALL_HEAD = StateTypes.builder().name("PLAYER_WALL_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CREEPER_WALL_HEAD = StateTypes.builder().name("CREEPER_WALL_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType DRAGON_WALL_HEAD = StateTypes.builder().name("DRAGON_WALL_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PIGLIN_WALL_HEAD = StateTypes.builder().name("PIGLIN_WALL_HEAD").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_WALL_BANNER = StateTypes.builder().name("WHITE_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType ORANGE_WALL_BANNER = StateTypes.builder().name("ORANGE_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType MAGENTA_WALL_BANNER = StateTypes.builder().name("MAGENTA_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LIGHT_BLUE_WALL_BANNER = StateTypes.builder().name("LIGHT_BLUE_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType YELLOW_WALL_BANNER = StateTypes.builder().name("YELLOW_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LIME_WALL_BANNER = StateTypes.builder().name("LIME_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PINK_WALL_BANNER = StateTypes.builder().name("PINK_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType GRAY_WALL_BANNER = StateTypes.builder().name("GRAY_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType LIGHT_GRAY_WALL_BANNER = StateTypes.builder().name("LIGHT_GRAY_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType CYAN_WALL_BANNER = StateTypes.builder().name("CYAN_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PURPLE_WALL_BANNER = StateTypes.builder().name("PURPLE_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BLUE_WALL_BANNER = StateTypes.builder().name("BLUE_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BROWN_WALL_BANNER = StateTypes.builder().name("BROWN_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType GREEN_WALL_BANNER = StateTypes.builder().name("GREEN_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType RED_WALL_BANNER = StateTypes.builder().name("RED_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType BLACK_WALL_BANNER = StateTypes.builder().name("BLACK_WALL_BANNER").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType TORCHFLOWER_CROP = StateTypes.builder().name("TORCHFLOWER_CROP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BEETROOTS = StateTypes.builder().name("BEETROOTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType END_GATEWAY = StateTypes.builder().name("END_GATEWAY").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PORTAL).pushReaction(PushReaction.BLOCK).build();
    public static StateType FROSTED_ICE = StateTypes.builder().name("FROSTED_ICE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PORTAL).friction(0.98f).build();
    public static StateType KELP_PLANT = StateTypes.builder().name("KELP_PLANT").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType DEAD_TUBE_CORAL_WALL_FAN = StateTypes.builder().name("DEAD_TUBE_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BRAIN_CORAL_WALL_FAN = StateTypes.builder().name("DEAD_BRAIN_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_BUBBLE_CORAL_WALL_FAN = StateTypes.builder().name("DEAD_BUBBLE_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_FIRE_CORAL_WALL_FAN = StateTypes.builder().name("DEAD_FIRE_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType DEAD_HORN_CORAL_WALL_FAN = StateTypes.builder().name("DEAD_HORN_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(true).isSolid(false).setMaterial(MaterialType.STONE).build();
    public static StateType TUBE_CORAL_WALL_FAN = StateTypes.builder().name("TUBE_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BRAIN_CORAL_WALL_FAN = StateTypes.builder().name("BRAIN_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BUBBLE_CORAL_WALL_FAN = StateTypes.builder().name("BUBBLE_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType FIRE_CORAL_WALL_FAN = StateTypes.builder().name("FIRE_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType HORN_CORAL_WALL_FAN = StateTypes.builder().name("HORN_CORAL_WALL_FAN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WATER_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BAMBOO_SAPLING = StateTypes.builder().name("BAMBOO_SAPLING").blastResistance(1.0f).hardness(1.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.BAMBOO_SAPLING).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_BAMBOO = StateTypes.builder().name("POTTED_BAMBOO").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType VOID_AIR = StateTypes.builder().name("VOID_AIR").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).isAir(true).setMaterial(MaterialType.AIR).build();
    public static StateType CAVE_AIR = StateTypes.builder().name("CAVE_AIR").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).isAir(true).setMaterial(MaterialType.AIR).build();
    public static StateType BUBBLE_COLUMN = StateTypes.builder().name("BUBBLE_COLUMN").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.BUBBLE_COLUMN).pushReaction(PushReaction.DESTROY).build();
    public static StateType SWEET_BERRY_BUSH = StateTypes.builder().name("SWEET_BERRY_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType WEEPING_VINES_PLANT = StateTypes.builder().name("WEEPING_VINES_PLANT").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TWISTING_VINES_PLANT = StateTypes.builder().name("TWISTING_VINES_PLANT").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CRIMSON_WALL_SIGN = StateTypes.builder().name("CRIMSON_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType WARPED_WALL_SIGN = StateTypes.builder().name("WARPED_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.NETHER_WOOD).build();
    public static StateType POTTED_CRIMSON_FUNGUS = StateTypes.builder().name("POTTED_CRIMSON_FUNGUS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_WARPED_FUNGUS = StateTypes.builder().name("POTTED_WARPED_FUNGUS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_CRIMSON_ROOTS = StateTypes.builder().name("POTTED_CRIMSON_ROOTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_WARPED_ROOTS = StateTypes.builder().name("POTTED_WARPED_ROOTS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType CANDLE_CAKE = StateTypes.builder().name("CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType WHITE_CANDLE_CAKE = StateTypes.builder().name("WHITE_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType ORANGE_CANDLE_CAKE = StateTypes.builder().name("ORANGE_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType MAGENTA_CANDLE_CAKE = StateTypes.builder().name("MAGENTA_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_BLUE_CANDLE_CAKE = StateTypes.builder().name("LIGHT_BLUE_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType YELLOW_CANDLE_CAKE = StateTypes.builder().name("YELLOW_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIME_CANDLE_CAKE = StateTypes.builder().name("LIME_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType PINK_CANDLE_CAKE = StateTypes.builder().name("PINK_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType GRAY_CANDLE_CAKE = StateTypes.builder().name("GRAY_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType LIGHT_GRAY_CANDLE_CAKE = StateTypes.builder().name("LIGHT_GRAY_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType CYAN_CANDLE_CAKE = StateTypes.builder().name("CYAN_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType PURPLE_CANDLE_CAKE = StateTypes.builder().name("PURPLE_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLUE_CANDLE_CAKE = StateTypes.builder().name("BLUE_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType BROWN_CANDLE_CAKE = StateTypes.builder().name("BROWN_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType GREEN_CANDLE_CAKE = StateTypes.builder().name("GREEN_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType RED_CANDLE_CAKE = StateTypes.builder().name("RED_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType BLACK_CANDLE_CAKE = StateTypes.builder().name("BLACK_CANDLE_CAKE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.CAKE).pushReaction(PushReaction.DESTROY).build();
    public static StateType POWDER_SNOW = StateTypes.builder().name("POWDER_SNOW").blastResistance(0.25f).hardness(0.25f).isBlocking(false).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.POWDER_SNOW).build();
    public static StateType CAVE_VINES = StateTypes.builder().name("CAVE_VINES").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CAVE_VINES_PLANT = StateTypes.builder().name("CAVE_VINES_PLANT").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType BIG_DRIPLEAF_STEM = StateTypes.builder().name("BIG_DRIPLEAF_STEM").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_AZALEA_BUSH = StateTypes.builder().name("POTTED_AZALEA_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_FLOWERING_AZALEA_BUSH = StateTypes.builder().name("POTTED_FLOWERING_AZALEA_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    //1.20 added types
    public static StateType SUSPICIOUS_GRAVEL = StateTypes.builder().name("SUSPICIOUS_GRAVEL").blastResistance(0.25f)
            .hardness(0.25f).isBlocking(true).requiresCorrectTool(false)
            .isSolid(true).setMaterial(MaterialType.SAND).pushReaction(PushReaction.DESTROY).build();
    public static StateType PITCHER_CROP = StateTypes.builder().name("PITCHER_CROP").blastResistance(0.0f).hardness(0.0f)
            .isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PITCHER_PLANT = StateTypes.builder().name("PITCHER_PLANT").blastResistance(0.0f).hardness(0.0f)
            .isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SNIFFER_EGG = StateTypes.builder().name("SNIFFER_EGG")
            .blastResistance(0.5f).hardness(0.5f).isBlocking(true)
            .requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.EGG).build();
    public static StateType CALIBRATED_SCULK_SENSOR = StateTypes.builder().name("CALIBRATED_SCULK_SENSOR")
            .blastResistance(1.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false)
            .isSolid(true).setMaterial(MaterialType.SCULK).build();

    //1.20.3 added types
    public static StateType TUFF_SLAB = StateTypes.builder().name("TUFF_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF_STAIRS = StateTypes.builder().name("TUFF_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF_WALL = StateTypes.builder().name("TUFF_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_TUFF = StateTypes.builder().name("POLISHED_TUFF").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_TUFF_SLAB = StateTypes.builder().name("POLISHED_TUFF_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_TUFF_STAIRS = StateTypes.builder().name("POLISHED_TUFF_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType POLISHED_TUFF_WALL = StateTypes.builder().name("POLISHED_TUFF_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_TUFF = StateTypes.builder().name("CHISELED_TUFF").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF_BRICKS = StateTypes.builder().name("TUFF_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF_BRICK_SLAB = StateTypes.builder().name("TUFF_BRICK_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF_BRICK_STAIRS = StateTypes.builder().name("TUFF_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TUFF_BRICK_WALL = StateTypes.builder().name("TUFF_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.STONE).build();
    public static StateType CHISELED_TUFF_BRICKS = StateTypes.builder().name("CHISELED_TUFF_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType OXIDIZED_CHISELED_COPPER = StateTypes.builder().name("OXIDIZED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_CHISELED_COPPER = StateTypes.builder().name("WEATHERED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_CHISELED_COPPER = StateTypes.builder().name("EXPOSED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CHISELED_COPPER = StateTypes.builder().name("CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_CHISELED_COPPER = StateTypes.builder().name("WAXED_OXIDIZED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_CHISELED_COPPER = StateTypes.builder().name("WAXED_WEATHERED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_CHISELED_COPPER = StateTypes.builder().name("WAXED_EXPOSED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_CHISELED_COPPER = StateTypes.builder().name("WAXED_CHISELED_COPPER").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType COPPER_DOOR = StateTypes.builder().name("COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType EXPOSED_COPPER_DOOR = StateTypes.builder().name("EXPOSED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType OXIDIZED_COPPER_DOOR = StateTypes.builder().name("OXIDIZED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WEATHERED_COPPER_DOOR = StateTypes.builder().name("WEATHERED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WAXED_COPPER_DOOR = StateTypes.builder().name("WAXED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WAXED_EXPOSED_COPPER_DOOR = StateTypes.builder().name("WAXED_EXPOSED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WAXED_OXIDIZED_COPPER_DOOR = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType WAXED_WEATHERED_COPPER_DOOR = StateTypes.builder().name("WAXED_WEATHERED_COPPER_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    public static StateType COPPER_TRAPDOOR = StateTypes.builder().name("COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_COPPER_TRAPDOOR = StateTypes.builder().name("EXPOSED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_COPPER_TRAPDOOR = StateTypes.builder().name("OXIDIZED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_COPPER_TRAPDOOR = StateTypes.builder().name("WEATHERED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_COPPER_TRAPDOOR = StateTypes.builder().name("WAXED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_COPPER_TRAPDOOR = StateTypes.builder().name("WAXED_EXPOSED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_COPPER_TRAPDOOR = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_COPPER_TRAPDOOR = StateTypes.builder().name("WAXED_WEATHERED_COPPER_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType COPPER_GRATE = StateTypes.builder().name("COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_COPPER_GRATE = StateTypes.builder().name("EXPOSED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_COPPER_GRATE = StateTypes.builder().name("WEATHERED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_COPPER_GRATE = StateTypes.builder().name("OXIDIZED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_COPPER_GRATE = StateTypes.builder().name("WAXED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_COPPER_GRATE = StateTypes.builder().name("WAXED_EXPOSED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_COPPER_GRATE = StateTypes.builder().name("WAXED_WEATHERED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_COPPER_GRATE = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_GRATE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType COPPER_BULB = StateTypes.builder().name("COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType EXPOSED_COPPER_BULB = StateTypes.builder().name("EXPOSED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WEATHERED_COPPER_BULB = StateTypes.builder().name("WEATHERED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType OXIDIZED_COPPER_BULB = StateTypes.builder().name("OXIDIZED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_COPPER_BULB = StateTypes.builder().name("WAXED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_EXPOSED_COPPER_BULB = StateTypes.builder().name("WAXED_EXPOSED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_WEATHERED_COPPER_BULB = StateTypes.builder().name("WAXED_WEATHERED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WAXED_OXIDIZED_COPPER_BULB = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_BULB").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType CRAFTER = StateTypes.builder().name("CRAFTER").blastResistance(3.5f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType TRIAL_SPAWNER = StateTypes.builder().name("TRIAL_SPAWNER").blastResistance(50.0f).hardness(50.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();

    // 1.20.5 added types
    public static StateType VAULT = StateTypes.builder().name("VAULT").blastResistance(50.0f).hardness(50.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();
    public static StateType HEAVY_CORE = StateTypes.builder().name("HEAVY_CORE").blastResistance(1200.0f).hardness(10.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).build();

    // 1.21.2 added types
    public static StateType PALE_OAK_WOOD = StateTypes.builder().name("PALE_OAK_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_PLANKS = StateTypes.builder().name("PALE_OAK_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_SAPLING = StateTypes.builder().name("PALE_OAK_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_OAK_LOG = StateTypes.builder().name("PALE_OAK_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_PALE_OAK_LOG = StateTypes.builder().name("STRIPPED_PALE_OAK_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType STRIPPED_PALE_OAK_WOOD = StateTypes.builder().name("STRIPPED_PALE_OAK_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_LEAVES = StateTypes.builder().name("PALE_OAK_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    public static StateType CREAKING_HEART = StateTypes.builder().name("CREAKING_HEART").blastResistance(10.0f).hardness(10.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_SIGN = StateTypes.builder().name("PALE_OAK_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_WALL_SIGN = StateTypes.builder().name("PALE_OAK_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_HANGING_SIGN = StateTypes.builder().name("PALE_OAK_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_WALL_HANGING_SIGN = StateTypes.builder().name("PALE_OAK_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_PRESSURE_PLATE = StateTypes.builder().name("PALE_OAK_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_OAK_TRAPDOOR = StateTypes.builder().name("PALE_OAK_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType POTTED_PALE_OAK_SAPLING = StateTypes.builder().name("POTTED_PALE_OAK_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_OAK_BUTTON = StateTypes.builder().name("PALE_OAK_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_OAK_STAIRS = StateTypes.builder().name("PALE_OAK_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_SLAB = StateTypes.builder().name("PALE_OAK_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_FENCE_GATE = StateTypes.builder().name("PALE_OAK_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_FENCE = StateTypes.builder().name("PALE_OAK_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    public static StateType PALE_OAK_DOOR = StateTypes.builder().name("PALE_OAK_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_MOSS_BLOCK = StateTypes.builder().name("PALE_MOSS_BLOCK").blastResistance(0.1f).hardness(0.1f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.MOSS).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_MOSS_CARPET = StateTypes.builder().name("PALE_MOSS_CARPET").blastResistance(0.1f).hardness(0.1f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType PALE_HANGING_MOSS = StateTypes.builder().name("PALE_HANGING_MOSS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();

    // 1.21.4 added types
    public static StateType RESIN_CLUMP = StateTypes.builder().name("RESIN_CLUMP").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.RESIN).pushReaction(PushReaction.DESTROY).build();
    public static StateType RESIN_BLOCK = StateTypes.builder().name("RESIN_BLOCK").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.RESIN).build();
    public static StateType RESIN_BRICKS = StateTypes.builder().name("RESIN_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.RESIN).build();
    public static StateType RESIN_BRICK_STAIRS = StateTypes.builder().name("RESIN_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.RESIN).build();
    public static StateType RESIN_BRICK_SLAB = StateTypes.builder().name("RESIN_BRICK_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.RESIN).build();
    public static StateType RESIN_BRICK_WALL = StateTypes.builder().name("RESIN_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.RESIN).build();
    public static StateType CHISELED_RESIN_BRICKS = StateTypes.builder().name("CHISELED_RESIN_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.RESIN).build();
    public static StateType OPEN_EYEBLOSSOM = StateTypes.builder().name("OPEN_EYEBLOSSOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CLOSED_EYEBLOSSOM = StateTypes.builder().name("CLOSED_EYEBLOSSOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_OPEN_EYEBLOSSOM = StateTypes.builder().name("POTTED_OPEN_EYEBLOSSOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    public static StateType POTTED_CLOSED_EYEBLOSSOM = StateTypes.builder().name("POTTED_CLOSED_EYEBLOSSOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();

    // 1.21.5 added types
    public static StateType BUSH = StateTypes.builder().name("BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType SHORT_DRY_GRASS = StateTypes.builder().name("SHORT_DRY_GRASS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TALL_DRY_GRASS = StateTypes.builder().name("TALL_DRY_GRASS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType CACTUS_FLOWER = StateTypes.builder().name("CACTUS_FLOWER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType TEST_BLOCK = StateTypes.builder().name("TEST_BLOCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType TEST_INSTANCE_BLOCK = StateTypes.builder().name("TEST_INSTANCE_BLOCK").blastResistance(3600000.0f).hardness(-1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).build();
    public static StateType WILDFLOWERS = StateTypes.builder().name("WILDFLOWERS").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType LEAF_LITTER = StateTypes.builder().name("LEAF_LITTER").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    public static StateType FIREFLY_BUSH = StateTypes.builder().name("FIREFLY_BUSH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();

    /**
     * @versions 1.21.6+
     */
    public static StateType DRIED_GHAST = StateTypes.builder().name("DRIED_GHAST").blastResistance(0.0f).hardness(0.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.STONE).build();

    /**
     * @versions 1.21.9+
     */
    public static StateType ACACIA_SHELF = StateTypes.builder().name("ACACIA_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType BAMBOO_SHELF = StateTypes.builder().name("BAMBOO_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType BIRCH_SHELF = StateTypes.builder().name("BIRCH_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType CHERRY_SHELF = StateTypes.builder().name("CHERRY_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType CRIMSON_SHELF = StateTypes.builder().name("CRIMSON_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType DARK_OAK_SHELF = StateTypes.builder().name("DARK_OAK_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType JUNGLE_SHELF = StateTypes.builder().name("JUNGLE_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType MANGROVE_SHELF = StateTypes.builder().name("MANGROVE_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OAK_SHELF = StateTypes.builder().name("OAK_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType PALE_OAK_SHELF = StateTypes.builder().name("PALE_OAK_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType SPRUCE_SHELF = StateTypes.builder().name("SPRUCE_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WARPED_SHELF = StateTypes.builder().name("WARPED_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_TORCH = StateTypes.builder().name("COPPER_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_WALL_TORCH = StateTypes.builder().name("COPPER_WALL_TORCH").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_BARS = StateTypes.builder().name("COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType EXPOSED_COPPER_BARS = StateTypes.builder().name("EXPOSED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WEATHERED_COPPER_BARS = StateTypes.builder().name("WEATHERED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OXIDIZED_COPPER_BARS = StateTypes.builder().name("OXIDIZED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_COPPER_BARS = StateTypes.builder().name("WAXED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_EXPOSED_COPPER_BARS = StateTypes.builder().name("WAXED_EXPOSED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_WEATHERED_COPPER_BARS = StateTypes.builder().name("WAXED_WEATHERED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_OXIDIZED_COPPER_BARS = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_BARS").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType IRON_CHAIN = StateTypes.builder().name("IRON_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_CHAIN = StateTypes.builder().name("COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType EXPOSED_COPPER_CHAIN = StateTypes.builder().name("EXPOSED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WEATHERED_COPPER_CHAIN = StateTypes.builder().name("WEATHERED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OXIDIZED_COPPER_CHAIN = StateTypes.builder().name("OXIDIZED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_COPPER_CHAIN = StateTypes.builder().name("WAXED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_EXPOSED_COPPER_CHAIN = StateTypes.builder().name("WAXED_EXPOSED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_WEATHERED_COPPER_CHAIN = StateTypes.builder().name("WAXED_WEATHERED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_OXIDIZED_COPPER_CHAIN = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_CHAIN").blastResistance(6.0f).hardness(5.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_LANTERN = StateTypes.builder().name("COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType EXPOSED_COPPER_LANTERN = StateTypes.builder().name("EXPOSED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WEATHERED_COPPER_LANTERN = StateTypes.builder().name("WEATHERED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OXIDIZED_COPPER_LANTERN = StateTypes.builder().name("OXIDIZED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_COPPER_LANTERN = StateTypes.builder().name("WAXED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_EXPOSED_COPPER_LANTERN = StateTypes.builder().name("WAXED_EXPOSED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_WEATHERED_COPPER_LANTERN = StateTypes.builder().name("WAXED_WEATHERED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_OXIDIZED_COPPER_LANTERN = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_LANTERN").blastResistance(3.5f).hardness(3.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_CHEST = StateTypes.builder().name("COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType EXPOSED_COPPER_CHEST = StateTypes.builder().name("EXPOSED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WEATHERED_COPPER_CHEST = StateTypes.builder().name("WEATHERED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OXIDIZED_COPPER_CHEST = StateTypes.builder().name("OXIDIZED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_COPPER_CHEST = StateTypes.builder().name("WAXED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_EXPOSED_COPPER_CHEST = StateTypes.builder().name("WAXED_EXPOSED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_WEATHERED_COPPER_CHEST = StateTypes.builder().name("WAXED_WEATHERED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_OXIDIZED_COPPER_CHEST = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_CHEST").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType COPPER_GOLEM_STATUE = StateTypes.builder().name("COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType EXPOSED_COPPER_GOLEM_STATUE = StateTypes.builder().name("EXPOSED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WEATHERED_COPPER_GOLEM_STATUE = StateTypes.builder().name("WEATHERED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OXIDIZED_COPPER_GOLEM_STATUE = StateTypes.builder().name("OXIDIZED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_COPPER_GOLEM_STATUE = StateTypes.builder().name("WAXED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_EXPOSED_COPPER_GOLEM_STATUE = StateTypes.builder().name("WAXED_EXPOSED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_WEATHERED_COPPER_GOLEM_STATUE = StateTypes.builder().name("WAXED_WEATHERED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_OXIDIZED_COPPER_GOLEM_STATUE = StateTypes.builder().name("WAXED_OXIDIZED_COPPER_GOLEM_STATUE").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.METAL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType EXPOSED_LIGHTNING_ROD = StateTypes.builder().name("EXPOSED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WEATHERED_LIGHTNING_ROD = StateTypes.builder().name("WEATHERED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType OXIDIZED_LIGHTNING_ROD = StateTypes.builder().name("OXIDIZED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_LIGHTNING_ROD = StateTypes.builder().name("WAXED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_EXPOSED_LIGHTNING_ROD = StateTypes.builder().name("WAXED_EXPOSED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_WEATHERED_LIGHTNING_ROD = StateTypes.builder().name("WAXED_WEATHERED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 1.21.9+
     */
    public static StateType WAXED_OXIDIZED_LIGHTNING_ROD = StateTypes.builder().name("WAXED_OXIDIZED_LIGHTNING_ROD").blastResistance(6.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.METAL).build();
    /**
     * @versions 26.1+
     */
    public static StateType GOLDEN_DANDELION = StateTypes.builder().name("GOLDEN_DANDELION").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.1+
     */
    public static StateType POTTED_GOLDEN_DANDELION = StateTypes.builder().name("POTTED_GOLDEN_DANDELION").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR = StateTypes.builder().name("SULFUR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POTENT_SULFUR = StateTypes.builder().name("POTENT_SULFUR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_SLAB = StateTypes.builder().name("SULFUR_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_STAIRS = StateTypes.builder().name("SULFUR_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_WALL = StateTypes.builder().name("SULFUR_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).isShapeExceedsCube(true).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_SULFUR = StateTypes.builder().name("POLISHED_SULFUR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_SULFUR_SLAB = StateTypes.builder().name("POLISHED_SULFUR_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_SULFUR_STAIRS = StateTypes.builder().name("POLISHED_SULFUR_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_SULFUR_WALL = StateTypes.builder().name("POLISHED_SULFUR_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).isShapeExceedsCube(true).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_BRICKS = StateTypes.builder().name("SULFUR_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_BRICK_SLAB = StateTypes.builder().name("SULFUR_BRICK_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_BRICK_STAIRS = StateTypes.builder().name("SULFUR_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_BRICK_WALL = StateTypes.builder().name("SULFUR_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).isShapeExceedsCube(true).build();
    /**
     * @versions 26.2+
     */
    public static StateType CHISELED_SULFUR = StateTypes.builder().name("CHISELED_SULFUR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.SULFUR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR = StateTypes.builder().name("CINNABAR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_SLAB = StateTypes.builder().name("CINNABAR_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_STAIRS = StateTypes.builder().name("CINNABAR_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_WALL = StateTypes.builder().name("CINNABAR_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).isShapeExceedsCube(true).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_CINNABAR = StateTypes.builder().name("POLISHED_CINNABAR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_CINNABAR_SLAB = StateTypes.builder().name("POLISHED_CINNABAR_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_CINNABAR_STAIRS = StateTypes.builder().name("POLISHED_CINNABAR_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType POLISHED_CINNABAR_WALL = StateTypes.builder().name("POLISHED_CINNABAR_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).isShapeExceedsCube(true).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_BRICKS = StateTypes.builder().name("CINNABAR_BRICKS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_BRICK_SLAB = StateTypes.builder().name("CINNABAR_BRICK_SLAB").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_BRICK_STAIRS = StateTypes.builder().name("CINNABAR_BRICK_STAIRS").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType CINNABAR_BRICK_WALL = StateTypes.builder().name("CINNABAR_BRICK_WALL").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).isShapeExceedsCube(true).build();
    /**
     * @versions 26.2+
     */
    public static StateType CHISELED_CINNABAR = StateTypes.builder().name("CHISELED_CINNABAR").blastResistance(6.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.CINNABAR).build();
    /**
     * @versions 26.2+
     */
    public static StateType SULFUR_SPIKE = StateTypes.builder().name("SULFUR_SPIKE").blastResistance(3.0f).hardness(1.5f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.SULFUR).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_PLANKS = StateTypes.builder().name("POPLAR_PLANKS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_SAPLING = StateTypes.builder().name("POPLAR_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_LOG = StateTypes.builder().name("POPLAR_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType STRIPPED_POPLAR_LOG = StateTypes.builder().name("STRIPPED_POPLAR_LOG").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_WOOD = StateTypes.builder().name("POPLAR_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType STRIPPED_POPLAR_WOOD = StateTypes.builder().name("STRIPPED_POPLAR_WOOD").blastResistance(2.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType RED_POPLAR_LEAVES = StateTypes.builder().name("RED_POPLAR_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType ORANGE_POPLAR_LEAVES = StateTypes.builder().name("ORANGE_POPLAR_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType YELLOW_POPLAR_LEAVES = StateTypes.builder().name("YELLOW_POPLAR_LEAVES").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.LEAVES).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType STRAW_BED = StateTypes.builder().name("STRAW_BED").blastResistance(0.2f).hardness(0.2f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType RED_SHRUB = StateTypes.builder().name("RED_SHRUB").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.REPLACEABLE_PLANT).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType WHITE_WOOL_STAIRS = StateTypes.builder().name("WHITE_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType ORANGE_WOOL_STAIRS = StateTypes.builder().name("ORANGE_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType MAGENTA_WOOL_STAIRS = StateTypes.builder().name("MAGENTA_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_BLUE_WOOL_STAIRS = StateTypes.builder().name("LIGHT_BLUE_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType YELLOW_WOOL_STAIRS = StateTypes.builder().name("YELLOW_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIME_WOOL_STAIRS = StateTypes.builder().name("LIME_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType PINK_WOOL_STAIRS = StateTypes.builder().name("PINK_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType GRAY_WOOL_STAIRS = StateTypes.builder().name("GRAY_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_GRAY_WOOL_STAIRS = StateTypes.builder().name("LIGHT_GRAY_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType CYAN_WOOL_STAIRS = StateTypes.builder().name("CYAN_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType PURPLE_WOOL_STAIRS = StateTypes.builder().name("PURPLE_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLUE_WOOL_STAIRS = StateTypes.builder().name("BLUE_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType BROWN_WOOL_STAIRS = StateTypes.builder().name("BROWN_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType GREEN_WOOL_STAIRS = StateTypes.builder().name("GREEN_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType RED_WOOL_STAIRS = StateTypes.builder().name("RED_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLACK_WOOL_STAIRS = StateTypes.builder().name("BLACK_WOOL_STAIRS").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType WHITE_WOOL_SLAB = StateTypes.builder().name("WHITE_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType ORANGE_WOOL_SLAB = StateTypes.builder().name("ORANGE_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType MAGENTA_WOOL_SLAB = StateTypes.builder().name("MAGENTA_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_BLUE_WOOL_SLAB = StateTypes.builder().name("LIGHT_BLUE_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType YELLOW_WOOL_SLAB = StateTypes.builder().name("YELLOW_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIME_WOOL_SLAB = StateTypes.builder().name("LIME_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType PINK_WOOL_SLAB = StateTypes.builder().name("PINK_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType GRAY_WOOL_SLAB = StateTypes.builder().name("GRAY_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_GRAY_WOOL_SLAB = StateTypes.builder().name("LIGHT_GRAY_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType CYAN_WOOL_SLAB = StateTypes.builder().name("CYAN_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType PURPLE_WOOL_SLAB = StateTypes.builder().name("PURPLE_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLUE_WOOL_SLAB = StateTypes.builder().name("BLUE_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType BROWN_WOOL_SLAB = StateTypes.builder().name("BROWN_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType GREEN_WOOL_SLAB = StateTypes.builder().name("GREEN_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType RED_WOOL_SLAB = StateTypes.builder().name("RED_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLACK_WOOL_SLAB = StateTypes.builder().name("BLACK_WOOL_SLAB").blastResistance(0.8f).hardness(0.8f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOL).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_SHELF = StateTypes.builder().name("POPLAR_SHELF").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_SIGN = StateTypes.builder().name("POPLAR_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_WALL_SIGN = StateTypes.builder().name("POPLAR_WALL_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_HANGING_SIGN = StateTypes.builder().name("POPLAR_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_WALL_HANGING_SIGN = StateTypes.builder().name("POPLAR_WALL_HANGING_SIGN").blastResistance(1.0f).hardness(1.0f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_PRESSURE_PLATE = StateTypes.builder().name("POPLAR_PRESSURE_PLATE").blastResistance(0.5f).hardness(0.5f).isBlocking(true).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_TRAPDOOR = StateTypes.builder().name("POPLAR_TRAPDOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType SHELF_MUSHROOM = StateTypes.builder().name("SHELF_MUSHROOM").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.PLANT).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType POTTED_POPLAR_SAPLING = StateTypes.builder().name("POTTED_POPLAR_SAPLING").blastResistance(0.0f).hardness(0.0f).isBlocking(false).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_BUTTON = StateTypes.builder().name("POPLAR_BUTTON").blastResistance(0.5f).hardness(0.5f).isBlocking(false).requiresCorrectTool(false).isSolid(false).setMaterial(MaterialType.DECORATION).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_STAIRS = StateTypes.builder().name("POPLAR_STAIRS").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_SLAB = StateTypes.builder().name("POPLAR_SLAB").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_FENCE_GATE = StateTypes.builder().name("POPLAR_FENCE_GATE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_FENCE = StateTypes.builder().name("POPLAR_FENCE").blastResistance(3.0f).hardness(2.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).isShapeExceedsCube(true).setMaterial(MaterialType.WOOD).build();
    /**
     * @versions 26.3+
     */
    public static StateType POPLAR_DOOR = StateTypes.builder().name("POPLAR_DOOR").blastResistance(3.0f).hardness(3.0f).isBlocking(true).requiresCorrectTool(false).isSolid(true).setMaterial(MaterialType.WOOD).pushReaction(PushReaction.DESTROY).build();
    /**
     * @versions 26.3+
     */
    public static StateType WHITE_CONCRETE_STAIRS = StateTypes.builder().name("WHITE_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType ORANGE_CONCRETE_STAIRS = StateTypes.builder().name("ORANGE_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType MAGENTA_CONCRETE_STAIRS = StateTypes.builder().name("MAGENTA_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_BLUE_CONCRETE_STAIRS = StateTypes.builder().name("LIGHT_BLUE_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType YELLOW_CONCRETE_STAIRS = StateTypes.builder().name("YELLOW_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIME_CONCRETE_STAIRS = StateTypes.builder().name("LIME_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType PINK_CONCRETE_STAIRS = StateTypes.builder().name("PINK_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType GRAY_CONCRETE_STAIRS = StateTypes.builder().name("GRAY_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_GRAY_CONCRETE_STAIRS = StateTypes.builder().name("LIGHT_GRAY_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType CYAN_CONCRETE_STAIRS = StateTypes.builder().name("CYAN_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType PURPLE_CONCRETE_STAIRS = StateTypes.builder().name("PURPLE_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLUE_CONCRETE_STAIRS = StateTypes.builder().name("BLUE_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType BROWN_CONCRETE_STAIRS = StateTypes.builder().name("BROWN_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType GREEN_CONCRETE_STAIRS = StateTypes.builder().name("GREEN_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType RED_CONCRETE_STAIRS = StateTypes.builder().name("RED_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLACK_CONCRETE_STAIRS = StateTypes.builder().name("BLACK_CONCRETE_STAIRS").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType WHITE_CONCRETE_SLAB = StateTypes.builder().name("WHITE_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType ORANGE_CONCRETE_SLAB = StateTypes.builder().name("ORANGE_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType MAGENTA_CONCRETE_SLAB = StateTypes.builder().name("MAGENTA_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_BLUE_CONCRETE_SLAB = StateTypes.builder().name("LIGHT_BLUE_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType YELLOW_CONCRETE_SLAB = StateTypes.builder().name("YELLOW_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIME_CONCRETE_SLAB = StateTypes.builder().name("LIME_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType PINK_CONCRETE_SLAB = StateTypes.builder().name("PINK_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType GRAY_CONCRETE_SLAB = StateTypes.builder().name("GRAY_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType LIGHT_GRAY_CONCRETE_SLAB = StateTypes.builder().name("LIGHT_GRAY_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType CYAN_CONCRETE_SLAB = StateTypes.builder().name("CYAN_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType PURPLE_CONCRETE_SLAB = StateTypes.builder().name("PURPLE_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLUE_CONCRETE_SLAB = StateTypes.builder().name("BLUE_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType BROWN_CONCRETE_SLAB = StateTypes.builder().name("BROWN_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType GREEN_CONCRETE_SLAB = StateTypes.builder().name("GREEN_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType RED_CONCRETE_SLAB = StateTypes.builder().name("RED_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    /**
     * @versions 26.3+
     */
    public static StateType BLACK_CONCRETE_SLAB = StateTypes.builder().name("BLACK_CONCRETE_SLAB").blastResistance(1.8f).hardness(1.8f).isBlocking(true).requiresCorrectTool(true).isSolid(true).setMaterial(MaterialType.STONE).build();
    // </editor-fold>

    static {
        REGISTRY.unloadMappings();

        List<StateType> stateTypes = new ArrayList<>(REGISTRY.size());
        for (StateType.Mapped type : REGISTRY.getEntries()) {
            stateTypes.add(type.getStateType());
        }
        STATE_TYPE_VALUES = Collections.unmodifiableList(stateTypes);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        ResourceLocation name;
        float blastResistance = 0F;
        float hardness = 0F;
        boolean isSolid;
        boolean isBlocking;
        boolean isAir;
        boolean requiresCorrectTool = false;
        boolean isShapeExceedsCube;
        MaterialType materialType;
        float friction = 0.6F;
        float speedFactor = 1.0F;
        float jumpFactor = 1.0F;
        PushReaction pushReaction = PushReaction.NORMAL;
        @Nullable List<StateType.VersionedFloat> blastResistanceOverrides;
        @Nullable List<StateType.VersionedFloat> hardnessOverrides;
        @Nullable List<StateType.VersionedBoolean> requiresCorrectToolOverrides;
        @Nullable List<StateType.VersionedFloat> frictionOverrides;
        @Nullable List<StateType.VersionedFloat> speedFactorOverrides;
        @Nullable List<StateType.VersionedFloat> jumpFactorOverrides;
        @Nullable List<StateType.VersionedPushReaction> pushReactionOverrides;

        public Builder name(String name) {
            this.name = new ResourceLocation(name.toLowerCase(Locale.ROOT));
            return this;
        }

        public Builder blastResistance(float blastResistance) {
            this.blastResistance = blastResistance;
            return this;
        }

        /**
         * Overrides the blast resistance for client versions strictly older than {@code beforeVersion}
         * (exclusive). When multiple overrides are registered, the nearest threshold newer than the queried
         * version wins.
         */
        public Builder blastResistanceBefore(ClientVersion beforeVersion, float blastResistance) {
            if (this.blastResistanceOverrides == null) {
                this.blastResistanceOverrides = new ArrayList<>();
            }
            this.blastResistanceOverrides.add(new StateType.VersionedFloat(beforeVersion, blastResistance));
            return this;
        }

        public Builder hardness(float hardness) {
            this.hardness = hardness;
            return this;
        }

        /**
         * Overrides the hardness for client versions strictly older than {@code beforeVersion}
         * (exclusive). When multiple overrides are registered, the nearest threshold newer than the queried
         * version wins.
         */
        public Builder hardnessBefore(ClientVersion beforeVersion, float hardness) {
            if (this.hardnessOverrides == null) {
                this.hardnessOverrides = new ArrayList<>();
            }
            this.hardnessOverrides.add(new StateType.VersionedFloat(beforeVersion, hardness));
            return this;
        }

        public Builder isSolid(boolean isSolid) {
            this.isSolid = isSolid;
            return this;
        }

        public Builder isBlocking(boolean isBlocking) {
            this.isBlocking = isBlocking;
            return this;
        }

        public Builder isAir(boolean isAir) {
            this.isAir = isAir;
            return this;
        }

        public Builder requiresCorrectTool(boolean requiresCorrectTool) {
            this.requiresCorrectTool = requiresCorrectTool;
            return this;
        }

        /**
         * Overrides whether the correct tool is required for client versions strictly older than
         * {@code beforeVersion} (exclusive). When multiple overrides are registered, the nearest threshold
         * newer than the queried version wins.
         */
        public Builder requiresCorrectToolBefore(ClientVersion beforeVersion, boolean requiresCorrectTool) {
            if (this.requiresCorrectToolOverrides == null) {
                this.requiresCorrectToolOverrides = new ArrayList<>();
            }
            this.requiresCorrectToolOverrides.add(new StateType.VersionedBoolean(beforeVersion, requiresCorrectTool));
            return this;
        }

        public Builder setMaterial(MaterialType materialType) {
            this.materialType = materialType;
            return this;
        }

        public Builder isShapeExceedsCube(boolean b) {
            this.isShapeExceedsCube = b;
            return this;
        }

        public Builder friction(float friction) {
            this.friction = friction;
            return this;
        }

        /**
         * Overrides the friction for client versions strictly older than {@code beforeVersion}
         * (exclusive). When multiple overrides are registered, the nearest threshold newer than the queried
         * version wins.
         */
        public Builder frictionBefore(ClientVersion beforeVersion, float friction) {
            if (this.frictionOverrides == null) {
                this.frictionOverrides = new ArrayList<>();
            }
            this.frictionOverrides.add(new StateType.VersionedFloat(beforeVersion, friction));
            return this;
        }

        public Builder speedFactor(float speedFactor) {
            this.speedFactor = speedFactor;
            return this;
        }

        /**
         * Overrides the speed factor for client versions strictly older than {@code beforeVersion}
         * (exclusive). When multiple overrides are registered, the nearest threshold newer than the queried
         * version wins.
         */
        public Builder speedFactorBefore(ClientVersion beforeVersion, float speedFactor) {
            if (this.speedFactorOverrides == null) {
                this.speedFactorOverrides = new ArrayList<>();
            }
            this.speedFactorOverrides.add(new StateType.VersionedFloat(beforeVersion, speedFactor));
            return this;
        }

        public Builder jumpFactor(float jumpFactor) {
            this.jumpFactor = jumpFactor;
            return this;
        }

        /**
         * Overrides the jump factor for client versions strictly older than {@code beforeVersion}
         * (exclusive). When multiple overrides are registered, the nearest threshold newer than the queried
         * version wins.
         */
        public Builder jumpFactorBefore(ClientVersion beforeVersion, float jumpFactor) {
            if (this.jumpFactorOverrides == null) {
                this.jumpFactorOverrides = new ArrayList<>();
            }
            this.jumpFactorOverrides.add(new StateType.VersionedFloat(beforeVersion, jumpFactor));
            return this;
        }

        public Builder pushReaction(PushReaction pushReaction) {
            this.pushReaction = Objects.requireNonNull(pushReaction, "pushReaction");
            return this;
        }

        /**
         * Overrides the piston push reaction for client versions strictly older than {@code beforeVersion}
         * (exclusive). When multiple overrides are registered, the nearest threshold newer than the queried
         * version wins.
         */
        public Builder pushReactionBefore(ClientVersion beforeVersion, PushReaction pushReaction) {
            if (this.pushReactionOverrides == null) {
                this.pushReactionOverrides = new ArrayList<>();
            }
            this.pushReactionOverrides.add(new StateType.VersionedPushReaction(beforeVersion, pushReaction));
            return this;
        }

        public StateType build() {
            StateType.VersionedFloat @Nullable [] blastOverrides = StateType.sortFloatOverrides(this.blastResistanceOverrides);
            StateType.VersionedFloat @Nullable [] hardOverrides = StateType.sortFloatOverrides(this.hardnessOverrides);
            StateType.VersionedBoolean @Nullable [] toolOverrides = StateType.sortBooleanOverrides(this.requiresCorrectToolOverrides);
            StateType.VersionedFloat @Nullable [] fricOverrides = StateType.sortFloatOverrides(this.frictionOverrides);
            StateType.VersionedFloat @Nullable [] spdOverrides = StateType.sortFloatOverrides(this.speedFactorOverrides);
            StateType.VersionedFloat @Nullable [] jmpOverrides = StateType.sortFloatOverrides(this.jumpFactorOverrides);
            StateType.VersionedPushReaction @Nullable [] prOverrides = StateType.sortPushReactionOverrides(this.pushReactionOverrides);
            return REGISTRY.define(name.getKey(), data -> new StateType(
                    data, this.blastResistance, this.hardness, this.isSolid, this.isBlocking, this.isAir,
                    this.requiresCorrectTool, this.isShapeExceedsCube, this.materialType,
                    this.friction, this.speedFactor, this.jumpFactor, this.pushReaction,
                    blastOverrides, hardOverrides, toolOverrides,
                    fricOverrides, spdOverrides, jmpOverrides, prOverrides
            ).getMapped()).getStateType();
        }
    }
}
