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
import com.github.retrooper.packetevents.protocol.chat.MessageSignature;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;

public class WrapperPlayServerDeleteChat extends PacketWrapper<WrapperPlayServerDeleteChat> {
    private MessageSignature.Packed messageSignature;
    private byte @Nullable [] legacySignature;

    public WrapperPlayServerDeleteChat(PacketSendEvent event) {
        super(event);
    }

    public WrapperPlayServerDeleteChat(MessageSignature.Packed messageSignature) {
        super(PacketType.Play.Server.DELETE_CHAT);
        this.messageSignature = messageSignature;
        this.legacySignature = messageSignature != null
                ? messageSignature.getFullSignature().map(MessageSignature::getBytes).orElse(null)
                : null;
    }

    public WrapperPlayServerDeleteChat(byte[] signature) {
        super(PacketType.Play.Server.DELETE_CHAT);
        this.legacySignature = signature;
        this.messageSignature = signature != null ? new MessageSignature.Packed(new MessageSignature(signature)) : null;
    }

    @Override
    public void read() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            this.messageSignature = readMessageSignaturePacked();
            this.legacySignature = this.messageSignature.getFullSignature().map(MessageSignature::getBytes).orElse(null);
        } else {
            this.legacySignature = readByteArray();
            this.messageSignature = new MessageSignature.Packed(new MessageSignature(this.legacySignature));
        }
    }

    @Override
    public void write() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            writeMessageSignaturePacked(this.messageSignature);
        } else {
            writeByteArray(this.legacySignature);
        }
    }

    @Override
    public void copy(WrapperPlayServerDeleteChat wrapper) {
        this.messageSignature = wrapper.messageSignature;
        this.legacySignature = wrapper.legacySignature;
    }

    public MessageSignature.Packed getMessageSignature() {
        return this.messageSignature;
    }

    public void setMessageSignature(MessageSignature.Packed messageSignature) {
        this.messageSignature = messageSignature;
        this.legacySignature = messageSignature != null
                ? messageSignature.getFullSignature().map(MessageSignature::getBytes).orElse(null)
                : null;
    }

    public byte @Nullable [] getSignature() {
        return this.legacySignature;
    }

    public void setSignature(byte[] signature) {
        this.legacySignature = signature;
        this.messageSignature = signature != null ? new MessageSignature.Packed(new MessageSignature(signature)) : null;
    }
}
