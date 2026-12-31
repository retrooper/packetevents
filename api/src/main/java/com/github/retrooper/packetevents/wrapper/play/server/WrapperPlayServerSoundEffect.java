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

package com.github.retrooper.packetevents.wrapper.play.server;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.sound.Sound;
import com.github.retrooper.packetevents.protocol.sound.SoundCategory;
import com.github.retrooper.packetevents.protocol.sound.Sounds;
import com.github.retrooper.packetevents.protocol.sound.StaticSound;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.util.Vector3i;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.ThreadLocalRandom;

public class WrapperPlayServerSoundEffect extends PacketWrapper<WrapperPlayServerSoundEffect> {

    private static final float POSITION_MULTIPLIER = 8.0F;

    private Sound sound;
    private SoundCategory soundCategory;
    private Vector3d position;
    private float volume;
    private float pitch;
    private long seed;

    public WrapperPlayServerSoundEffect(PacketSendEvent event) {
        super(event);
    }

    @Deprecated
    public WrapperPlayServerSoundEffect(int soundId, SoundCategory soundCategory,
                                        Vector3i effectPosition, float volume, float pitch) {
        this(soundId, soundCategory, effectPosition, volume, pitch, ThreadLocalRandom.current().nextLong());
    }

    @Deprecated
    public WrapperPlayServerSoundEffect(int soundId, SoundCategory soundCategory,
                                        Vector3i effectPosition, float volume, float pitch, long seed) {
        this(Sounds.getById(PacketEvents.getAPI().getServerManager().getVersion().toClientVersion(), soundId),
                soundCategory, effectPosition, volume, pitch, seed);
    }

    @Deprecated
    public WrapperPlayServerSoundEffect(Sound sound, SoundCategory soundCategory,
                                        Vector3i effectPosition, float volume, float pitch) {
        this(sound, soundCategory, effectPosition, volume, pitch, ThreadLocalRandom.current().nextLong());
    }

    @Deprecated
    public WrapperPlayServerSoundEffect(Sound sound, SoundCategory soundCategory,
                                        Vector3i effectPosition, float volume, float pitch, long seed) {
        super(PacketType.Play.Server.SOUND_EFFECT);
        this.sound = sound;
        this.soundCategory = soundCategory;
        this.position = new Vector3d(
                (float) effectPosition.x / POSITION_MULTIPLIER,
                (float) effectPosition.y / POSITION_MULTIPLIER,
                (float) effectPosition.z / POSITION_MULTIPLIER
        );
        this.volume = volume;
        this.pitch = pitch;
        this.seed = seed;
    }

    public WrapperPlayServerSoundEffect(int soundId, SoundCategory soundCategory,
                                        Vector3d position, float volume, float pitch) {
        this(soundId, soundCategory, position, volume, pitch, ThreadLocalRandom.current().nextLong());
    }

    public WrapperPlayServerSoundEffect(int soundId, SoundCategory soundCategory,
                                        Vector3d position, float volume, float pitch, long seed) {
        this(Sounds.getById(PacketEvents.getAPI().getServerManager().getVersion().toClientVersion(), soundId),
                soundCategory, position, volume, pitch, seed);
    }

    public WrapperPlayServerSoundEffect(Sound sound, SoundCategory soundCategory,
                                        Vector3d position, float volume, float pitch) {
        this(sound, soundCategory, position, volume, pitch, ThreadLocalRandom.current().nextLong());
    }

    public WrapperPlayServerSoundEffect(Sound sound, SoundCategory soundCategory,
                                        Vector3d position, float volume, float pitch, long seed) {
        super(PacketType.Play.Server.SOUND_EFFECT);
        this.sound = sound;
        this.soundCategory = soundCategory;
        this.position = position;
        this.volume = volume;
        this.pitch = pitch;
        this.seed = seed;
    }

