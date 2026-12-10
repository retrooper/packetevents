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
import org.jspecify.annotations.NonNull;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;

@ApiStatus.Internal
final class StateDataMap extends AbstractMap<StateValue, Object> {

    private final Object[] entries; // interleaved [k0, v0, k1, v1, ...]
    private final int hashCode;

    StateDataMap(Map<StateValue, Object> source) {
        int n = source.size();
        Object[] arr = new Object[n << 1];
        int i = 0;
        int h = 0;
        for (Map.Entry<StateValue, Object> entry : source.entrySet()) {
            StateValue key = Objects.requireNonNull(entry.getKey(), "key");
            Object value = Objects.requireNonNull(entry.getValue(), "value");
            arr[i++] = key;
            arr[i++] = value;
            h += key.hashCode() ^ value.hashCode();
        }
        this.entries = arr;
        this.hashCode = h;
    }

    Object[] getRaw() {
        return this.entries;
    }

    @Override
    public Object get(Object key) {
        Object[] arr = this.entries;
        for (int i = 0; i < arr.length; i += 2) {
            if (arr[i] == key) {
                return arr[i + 1];
            }
        }
        return null;
    }

    @Override
    public boolean containsKey(Object key) {
        Object[] arr = this.entries;
        for (int i = 0; i < arr.length; i += 2) {
            if (arr[i] == key) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        if (value == null) {
            return false;
        }
        Object[] arr = this.entries;
        for (int i = 1; i < arr.length; i += 2) {
            if (value.equals(arr[i])) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return this.entries.length >>> 1;
    }

    @Override
    public boolean isEmpty() {
        return this.entries.length == 0;
    }

    @Override
    public int hashCode() {
        return this.hashCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof StateDataMap) {
            StateDataMap other = (StateDataMap) o;
            if (this.hashCode != other.hashCode || this.entries.length != other.entries.length) {
                return false;
            }
            Object[] arr = this.entries;
            for (int i = 0; i < arr.length; i += 2) {
                if (!arr[i + 1].equals(other.get(arr[i]))) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(o);
    }

    @Override
    public void forEach(BiConsumer<? super StateValue, ? super Object> action) {
        Objects.requireNonNull(action);
        Object[] arr = this.entries;
        for (int i = 0; i < arr.length; i += 2) {
            action.accept((StateValue) arr[i], arr[i + 1]);
        }
    }

    @Override
    public @NonNull Set<Map.Entry<StateValue, Object>> entrySet() {
        return new EntrySet();
    }

    private final class EntrySet extends AbstractSet<Map.Entry<StateValue, Object>> {

        @Override
        public int size() {
            return StateDataMap.this.size();
        }

        @Override
        public boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> entry = (Map.Entry<?, ?>) o;
            Object key = entry.getKey();
            if (!(key instanceof StateValue)) {
                return false;
            }
            Object[] arr = StateDataMap.this.entries;
            for (int i = 0; i < arr.length; i += 2) {
                if (arr[i] == key) {
                    return Objects.equals(arr[i + 1], entry.getValue());
                }
            }
            return false;
        }

        @Override
        public @NonNull Iterator<Map.Entry<StateValue, Object>> iterator() {
            return new Iterator<Map.Entry<StateValue, Object>>() {
                private int index = 0;

                @Override
                public boolean hasNext() {
                    return this.index < StateDataMap.this.entries.length;
                }

                @Override
                public Map.Entry<StateValue, Object> next() {
                    Object[] arr = StateDataMap.this.entries;
                    if (this.index >= arr.length) {
                        throw new NoSuchElementException();
                    }
                    StateValue key = (StateValue) arr[this.index];
                    Object value = arr[this.index + 1];
                    this.index += 2;
                    return new AbstractMap.SimpleImmutableEntry<>(key, value);
                }
            };
        }
    }
}
