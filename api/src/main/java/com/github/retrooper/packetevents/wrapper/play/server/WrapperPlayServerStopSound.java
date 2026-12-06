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
import com.github.retrooper.packetevents.protocol.sound.SoundCategory;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;

/**
 * Mojang name: ClientboundStopSoundPacket
 */
public class WrapperPlayServerStopSound extends PacketWrapper<WrapperPlayServerStopSound> {

    private static final int HAS_SOURCE = 1;
    private static final int HAS_SOUND = 2;

    private @Nullable SoundCategory source;
    private @Nullable ResourceLocation soundName;

    public WrapperPlayServerStopSound(PacketSendEvent event) {
        super(event);
    }

    public WrapperPlayServerStopSound(@Nullable SoundCategory source, @Nullable ResourceLocation soundName) {
        super(PacketType.Play.Server.STOP_SOUND);
        this.source = source;
        this.soundName = soundName;
    }

    @Override
    public void read() {
        int flags = this.readByte();
        this.source = (flags & HAS_SOURCE) != 0 ? this.readEnum(SoundCategory.values()) : null;
        this.soundName = (flags & HAS_SOUND) != 0 ? this.readIdentifier() : null;
    }

    @Override
    public void write() {
        if (this.source != null) {
            if (this.soundName != null) {
                this.writeByte(HAS_SOURCE | HAS_SOUND);
                this.writeEnum(this.source);
                this.writeIdentifier(this.soundName);
            } else {
                this.writeByte(HAS_SOURCE);
                this.writeEnum(this.source);
            }
        } else if (this.soundName != null) {
            this.writeByte(HAS_SOUND);
            this.writeIdentifier(this.soundName);
        } else {
            this.writeByte(0);
        }
    }

    @Override
    public void copy(WrapperPlayServerStopSound wrapper) {
        this.source = wrapper.source;
        this.soundName = wrapper.soundName;
    }

    public @Nullable SoundCategory getSource() {
        return this.source;
    }

    public void setSource(@Nullable SoundCategory source) {
        this.source = source;
    }

    public @Nullable ResourceLocation getSoundName() {
        return this.soundName;
    }

    public void setSoundName(@Nullable ResourceLocation soundName) {
        this.soundName = soundName;
    }
}
