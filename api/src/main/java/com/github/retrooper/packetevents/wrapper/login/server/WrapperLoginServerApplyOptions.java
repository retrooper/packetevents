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

package com.github.retrooper.packetevents.wrapper.login.server;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

/**
 * Mojang name: ClientboundApplyOptionsPacket
 *
 * @versions 26.4+
 */
public class WrapperLoginServerApplyOptions extends PacketWrapper<WrapperLoginServerApplyOptions> {

    public static final byte FLAG_ENCRYPTION = 0x1;
    public static final byte FLAG_COMPRESSION = 0x2;

    private byte options;

    public WrapperLoginServerApplyOptions(PacketSendEvent event) {
        super(event);
    }

    public WrapperLoginServerApplyOptions(byte options) {
        super(PacketType.Login.Server.APPLY_OPTIONS);
        this.options = options;
    }

    @Override
    public void read() {
        this.options = this.readByte();
    }

    @Override
    public void write() {
        this.writeByte(this.options);
    }

    @Override
    public void copy(WrapperLoginServerApplyOptions wrapper) {
        this.options = wrapper.options;
    }

    public byte getOptions() {
        return this.options;
    }

    public void setOptions(byte options) {
        this.options = options;
    }

    public boolean isEncryptionEnabled() {
        return (this.options & FLAG_ENCRYPTION) != 0;
    }

    public boolean isCompressionEnabled() {
        return (this.options & FLAG_COMPRESSION) != 0;
    }
}
