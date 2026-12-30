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

package com.github.retrooper.packetevents.protocol.player;

import com.github.retrooper.packetevents.util.Copyable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Wrapper for the Player Game Profile.
 *
 * @author retrooper
 * @since 1.7
 */
public class UserProfile implements Copyable<UserProfile> {
    private UUID uuid;
    private String name;
    private List<TextureProperty> textureProperties;

    public UserProfile(UUID uuid, String name) {
        this.uuid = uuid;
        this.name = name;
        textureProperties = new ArrayList<>();
    }

    public UserProfile(UUID uuid, String name, List<TextureProperty> textureProperties) {
        this.uuid = uuid;
        this.name = name;
        this.textureProperties = textureProperties;
    }

    public UUID getUUID() {
        return uuid;
    }

    public void setUUID(UUID uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<TextureProperty> getTextureProperties() {
        return textureProperties;
    }

    public void setTextureProperties(List<TextureProperty> textureProperties) {
        this.textureProperties = textureProperties;
    }

    /**
     * Creates a copy of this profile with its own texture property list.
     * Texture properties are immutable and therefore shared.
     */
    @Override
    public UserProfile copy() {
        return new UserProfile(this.uuid, this.name,
                this.textureProperties != null ? new ArrayList<>(this.textureProperties) : null);
    }
}
