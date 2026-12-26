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

package io.github.retrooper.packetevents.injector.handlers;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.exception.InvalidDisconnectPacketSend;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.util.ExceptionUtil;
import com.github.retrooper.packetevents.util.PacketEventsImplHelper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDisconnect;
import io.github.retrooper.packetevents.injector.SpigotChannelInjector.PreViaState;
import io.github.retrooper.packetevents.injector.connection.PacketHandlerRelocation;
import io.github.retrooper.packetevents.injector.connection.ViaBackwardsLoginFraming;
import io.github.retrooper.packetevents.util.SpigotReflectionUtil;
import io.github.retrooper.packetevents.util.folia.FoliaScheduler;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.Queue;

@ApiStatus.Internal
public class PacketEventsEncoder extends ChannelOutboundHandlerAdapter {

    private static final boolean NETTY_4_1_0;

    static {
        // ancient Minecraft versions don't support this api
        // https://howoldisminecraft188.today/
        boolean netty410 = false;
        try {
            ChannelPromise.class.getDeclaredMethod("unvoid");
            netty410 = true;
        } catch (NoSuchMethodException ignored) {
        }
        NETTY_4_1_0 = netty410;
    }

    public User user;
    public Player player;
    public PreViaState preVia;

    public boolean relocateOnCompression;
    public boolean compressionHandled = PacketHandlerRelocation.COMPRESSION_ENABLED_EVENT != null;
    // ViaBackwards gave the client a plain Set Compression for a 26.4+ server, so it frames the rest of the login itself
    public boolean viaBackwardsFramedLogin;
    private ChannelPromise promise;

    private final Queue<QueuedMessage> queuedMessages = new ArrayDeque<>();
    private boolean hold = false;

    public PacketEventsEncoder(User user, PreViaState preVia) {
        this.user = user;
        this.preVia = preVia;
    }

    private PacketEventsEncoder(User user, PreViaState preVia, PacketEventsEncoder source) {
        this(user, preVia);
        this.player = source.player;
        this.relocateOnCompression = source.relocateOnCompression;
        this.compressionHandled = source.compressionHandled;
        this.viaBackwardsFramedLogin = source.viaBackwardsFramedLogin;
        this.hold = source.hold;
    }

    public PacketEventsEncoder(PacketEventsEncoder encoder) {
        this(encoder.user, encoder.preVia, encoder);
        this.promise = encoder.promise;
        QueuedMessage entry;
        while ((entry = encoder.queuedMessages.poll()) != null) {
            this.queuedMessages.add(entry);
        }
    }

    public static PacketEventsEncoder forPreVia(User user, @Nullable PacketEventsEncoder normal) {
        return normal == null
                ? new PacketEventsEncoder(user, PreViaState.PRE_VIA)
                : new PacketEventsEncoder(user, PreViaState.PRE_VIA, normal);
    }

    public void setHold(Channel ch, boolean hold) throws Exception {
        if (this.hold == hold) {
            return;
        }
        this.hold = hold;
        // write all queued messages
        if (!hold && !this.queuedMessages.isEmpty()) {
            ChannelHandlerContext ctx = ch.pipeline().context(this);
            if (ctx == null) {
                this.releaseQueuedMessages(ch);
                return;
            }
            QueuedMessage queued;
            while ((queued = this.queuedMessages.poll()) != null) {
                this.write(ctx, queued.message, queued.promise);
            }
        }
    }

    private @Nullable PacketSendEvent handleClientBoundPacket(
            Channel channel, User user, Object player, ByteBuf buffer, boolean autoProtocolTranslation,
            ConnectionState connectionState, boolean clientListeners, ChannelPromise promise
    ) throws Exception {
        PacketSendEvent packetSendEvent = PacketEventsImplHelper.handleClientBoundPacket(
                channel, user, player, buffer, autoProtocolTranslation, connectionState, clientListeners);
        if (packetSendEvent != null && packetSendEvent.hasTasksAfterSend()) {
            promise.addListener((p) -> {
                for (Runnable task : packetSendEvent.getTasksAfterSend()) {
                    task.run();
                }
            });
        }
        return packetSendEvent;
    }

