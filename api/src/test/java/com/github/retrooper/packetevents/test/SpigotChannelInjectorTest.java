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
import com.github.retrooper.packetevents.injector.ChannelInjector;
import com.github.retrooper.packetevents.manager.player.PlayerManager;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.manager.server.ServerManager;
import com.github.retrooper.packetevents.netty.NettyManager;
import com.github.retrooper.packetevents.settings.PacketEventsSettings;
import com.github.retrooper.packetevents.test.base.TestPacketEventsBuilder;
import com.github.retrooper.packetevents.util.LogManager;
import io.github.retrooper.packetevents.injector.SpigotChannelInjector;
import io.netty.channel.Channel;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.plugin.Plugin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.plugin.PluginMock;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpigotChannelInjectorTest {

    private List<String> warnings;
    private String previousHandlerName;
    private Method uninjectServerChannel;

    @BeforeEach
    void setUp() throws Exception {
        MockBukkit.mock();
        PluginMock plugin = MockBukkit.createMockPlugin("packetevents");
        PacketEventsAPI<Plugin> delegate = TestPacketEventsBuilder.buildNoCache(plugin);
        warnings = new ArrayList<>();
        PacketEventsAPI<Plugin> api = new PacketEventsAPI<Plugin>() {
            private final LogManager logManager = new LogManager(this) {
                @Override
                public void log(Level level, ComponentLike component, Throwable error) {
                    if (level == Level.WARNING) {
                        TextComponent text = (TextComponent) component.asComponent();
                        warnings.add(text.content().isEmpty() && !text.children().isEmpty()
                                ? ((TextComponent) text.children().get(0)).content()
                                : text.content());
                    }
                }
            };

            @Override
            public LogManager getLogManager() {
                return this.logManager;
            }

            @Override
            public void load() {
                delegate.load();
            }

            @Override
            public boolean isLoaded() {
                return delegate.isLoaded();
            }

            @Override
            public void init() {
                delegate.init();
            }

            @Override
            public boolean isInitialized() {
                return delegate.isInitialized();
            }

            @Override
            public void terminate() {
                delegate.terminate();
            }

            @Override
            public boolean isTerminated() {
                return delegate.isTerminated();
            }

            @Override
            public Plugin getPlugin() {
                return delegate.getPlugin();
            }

            @Override
            public ProtocolManager getProtocolManager() {
                return delegate.getProtocolManager();
            }

            @Override
            public ServerManager getServerManager() {
                return delegate.getServerManager();
            }

            @Override
            public PlayerManager getPlayerManager() {
                return delegate.getPlayerManager();
            }

            @Override
            public PacketEventsSettings getSettings() {
                return delegate.getSettings();
            }

            @Override
            public NettyManager getNettyManager() {
                return delegate.getNettyManager();
            }

            @Override
            public ChannelInjector getInjector() {
                return delegate.getInjector();
            }
        };
        PacketEvents.setAPI(api);
        previousHandlerName = PacketEvents.CONNECTION_HANDLER_NAME;
        PacketEvents.CONNECTION_HANDLER_NAME = "pe-connection-handler-test";
        uninjectServerChannel = SpigotChannelInjector.class.getDeclaredMethod("uninjectServerChannel", Channel.class);
        uninjectServerChannel.setAccessible(true);
    }

    @AfterEach
    void tearDown() {
        PacketEvents.CONNECTION_HANDLER_NAME = previousHandlerName;
        PacketEvents.setAPI(null);
        MockBukkit.unmock();
    }

    @Test
    void removesHandlerFromOpenChannelWithoutWarning() throws Exception {
        EmbeddedChannel channel = new EmbeddedChannel();
        channel.pipeline().addFirst(PacketEvents.CONNECTION_HANDLER_NAME, new ChannelInboundHandlerAdapter());

        uninjectServerChannel.invoke(new SpigotChannelInjector(), channel);

        assertNull(channel.pipeline().get(PacketEvents.CONNECTION_HANDLER_NAME));
        assertTrue(warnings.isEmpty());
        channel.close();
    }

    @Test
    void warnsWhenHandlerMissingOnOpenChannel() throws Exception {
        EmbeddedChannel channel = new EmbeddedChannel();

        uninjectServerChannel.invoke(new SpigotChannelInjector(), channel);

        assertEquals(Collections.singletonList("Failed to uninject server channel, handler not found"), warnings);
        channel.close();
    }

    @Test
    void doesNotWarnWhenHandlerMissingOnClosedChannel() throws Exception {
        EmbeddedChannel channel = new EmbeddedChannel();
        channel.close().syncUninterruptibly();

        uninjectServerChannel.invoke(new SpigotChannelInjector(), channel);

        assertTrue(warnings.isEmpty());
    }
}
