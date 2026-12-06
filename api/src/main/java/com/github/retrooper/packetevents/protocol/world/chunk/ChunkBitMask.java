package com.github.retrooper.packetevents.protocol.world.chunk;

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;

import java.util.BitSet;

@ApiStatus.Internal
public class ChunkBitMask {

    private ChunkBitMask() {
    }

    public static long[] readBitSetLongs(PacketWrapper<?> packet) {
        return packet.readLongArray();
    }

    public static BitSet readChunkMask(PacketWrapper<?> packet) {
        if (packet.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_3)) {
            return BitSet.valueOf(packet.readByteArray());
        }
        return BitSet.valueOf(readBitSetLongs(packet));
    }

    public static void writeChunkMask(PacketWrapper<?> packet, BitSet chunkMask) {
        if (packet.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_3)) {
            packet.writeByteArray(chunkMask.toByteArray());
            return;
        }
        packet.writeLongArray(chunkMask.toLongArray());
    }

}
