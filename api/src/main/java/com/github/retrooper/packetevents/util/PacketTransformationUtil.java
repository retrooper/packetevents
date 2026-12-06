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

package com.github.retrooper.packetevents.util;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.component.builtin.item.ItemSwingAnimation;
import com.github.retrooper.packetevents.protocol.player.InteractionHand;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityAnimation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityAnimation.EntityAnimationType;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetCursorItem;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetPlayerInventory;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetSlot;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSwingAnimation;

public class PacketTransformationUtil {
    public static PacketWrapper<?>[] transform(PacketWrapper<?> wrapper) {
        if (wrapper instanceof WrapperPlayServerSetSlot) {
            WrapperPlayServerSetSlot setSlot = (WrapperPlayServerSetSlot) wrapper;
            if (setSlot.getSlot() == -1) {
                wrapper = new WrapperPlayServerSetCursorItem(setSlot.getItem());
            } else if (setSlot.getWindowId() == -2) {
                wrapper = new WrapperPlayServerSetPlayerInventory(setSlot.getSlot(), setSlot.getItem());
            }
        } else if (wrapper instanceof WrapperPlayServerEntityAnimation) {
            WrapperPlayServerEntityAnimation anim = (WrapperPlayServerEntityAnimation) wrapper;
            if (anim.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_3)) {
                EntityAnimationType type = anim.getType();
                if (type == EntityAnimationType.SWING_MAIN_ARM || type == EntityAnimationType.SWING_OFF_HAND) {
                    InteractionHand hand = type == EntityAnimationType.SWING_OFF_HAND
                            ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                    WrapperPlayServerSwingAnimation swing = new WrapperPlayServerSwingAnimation(
                            anim.getEntityId(), hand, ItemSwingAnimation.DEFAULT);
                    swing.setServerVersion(anim.getServerVersion());
                    wrapper = swing;
                }
            }
        } else if (wrapper instanceof WrapperPlayServerSwingAnimation) {
            WrapperPlayServerSwingAnimation swing = (WrapperPlayServerSwingAnimation) wrapper;
            if (swing.getServerVersion().isOlderThan(ServerVersion.V_26_3)) {
                EntityAnimationType type = swing.getHand() == InteractionHand.OFF_HAND
                        ? EntityAnimationType.SWING_OFF_HAND : EntityAnimationType.SWING_MAIN_ARM;
                WrapperPlayServerEntityAnimation anim = new WrapperPlayServerEntityAnimation(swing.getEntityId(), type);
                anim.setServerVersion(swing.getServerVersion());
                wrapper = anim;
            }
        }
        return new PacketWrapper<?>[]{wrapper};
    }
}