    @Override
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        // if we are told to hold all messages, add them to the queue
        if (this.hold && msg instanceof ByteBuf) {
            this.queuedMessages.add(new QueuedMessage(msg, promise));
            return;
        }

        // We must restore the old promise (in case we are stacking promises such as sending packets on send event)
        // If the old promise was successful, set it to null to avoid memory leaks.
        ChannelPromise oldPromise = this.promise != null && !this.promise.isSuccess() ? this.promise : null;
        if (NETTY_4_1_0) {
            // "unvoid" will just make sure we can actually add listeners to this promise...
            // since 1.21.6, mojang will give us void promises when they don't care about the result
            promise = promise.unvoid();
        }
        promise.addListener(p -> this.promise = oldPromise);
        this.promise = promise;

        if (msg instanceof ByteBuf) {
            // Netty does not release an outbound message when a handler throws. Track whether we
            // handed ownership to the next handler (or released it) so failures don't leak it.
            boolean handled = false;
            try {
                if (this.passViaBackwardsFramedLogin(ctx, (ByteBuf) msg)) {
                    ctx.write(msg, promise);
                    handled = true;
                    return;
                }
                this.maybeExpectViaBackwardsFramedLogin(ctx, (ByteBuf) msg);
                boolean needsRecompression = this.maybeRelocateForCompression(ctx, (ByteBuf) msg);
                ConnectionState connectionState = this.preVia == PreViaState.PRE_VIA ? this.user.getClientEncoderState() : this.user.getEncoderState();
                this.handleClientBoundPacket(ctx.channel(), this.user, this.player, (ByteBuf) msg,
                        this.preVia != PreViaState.PRE_VIA, connectionState, this.preVia == PreViaState.PRE_VIA, this.promise);

                // check if the packet got canceled
                if (!((ByteBuf) msg).isReadable()) {
                    handled = true;
                    ReferenceCountUtil.release(msg);
                    promise.trySuccess();
                    return; // abort handling
                }

                // no viaversion present, still call fallback handlers
                if (this.preVia == PreViaState.FALLBACK) {
                    this.handleClientBoundPacket(ctx.channel(), this.user, this.player, (ByteBuf) msg,
                            true, this.user.getClientEncoderState(), true, this.promise);

                    // check if the packet got canceled by a client-versioned listener
                    if (!((ByteBuf) msg).isReadable()) {
                        handled = true;
                        ReferenceCountUtil.release(msg);
                        promise.trySuccess();
                        return;
                    }
                }

                if (needsRecompression) {
                    PacketHandlerRelocation.compressBuffer(ctx, (ByteBuf) msg);
                }

                ctx.write(msg, promise);
                handled = true;
            } finally {
                if (!handled) {
                    ReferenceCountUtil.release(msg);
                }
            }
            return;
        }

