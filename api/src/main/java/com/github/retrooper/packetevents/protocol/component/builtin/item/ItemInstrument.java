/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2025 retrooper and contributors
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

package com.github.retrooper.packetevents.protocol.component.builtin.item;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.item.instrument.Instrument;
import com.github.retrooper.packetevents.protocol.item.instrument.Instruments;
import com.github.retrooper.packetevents.protocol.mapper.MaybeMappedEntity;
import com.github.retrooper.packetevents.util.Copyable;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * @versions 1.20.5+
 */
public class ItemInstrument implements Copyable<ItemInstrument> {

    private MaybeMappedEntity<Instrument> instrument;

    public ItemInstrument(Instrument instrument) {
        this(new MaybeMappedEntity<>(instrument));
    }

    /**
     * @versions 1.21.5-1.21.11
     */
    @ApiStatus.Obsolete
    public ItemInstrument(MaybeMappedEntity<Instrument> instrument) {
        this.instrument = instrument;
    }

    public static ItemInstrument read(PacketWrapper<?> wrapper) {
        if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_1)
                || wrapper.getServerVersion().isOlderThan(ServerVersion.V_1_21_5)) {
            return new ItemInstrument(Instrument.read(wrapper));
        }
        return new ItemInstrument(MaybeMappedEntity.read(wrapper, Instruments.getRegistry(), Instrument::read));
    }

    public static void write(PacketWrapper<?> wrapper, ItemInstrument instrument) {
        if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_1)
                || wrapper.getServerVersion().isOlderThan(ServerVersion.V_1_21_5)) {
            Instrument.write(wrapper, instrument.instrument.getValueOrThrow());
        } else {
            MaybeMappedEntity.write(wrapper, instrument.instrument, Instrument::write);
        }
    }

    public MaybeMappedEntity<Instrument> getInstrument() {
        return this.instrument;
    }

    public void setInstrument(MaybeMappedEntity<Instrument> instrument) {
        this.instrument = instrument;
    }

    @Override
    public @NotNull ItemInstrument copy() {
        return new ItemInstrument(this.instrument);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ItemInstrument)) return false;
        ItemInstrument that = (ItemInstrument) obj;
        return this.instrument.equals(that.instrument);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.instrument);
    }
}
