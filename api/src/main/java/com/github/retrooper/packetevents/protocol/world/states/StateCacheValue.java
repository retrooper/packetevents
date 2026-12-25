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

package com.github.retrooper.packetevents.protocol.world.states;

import com.github.retrooper.packetevents.protocol.world.states.type.StateValue;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collections;
import java.util.Locale;
import java.util.Map;

@ApiStatus.Internal
final class StateCacheValue {

    public static final StateCacheValue EMPTY = new StateCacheValue(Collections.emptyMap(), "");

    private final Map<StateValue, Object> map;
    private String string;

    StateCacheValue(Map<StateValue, Object> map) {
        this(map, null);
    }

    StateCacheValue(Map<StateValue, Object> map, String string) {
        this.map = map;
        this.string = string;
    }

    public Map<StateValue, Object> getData() {
        return this.map;
    }

    public String getString() {
        if (this.string == null) {
            if (this.map.isEmpty()) {
                this.string = "";
            } else {
                StringBuilder builder = new StringBuilder(Math.max(16, this.map.size() * 16)).append('[');
                if (this.map instanceof StateDataMap) {
                    Object[] entries = ((StateDataMap) this.map).getRaw();
                    for (int i = 0; i < entries.length; i += 2) {
                        if (i != 0) {
                            builder.append(',');
                        }
                        builder
                                .append(((StateValue) entries[i]).getName())
                                .append('=')
                                // this is technically incorrect as block property values are case-sensitive, but it
                                // doesn't matter for this use case as we do String#toUpperCase while reading anyway;
                                // the current block state property system is already enough of a mess
                                .append(String.valueOf(entries[i + 1]).toLowerCase(Locale.ROOT));
                    }
                } else {
                    for (Map.Entry<StateValue, Object> entry : this.map.entrySet()) {
                        if (builder.length() != 1) {
                            builder.append(',');
                        }
                        builder
                                .append(entry.getKey().getName())
                                .append('=')
                                .append(String.valueOf(entry.getValue()).toLowerCase(Locale.ROOT));
                    }
                }
                this.string = builder.append(']').toString();
            }
        }
        return this.string;
    }
}
