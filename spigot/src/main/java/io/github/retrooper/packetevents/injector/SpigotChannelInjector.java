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

package io.github.retrooper.packetevents.injector;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.injector.ChannelInjector;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.util.FakeChannelUtil;
import com.github.retrooper.packetevents.util.reflection.ReflectionObject;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation.Slot;
import io.github.retrooper.packetevents.injector.connection.ServerChannelHandler;
import io.github.retrooper.packetevents.injector.connection.ServerConnectionInitializer;
import io.github.retrooper.packetevents.injector.handlers.PacketEventsDecoder;
import io.github.retrooper.packetevents.injector.handlers.PacketEventsEncoder;
import io.github.retrooper.packetevents.util.InjectedList;
import io.github.retrooper.packetevents.util.SpigotReflectionUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

@ApiStatus.Internal
public class SpigotChannelInjector implements ChannelInjector {
    //Channels that process connecting clients.
    public final Set<Channel> injectedConnectionChannels = new HashSet<>();
    public List<Object> networkManagers;
    private int connectionChannelsListIndex = -1;
    private final AtomicBoolean preViaVersionActivated = new AtomicBoolean();

    public void updatePlayer(User user, Object player) {
        Object channel = user.getChannel();
        if (channel == null) {
            channel = PacketEvents.getAPI().getPlayerManager().getChannel(player);
        }
        setPlayer(channel, player);
    }

    @Override
    public boolean isPlayerSet(Object channel) {
        if (channel == null) return false;
        Channel ch = (Channel) channel;
        for (Slot slot : Slot.values()) {
            PacketEventsEncoder encoder = this.getEncoder(ch, slot);
            if (encoder != null && encoder.player != null) return true;

            PacketEventsDecoder decoder = this.getDecoder(ch, slot);
            if (decoder != null && decoder.player != null) return true;
        }
        return false;
    }

