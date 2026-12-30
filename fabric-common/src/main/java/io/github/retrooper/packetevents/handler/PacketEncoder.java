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

package io.github.retrooper.packetevents.handler;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.event.ProtocolPacketEvent;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.protocol.PacketSide;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.util.PacketEventsImplHelper;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
@ApiStatus.Internal
public class PacketEncoder extends ChannelOutboundHandlerAdapter {

    private final PacketSide side;
    public User user;
    public @Nullable Object player;

    public PacketEncoder(PacketSide side, User user) {
        this.side = side;
        this.user = user;
    }

    @Override
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        if (!(msg instanceof ByteBuf in) || !in.isReadable()) {
            ctx.write(msg, promise);
            return;
        }

        ProtocolPacketEvent event;
        try {
            event = PacketEventsImplHelper.handlePacket(ctx.channel(),
                    this.user, this.player, in, false, this.side);
        } catch (Throwable throwable) {
            in.release();
            throw throwable;
        }
        if (in.isReadable()) {
            ctx.write(in, promise);
        } else {
            in.release();
            promise.setSuccess();
        }

        // TODO why do these tasks only exist for the "send" (clientbound) event?
        if (event instanceof PacketSendEvent sendEvent && sendEvent.hasTasksAfterSend()) {
            for (Runnable task : sendEvent.getTasksAfterSend()) {
                try {
                    task.run();
                } catch (Throwable throwable) {
                    throw new PacketProcessException("Error while handling post-send-task " + task + " for " + event, throwable);
                }
            }
        }
    }
}
