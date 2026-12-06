package com.github.retrooper.packetevents.protocol.world.chunk;

import com.github.retrooper.packetevents.wrapper.PacketWrapper;

import java.util.BitSet;

public class LightData implements Cloneable {
    private boolean trustEdges;
    private BitSet blockLightMask;
    private BitSet skyLightMask;
    private BitSet emptyBlockLightMask;
    private BitSet emptySkyLightMask;
    private int skyLightCount;
    private int blockLightCount;
    private byte[][] skyLightArray;
    private byte[][] blockLightArray;

    public LightData() {
    }

    public LightData(boolean trustEdges, BitSet blockLightMask, BitSet skyLightMask, BitSet emptyBlockLightMask, BitSet emptySkyLightMask, int skyLightCount, int blockLightCount, byte[][] skyLightArray, byte[][] blockLightArray) {
        this.trustEdges = trustEdges;
        this.blockLightMask = blockLightMask;
        this.skyLightMask = skyLightMask;
        this.emptyBlockLightMask = emptyBlockLightMask;
        this.emptySkyLightMask = emptySkyLightMask;
        this.skyLightCount = skyLightCount;
        this.blockLightCount = blockLightCount;
        this.skyLightArray = skyLightArray;
        this.blockLightArray = blockLightArray;
    }

    @Override
    public LightData clone() {
        try {
            LightData clone = (LightData) super.clone();
            clone.blockLightMask = (BitSet) blockLightMask.clone();
            clone.skyLightMask = (BitSet) skyLightMask.clone();
            clone.emptyBlockLightMask = (BitSet) emptyBlockLightMask.clone();
            clone.emptySkyLightMask = (BitSet) emptySkyLightMask.clone();
            clone.skyLightArray = skyLightArray.clone();
            clone.blockLightArray = blockLightArray.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public boolean isTrustEdges() {
        return trustEdges;
    }

    public void setTrustEdges(boolean trustEdges) {
        this.trustEdges = trustEdges;
    }

    public BitSet getBlockLightMask() {
        return blockLightMask;
    }

    public void setBlockLightMask(BitSet blockLightMask) {
        this.blockLightMask = blockLightMask;
    }

    public BitSet getSkyLightMask() {
        return skyLightMask;
    }

    public void setSkyLightMask(BitSet skyLightMask) {
        this.skyLightMask = skyLightMask;
    }

    public BitSet getEmptyBlockLightMask() {
        return emptyBlockLightMask;
    }

    public void setEmptyBlockLightMask(BitSet emptyBlockLightMask) {
        this.emptyBlockLightMask = emptyBlockLightMask;
    }

    public BitSet getEmptySkyLightMask() {
        return emptySkyLightMask;
    }

    public void setEmptySkyLightMask(BitSet emptySkyLightMask) {
        this.emptySkyLightMask = emptySkyLightMask;
    }

    public int getSkyLightCount() {
        return skyLightCount;
    }

    public void setSkyLightCount(int skyLightCount) {
        this.skyLightCount = skyLightCount;
    }

    public int getBlockLightCount() {
        return blockLightCount;
    }

    public void setBlockLightCount(int blockLightCount) {
        this.blockLightCount = blockLightCount;
    }

    public byte[][] getSkyLightArray() {
        return skyLightArray;
    }

    public void setSkyLightArray(byte[][] skyLightArray) {
        this.skyLightArray = skyLightArray;
    }

    public byte[][] getBlockLightArray() {
        return blockLightArray;
    }

    public void setBlockLightArray(byte[][] blockLightArray) {
        this.blockLightArray = blockLightArray;
    }

    public static LightData read(PacketWrapper<?> packet) {
        LightData lightData = new LightData();

        lightData.skyLightMask = ChunkBitMask.readChunkMask(packet);
        lightData.blockLightMask = ChunkBitMask.readChunkMask(packet);
        lightData.emptySkyLightMask = ChunkBitMask.readChunkMask(packet);
        lightData.emptyBlockLightMask = ChunkBitMask.readChunkMask(packet);

        lightData.skyLightCount = packet.readVarInt();
        lightData.skyLightArray = new byte[lightData.skyLightCount][];
        for (int i = 0; i < lightData.skyLightCount; i++) {
            lightData.skyLightArray[i] = packet.readByteArray();
        }

        lightData.blockLightCount = packet.readVarInt();
        lightData.blockLightArray = new byte[lightData.blockLightCount][];
        for (int i = 0; i < lightData.blockLightCount; i++) {
            lightData.blockLightArray[i] = packet.readByteArray();
        }

        return lightData;
    }

    public static void write(PacketWrapper<?> packet, LightData lightData) {
        ChunkBitMask.writeChunkMask(packet, lightData.skyLightMask);
        ChunkBitMask.writeChunkMask(packet, lightData.blockLightMask);
        ChunkBitMask.writeChunkMask(packet, lightData.emptySkyLightMask);
        ChunkBitMask.writeChunkMask(packet, lightData.emptyBlockLightMask);

        packet.writeVarInt(lightData.skyLightCount);
        for (int i = 0; i < lightData.skyLightCount; i++) {
            packet.writeByteArray(lightData.skyLightArray[i]);
        }

        packet.writeVarInt(lightData.blockLightCount);
        for (int i = 0; i < lightData.blockLightCount; i++) {
            packet.writeByteArray(lightData.blockLightArray[i]);
        }
    }
}