    @Override
    public boolean isServerBound() {
        //We want to check if the server has been bound to the port already.
        Object serverConnection = SpigotReflectionUtil.getMinecraftServerConnectionInstance();
        if (serverConnection != null) {
            ReflectionObject reflectServerConnection = new ReflectionObject(serverConnection);
            //There should only be 2 lists.
            for (int i = 0; i < 2; i++) {
                List<?> list = reflectServerConnection.readList(i);
                for (Object value : list) {
                    if (value instanceof ChannelFuture) {
                        connectionChannelsListIndex = i;
                        //Found the right list.
                        //It has connection channels, so the server has been bound.
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public void inject() {
        Object serverConnection = SpigotReflectionUtil.getMinecraftServerConnectionInstance();
        if (serverConnection != null) {
            ReflectionObject reflectServerConnection = new ReflectionObject(serverConnection);
            List<ChannelFuture> connectionChannelFutures = reflectServerConnection.readList(connectionChannelsListIndex);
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

            //Player channels might have been registered already. Let us add our handlers. We are a little late though.
            this.injectNetworkManagers(channel -> {
                // initialize users for channels which don't exist yet
                User user = PacketEvents.getAPI().getProtocolManager().getUser(channel);
                if (user == null) {
                    ServerConnectionInitializer.initChannel(channel, ConnectionState.PLAY);
                }
            });
        }
    }

    public void injectNetworkManagers(Consumer<Channel> consumer) {
        if (!this.isServerBound()) {
            return;
        }
        if (networkManagers == null) {
            networkManagers = SpigotReflectionUtil.getNetworkManagers();
        }
        synchronized (networkManagers) {
            if (!networkManagers.isEmpty()) {
                PacketEvents.getAPI().getLogManager().debug("Late bind not enabled, injecting into existing channels");
            }

            for (Object networkManager : networkManagers) {
                ReflectionObject networkManagerWrapper = new ReflectionObject(networkManager);
                Channel channel = networkManagerWrapper.readObject(0, Channel.class);
                if (channel == null) {
                    continue;
                }
                // we modify the channel pipeline, execute in event-loop for thread-safety
                channel.eventLoop().execute(() -> {
                    if (!channel.isActive()) {
                        return; // closed connection
                    }
                    try {
                        consumer.accept(channel);
                    } catch (Exception exception) {
                        PacketEvents.getAPI().getLogManager().severe("PacketEvents injector failed to inject channel " + channel, exception);
                    }
                });
            }
        }
    }

    @Override
    public void uninject() {
        //Uninject our connection handler from these connection channels.
        for (Channel connectionChannel : injectedConnectionChannels) {
            uninjectServerChannel(connectionChannel);
        }
        injectedConnectionChannels.clear();
        Object serverConnection = SpigotReflectionUtil.getMinecraftServerConnectionInstance();
        if (serverConnection != null) {
            ReflectionObject reflectServerConnection = new ReflectionObject(serverConnection);
            List<ChannelFuture> connectionChannelFutures = reflectServerConnection.readList(connectionChannelsListIndex);
            if (connectionChannelFutures instanceof InjectedList) {
                //Let us unwrap this. We no longer want to listen to connecting channels.
                reflectServerConnection.writeList(connectionChannelsListIndex,
                        ((InjectedList<ChannelFuture>) connectionChannelFutures).originalList());
            }
        }
    }

    private void injectServerChannel(Channel serverChannel) {
        ChannelPipeline pipeline = serverChannel.pipeline();
        ChannelHandler connectionHandler = pipeline.get(PacketEvents.CONNECTION_HANDLER_NAME);
        if (connectionHandler != null) {
            //Why does it already exist? Remove it.
            pipeline.remove(PacketEvents.CONNECTION_HANDLER_NAME);
        }
        //Make sure we handle connections after ProtocolSupport.
        if (pipeline.get("SpigotNettyServerChannelHandler#0") != null) {
            pipeline.addAfter("SpigotNettyServerChannelHandler#0", PacketEvents.CONNECTION_HANDLER_NAME, new ServerChannelHandler());
        }
        //Make sure we handle connections after Geyser.
        else if (pipeline.get("floodgate-init") != null) {
            pipeline.addAfter("floodgate-init", PacketEvents.CONNECTION_HANDLER_NAME, new ServerChannelHandler());
        }
        //Some forks add a handler which adds the other necessary vanilla handlers like (decoder, encoder, etc...)
        else if (pipeline.get("MinecraftPipeline#0") != null) {
            pipeline.addAfter("MinecraftPipeline#0", PacketEvents.CONNECTION_HANDLER_NAME, new ServerChannelHandler());
        }
        //Otherwise, make sure we are first.
        else {
            pipeline.addFirst(PacketEvents.CONNECTION_HANDLER_NAME, new ServerChannelHandler());
        }

        if (networkManagers == null) {
            networkManagers = SpigotReflectionUtil.getNetworkManagers();
        }
        //Make sure we handled all connected clients.
        synchronized (networkManagers) {
            for (Object networkManager : networkManagers) {
                ReflectionObject networkManagerWrapper = new ReflectionObject(networkManager);
                Channel channel = networkManagerWrapper.readObject(0, Channel.class);
                // This can somehow be null on spigot 1.8?
                if (channel != null && channel.isOpen()) {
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
        } else if (serverChannel.isOpen()) {
            PacketEvents.getAPI().getLogManager().warn("Failed to uninject server channel, handler not found");
        }
    }

    @Override
    public void updateUser(Object channel, User user) {
        Channel ch = (Channel) channel;
        for (Slot slot : Slot.values()) {
            PacketEventsEncoder encoder = this.getEncoder(ch, slot);
            if (encoder != null) {
                encoder.user = user;
            }

            PacketEventsDecoder decoder = this.getDecoder(ch, slot);
            if (decoder != null) {
                decoder.user = user;
            }
        }
    }

    @Override
    public void setPlayer(Object channel, Object player) {
        Channel ch = (Channel) channel;
        Player bukkitPlayer = (Player) player;
        boolean updatedProfile = false;
        for (Slot slot : Slot.values()) {
            PacketEventsEncoder encoder = this.getEncoder(ch, slot);
            if (encoder != null) {
                encoder.player = bukkitPlayer;
            }

            PacketEventsDecoder decoder = this.getDecoder(ch, slot);
            if (decoder != null) {
                decoder.player = bukkitPlayer;
                if (!updatedProfile) {
                    decoder.user.getProfile().setName(bukkitPlayer.getName());
                    decoder.user.getProfile().setUUID(bukkitPlayer.getUniqueId());
                    updatedProfile = true;
                }
            }
        }
    }

    @Override
    public void reinject(Object ch) {
        Channel channel = (Channel) ch;
        if (FakeChannelUtil.isFakeChannel(channel) || !channel.isOpen() || PacketEvents.getAPI().isTerminated()) {
            return;
        }

        // Resolved here rather than on the event loop, since the caller is usually on a server thread
        Player player = findPlayer(channel);
        channel.eventLoop().execute(() -> {
            if (!channel.isOpen() || isInjected(channel)) return;

            try {
                // A pipeline holding only one of the two would reject the re-add as a duplicate name
                removeHandler(channel, PacketEvents.DECODER_NAME);
                removeHandler(channel, PacketEvents.ENCODER_NAME);

                User user = PacketEvents.getAPI().getProtocolManager().getUser(channel);
                if (user == null) {
                    ServerConnectionInitializer.initChannel(channel, ConnectionState.PLAY);
                } else {
                    ServerConnectionInitializer.relocateHandlers(channel, null, user);
                }

                if (player != null) setPlayer(channel, player);
            } catch (Exception e) {
                PacketEvents.getAPI().getLogManager().severe("Failed to re-inject channel " + channel, e);
            }
        });
    }

    private static @Nullable Player findPlayer(Channel channel) {
        User user = PacketEvents.getAPI().getProtocolManager().getUser(channel);
        if (user != null && user.getUUID() != null) return Bukkit.getPlayer(user.getUUID());

        for (Player player : Bukkit.getOnlinePlayers()) {
            if (SpigotReflectionUtil.getChannel(player) == channel) return player;
        }

        return null;
    }

    private static void removeHandler(Channel channel, String name) {
        if (channel.pipeline().get(name) != null) channel.pipeline().remove(name);
    }

    /**
     * @return may return null if the channel is closed already or not initialized yet
     */
    public @Nullable PacketEventsEncoder getEncoder(Channel channel) {
        return this.getEncoder(channel, Slot.NORMAL);
    }

    /**
     * @return may return null if the channel is closed already or not initialized yet
     */
    public @Nullable PacketEventsEncoder getEncoder(Channel channel, Slot slot) {
        return (PacketEventsEncoder) channel.pipeline().get(slot.encoderName());
    }

    public void setChannelFreeze(Channel channel, boolean freeze) throws Exception {
        // Netty routes outbound writes from NORMAL through PRE_VIA, so resume PRE_VIA first.
        if (freeze) {
            this.setHold(channel, Slot.NORMAL, true);
            this.setHold(channel, Slot.PRE_VIA, true);
        } else {
            this.setHold(channel, Slot.PRE_VIA, false);
            this.setHold(channel, Slot.NORMAL, false);
        }
    }

    private void setHold(Channel channel, Slot slot, boolean hold) throws Exception {
        PacketEventsEncoder encoder = this.getEncoder(channel, slot);
        if (encoder != null) {
            encoder.setHold(channel, hold);
        }
    }

    public void setCompressionEnabled(Channel channel) {
        for (Slot slot : Slot.values()) {
            PacketEventsEncoder encoder = this.getEncoder(channel, slot);
            if (encoder != null) {
                encoder.relocateOnCompression = true;
            }
        }
    }

    /**
     * @return may return null if the channel is closed already or not initialized yet
     */
    public @Nullable PacketEventsDecoder getDecoder(Channel channel) {
        return this.getDecoder(channel, Slot.NORMAL);
    }

    /**
     * @return may return null if the channel is closed already or not initialized yet
     */
    public @Nullable PacketEventsDecoder getDecoder(Channel channel, Slot slot) {
        return (PacketEventsDecoder) channel.pipeline().get(slot.decoderName());
    }

    @Override
    public boolean isProxy() {
        return false;
    }

    public boolean isPreViaVersionActivated() {
        return this.preViaVersionActivated.get();
    }

    public void activatePreViaVersion() {
        if (!this.preViaVersionActivated.compareAndSet(false, true)) {
            return;
        }
        this.injectNetworkManagers(channel -> {
            User user = PacketEvents.getAPI().getProtocolManager().getUser(channel);
            if (user == null) {
                return;
            }
            // initialize client states
            user.setClientDecoderState(user.getDecoderState());
            user.setClientEncoderState(user.getEncoderState());
            // pre-viaversion has just been activated, initialize pre-via
            PacketHandlerRelocation.inject(channel, user, Slot.PRE_VIA, PreViaState.PRE_VIA);
            PacketHandlerRelocation.inject(channel, user, Slot.NORMAL, PreViaState.NORMAL);
        });
    }

    public void setPreViaFallback() {
        this.injectNetworkManagers(channel -> {
            User user = PacketEvents.getAPI().getProtocolManager().getUser(channel);
            if (user != null) {
                // initialize client states
                user.setClientDecoderState(user.getDecoderState());
                user.setClientEncoderState(user.getEncoderState());
                // ensure normal encoder/decoders know about pre-via state, otherwise packets may be duplicated
                PacketHandlerRelocation.inject(channel, user, Slot.NORMAL, PreViaState.FALLBACK);
            }
        });
    }

    public enum PreViaState {
        /**
         * The packet is in server version and is dispatched to the regular listeners.
         */
        NORMAL,
        /**
         * The packet is in client version and is dispatched to client-versioned listeners.
         */
        PRE_VIA,
        /**
         * The packet is in server version, but is additionally dispatched to client-versioned
         * listeners. Used when client-versioned listeners are registered without ViaVersion
         * being available.
         */
        FALLBACK,
    }
}
