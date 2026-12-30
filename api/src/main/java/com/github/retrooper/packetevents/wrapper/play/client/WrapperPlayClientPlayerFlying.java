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
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.world.Location;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

public class WrapperPlayClientPlayerFlying extends PacketWrapper<WrapperPlayClientPlayerFlying> {
    @SuppressWarnings("PointlessBitwiseExpression")
    private static final byte ON_GROUND_FLAG = 1 << 0;
    private static final byte HORIZONTAL_COLLISION_FLAG = 1 << 1;
    private boolean positionChanged;
    private boolean rotationChanged;
    private Location location;
    private byte flags;
    private boolean rawFlags;

    public WrapperPlayClientPlayerFlying(PacketReceiveEvent event) {
        super(event, false);
        positionChanged = event.getPacketType() == PacketType.Play.Client.PLAYER_POSITION ||
                event.getPacketType() == PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION;
        rotationChanged = event.getPacketType() == PacketType.Play.Client.PLAYER_ROTATION ||
                event.getPacketType() == PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION;
        readEvent(event);
    }

    public WrapperPlayClientPlayerFlying(boolean positionChanged, boolean rotationChanged, boolean onGround, Location location) {
        this(positionChanged, rotationChanged, onGround, false, location);
    }

    public WrapperPlayClientPlayerFlying(boolean positionChanged, boolean rotationChanged, boolean onGround, boolean horizontalCollision, Location location) {
        super((positionChanged && rotationChanged) ? PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION :
                (positionChanged ? PacketType.Play.Client.PLAYER_POSITION : rotationChanged ? PacketType.Play.Client.PLAYER_ROTATION
                        : PacketType.Play.Client.PLAYER_FLYING));
        this.positionChanged = positionChanged;
        this.rotationChanged = rotationChanged;
        this.flags = (byte) ((onGround ? ON_GROUND_FLAG : 0) | (horizontalCollision ? HORIZONTAL_COLLISION_FLAG : 0));
        this.rawFlags = false;
        this.location = location;
    }

    public static boolean isFlying(PacketTypeCommon type) {
        return type == PacketType.Play.Client.PLAYER_FLYING
                || type == PacketType.Play.Client.PLAYER_POSITION
                || type == PacketType.Play.Client.PLAYER_ROTATION
                || type == PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION;
    }

    @Override
    public void read() {
        Vector3d position = new Vector3d();
        float yaw = 0.0f;
        float pitch = 0.0f;
        if (positionChanged) {
            double x = readDouble();
            double y = readDouble();
            if (this.serverVersion.isOlderThanOrEquals(ServerVersion.V_1_7_10)) {
                //Can be ignored, cause stance = (y + 1.62)
                double stance = readDouble();
            }
            double z = readDouble();
            position = new Vector3d(x, y, z);
        }
        if (rotationChanged) {
            yaw = readFloat();
            pitch = readFloat();
        }
        location = new Location(position, yaw, pitch);
        this.flags = this.readByte();
        this.rawFlags = true;
    }

    @Override
    public void write() {
        if (positionChanged) {
            writeDouble(location.getPosition().getX());
            writeDouble(location.getPosition().getY());
            if (this.serverVersion.isOlderThanOrEquals(ServerVersion.V_1_7_10)) {
                // stance = y + 1.62; vanilla sends x, y (feet), stance, z
                writeDouble(location.getPosition().getY() + 1.62);
            }
            writeDouble(location.getPosition().getZ());
        }
        if (rotationChanged) {
            writeFloat(location.getYaw());
            writeFloat(location.getPitch());
        }
        if (this.rawFlags || this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2)) {
            writeByte(this.flags);
        } else {
            writeBoolean(getFlag(ON_GROUND_FLAG));
        }
    }

    @Override
    public void copy(WrapperPlayClientPlayerFlying wrapper) {
        positionChanged = wrapper.positionChanged;
        rotationChanged = wrapper.rotationChanged;
        location = wrapper.location;
        flags = wrapper.flags;
        rawFlags = wrapper.rawFlags;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public boolean hasPositionChanged() {
        return positionChanged;
    }

    public void setPositionChanged(boolean positionChanged) {
        this.positionChanged = positionChanged;
    }

    public boolean hasRotationChanged() {
        return rotationChanged;
    }

    public void setRotationChanged(boolean rotationChanged) {
        this.rotationChanged = rotationChanged;
    }

    public boolean isOnGround() {
        if (!this.rawFlags || this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2)) {
            return getFlag(ON_GROUND_FLAG);
        } else {
            return flags != 0;
        }
    }

    public void setOnGround(boolean onGround) {
        if (!this.rawFlags || this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2)) {
            setFlag(ON_GROUND_FLAG, onGround);
        } else {
            flags = (byte) (onGround ? 1 : 0);
        }
    }

    public boolean isHorizontalCollision() {
        return this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2) && getFlag(HORIZONTAL_COLLISION_FLAG);
    }

    public void setHorizontalCollision(boolean horizontalCollision) {
        if (!this.rawFlags || this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2)) {
            setFlag(HORIZONTAL_COLLISION_FLAG, horizontalCollision);
        }
    }

    public byte getFlags() {
        if (!this.rawFlags && this.serverVersion.isOlderThan(ServerVersion.V_1_21_2)) {
            return getFlag(ON_GROUND_FLAG) ? ON_GROUND_FLAG : 0;
        }
        return flags;
    }

    public void setFlags(byte flags) {
        this.flags = flags;
        this.rawFlags = true;
    }

    private boolean getFlag(byte mask) {
        return (this.flags & mask) == mask;
    }

    private void setFlag(byte mask, boolean value) {
        if (value) {
            this.flags |= mask;
        } else {
            this.flags &= (byte) ~mask;
        }
    }
}
