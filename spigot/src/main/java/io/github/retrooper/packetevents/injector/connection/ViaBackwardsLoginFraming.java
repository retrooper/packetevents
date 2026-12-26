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

package io.github.retrooper.packetevents.injector.connection;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import io.netty.buffer.ByteBuf;
import org.jetbrains.annotations.ApiStatus;

import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

// A 26.4+ server only turns compression on once the client has acked its options, older clients turn it on right
// after Set Compression. ViaBackwards bridges the two itself (Protocol26_4To26_3): it holds the server's threshold
// back, sends the client a plain Set Compression, writes Login Finished already in the compressed format and reads
// the client's Login Acknowledged in that format until the server's own compression is up. The pre-via handlers sit
// on that path, so they read those packets through the frame to keep the client-side state moving
@ApiStatus.Internal
public final class ViaBackwardsLoginFraming {

    private ViaBackwardsLoginFraming() {
    }

    public static boolean bridgesLateCompression(User user) {
        return user.getClientVersion().isOlderThan(ClientVersion.V_26_4)
                && PacketEvents.getAPI().getServerManager().getVersion().isNewerThanOrEquals(ServerVersion.V_26_4);
    }

    // The id of an unframed packet, -1 if there isn't one
    public static int peekPacketId(ByteBuf buffer) {
        return readVarInt(buffer.duplicate());
    }

    // The id of the packet a compressed format frame holds, -1 if the buffer isn't one
    public static int peekFramedPacketId(ByteBuf buffer) {
        byte[] packet = unframe(buffer, 5);
        return packet == null ? -1 : readVarInt(packet);
    }

    // Whether the buffer is a compressed format frame holding only this packet id, which is all Login Acknowledged is.
    // Read the way ViaBackwards reads it: an uncompressed length of 0 and the id as it is, or 1 and the id deflated
    public static boolean isFramedEmptyPacket(ByteBuf buffer, int packetId) {
        ByteBuf frame = buffer.duplicate();
        int dataLength = readVarInt(frame);
        if (dataLength == 0) {
            return frame.readableBytes() == 1 && (frame.readByte() & 0xFF) == packetId;
        }
        if (dataLength != 1 || !frame.isReadable()) {
            return false;
        }

        byte[] compressed = new byte[frame.readableBytes()];
        frame.readBytes(compressed);
        Inflater inflater = new Inflater();
        try {
            inflater.setInput(compressed);
            byte[] packet = new byte[1];
            return inflater.inflate(packet) == 1 && (packet[0] & 0xFF) == packetId;
        } catch (DataFormatException e) {
            return false;
        } finally {
            inflater.end();
        }
    }

    // Up to limit bytes of the packet in a compressed format frame: the uncompressed length first, 0 when the rest
    // is the packet as it is, else the rest is the packet deflated
    private static byte[] unframe(ByteBuf buffer, int limit) {
        ByteBuf frame = buffer.duplicate();
        int dataLength = readVarInt(frame);
        if (dataLength < 0 || !frame.isReadable()) {
            return null;
        }
        if (dataLength == 0) {
            byte[] packet = new byte[Math.min(frame.readableBytes(), limit)];
            frame.readBytes(packet);
            return packet;
        }

        byte[] compressed = new byte[frame.readableBytes()];
        frame.readBytes(compressed);
        Inflater inflater = new Inflater();
        try {
            inflater.setInput(compressed);
            byte[] packet = new byte[Math.min(dataLength, limit)];
            int read = inflater.inflate(packet);
            return read == 0 ? null : read == packet.length ? packet : Arrays.copyOf(packet, read);
        } catch (DataFormatException e) {
            return null;
        } finally {
            inflater.end();
        }
    }

    private static int readVarInt(ByteBuf buffer) {
        int value = 0;
        for (int i = 0; i < 5; i++) {
            if (!buffer.isReadable()) {
                return -1;
            }
            byte b = buffer.readByte();
            value |= (b & 0x7F) << (i * 7);
            if ((b & 0x80) == 0) {
                return value;
            }
        }
        return -1;
    }

    private static int readVarInt(byte[] bytes) {
        int value = 0;
        for (int i = 0; i < 5 && i < bytes.length; i++) {
            value |= (bytes[i] & 0x7F) << (i * 7);
            if ((bytes[i] & 0x80) == 0) {
                return value;
            }
        }
        return -1;
    }
}
