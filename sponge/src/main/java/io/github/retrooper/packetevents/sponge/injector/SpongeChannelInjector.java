/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2024 retrooper and contributors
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

package io.github.retrooper.packetevents.sponge.injector;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.UserLoginEvent;
import com.github.retrooper.packetevents.injector.ChannelInjector;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.util.reflection.ReflectionObject;
import io.github.retrooper.packetevents.sponge.injector.connection.ServerChannelHandler;
import io.github.retrooper.packetevents.sponge.injector.connection.ServerConnectionInitializer;
import io.github.retrooper.packetevents.sponge.injector.handlers.PacketEventsDecoder;
import io.github.retrooper.packetevents.sponge.injector.handlers.PacketEventsEncoder;
import io.github.retrooper.packetevents.sponge.util.InjectedList;
import io.github.retrooper.packetevents.sponge.util.SpongeReflectionUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;

import java.lang.reflect.Field;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.github.retrooper.packetevents.PacketEvents.DECODER_NAME;
import static com.github.retrooper.packetevents.PacketEvents.ENCODER_NAME;

public class SpongeChannelInjector implements ChannelInjector {
    //Channels that process connecting clients.
    public final Set<Channel> injectedConnectionChannels = new HashSet<>();
    public List<Object> networkManagers;
    private int connectionChannelsListIndex = -1;
    private InjectedList<ChannelFuture> wrappedChannels;

    public void updatePlayer(User user, Object player) {
        Object channel = user.getChannel();
        if (channel == null) {
            channel = PacketEvents.getAPI().getPlayerManager().getChannel(player);
        }
        setPlayer(channel, player);
    }

    private static Type elementType(Field field) {
        try {
            if (field.getGenericType() instanceof ParameterizedType type) {
                return type.getActualTypeArguments()[0];
            }
        } catch (TypeNotPresentException | MalformedParameterizedTypeException | GenericSignatureFormatError unavailable) {
            // The runtime may have removed or rewritten the generic signature.
        }
        return Object.class;
    }

    private record ServerLists(int channelIndex, List<ChannelFuture> channels, List<Object> connections) {
    }

