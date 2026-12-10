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

package com.github.retrooper.packetevents.wrapper.play.server;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

/**
 * Mojang name: ClientboundMoveEntityPacket$Rot
 */
public class WrapperPlayServerEntityRotation extends PacketWrapper<WrapperPlayServerEntityRotation> {

    private static final float ROTATION_FACTOR = 256.0F / 360.0F;

    private int entityID;
    private float yaw;
    private float pitch;
    private boolean onGround;

    public WrapperPlayServerEntityRotation(PacketSendEvent event) {
        super(event);
    }

    public WrapperPlayServerEntityRotation(int entityID, float yaw, float pitch, boolean onGround) {
        super(PacketType.Play.Server.ENTITY_ROTATION);
        this.entityID = entityID;
        this.yaw = yaw;
        this.pitch = pitch;
        this.onGround = onGround;
    }

    @Override
    public void read() {
        entityID = this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_8) ? this.readVarInt() : this.readInt();
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_3)) {
            this.onGround = this.readBoolean();
        }
        yaw = readByte() / ROTATION_FACTOR;
        pitch = readByte() / ROTATION_FACTOR;
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_8)
                && this.serverVersion.isOlderThan(ServerVersion.V_26_3)) {
            this.onGround = this.readBoolean();
        }
    }

    @Override
    public void copy(WrapperPlayServerEntityRotation wrapper) {
        entityID = wrapper.entityID;
        yaw = wrapper.yaw;
        pitch = wrapper.pitch;
        onGround = wrapper.onGround;
    }

    @Override
    public void write() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_8)) {
            writeVarInt(entityID);
        } else {
            writeInt(entityID);
        }
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_3)) {
            this.writeBoolean(this.onGround);
        }
        writeByte((int) (yaw * ROTATION_FACTOR));
        writeByte((int) (pitch * ROTATION_FACTOR));
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_8)
                && this.serverVersion.isOlderThan(ServerVersion.V_26_3)) {
            this.writeBoolean(this.onGround);
        }
    }

    public int getEntityId() {
        return entityID;
    }

    public void setEntityId(int entityID) {
        this.entityID = entityID;
    }

    public float getYaw() {
        return yaw;
    }

    public void setYaw(float yaw) {
        this.yaw = yaw;
    }

    public float getPitch() {
        return pitch;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    public boolean isOnGround() {
        return onGround;
    }

    public void setOnGround(boolean onGround) {
        this.onGround = onGround;
    }
}
