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

package com.github.retrooper.packetevents.protocol.chat;

import com.github.retrooper.packetevents.util.mappings.VersionedRegistry;
import org.jspecify.annotations.NullMarked;

/**
 * @versions 26.4+
 */
@NullMarked
public final class SuggestionTypes {

    private static final VersionedRegistry<SuggestionType> REGISTRY = new VersionedRegistry<>("command_suggestion_type");

    private SuggestionTypes() {
    }

    private static SuggestionType define(String name) {
        return REGISTRY.define(name, StaticSuggestionType::new);
    }

    public static VersionedRegistry<SuggestionType> getRegistry() {
        return REGISTRY;
    }

    public static final SuggestionType ASK_SERVER = define("ask_server");
    public static final SuggestionType AVAILABLE_SOUNDS = define("available_sounds");
    public static final SuggestionType SUMMONABLE_ENTITIES = define("summonable_entities");
    public static final SuggestionType POST_EFFECTS = define("post_effects");
    public static final SuggestionType LITERAL = define("literal");

    static {
        REGISTRY.unloadMappings();
    }
}
