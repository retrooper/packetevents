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

import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.serializer.SequentialNBTReader;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.util.mappings.MappingHelper;
import com.github.retrooper.packetevents.util.mappings.VersionedRegistry;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @versions 26.4+
 */
@NullMarked
public final class BlockSoundSets {

    private static final Map<ResourceLocation, NBT> SOUND_SET_DATA;

    static {
        SOUND_SET_DATA = new HashMap<>();
        try (SequentialNBTReader.Compound dataTag = MappingHelper.decompress("mappings/data/block_sound_set")) {
            dataTag.skipOne(); // skip version
            for (Map.Entry<String, NBT> entry : (SequentialNBTReader.Compound) dataTag.next().getValue()) {
                SOUND_SET_DATA.put(new ResourceLocation(entry.getKey()), ((SequentialNBTReader.Compound) entry.getValue()).readFully());
            }
        } catch (IOException exception) {
            throw new RuntimeException("Error while reading block sound set data", exception);
        }
    }

    private static final VersionedRegistry<BlockSoundSet> REGISTRY = new VersionedRegistry<>("block_sound_set");

    private BlockSoundSets() {
    }

    @ApiStatus.Internal
    public static BlockSoundSet define(String name) {
        PacketWrapper<?> wrapper = PacketWrapper.createDummyWrapper(ClientVersion.getLatest());
        return REGISTRY.define(name, data -> {
            NBT dataTag = SOUND_SET_DATA.get(data.getName());
            if (dataTag == null) {
                throw new IllegalArgumentException("Can't define block sound set " + data.getName() + ", no data found");
            }
            return BlockSoundSet.DIRECT_CODEC.decode(dataTag, wrapper).copy(data);
        });
    }