    @Override
    public void read() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            this.sound = Sound.read(this);
        } else if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_9)) {
            this.sound = Sounds.getById(this.serverVersion.toClientVersion(), this.readVarInt());
        } else {
            ResourceLocation soundName = this.readIdentifier();
            Sound sound = Sounds.getByName(soundName.toString());
            this.sound = sound == null ? new StaticSound(soundName, null) : sound;
        }

        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_9)) {
            soundCategory = SoundCategory.fromId(readVarInt());
        }
        position = new Vector3d(
                (float) readInt() / POSITION_MULTIPLIER,
                (float) readInt() / POSITION_MULTIPLIER,
                (float) readInt() / POSITION_MULTIPLIER
        );
        volume = readFloat();
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_10)) {
            pitch = readFloat();
        } else {
            pitch = readUnsignedByte() / 63.0F;
        }
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)) {
            this.seed = readLong();
        }
    }

    @Override
    public void write() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            Sound.write(this, this.sound);
        } else if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_9)) {
            this.writeVarInt(this.sound.getId(this.serverVersion.toClientVersion()));
        } else {
            ResourceLocation soundName = this.sound.getSoundId();
            this.writeString(ResourceLocation.VANILLA_NAMESPACE.equals(soundName.getNamespace())
                    ? soundName.getKey() : soundName.toString());
        }
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_9)) {
            this.writeVarInt(this.soundCategory.ordinal());
        }
        writeInt((int) (position.x * (double) POSITION_MULTIPLIER));
        writeInt((int) (position.y * (double) POSITION_MULTIPLIER));
        writeInt((int) (position.z * (double) POSITION_MULTIPLIER));
        writeFloat(volume);
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_10)) {
            writeFloat(pitch);
        } else {
            writeByte((int) (pitch * 63.0F));
        }
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)) {
            writeLong(seed);
        }
    }

    @Override
    public void copy(WrapperPlayServerSoundEffect wrapper) {
        sound = wrapper.sound;
        soundCategory = wrapper.soundCategory;
        position = wrapper.position;
        volume = wrapper.volume;
        pitch = wrapper.pitch;
        seed = wrapper.seed;
    }

    public Sound getSound() {
        return this.sound;
    }

    public void setSound(Sound sound) {
        this.sound = sound;
    }

    @Deprecated
    public int getSoundId() {
        return this.getSound().getId(this.serverVersion.toClientVersion());
    }

    @Deprecated
    public void setSoundId(int soundId) {
        this.setSound(Sounds.getById(this.serverVersion.toClientVersion(), soundId));
    }

    @Nullable
    public SoundCategory getSoundCategory() {
        return soundCategory;
    }

    public void setSoundCategory(SoundCategory soundCategory) {
        this.soundCategory = soundCategory;
    }

    public Vector3d getPosition() {
        return position;
    }

    public void setPosition(Vector3d position) {
        this.position = position;
    }

    @Deprecated
    public Vector3i getEffectPosition() {
        return new Vector3i(
                (int) (position.x * (double) POSITION_MULTIPLIER),
                (int) (position.y * (double) POSITION_MULTIPLIER),
                (int) (position.z * (double) POSITION_MULTIPLIER)
        );
    }

    @Deprecated
    public void setEffectPosition(Vector3i effectPosition) {
        this.position = new Vector3d(
                (float) effectPosition.x / POSITION_MULTIPLIER,
                (float) effectPosition.y / POSITION_MULTIPLIER,
                (float) effectPosition.z / POSITION_MULTIPLIER
        );
    }

    public float getVolume() {
        return volume;
    }

    public void setVolume(float volume) {
        this.volume = volume;
    }

    public float getPitch() {
        return pitch;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    /**
     * Seeds only exist in server version 1.19+
     *
     * @return the seed
     */
    public long getSeed() {
        return seed;
    }

    /**
     * Seeds only exist in server version 1.19+
     *
     * @param seed the seed to set
     */
    public void setSeed(long seed) {
        this.seed = seed;
    }
}
