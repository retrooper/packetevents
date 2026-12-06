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
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerTags;

import java.util.List;
import java.util.Map;

/**
 * Mojang name: ClientboundUpdateTagsPacket
 */
public class WrapperConfigServerUpdateTags extends PacketWrapper<WrapperConfigServerUpdateTags> {

    private Map<ResourceLocation, List<WrapperPlayServerTags.Tag>> tags;

    public WrapperConfigServerUpdateTags(PacketSendEvent event) {
        super(event);
    }

    public WrapperConfigServerUpdateTags(Map<ResourceLocation, List<WrapperPlayServerTags.Tag>> tags) {
        super(PacketType.Configuration.Server.UPDATE_TAGS);
        this.tags = tags;
    }

    @Override
    public void read() {
        this.tags = this.readMap(
                PacketWrapper::readIdentifier,
                ew -> ew.readList(WrapperPlayServerTags.Tag::read));
    }

    @Override
    public void write() {
        this.writeMap(this.tags,
                PacketWrapper::writeIdentifier,
                (ew, tagList) -> ew.writeList(tagList, WrapperPlayServerTags.Tag::write));
    }

    @Override
    public void copy(WrapperConfigServerUpdateTags wrapper) {
        this.tags = wrapper.tags;
    }

    public Map<ResourceLocation, List<WrapperPlayServerTags.Tag>> getTagMap() {
        return this.tags;
    }

    public void setTagMap(Map<ResourceLocation, List<WrapperPlayServerTags.Tag>> tags) {
        this.tags = tags;
    }
}