        ctx.write(msg, promise);
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) {
        this.releaseQueuedMessages(ctx.channel());
    }

    public void releaseQueuedMessages(Channel channel) {
        QueuedMessage entry;
        while ((entry = this.queuedMessages.poll()) != null) {
            ReferenceCountUtil.release(entry.message);
            if (NETTY_4_1_0 && entry.promise != null && !entry.promise.isVoid()) {
                entry.promise.tryFailure(new IllegalStateException(this + " got dropped from pipeline " + channel));
            }
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        // Ignore how mojang sends DISCONNECT packets in the wrong state
        if (ExceptionUtil.isException(cause, InvalidDisconnectPacketSend.class)) {
            return;
        }

        boolean didWeCauseThis = ExceptionUtil.isException(cause, PacketProcessException.class);
        if (didWeCauseThis
                && (user == null || user.getEncoderState() != ConnectionState.HANDSHAKING)) {
            if (!SpigotReflectionUtil.isMinecraftServerInstanceDebugging()) {
                if (PacketEvents.getAPI().getSettings().isFullStackTraceEnabled()) {
                    cause.printStackTrace();
                } else {
                    PacketEvents.getAPI().getLogManager().warn(cause.getMessage());
                }
            }

            if (PacketEvents.getAPI().getSettings().isKickOnPacketExceptionEnabled()) {
                try {
                    if (user != null) {
                        user.sendPacket(new WrapperPlayServerDisconnect(Component.text("Invalid packet")));
                    }
                } catch (Exception ignored) { // There may (?) be an exception if the player is in the wrong state...
                    // Do nothing.
                }
                ctx.channel().close();
                if (player != null) {
                    FoliaScheduler.getEntityScheduler().runDelayed(player, (Plugin) PacketEvents.getAPI().getPlugin(), (o) -> player.kickPlayer("Invalid packet"), null, 1);
                }

                if (user != null && user.getProfile().getName() != null) {
                    PacketEvents.getAPI().getLogManager().warn("Disconnected " + user.getProfile().getName() + " due to an invalid packet!");
                }
            }
        }

        super.exceptionCaught(ctx, cause);
    }

    private boolean maybeRelocateForCompression(ChannelHandlerContext ctx, ByteBuf buffer) throws InvocationTargetException {
        if (this.compressionHandled || !this.relocateOnCompression
                || !PacketHandlerRelocation.isCompressionEnabled(ctx.pipeline())) {
            return false;
        }
        this.compressionHandled = true;
        return PacketHandlerRelocation.relocateForCompression(
                ctx, this.user, PacketHandlerRelocation.slotOf(this.preVia), buffer);
    }

    private void maybeExpectViaBackwardsFramedLogin(ChannelHandlerContext ctx, ByteBuf buffer) {
        if (this.preVia == PreViaState.PRE_VIA
                && this.user.getClientEncoderState() == ConnectionState.LOGIN
                && !PacketHandlerRelocation.isCompressionEnabled(ctx.pipeline())
                && ViaBackwardsLoginFraming.bridgesLateCompression(this.user)
                && ViaBackwardsLoginFraming.peekPacketId(buffer)
                == PacketType.Login.Server.SET_COMPRESSION.getId(this.user.getClientVersion())) {
            this.viaBackwardsFramedLogin = true;
        }
    }

    // ViaBackwards writes Login Finished already in the compressed format, so its id here is the uncompressed length
    // in front of it. Read it through the frame to move the client side on like a plain Login Success would, and pass
    // the bytes along as they are
    private boolean passViaBackwardsFramedLogin(ChannelHandlerContext ctx, ByteBuf buffer) {
        if (!this.viaBackwardsFramedLogin
                || this.user.getClientEncoderState() != ConnectionState.LOGIN
                || PacketHandlerRelocation.isCompressionEnabled(ctx.pipeline())) {
            return false;
        }
        ClientVersion version = this.user.getClientVersion();
        if (ViaBackwardsLoginFraming.peekFramedPacketId(buffer) != PacketType.Login.Server.LOGIN_SUCCESS.getId(version)) {
            return false;
        }
        this.viaBackwardsFramedLogin = false;
        if (version.isNewerThanOrEquals(ClientVersion.V_1_20_2)) {
            this.user.setClientEncoderState(ConnectionState.CONFIGURATION);
            // ViaBackwards reads the client's Login Acknowledged from that format next, the pre-via decoder has to too
            ChannelHandler decoder = ctx.pipeline().get(PacketHandlerRelocation.Slot.PRE_VIA.decoderName());
            if (decoder instanceof PacketEventsDecoder) {
                ((PacketEventsDecoder) decoder).viaBackwardsFramedAcknowledgement = true;
            }
        } else {
            this.user.setClientEncoderState(ConnectionState.PLAY);
            this.user.setClientDecoderState(ConnectionState.PLAY);
        }
        return true;
    }

    private static final class QueuedMessage {

        private final Object message;
        private final ChannelPromise promise;

        public QueuedMessage(Object message, ChannelPromise promise) {
            this.message = message;
            this.promise = promise;
        }
    }
}
