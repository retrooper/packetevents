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

package io.github.retrooper.packetevents.manager.protocol;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.protocol.ProtocolManager;
import com.github.retrooper.packetevents.netty.channel.ChannelHelper;
import com.github.retrooper.packetevents.protocol.ProtocolVersion;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import io.github.retrooper.packetevents.util.protocolsupport.ProtocolSupportUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;

public class ProtocolManagerImpl implements ProtocolManager {
    private ProtocolVersion platformVersion;

    //TODO Implement
    private ProtocolVersion resolveVersionNoCache() {
        return ProtocolVersion.UNKNOWN;
    }

    @Override
    public ProtocolVersion getPlatformVersion() {
        if (platformVersion == null) {
            platformVersion = resolveVersionNoCache();
        }
        return platformVersion;
    }

    @Override
    public void sendPacket(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            //When ProtocolSupport is available, and we send a message through their logic handler,
            //we must retain the message.
            if (ProtocolSupportUtil.isAvailable() && byteBuf instanceof ByteBuf) {
                ((ByteBuf) byteBuf).retain();
            }
            ChannelHelper.writeAndFlush(channel, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void sendPacketSilently(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            //Only call the encoders after ours in the pipeline.
            //Here we do not need to retain when ProtocolSupport is present
            ChannelHelper.writeAndFlushInContext(channel, PacketEvents.ENCODER_NAME, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void writePacket(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            //Write to all encoders.
            //When ProtocolSupport is available, and we send a message through their logic handler,
            //we must retain the message.
            if (ProtocolSupportUtil.isAvailable() && byteBuf instanceof ByteBuf) {
                ((ByteBuf) byteBuf).retain();
            }
            ChannelHelper.write(channel, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void writePacketSilently(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            //Only call the encoders after ours in the pipeline
            //Here we do not need to retain when ProtocolSupport is present
            ChannelHelper.writeInContext(channel, PacketEvents.ENCODER_NAME, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void receivePacket(Object channel, Object byteBuf) {
        if (!((Channel) channel).eventLoop().inEventLoop()) {
            runReceiveInEventLoop(channel, byteBuf, () -> this.receivePacket0(channel, byteBuf));
            return;
        }
        this.receivePacket0(channel, byteBuf);
    }

    private void receivePacket0(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            if (ChannelHelper.getPipelineHandler(channel, "via-decoder") != null) {
                ChannelHelper.fireChannelReadInContext(channel, "via-decoder", byteBuf);
            } else if (ChannelHelper.getPipelineHandler(channel, "ps_decoder_transformer") != null) {
                ChannelHelper.fireChannelReadInContext(channel, "ps_decoder_transformer", byteBuf);
            } else if (ChannelHelper.getPipelineHandler(channel, "decompress") != null) {
                ChannelHelper.fireChannelReadInContext(channel, "decompress", byteBuf);
            } else {
                // The buffer starts with a packet ID. Even on encrypted connections the
                // splitter follows decryption and would interpret that ID as a frame length.
                ChannelHelper.fireChannelReadInContext(channel, "splitter", byteBuf);
            }
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    @Override
    public void receivePacketSilently(Object channel, Object byteBuf) {
        if (!((Channel) channel).eventLoop().inEventLoop()) {
            runReceiveInEventLoop(channel, byteBuf, () -> this.receivePacketSilently0(channel, byteBuf));
            return;
        }
        this.receivePacketSilently0(channel, byteBuf);
    }

    private void receivePacketSilently0(Object channel, Object byteBuf) {
        if (ChannelHelper.isOpen(channel)) {
            ChannelHelper.fireChannelReadInContext(channel, PacketEvents.DECODER_NAME, byteBuf);
        } else {
            ((ByteBuf) byteBuf).release();
        }
    }

    private static void runReceiveInEventLoop(Object channel, Object byteBuf, Runnable task) {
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
        if (user.getClientVersion() == null) {
            return ClientVersion.UNKNOWN;
        }
        return user.getClientVersion();
    }
}
