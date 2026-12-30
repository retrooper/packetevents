package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerChunkData;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ChunkDataTest extends BaseDummyAPITest {

    @ParameterizedTest
    @CsvSource({
            "V_1_9_2, '', 0",          // No count field
            "V_1_9_4, 00, 0",          // Explicit zero count
            "V_1_9_4, 010a000000, 1"   // One empty NBT compound
    })
    public void testTileEntityCount(ServerVersion server, String suffix, int count) {
        ClientVersion client = server.toClientVersion();
        User user = new User(new Object(), ConnectionState.PLAY, client, new UserProfile(UUID.randomUUID(), "test"));
        ByteBuf input = Unpooled.buffer();
        ByteBuf output = Unpooled.buffer();
        try {
            // Partial column with no sections or section data.
            input.writeInt(-2).writeInt(3).writeBoolean(false).writeByte(0).writeByte(0);
            input.writeBytes(ByteBufUtil.decodeHexDump(suffix));
            PacketType.Play.Server type = PacketType.Play.Server.CHUNK_DATA;
            PacketSendEvent event = new PacketSendEvent(type.getId(client), type, server,
                    user.getChannel(), user, null, input) {};
            WrapperPlayServerChunkData packet = new WrapperPlayServerChunkData(event);
            assertFalse(input.isReadable());
            assertEquals(count, packet.getColumn().getTileEntities().length);

            packet.setBuffer(output);
            packet.write();
            assertEquals(input.readerIndex(0), output);
        } finally {
            input.release();
            output.release();
        }
    }
}
