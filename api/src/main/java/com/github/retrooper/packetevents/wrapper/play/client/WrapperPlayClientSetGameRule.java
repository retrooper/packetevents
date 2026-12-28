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

package com.github.retrooper.packetevents.wrapper.play.client;

import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Mojang name: ServerboundSetGameRulePacket
 *
 * @versions 26.1+
 */
@NullMarked
public class WrapperPlayClientSetGameRule extends PacketWrapper<WrapperPlayClientSetGameRule> {

    private @MonotonicNonNull List<Entry> entries;

    public WrapperPlayClientSetGameRule(PacketReceiveEvent event) {
        super(event);
    }

    public WrapperPlayClientSetGameRule(List<Entry> entries) {
        super(PacketType.Play.Client.SET_GAME_RULE);
        this.entries = entries;
    }

    @Override
    public void read() {
        this.entries = this.readList(Entry::read);
    }

    @Override
    public void write() {
        this.writeList(this.entries, Entry::write);
    }

    @Override
    public void copy(WrapperPlayClientSetGameRule wrapper) {
        this.entries = wrapper.entries;
    }

    public List<Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<Entry> entries) {
        this.entries = entries;
    }

    public static final class Entry {

        private final @Nullable Integer gameRuleId;
        private final @Nullable ResourceLocation gameRule;
        private final String value;

        @ApiStatus.Obsolete
        public Entry(ResourceLocation gameRule, String value) {
            this(null, gameRule, value);
        }

        /**
         * Experimental, will be replaced with proper API in the future.
         */
        @ApiStatus.Experimental
        public Entry(int gameRuleId, String value) {
            this(gameRuleId, null, value);
        }

        /**
         * Experimental, will be replaced with proper API in the future.
         */
        @ApiStatus.Experimental
        @ApiStatus.Obsolete
        @ApiStatus.Internal
        public Entry(@Nullable Integer gameRuleId, @Nullable ResourceLocation gameRule, String value) {
            this.gameRuleId = gameRuleId;
            this.gameRule = gameRule;
            this.value = value;
        }

        public static Entry read(PacketWrapper<?> wrapper) {
            if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_4_1)) {
                int gameRuleId = wrapper.readVarInt();
                String value = wrapper.readString(64);
                return new Entry(gameRuleId, value);
            }
            ResourceLocation gameRule = ResourceLocation.read(wrapper);
            String value = wrapper.readString();
            return new Entry(gameRule, value);
        }

        public static void write(PacketWrapper<?> wrapper, Entry entry) {
            if (wrapper.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_4_1)) {
                wrapper.writeVarInt(entry.getGameRuleId());
                wrapper.writeString(entry.value, 64);
            } else {
                ResourceLocation.write(wrapper, entry.getGameRule());
                wrapper.writeString(entry.value);
            }
        }

        /**
         * Experimental, will be replaced with proper API in the future.
         */
        @ApiStatus.Experimental
        public int getGameRuleId() {
            if (this.gameRuleId == null) {
                throw new IllegalStateException("Can't get gamerule id");
            }
            return this.gameRuleId;
        }

        @ApiStatus.Obsolete
        public ResourceLocation getGameRule() {
            if (this.gameRule == null) {
                throw new IllegalStateException("Can't get gamerule key");
            }
            return this.gameRule;
        }

        public String getValue() {
            return this.value;
        }
    }
}
