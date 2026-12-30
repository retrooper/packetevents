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

package com.github.retrooper.packetevents.util;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public interface Copyable<T> {

    /**
     * Deep-copies the given value if it is {@link Copyable}, otherwise returns it as-is,
     * as values not implementing {@link Copyable} are treated as immutable.
     */
    @SuppressWarnings("unchecked")
    @Contract("null -> null; !null -> !null")
    static <T> @Nullable T deepCopyOf(@Nullable T value) {
        return value instanceof Copyable ? ((Copyable<T>) value).deepCopy() : value;
    }

    /**
     * Creates a new mutable list containing deep copies of all elements of the given list,
     * see {@link #deepCopyOf(Object)}.
     */
    @Contract("null -> null; !null -> new")
    static <T> @Nullable List<T> deepCopyAll(@Nullable List<T> list) {
        if (list == null) {
            return null;
        }
        List<T> copy = new ArrayList<>(list.size());
        for (T element : list) {
            copy.add(deepCopyOf(element));
        }
        return copy;
    }

    /**
     * Creates a copy of this value. The returned value can be mutated without affecting this
     * value, but nested mutable values may still be shared.
     */
    T copy();

    /**
     * Creates a copy of this value which shares no mutable state with this value, including
     * nested values. Defaults to {@link #copy()} for values without nested mutable state.
     */
    default T deepCopy() {
        return this.copy();
    }
}