    private static ServerLists findLists(Object listener) {
        if (listener == null) return null;
        ReflectionObject server = new ReflectionObject(listener);
        int channels = -1, connections = -1, untyped = -1;
        int index = -1, instanceLists = 0;
        for (Field field : listener.getClass().getDeclaredFields()) {
            if (field.getType() != List.class) {
                continue;
            }
            // ReflectionObject indexes every declared List, even a static field.
            index++;
            if (Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            instanceLists++;
            Type element = elementType(field);
            if (!(element instanceof Class<?>) || element == Object.class) {
                List<?> list = server.readList(index);
                if (list == null || list.isEmpty()) {
                    untyped = index;
                    continue;
                }
                Object first = list.get(0);
                if (first instanceof ChannelFuture) {
                    element = ChannelFuture.class;
                } else if (SpongeReflectionUtil.NETWORK_MANAGER_CLASS.isInstance(first)) {
                    element = SpongeReflectionUtil.NETWORK_MANAGER_CLASS;
                }
            }
            if (element == ChannelFuture.class) {
                if (channels >= 0) return null;
                channels = index;
            } else if (element == SpongeReflectionUtil.NETWORK_MANAGER_CLASS) {
                if (connections >= 0) return null;
                connections = index;
            }
        }
        if (channels < 0) return null;
        List<ChannelFuture> futures = server.readList(channels);
        if (futures == null) return null;
        // For the original two-list layout without signatures, a bound channel
        // identifies the other list even before the first player connects.
        if (connections < 0 && instanceLists == 2 && !futures.isEmpty()) {
            connections = untyped;
        }
        if (connections < 0) return null;
        List<Object> managers = server.readList(connections);
        return managers == null ? null : new ServerLists(channels, futures, managers);
    }

    @Override
    public boolean isServerBound() {
        ServerLists lists = findLists(SpongeReflectionUtil.getMinecraftServerConnectionInstance());
        return lists != null && !lists.channels().isEmpty();
    }

    @Override
    public void inject() {
        tryInject();
    }

    public boolean tryInject() {
        Object serverConnection = SpongeReflectionUtil.getMinecraftServerConnectionInstance();
        ServerLists lists = findLists(serverConnection);
        if (lists != null) {
            ReflectionObject reflectServerConnection = new ReflectionObject(serverConnection);
            List<ChannelFuture> connectionChannelFutures = lists.channels();
            if (connectionChannelFutures instanceof InjectedList) {
                return connectionChannelFutures == wrappedChannels;
            }
            connectionChannelsListIndex = lists.channelIndex();
            networkManagers = lists.connections();
            InjectedList<ChannelFuture> wrappedList = new InjectedList<>(connectionChannelFutures, future -> {
                //Each time a channel future is added, we run this.
                //This is automatically also ran for the elements already added before we wrapped the list.
                Channel channel = future.channel();
                //Inject into the server connection channel.
                injectServerChannel(channel);
                //Make sure to store it, so we can uninject later on.
                injectedConnectionChannels.add(channel);
            });

            //Replace the list with our wrapped one.
            reflectServerConnection.writeList(connectionChannelsListIndex, wrappedList);
            wrappedChannels = wrappedList;

            //Player channels might have been registered already. Let us add our handlers. We are a little late though.
            synchronized (networkManagers) {
                if (!networkManagers.isEmpty()) {
                    PacketEvents.getAPI().getLogManager().debug("Late bind not enabled, injecting into existing channel");
                }

                for (Object networkManager : networkManagers) {
                    ReflectionObject networkManagerWrapper = new ReflectionObject(networkManager);
                    Channel channel = networkManagerWrapper.readObject(0, Channel.class);
                    if (channel == null) {
                        continue;
                    }
                    try {
                        ServerConnectionInitializer.initChannel(channel, ConnectionState.PLAY);
                    } catch (Exception e) {
                        PacketEvents.getAPI().getLogManager().severe("PacketEvents Sponge injector failed to inject into an existing channel. If you need assistance, join our Discord server: https://discord.gg/DVHxPPxHZc");
                        e.printStackTrace();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void uninject() {
        //Uninject our connection handler from these connection channels.
        for (Channel connectionChannel : injectedConnectionChannels) {
            uninjectServerChannel(connectionChannel);
        }

        injectedConnectionChannels.clear();
        Object serverConnection = SpongeReflectionUtil.getMinecraftServerConnectionInstance();
        if (serverConnection != null && wrappedChannels != null) {
            ReflectionObject server = new ReflectionObject(serverConnection);
            if (server.<ChannelFuture>readList(connectionChannelsListIndex) == wrappedChannels) {
                server.writeList(connectionChannelsListIndex, wrappedChannels.originalList());
            }
        }
        wrappedChannels = null;
        connectionChannelsListIndex = -1;
        networkManagers = null;
    }

    private void injectServerChannel(Channel serverChannel) {
        ChannelPipeline pipeline = serverChannel.pipeline();
        ChannelHandler connectionHandler = pipeline.get(PacketEvents.CONNECTION_HANDLER_NAME);
        if (connectionHandler != null) {
            //Why does it already exist? Remove it.
            pipeline.remove(PacketEvents.CONNECTION_HANDLER_NAME);
        }
        //Some forks add a handler which adds the other necessary vanilla handlers like (decoder, encoder, etc...)
        else if (pipeline.get("MinecraftPipeline#0") != null) {
            pipeline.addAfter("MinecraftPipeline#0", PacketEvents.CONNECTION_HANDLER_NAME, new ServerChannelHandler());
        }
        //Otherwise, make sure we are first.
        else {
            pipeline.addFirst(PacketEvents.CONNECTION_HANDLER_NAME, new ServerChannelHandler());
        }

        //Make sure we handled all connected clients.
        synchronized (networkManagers) {
            for (Object networkManager : networkManagers) {
                ReflectionObject networkManagerWrapper = new ReflectionObject(networkManager);
                Channel channel = networkManagerWrapper.readObject(0, Channel.class);
                if (channel.isOpen()) {
                    if (channel.localAddress().equals(serverChannel.localAddress())) {
                        channel.close();
                    }
                }
            }
        }
    }

    private void uninjectServerChannel(Channel serverChannel) {
        if (serverChannel.pipeline().get(PacketEvents.CONNECTION_HANDLER_NAME) != null) {
            serverChannel.pipeline().remove(PacketEvents.CONNECTION_HANDLER_NAME);
        } else {
            PacketEvents.getAPI().getLogManager().warn("Failed to uninject server channel, handler not found");
        }
    }

    @Override
    public void updateUser(Object channel, User user) {
        PacketEventsEncoder encoder = getEncoder((Channel) channel);
        if (encoder != null) {
            encoder.user = user;
        }

        PacketEventsDecoder decoder = getDecoder((Channel) channel);
        if (decoder != null) {
            decoder.user = user;
        }
    }

    @Override
    public boolean isPlayerSet(Object ch) {
        if (ch == null) return false;
        Channel channel = (Channel) ch;
        PacketEventsEncoder encoder = getEncoder(channel);
        if (encoder.player != null) return true;

        PacketEventsDecoder decoder = getDecoder(channel);
        return decoder.player != null;
    }

    @Override
    public void setPlayer(Object channel, Object player) {
        final ServerPlayer spongePlayer = (ServerPlayer) player;
        PacketEventsEncoder encoder = getEncoder((Channel) channel);
        if (encoder != null) {
            encoder.player = spongePlayer.uniqueId();
        }

        PacketEventsDecoder decoder = getDecoder((Channel) channel);
        if (decoder != null) {
            decoder.player = spongePlayer.uniqueId();
            decoder.user.getProfile().setName(spongePlayer.name());
            decoder.user.getProfile().setUUID(spongePlayer.uniqueId());
        }
    }

    public PacketEventsEncoder getEncoder(Channel channel) {
        return (PacketEventsEncoder) channel.pipeline().get(PacketEvents.ENCODER_NAME);
    }

    public PacketEventsDecoder getDecoder(Channel channel) {
         return (PacketEventsDecoder) channel.pipeline().get(PacketEvents.DECODER_NAME);
    }

    @Override
    public boolean isProxy() {
        return false;
    }
}
