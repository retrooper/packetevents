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

package com.github.retrooper.packetevents.protocol.world.states.type;

/**
 * Describes how a block reacts when pushed or pulled by a piston,
 * matching vanilla {@code net.minecraft.world.level.material.PushReaction}.
 */
public enum PushReaction {
    /**
     * Block can be pushed and pulled by pistons.
     */
    NORMAL,
    /**
     * Block is broken/popped when pushed by a piston.
     */
    DESTROY,
    /**
     * Block cannot be pushed or pulled by pistons.
     */
    BLOCK,
    /**
     * Used for entities that are unaffected by pistons; not used by vanilla blocks.
     */
    IGNORE,
    /**
     * Block can be pushed by pistons but cannot be pulled by sticky pistons.
     */
    PUSH_ONLY
}
