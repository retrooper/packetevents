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

package io.github.retrooper.packetevents.impl.netty.manager.protocol;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.netty.channel.ChannelHelper;
import com.github.retrooper.packetevents.protocol.ProtocolVersion;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import org.jetbrains.annotations.Nullable;

public abstract class ProtocolManagerAbstract implements ProtocolManager {
    @Override
    public abstract ProtocolVersion getPlatformVersion();

    @Override
    public void sendPacket(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            ChannelHelper.writeAndFlush(channel, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void sendPacketSilently(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            ChannelHelper.writeAndFlushInContext(channel, PacketEvents.ENCODER_NAME, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void writePacket(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            ChannelHelper.write(channel, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void writePacketSilently(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            ChannelHelper.writeInContext(channel, PacketEvents.ENCODER_NAME, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void receivePacket(Object channel, Object byteBuf) {
        this.receivePacket0((Channel) channel, byteBuf, false);
    }

    @Override
    public void receivePacketSilently(Object channel, Object byteBuf) {
        this.receivePacket0((Channel) channel, byteBuf, true);
    }

    private void receivePacket0(Channel channel, Object byteBuf, boolean silent) {
        if (!channel.eventLoop().inEventLoop()) {
            runInEventLoop(channel, byteBuf, () -> this.receivePacket0(channel, byteBuf, silent));
            return;
        }
        if (!channel.isOpen()) {
            ((ByteBuf) byteBuf).release();
            return;
        }

        ChannelPipeline pipeline = channel.pipeline();
        ChannelHandlerContext context;
        try {
            context = this.getReceiveContext(pipeline, silent);
        } catch (RuntimeException | Error t) {
            ((ByteBuf) byteBuf).release();
            throw t;
        }
        // Once the read starts the pipeline owns the buffer.
        if (context != null) {
            context.fireChannelRead(byteBuf);
        } else {
            pipeline.fireChannelRead(byteBuf);
        }
    }

    /** The last handler to skip, or null for a pipeline with no transport codecs. */
    protected @Nullable ChannelHandlerContext getReceiveContext(ChannelPipeline pipeline, boolean silent) {
        if (silent) {
            ChannelHandlerContext decoder = pipeline.context(PacketEvents.DECODER_NAME);
            if (decoder == null) {
                throw new IllegalStateException("PacketEvents decoder is missing");
            }
            return decoder;
        }

        // A proxy wrapper already contains a single uncompressed client-version packet.
        // Keep PacketEvents and downstream translators in the inbound path.
        ChannelHandlerContext context = pipeline.context("compression-decoder"); // Velocity
        if (context == null) {
            context = pipeline.context("decompress"); // BungeeCord
        }
        return context != null ? context : pipeline.context("frame-decoder");
    }

    private static void runInEventLoop(Object channel, Object byteBuf, Runnable task) {
        try {
            ((Channel) channel).eventLoop().execute(task);
        } catch (Throwable t) {
            ((ByteBuf) byteBuf).release();
            throw t;
        }
    }

    @Override
    public ClientVersion getClientVersion(Object channel) {
        User user = getUser(channel);
        ClientVersion version = user.getClientVersion();
        if (version == null) {
            //TODO Change to getPlatformVersion()
            //Assume client version is same as the server version
            version = ClientVersion.getById(PacketEvents.getAPI().getServerManager().getVersion().getProtocolVersion());
        }
        return version;
    }
}
