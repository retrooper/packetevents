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

package com.github.retrooper.packetevents.protocol.item.dispense;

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
public final class DispenseBehaviors {

    private static final Map<ResourceLocation, NBT> BEHAVIOR_DATA;

    static {
        BEHAVIOR_DATA = new HashMap<>();
        try (SequentialNBTReader.Compound dataTag = MappingHelper.decompress("mappings/data/dispense_behavior")) {
            dataTag.skipOne(); // skip version
            for (Map.Entry<String, NBT> entry : (SequentialNBTReader.Compound) dataTag.next().getValue()) {
                BEHAVIOR_DATA.put(new ResourceLocation(entry.getKey()), ((SequentialNBTReader.List) entry.getValue()).readFully());
            }
        } catch (IOException exception) {
            throw new RuntimeException("Error while reading dispense behavior data", exception);
        }
    }

    private static final VersionedRegistry<DispenseBehaviorEntry> REGISTRY = new VersionedRegistry<>("dispense_behavior");

    private DispenseBehaviors() {
    }

    @ApiStatus.Internal
    public static DispenseBehaviorEntry define(String name) {
        PacketWrapper<?> wrapper = PacketWrapper.createDummyWrapper(ClientVersion.getLatest());
        return REGISTRY.define(name, data -> {
            NBT dataTag = BEHAVIOR_DATA.get(data.getName());
            if (dataTag == null) {
                throw new IllegalArgumentException("Can't define dispense behavior " + data.getName() + ", no data found");
            }
            return DispenseBehaviorEntry.DIRECT_CODEC.decode(dataTag, wrapper).copy(data);
        });
    }

    public static VersionedRegistry<DispenseBehaviorEntry> getRegistry() {
        return REGISTRY;
    }

    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry ARMOR_STAND = define("armor_stand");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry BOAT = define("boat");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry BONE_MEAL = define("bone_meal");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry BRUSH = define("brush");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry CARVED_PUMPKIN = define("carved_pumpkin");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry CHEST = define("chest");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry DEFAULT = define("default");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry DEFAULT_PROJECTILE = define("default_projectile");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry DROPPER = define("dropper");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry EMPTY_BUCKET = define("empty_bucket");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry EQUIPMENT = define("equipment");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry FILLED_BUCKET = define("filled_bucket");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry FIRE_CHARGE = define("fire_charge");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry FIREWORK_ROCKET = define("firework_rocket");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry FLINT_AND_STEEL = define("flint_and_steel");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry GLASS_BOTTLE = define("glass_bottle");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry GLOWSTONE = define("glowstone");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry HONEYCOMB = define("honeycomb");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry MINECART = define("minecart");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry POTION = define("potion");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry SHEARS = define("shears");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry SHULKER_BOX = define("shulker_box");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry SPAWN_EGG = define("spawn_egg");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry THROWN_POTION = define("thrown_potion");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry TNT = define("tnt");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry WIND_CHARGE = define("wind_charge");
    /**
     * @versions 26.4+
     */
    public static final DispenseBehaviorEntry WITHER_SKELETON_SKULL = define("wither_skeleton_skull");

    static {
        BEHAVIOR_DATA.clear();
        REGISTRY.unloadMappings();
    }
}
