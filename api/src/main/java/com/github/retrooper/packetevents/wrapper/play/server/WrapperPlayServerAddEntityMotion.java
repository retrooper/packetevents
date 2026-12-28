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

package com.github.retrooper.packetevents.wrapper.play.server;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.util.LpVector3d;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

/**
 * Mojang name: ClientboundAddEntityMotionPacket
 *
 * @versions 26.4+
 */
public class WrapperPlayServerAddEntityMotion extends PacketWrapper<WrapperPlayServerAddEntityMotion> {

    private int entityId;
    private Vector3d impulse;

    public WrapperPlayServerAddEntityMotion(PacketSendEvent event) {
        super(event);
    }

    public WrapperPlayServerAddEntityMotion(int entityId, Vector3d impulse) {
        super(PacketType.Play.Server.ADD_ENTITY_MOTION);
        this.entityId = entityId;
        this.impulse = impulse;
    }

    @Override
    public void read() {
        this.entityId = this.readVarInt();
        this.impulse = LpVector3d.read(this);
    }

    @Override
    public void write() {
        this.writeVarInt(this.entityId);
        LpVector3d.write(this, this.impulse);
    }

    @Override
    public void copy(WrapperPlayServerAddEntityMotion wrapper) {
        this.entityId = wrapper.entityId;
        this.impulse = wrapper.impulse;
    }

    public int getEntityId() {
        return this.entityId;
    }

    public void setEntityId(int entityId) {
        this.entityId = entityId;
    }

    public Vector3d getImpulse() {
        return this.impulse;
    }

    public void setImpulse(Vector3d impulse) {
        this.impulse = impulse;
    }
}
