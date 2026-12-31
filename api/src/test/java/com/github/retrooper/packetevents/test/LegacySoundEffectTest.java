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

package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.sound.StaticSound;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSoundEffect;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LegacySoundEffectTest extends BaseDummyAPITest {

    @ParameterizedTest
    @CsvSource({
            "V_1_7_10, random.click",
            "V_1_7_10, custom:random.click",
            "V_1_8_8, random.click",
            "V_1_8_8, custom:random.click"
    })
    public void testSoundNameSurvivesReEncode(ServerVersion version, String soundName) {
        ByteBuf original = Unpooled.buffer();
        PacketWrapper<?> writer = PacketWrapper.createUniversalPacketWrapper(original, version);
        writer.writeString(soundName);
        writer.writeInt(8);
        writer.writeInt(16);
        writer.writeInt(24);
        writer.writeFloat(1F);
        writer.writeByte(63);

        WrapperPlayServerSoundEffect wrapper = new WrapperPlayServerSoundEffect(
                new StaticSound(ResourceLocation.minecraft("empty"), null), null, Vector3d.zero(), 0F, 0F);
        wrapper.setServerVersion(version);
        wrapper.setBuffer(original.duplicate());
        wrapper.read();

        ByteBuf reEncoded = Unpooled.buffer();
        wrapper.setBuffer(reEncoded);
        wrapper.write();

        assertEquals(soundName, PacketWrapper.createUniversalPacketWrapper(reEncoded.duplicate(), version).readString());
        assertEquals(original, reEncoded);
    }
}