    public static VersionedRegistry<BlockSoundSet> getRegistry() {
        return REGISTRY;
    }

    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet AMETHYST_BLOCK = define("amethyst_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet AMETHYST_CLUSTER = define("amethyst_cluster");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ANCIENT_DEBRIS = define("ancient_debris");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ANVIL = define("anvil");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet AZALEA = define("azalea");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet AZALEA_LEAVES = define("azalea_leaves");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BAMBOO = define("bamboo");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BAMBOO_SAPLING = define("bamboo_sapling");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BAMBOO_WOOD = define("bamboo_wood");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BAMBOO_WOOD_HANGING_SIGN = define("bamboo_wood_hanging_sign");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BASALT = define("basalt");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BIG_DRIPLEAF = define("big_dripleaf");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BLUE_ICE = define("blue_ice");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BONE_BLOCK = define("bone_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet BRITTLE_ICE = define("brittle_ice");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CACTUS_FLOWER = define("cactus_flower");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CALCITE = define("calcite");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CANDLE = define("candle");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CAVE_VINES = define("cave_vines");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHAIN = define("chain");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHERRY_LEAVES = define("cherry_leaves");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHERRY_SAPLING = define("cherry_sapling");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHERRY_WOOD = define("cherry_wood");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHERRY_WOOD_HANGING_SIGN = define("cherry_wood_hanging_sign");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHISELED_BOOKSHELF = define("chiseled_bookshelf");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CHISELED_SOULSHALE = define("chiseled_soulshale");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CINNABAR = define("cinnabar");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet COBWEB = define("cobweb");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet COPPER = define("copper");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet COPPER_BULB = define("copper_bulb");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet COPPER_GOLEM_STATUE = define("copper_golem_statue");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet COPPER_GRATE = define("copper_grate");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CORAL_BLOCK = define("coral_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CREAKING_HEART = define("creaking_heart");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet CROP = define("crop");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DECORATED_POT = define("decorated_pot");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DECORATED_POT_CRACKED = define("decorated_pot_cracked");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DEEPSLATE = define("deepslate");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DEEPSLATE_BRICKS = define("deepslate_bricks");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DEEPSLATE_TILES = define("deepslate_tiles");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DRIED_GHAST = define("dried_ghast");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet DRIPSTONE_BLOCK = define("dripstone_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet FIRE = define("fire");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet FLOWERING_AZALEA = define("flowering_azalea");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet FROGLIGHT = define("froglight");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet FROGSPAWN = define("frogspawn");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet FROSTED_ICE = define("frosted_ice");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet FUNGUS = define("fungus");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet GILDED_BLACKSTONE = define("gilded_blackstone");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet GLASS = define("glass");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet GLOW_LICHEN = define("glow_lichen");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet GRASS = define("grass");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet GRAVEL = define("gravel");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet HANGING_ROOTS = define("hanging_roots");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet HANGING_SIGN = define("hanging_sign");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet HARD_CROP = define("hard_crop");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet HEAVY_CORE = define("heavy_core");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet HONEY_BLOCK = define("honey_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ICE = define("ice");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ICE_CRYSTAL = define("ice_crystal");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ICICLE = define("icicle");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet IRON = define("iron");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet LADDER = define("ladder");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet LANTERN = define("lantern");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet LARGE_AMETHYST_BUD = define("large_amethyst_bud");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet LEAF_LITTER = define("leaf_litter");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet LILY_PAD = define("lily_pad");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet LODESTONE = define("lodestone");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MANGROVE_ROOTS = define("mangrove_roots");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MEDIUM_AMETHYST_BUD = define("medium_amethyst_bud");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet METAL = define("metal");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MOSS = define("moss");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MOSS_CARPET = define("moss_carpet");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MUD = define("mud");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MUD_BRICKS = define("mud_bricks");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet MUDDY_MANGROVE_ROOTS = define("muddy_mangrove_roots");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_BRICKS = define("nether_bricks");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_GOLD_ORE = define("nether_gold_ore");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_ORE = define("nether_ore");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_SPROUTS = define("nether_sprouts");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_WART = define("nether_wart");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_WOOD = define("nether_wood");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHER_WOOD_HANGING_SIGN = define("nether_wood_hanging_sign");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHERITE_BLOCK = define("netherite_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NETHERRACK = define("netherrack");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet NYLIUM = define("nylium");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet PACKED_ICE = define("packed_ice");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet PACKED_MUD = define("packed_mud");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet PINK_PETALS = define("pink_petals");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet POINTED_DRIPSTONE = define("pointed_dripstone");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet POLISHED_DEEPSLATE = define("polished_deepslate");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet POLISHED_TUFF = define("polished_tuff");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet POPLAR_LEAVES = define("poplar_leaves");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet POTENT_SULFUR = define("potent_sulfur");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet POWDER_SNOW = define("powder_snow");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet RED_SHRUB = define("red_shrub");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet RESIN = define("resin");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet RESIN_BRICKS = define("resin_bricks");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ROOTED_DIRT = define("rooted_dirt");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet ROOTS = define("roots");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SAND = define("sand");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SCAFFOLDING = define("scaffolding");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SCULK = define("sculk");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SCULK_CATALYST = define("sculk_catalyst");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SCULK_SENSOR = define("sculk_sensor");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SCULK_SHRIEKER = define("sculk_shrieker");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SCULK_VEIN = define("sculk_vein");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SHELF = define("shelf");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SHELF_MUSHROOM = define("shelf_mushroom");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SHROOMLIGHT = define("shroomlight");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SLIME_BLOCK = define("slime_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SMALL_AMETHYST_BUD = define("small_amethyst_bud");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SMALL_DRIPLEAF = define("small_dripleaf");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SNOW = define("snow");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SOUL_SAND = define("soul_sand");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SOUL_SOIL = define("soul_soil");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SPAWNER = define("spawner");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SPONGE = define("sponge");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SPORE_BLOSSOM = define("spore_blossom");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet STEM = define("stem");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet STONE = define("stone");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet STRAW_BED = define("straw_bed");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SULFUR = define("sulfur");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SULFUR_SPIKE = define("sulfur_spike");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SUSPICIOUS_GRAVEL = define("suspicious_gravel");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SUSPICIOUS_SAND = define("suspicious_sand");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet SWEET_BERRY_BUSH = define("sweet_berry_bush");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet TRIAL_SPAWNER = define("trial_spawner");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet TUFF = define("tuff");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet TUFF_BRICKS = define("tuff_bricks");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet VAULT = define("vault");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet VINE = define("vine");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet WART_BLOCK = define("wart_block");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet WEEPING_VINES = define("weeping_vines");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet WET_GRASS = define("wet_grass");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet WET_SPONGE = define("wet_sponge");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet WOOD = define("wood");
    /**
     * @versions 26.4+
     */
    public static final BlockSoundSet WOOL = define("wool");

    static {
        SOUND_SET_DATA.clear();
        REGISTRY.unloadMappings();
    }
}
