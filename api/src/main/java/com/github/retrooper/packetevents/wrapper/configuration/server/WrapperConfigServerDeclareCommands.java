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

package com.github.retrooper.packetevents.wrapper.configuration.server;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.chat.Node;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

import java.util.List;

/**
 * Mojang name: ClientboundCommandsPacket
 *
 * @versions 26.4+
 */
public class WrapperConfigServerDeclareCommands extends PacketWrapper<WrapperConfigServerDeclareCommands> {

    private List<Node> nodes;
    private int rootIndex;

    public WrapperConfigServerDeclareCommands(PacketSendEvent event) {
        super(event);
    }

    public WrapperConfigServerDeclareCommands(List<Node> nodes, int rootIndex) {
        super(PacketType.Configuration.Server.DECLARE_COMMANDS);
        this.nodes = nodes;
        this.rootIndex = rootIndex;
    }

    @Override
    public void read() {
        this.nodes = this.readList(PacketWrapper::readNode);
        this.rootIndex = this.readVarInt();
    }

    @Override
    public void write() {
        this.writeList(this.nodes, PacketWrapper::writeNode);
        this.writeVarInt(this.rootIndex);
    }

    @Override
    public void copy(WrapperConfigServerDeclareCommands wrapper) {
        this.nodes = wrapper.nodes;
        this.rootIndex = wrapper.rootIndex;
    }

    public List<Node> getNodes() {
        return this.nodes;
    }

    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }

    public int getRootIndex() {
        return this.rootIndex;
    }

    public void setRootIndex(int rootIndex) {
        this.rootIndex = rootIndex;
    }
}
