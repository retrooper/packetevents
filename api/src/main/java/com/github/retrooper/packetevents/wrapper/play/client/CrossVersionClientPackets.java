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

package com.github.retrooper.packetevents.wrapper.play.client;

import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.player.InteractionHand;
import org.jetbrains.annotations.Nullable;

import java.util.OptionalInt;

/**
 * Version-agnostic helpers for serverbound Play packets that were split or replaced across 1.21.11-26.3.
 */
public final class CrossVersionClientPackets {

    private CrossVersionClientPackets() {
    }

    /**
     * Returns whether this packet represents a client arm swing or punch
     * ({@link PacketType.Play.Client#ANIMATION} on 1.21.11-26.2, {@link PacketType.Play.Client#PUNCH} on 26.3+).
     */
    public static boolean isArmSwing(PacketTypeCommon packetType) {
        return packetType == PacketType.Play.Client.ANIMATION
                || packetType == PacketType.Play.Client.PUNCH;
    }

    /**
     * Reads the swung hand for {@link PacketType.Play.Client#ANIMATION} (1.21.11-26.2)
     * or returns {@link InteractionHand#MAIN_HAND} for {@link PacketType.Play.Client#PUNCH} (26.3+).
     * Returns {@code null} for any other packet type.
     */
    public static @Nullable InteractionHand readArmSwingHand(PacketReceiveEvent event) {
        PacketTypeCommon type = event.getPacketType();
        if (type == PacketType.Play.Client.ANIMATION) {
            return new WrapperPlayClientAnimation(event).getHand();
        }
        if (type == PacketType.Play.Client.PUNCH) {
            return InteractionHand.MAIN_HAND;
        }
        return null;
    }

    /**
     * Returns whether this packet may represent an entity attack
     * ({@link PacketType.Play.Client#ATTACK} on 26.1+, or {@link PacketType.Play.Client#INTERACT_ENTITY} on 1.21.11).
     */
    public static boolean isAttackPacketType(PacketTypeCommon packetType) {
        return packetType == PacketType.Play.Client.ATTACK
                || packetType == PacketType.Play.Client.INTERACT_ENTITY;
    }

    /**
     * Reads the attacked entity ID from {@link PacketType.Play.Client#ATTACK} (26.1+)
     * or {@link PacketType.Play.Client#INTERACT_ENTITY} with {@link WrapperPlayClientInteractEntity.InteractAction#ATTACK} (1.21.11).
     * Returns {@link OptionalInt#empty()} if the packet is not an entity attack.
     */
    public static OptionalInt readAttackEntityId(PacketReceiveEvent event) {
        PacketTypeCommon type = event.getPacketType();
        if (type == PacketType.Play.Client.ATTACK) {
            return OptionalInt.of(new WrapperPlayClientAttack(event).getEntityId());
        }
        if (type == PacketType.Play.Client.INTERACT_ENTITY) {
            WrapperPlayClientInteractEntity interact = new WrapperPlayClientInteractEntity(event);
            if (interact.getAction() == WrapperPlayClientInteractEntity.InteractAction.ATTACK) {
                return OptionalInt.of(interact.getEntityId());
            }
        }
        return OptionalInt.empty();
    }
}
