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
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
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
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus;

import java.util.List;

@ApiStatus.Internal
public class PacketEventsDecoder extends MessageToMessageDecoder<ByteBuf> {

    public User user;
    public Player player;
    public PreViaState preVia;
    // Set by the pre-via encoder once ViaBackwards wrote Login Finished in the compressed format, the client answers
    // in that format before the server can read it
    public boolean viaBackwardsFramedAcknowledgement;

    public PacketEventsDecoder(User user, PreViaState preVia) {
        this.user = user;
        this.preVia = preVia;
    }

    public PacketEventsDecoder(PacketEventsDecoder decoder) {
        this.user = decoder.user;
        this.player = decoder.player;
        this.preVia = decoder.preVia;
        this.viaBackwardsFramedAcknowledgement = decoder.viaBackwardsFramedAcknowledgement;
    }

    public void read(ChannelHandlerContext ctx, ByteBuf input, List<Object> out) throws Exception {
        try {
            if (this.passViaBackwardsFramedAcknowledgement(ctx, input, out)) {
                return;
            }
            // Without ViaVersion we still need to call previa listeners from the normal handler
            if (this.preVia == PreViaState.FALLBACK) {
                PacketEventsImplHelper.handleServerBoundPacket(ctx.channel(), this.user, this.player, input,
                        true, this.user.getClientDecoderState(), true);
            }

            ConnectionState connectionState = this.preVia == PreViaState.PRE_VIA
                    ? this.user.getClientDecoderState() : this.user.getDecoderState();
            PacketEventsImplHelper.handleServerBoundPacket(ctx.channel(), this.user, this.player, input,
                    this.preVia != PreViaState.PRE_VIA, connectionState, this.preVia == PreViaState.PRE_VIA);

            // don't forward canceled packets
            if (input.isReadable()) {
                out.add(ByteBufHelper.retain(input));
            }
        } catch (Throwable e) {
            // We must be sure all the exceptions caused by our handlers are PacketProcessExceptions
            // In the case we have thrown an exception that is not a PacketProcessException, let's wrap it in order to
            // allow exceptionCaught to handle it properly
            if (ExceptionUtil.isException(e, PacketProcessException.class)) {
                throw e;
            } else {
                throw new PacketProcessException(e);
            }
        }
    }

    // The client compresses its Login Acknowledged as soon as it got Set Compression, which can be before a 26.4+
    // server's own compression is up. ViaBackwards then reads it from the compressed format itself, the uncompressed
    // length landing where the packet id would be, from the first packet after its framed Login Finished that reads as
    // a Login Start or an Encryption Response. Take the same packet, move the client side on and pass it to Via as it is
    private boolean passViaBackwardsFramedAcknowledgement(ChannelHandlerContext ctx, ByteBuf input, List<Object> out) {
        if (!this.viaBackwardsFramedAcknowledgement) {
            return false;
        }
        int dataLength = ViaBackwardsLoginFraming.peekPacketId(input);
        if (dataLength != 0 && dataLength != 1) {
            return false;
        }
        this.viaBackwardsFramedAcknowledgement = false;
        if (this.user.getClientDecoderState() != ConnectionState.LOGIN
                || PacketHandlerRelocation.isDecompressionEnabled(ctx.pipeline())
                || !ViaBackwardsLoginFraming.isFramedEmptyPacket(input,
                PacketType.Login.Client.LOGIN_SUCCESS_ACK.getId(this.user.getClientVersion()))) {
            return false;
        }
        this.user.setClientDecoderState(ConnectionState.CONFIGURATION);
        out.add(ByteBufHelper.retain(input));
        return true;
    }

    @Override
    public void decode(ChannelHandlerContext ctx, ByteBuf buffer, List<Object> out) throws Exception {
        if (buffer.isReadable()) {
            read(ctx, buffer, out);
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        // If we didn't cause the exception, let the server handle it.
        if (!ExceptionUtil.isException(cause, PacketProcessException.class)) {
            super.exceptionCaught(ctx, cause);
            return;
        }

        boolean debug = PacketEvents.getAPI().getSettings().isDebugEnabled() || SpigotReflectionUtil.isMinecraftServerInstanceDebugging();
        // We log exceptions only if the server is in debug mode or the player is fully connected to the server.
        if (debug || (user != null && user.getDecoderState() != ConnectionState.HANDSHAKING)) {
            if (PacketEvents.getAPI().getSettings().isFullStackTraceEnabled()) {
                String state = user != null ? user.getDecoderState().name() : "null";
                String clientVersion = user != null ? user.getClientVersion().getReleaseName() : "null";
                String username = user != null && user.getProfile().getName() != null ? user.getProfile().getName() : player != null ? player.getName() : "null";

                PacketEvents.getAPI().getLogManager().warn("An error occurred while processing a packet from " + username +
                        " (state: " + state +
                        ", clientVersion: " + clientVersion +
                        ", serverVersion: " + PacketEvents.getAPI().getServerManager().getVersion().getReleaseName() +
                        ", preVia: " + this.preVia + ")", cause);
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

    @Override
    public void userEventTriggered(final ChannelHandlerContext ctx, final Object event) throws Exception {
        if (PacketHandlerRelocation.COMPRESSION_ENABLED_EVENT == null || event != PacketHandlerRelocation.COMPRESSION_ENABLED_EVENT) {
            super.userEventTriggered(ctx, event);
            return;
        }

        PacketHandlerRelocation.handleCompressionEnabledEvent(
                ctx.channel(), this.user, PacketHandlerRelocation.slotOf(this.preVia));
        super.userEventTriggered(ctx, event);
    }

}
