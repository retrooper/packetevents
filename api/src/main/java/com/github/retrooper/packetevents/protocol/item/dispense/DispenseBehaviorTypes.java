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

import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtMapCodec;
import com.github.retrooper.packetevents.util.mappings.VersionedRegistry;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

/**
 * @versions 26.4+
 */
@NullMarked
public final class DispenseBehaviorTypes {

    private static final VersionedRegistry<DispenseBehaviorType<?>> REGISTRY = new VersionedRegistry<>("dispense_behavior_type");

    private DispenseBehaviorTypes() {
    }

    @ApiStatus.Internal
    public static <T extends DispenseBehavior> DispenseBehaviorType<T> define(String name, NbtMapCodec<T> codec) {
        return REGISTRY.define(name, data -> new StaticDispenseBehaviorType<>(data, codec));
    }

    private static DispenseBehaviorType<UnitDispenseBehavior> defineUnit(String name) {
        return define(name, new NbtMapCodec<UnitDispenseBehavior>() {
            @Override
            public UnitDispenseBehavior decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
                DispenseBehaviorType<?> type = tag.getOrThrow("type", DispenseBehaviorType.CODEC, wrapper);
                return new UnitDispenseBehavior(type);
            }

            @Override
            public void encode(NBTCompound tag, PacketWrapper<?> wrapper, UnitDispenseBehavior value) throws NbtCodecException {
                // NO-OP
            }
        });
    }

    public static VersionedRegistry<DispenseBehaviorType<?>> getRegistry() {
        return REGISTRY;
    }

    public static final DispenseBehaviorType<?> BRUSH_ARMADILLO = defineUnit("brush_armadillo");
    public static final DispenseBehaviorType<?> CHARGE_RESPAWN_ANCHOR = defineUnit("charge_respawn_anchor");
    public static final DispenseBehaviorType<?> CONVERT_TO_MUD = defineUnit("convert_to_mud");
    public static final DispenseBehaviorType<?> DROP_ITEM = defineUnit("drop_item");
    public static final DispenseBehaviorType<?> EMPTY_BUCKET = defineUnit("empty_bucket");
    public static final DispenseBehaviorType<?> EQUIP = defineUnit("equip");
    public static final DispenseBehaviorType<?> EQUIP_CHEST = defineUnit("equip_chest");
    public static final DispenseBehaviorType<?> EQUIP_SULFUR_CUBE = defineUnit("equip_sulfur_cube");
    public static final DispenseBehaviorType<?> FILL_BOTTLE = defineUnit("fill_bottle");
    public static final DispenseBehaviorType<?> FILL_BUCKET = defineUnit("fill_bucket");
    public static final DispenseBehaviorType<?> GROW_PLANT = defineUnit("grow_plant");
    public static final DispenseBehaviorType<?> IGNITE = defineUnit("ignite");
    public static final DispenseBehaviorType<?> INSERT_INTO_CONTAINER = defineUnit("insert_into_container");
    public static final DispenseBehaviorType<?> PLACE_ARMOR_STAND = defineUnit("place_armor_stand");
    public static final DispenseBehaviorType<?> PLACE_BOAT = defineUnit("place_boat");
    public static final DispenseBehaviorType<?> PLACE_MINECART = defineUnit("place_minecart");
    public static final DispenseBehaviorType<?> PLACE_BLOCK = defineUnit("place_block");
    public static final DispenseBehaviorType<?> SHEAR = defineUnit("shear");
    public static final DispenseBehaviorType<ShootProjectileDispenseBehavior> SHOOT_PROJECTILE =
            define("shoot_projectile", ShootProjectileDispenseBehavior.MAP_CODEC);
    public static final DispenseBehaviorType<?> SPAWN_GOLEM_FROM_CARVED_PUMPKIN = defineUnit("spawn_golem_from_carved_pumpkin");
    public static final DispenseBehaviorType<?> SPAWN_MOB = defineUnit("spawn_mob");
    public static final DispenseBehaviorType<?> SPAWN_TNT = defineUnit("spawn_tnt");
    public static final DispenseBehaviorType<?> SPAWN_WITHER_FROM_WITHER_SKELETON_SKULL = defineUnit("spawn_wither_from_wither_skeleton_skull");
    public static final DispenseBehaviorType<TransformBlockDispenseBehavior> TRANSFORM_BLOCK =
            define("transform_block", TransformBlockDispenseBehavior.MAP_CODEC);

    static {
        REGISTRY.unloadMappings();
    }
}
