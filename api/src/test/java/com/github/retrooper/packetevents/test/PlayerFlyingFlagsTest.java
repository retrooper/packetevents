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

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.manager.server.ServerManager;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.protocol.world.Location;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import io.github.retrooper.packetevents.manager.server.ServerManagerImpl;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.embedded.EmbeddedChannel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerFlyingFlagsTest extends BaseDummyAPITest {

    private static void withServerVersion(ServerVersion version, Runnable action) {
        PacketEventsAPI<?> previous = PacketEvents.getAPI();
        ServerManager overrideManager = new ServerManagerImpl() {
            @Override
            public ServerVersion getVersion() {
                return version;
            }
        };
        com.github.retrooper.packetevents.injector.ChannelInjector noopInjector =
                new com.github.retrooper.packetevents.injector.ChannelInjector() {
                    @Override
                    public void inject() {
                    }

                    @Override
                    public void uninject() {
                    }

                    @Override
                    public void updateUser(Object channel, User user) {
                    }

                    @Override
                    public void setPlayer(Object channel, Object player) {
                    }

                    @Override
                    public boolean isPlayerSet(Object channel) {
                        return false;
                    }

                    @Override
                    public boolean isProxy() {
                        return false;
                    }
                };
        PacketEventsAPI<?> wrapped = new PacketEventsAPI<Object>() {
            @Override
            public void load() {
                previous.load();
            }

            @Override
            public boolean isLoaded() {
                return previous.isLoaded();
            }

            @Override
            public void init() {
                previous.init();
            }

            @Override
            public boolean isInitialized() {
                return previous.isInitialized();
            }

            @Override
            public void terminate() {
                previous.terminate();
            }

            @Override
            public boolean isTerminated() {
                return previous.isTerminated();
            }

            @Override
            public Object getPlugin() {
                return previous.getPlugin();
            }

            @Override
            public com.github.retrooper.packetevents.manager.protocol.ProtocolManager getProtocolManager() {
                return previous.getProtocolManager();
            }

            @Override
            public ServerManager getServerManager() {
                return overrideManager;
            }

            @Override
            public com.github.retrooper.packetevents.manager.player.PlayerManager getPlayerManager() {
                return previous.getPlayerManager();
            }

            @Override
            public com.github.retrooper.packetevents.settings.PacketEventsSettings getSettings() {
                return previous.getSettings();
            }

            @Override
            public com.github.retrooper.packetevents.netty.NettyManager getNettyManager() {
                return previous.getNettyManager();
            }

            @Override
            public com.github.retrooper.packetevents.injector.ChannelInjector getInjector() {
                return noopInjector;
            }
        };
        PacketEvents.setAPI(wrapped);
        try {
            action.run();
        } finally {
            PacketEvents.setAPI(previous);
        }
    }

    @Test
    void legacyConstructorIgnoresHorizontalCollisionBit() {
        withServerVersion(ServerVersion.V_1_21_1, () -> {
            WrapperPlayClientPlayerFlying wrapper = new WrapperPlayClientPlayerFlying(
                    false, false, false, true, new Location(0, 0, 0, 0, 0));
            assertFalse(wrapper.isOnGround());
            assertFalse(wrapper.isHorizontalCollision());
            assertEquals((byte) 0x00, wrapper.getFlags());

            ByteBuf buf = Unpooled.buffer();
            try {
                wrapper.setBuffer(buf);
                wrapper.write();
                assertEquals(1, buf.readableBytes());
                assertEquals((byte) 0x00, buf.readByte());
            } finally {
                buf.release();
            }
        });
    }

    @Test
    void legacyReadPreservesRawFlagsByte() {
        withServerVersion(ServerVersion.V_1_21_1, () -> {
            ByteBuf buf = Unpooled.buffer();
            try {
                buf.writeByte(0x02);
                WrapperPlayClientPlayerFlying wrapper = new WrapperPlayClientPlayerFlying(
                        false, false, false, false, new Location(0, 0, 0, 0, 0));
                wrapper.setBuffer(buf);
                wrapper.read();
                assertEquals((byte) 0x02, wrapper.getFlags());
                assertTrue(wrapper.isOnGround());
                assertFalse(wrapper.isHorizontalCollision());
            } finally {
                buf.release();
            }
        });
    }

    @Test
    void modernFlyingFlagsRoundTrip() {
        withServerVersion(ServerVersion.V_1_21_2, () -> {
            WrapperPlayClientPlayerFlying out = new WrapperPlayClientPlayerFlying(
                    false, false, false, true, new Location(0, 0, 0, 0, 0));
            assertFalse(out.isOnGround());
            assertTrue(out.isHorizontalCollision());
            assertEquals((byte) 0x02, out.getFlags());

            ByteBuf buf = Unpooled.buffer();
            try {
                out.setBuffer(buf);
                out.write();
                assertEquals((byte) 0x02, buf.getByte(0));

                WrapperPlayClientPlayerFlying in = new WrapperPlayClientPlayerFlying(
                        false, false, false, false, new Location(0, 0, 0, 0, 0));
                in.setBuffer(buf);
                in.read();
                assertFalse(in.isOnGround());
                assertTrue(in.isHorizontalCollision());
                assertEquals((byte) 0x02, in.getFlags());
            } finally {
                buf.release();
            }
        });
    }

    @Test
    void proxyPrepareForSendPreservesLogicalFlagsAcross1_21_2Boundary() {
        assertProxyPrepareForSendFlags(ServerVersion.V_1_21_2, ClientVersion.V_1_21, (byte) 0x00, false, false);
        assertProxyPrepareForSendFlags(ServerVersion.V_1_21_1, ClientVersion.V_1_21_2, (byte) 0x02, false, true);
    }

    private static void assertProxyPrepareForSendFlags(
            ServerVersion constructionVersion,
            ClientVersion targetClientVersion,
            byte expectedWireByte,
            boolean expectedOnGround,
            boolean expectedHorizontalCollision
    ) {
        withServerVersion(constructionVersion, () -> {
            EmbeddedChannel channel = new EmbeddedChannel();
            User user = new User(channel, ConnectionState.PLAY, targetClientVersion, new UserProfile(null, null));
            try {
                PacketEvents.getAPI().getProtocolManager().setUser(channel, user);
                WrapperPlayClientPlayerFlying wrapper = new WrapperPlayClientPlayerFlying(
                        false, false, false, true, new Location(0, 0, 0, 0, 0));
                wrapper.prepareForSend(channel, false, true);
                ByteBuf out = (ByteBuf) wrapper.getBuffer();
                try {
                    PacketWrapper<?> reader = PacketWrapper.createUniversalPacketWrapper(out, targetClientVersion.toServerVersion());
                    reader.readVarInt(); // packet ID
                    assertEquals(1, out.readableBytes());
                    assertEquals(expectedWireByte, out.readByte());
                    assertEquals(expectedOnGround, wrapper.isOnGround());
                    assertEquals(expectedHorizontalCollision, wrapper.isHorizontalCollision());
                    assertEquals(expectedWireByte, wrapper.getFlags());
                } finally {
                    out.release();
                }
            } finally {
                PacketEvents.getAPI().getProtocolManager().removeUser(channel);
                channel.finishAndReleaseAll();
            }
        });
    }

    @Test
    void explicitSetFlagsWritesRawByteOnLegacyVersion() {
        withServerVersion(ServerVersion.V_1_21_1, () -> {
            WrapperPlayClientPlayerFlying wrapper = new WrapperPlayClientPlayerFlying(
                    false, false, false, false, new Location(0, 0, 0, 0, 0));
            wrapper.setFlags((byte) 0x02);
            assertEquals((byte) 0x02, wrapper.getFlags());
            assertTrue(wrapper.isOnGround());
            assertFalse(wrapper.isHorizontalCollision());

            ByteBuf buf = Unpooled.buffer();
            try {
                wrapper.setBuffer(buf);
                wrapper.write();
                assertEquals(1, buf.readableBytes());
                assertEquals((byte) 0x02, buf.readByte());
            } finally {
                buf.release();
            }
        });
    }
}
