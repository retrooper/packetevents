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
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.world.states.WrappedBlockState;
import com.github.retrooper.packetevents.util.Vector3i;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;

public class WrapperPlayServerBlockChange extends PacketWrapper<WrapperPlayServerBlockChange> {
    private Vector3i blockPosition;
    private int blockID;
    private @Nullable WrappedBlockState blockState;

    public WrapperPlayServerBlockChange(PacketSendEvent event) {
        super(event);
    }

    public WrapperPlayServerBlockChange(Vector3i blockPosition, WrappedBlockState state) {
        this(blockPosition, state.getGlobalId());
        this.blockState = state;
    }

    public WrapperPlayServerBlockChange(Vector3i blockPosition, int blockID) {
        super(PacketType.Play.Server.BLOCK_CHANGE);
        this.blockPosition = blockPosition;
        this.blockID = blockID;
    }

    @Override
    public void read() {
        blockPosition = readBlockPosition();
        blockID = readVarInt();
        blockState = null;
    }

    @Override
    public void write() {
        writeBlockPosition(blockPosition);
        int idToWrite = blockID;
        if (blockState != null) {
            int resolved = blockState.getGlobalId(serverVersion.toClientVersion());
            if (resolved != -1) {
                idToWrite = resolved;
            }
        }
        writeVarInt(idToWrite);
    }

    @Override
    public void copy(WrapperPlayServerBlockChange wrapper) {
        blockPosition = wrapper.blockPosition;
        blockID = wrapper.blockID;
        blockState = wrapper.blockState;
    }

    public Vector3i getBlockPosition() {
        return blockPosition;
    }

    public void setBlockPosition(Vector3i blockPosition) {
        this.blockPosition = blockPosition;
    }

    public int getBlockId() {
        return blockID;
    }

    public void setBlockID(int blockID) {
        this.blockID = blockID;
        this.blockState = null;
    }

    public WrappedBlockState getBlockState() {
        if (blockState != null) {
            return blockState;
        }
        return WrappedBlockState.getByGlobalId(serverVersion.toClientVersion(), blockID);
    }

    public void setBlockState(WrappedBlockState blockState) {
        this.blockID = blockState.getGlobalId();
        this.blockState = blockState;
    }
}
