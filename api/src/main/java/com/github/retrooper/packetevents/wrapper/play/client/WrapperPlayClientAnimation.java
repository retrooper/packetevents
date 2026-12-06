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

package com.github.retrooper.packetevents.wrapper.play.client;

import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.InteractionHand;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;

/**
 * Mojang name: ServerboundSwingPacket
 * <p>
 * This packet is sent when the client swings their arm.
 * <p>
 * Replaced by ServerboundPunchPacket in 26.3.
 *
 * @versions -26.2
 */
@ApiStatus.Obsolete
public class WrapperPlayClientAnimation extends PacketWrapper<WrapperPlayClientAnimation> {

    private InteractionHand interactionHand;

    public WrapperPlayClientAnimation(PacketReceiveEvent event) {
        super(event);
    }

    public WrapperPlayClientAnimation(InteractionHand interactionHand) {
        super(PacketType.Play.Client.ANIMATION);
        this.interactionHand = interactionHand;
    }

    @Override
    public void read() {
        this.interactionHand = InteractionHand.getById(readVarInt());
    }

    @Override
    public void copy(WrapperPlayClientAnimation wrapper) {
        this.interactionHand = wrapper.interactionHand;
    }

    @Override
    public void write() {
        writeVarInt(interactionHand.getId());
    }

    /**
     * Hand used for the animation.
     *
     * @return Hand
     */
    public InteractionHand getHand() {
        return interactionHand;
    }

    /**
     * Modify the hand used for the animation.
     *
     * @param interactionHand Hand used for the animation
     */
    public void setHand(InteractionHand interactionHand) {
        this.interactionHand = interactionHand;
    }
}
