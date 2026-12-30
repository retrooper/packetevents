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


/*
 * MIT License

 * Copyright (c) 2021 Andrew Steinborn

 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:

 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.

 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.github.retrooper.packetevents.wrapper;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.binary.BinaryBuffer;
import com.github.retrooper.packetevents.binary.BinaryBufferType;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.event.ProtocolPacketEvent;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.manager.server.VersionComparison;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.netty.channel.ChannelHelper;
import com.github.retrooper.packetevents.protocol.PacketSide;
import com.github.retrooper.packetevents.protocol.chat.ChatType;
import com.github.retrooper.packetevents.protocol.chat.ChatTypes;
import com.github.retrooper.packetevents.protocol.chat.LastSeenMessages;
import com.github.retrooper.packetevents.protocol.chat.MessageSignature;
import com.github.retrooper.packetevents.protocol.chat.Node;
import com.github.retrooper.packetevents.protocol.chat.Parsers;
import com.github.retrooper.packetevents.protocol.chat.Parsers.Parser;
import com.github.retrooper.packetevents.protocol.chat.RemoteChatSession;
import com.github.retrooper.packetevents.protocol.chat.SignedCommandArgument;
import com.github.retrooper.packetevents.protocol.chat.SuggestionType;
import com.github.retrooper.packetevents.protocol.chat.SuggestionTypes;
import com.github.retrooper.packetevents.protocol.chat.filter.FilterMask;
import com.github.retrooper.packetevents.protocol.chat.filter.FilterMaskType;
import com.github.retrooper.packetevents.protocol.component.ComponentType;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.entity.data.EntityDataType;
import com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import com.github.retrooper.packetevents.protocol.entity.data.EntityMetadataProvider;
import com.github.retrooper.packetevents.protocol.entity.villager.VillagerData;
import com.github.retrooper.packetevents.protocol.entity.villager.profession.VillagerProfession;
import com.github.retrooper.packetevents.protocol.entity.villager.profession.VillagerProfessions;
import com.github.retrooper.packetevents.protocol.entity.villager.type.VillagerType;
import com.github.retrooper.packetevents.protocol.entity.villager.type.VillagerTypes;
import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.item.ItemStackSerialization;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntity;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.nbt.NBTEnd;
import com.github.retrooper.packetevents.protocol.nbt.NBTLimiter;
import com.github.retrooper.packetevents.protocol.nbt.codec.NBTCodec;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.GameMode;
import com.github.retrooper.packetevents.protocol.player.PublicProfileKey;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.recipe.data.MerchantItemCost;
import com.github.retrooper.packetevents.protocol.recipe.data.MerchantOffer;
import com.github.retrooper.packetevents.protocol.world.Dimension;
import com.github.retrooper.packetevents.protocol.world.WorldBlockPosition;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.util.Either;
import com.github.retrooper.packetevents.util.KnownPack;
import com.github.retrooper.packetevents.util.MathUtil;
import com.github.retrooper.packetevents.util.StringUtil;
import com.github.retrooper.packetevents.util.Vector3i;
import com.github.retrooper.packetevents.util.adventure.AdventureSerializer;
import com.github.retrooper.packetevents.util.crypto.MinecraftEncryptionUtil;
import com.github.retrooper.packetevents.util.crypto.SaltSignature;
import com.github.retrooper.packetevents.util.crypto.SignatureData;
import com.github.retrooper.packetevents.util.mappings.GlobalRegistryHolder;
import com.github.retrooper.packetevents.util.mappings.IRegistry;
import com.github.retrooper.packetevents.util.mappings.IRegistryHolder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.ApiStatus.Experimental;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;

public class PacketWrapper<T extends PacketWrapper<T>> {
    @Nullable
    public Object buffer;
    @Nullable
    public BinaryBuffer binaryBuffer;

    @ApiStatus.Internal
    public final Object bufferLock = new Object();

    protected ClientVersion clientVersion;
    protected ServerVersion serverVersion;
    private PacketTypeData packetTypeData;
    // For sending chunk data packets, which need this data
    @Nullable
    protected User user;
    protected IRegistryHolder registries = GlobalRegistryHolder.INSTANCE;
    private byte componentDepth;

    private static final int MODERN_MESSAGE_LENGTH = 262144;
    private static final int LEGACY_MESSAGE_LENGTH = 32767;
    private static final int MAX_INITIAL_COLLECTION_CAPACITY = 1024;
    private static final byte MAX_COMPONENT_DEPTH = Integer.getInteger("packetevents.max-component-depth", 16).byteValue();

    public PacketWrapper(ClientVersion clientVersion, ServerVersion serverVersion, int packetID) {
        if (packetID == -1) {
            throw new IllegalArgumentException("Packet does not exist on this protocol version!");
        }
        this.clientVersion = clientVersion;
        this.serverVersion = serverVersion;
        this.buffer = null;
        this.binaryBuffer = null;
        this.packetTypeData = new PacketTypeData(null, packetID);
    }

    public PacketWrapper(PacketReceiveEvent event) {
        this(event, true);
    }

    public PacketWrapper(PacketReceiveEvent event, boolean readData) {
        this.clientVersion = event.getUser().getClientVersion();
        this.serverVersion = event.getServerVersion();
        this.user = event.getUser();
        this.buffer = event.getByteBuf();
        this.binaryBuffer = new BinaryBuffer(this.buffer);
        this.packetTypeData = new PacketTypeData(event.getPacketType(), event.getPacketId());
        if (readData) {
            readEvent(event);
        }
    }

    public PacketWrapper(PacketSendEvent event) {
        this(event, true);
    }

    public PacketWrapper(PacketSendEvent event, boolean readData) {
        this.clientVersion = event.getUser().getClientVersion();
        this.serverVersion = event.getServerVersion();
        this.buffer = event.getByteBuf();
        this.binaryBuffer = new BinaryBuffer(this.buffer);
        this.packetTypeData = new PacketTypeData(event.getPacketType(), event.getPacketId());
        this.user = event.getUser();
        if (readData) {
            readEvent(event);
        }
    }

    public PacketWrapper(int packetID, ClientVersion clientVersion) {
        this(clientVersion, PacketEvents.getAPI().getServerManager().getVersion(), packetID);
    }

    public PacketWrapper(int packetID) {
        if (packetID == -1) {
            throw new IllegalArgumentException("Packet does not exist on this protocol version!");
        }
        this.clientVersion = ClientVersion.UNKNOWN;
        this.serverVersion = PacketEvents.getAPI().getServerManager().getVersion();
        this.buffer = null;
        this.packetTypeData = new PacketTypeData(null, packetID);
    }

    public PacketWrapper(PacketTypeCommon packetType) {
        this.clientVersion = ClientVersion.UNKNOWN;
        this.serverVersion = PacketEvents.getAPI().getServerManager().getVersion();
        this.buffer = null;
        int id = packetType.getId(this.serverVersion.toClientVersion());
        this.packetTypeData = new PacketTypeData(packetType, id);
    }

    public static PacketWrapper<?> createDummyWrapper(ClientVersion version) {
        return new PacketWrapper<>(version, version.toServerVersion(), -2);
    }

    public static PacketWrapper<?> createUniversalPacketWrapper(Object byteBuf) {
        return createUniversalPacketWrapper(byteBuf, PacketEvents.getAPI().getServerManager().getVersion());
    }

    public static PacketWrapper<?> createUniversalPacketWrapper(Object byteBuf, ServerVersion version) {
        PacketWrapper<?> wrapper = new PacketWrapper<>(ClientVersion.UNKNOWN, version, -2);
        wrapper.buffer = byteBuf;
        return wrapper;
    }

    public static int getChunkX(long chunkKey) {
        return (int) (chunkKey & 0xFFFFFFFFL);
    }

    public static int getChunkZ(long chunkKey) {
        return (int) ((chunkKey >>> 32) & 0xFFFFFFFFL);
    }

    public static long getChunkKey(int chunkX, int chunkZ) {
        return (long) chunkX & 0xFFFFFFFFL | ((long) chunkZ & 0xFFFFFFFFL) << 32;
    }

    @ApiStatus.Internal
    public final void prepareForSend(Object channel, boolean outgoing, boolean proxy) {
        // Null means the packet was manually created and wasn't sent by the server itself
        // A reference count of 0 means that the packet was freed (it was already sent)
        if (buffer == null || ByteBufHelper.refCnt(buffer) == 0) {
            buffer = ChannelHelper.pooledByteBuf(channel);
        }

        //On proxies, we must rewrite the packet ID in a format compatible for the targeted client version
        if (proxy) {
            User user = PacketEvents.getAPI().getProtocolManager().getUser(channel);
            if (packetTypeData.getPacketType() == null) {
                //Get the packet type with the local version packet type mappings.
                packetTypeData.setPacketType(PacketType.getById(outgoing ? PacketSide.SERVER : PacketSide.CLIENT,
                        user.getConnectionState(), serverVersion.toClientVersion(), packetTypeData.getNativePacketId()));
            }
            //Change local version to user version so that the packet can be processed correctly.
            serverVersion = user.getClientVersion().toServerVersion();
            int id = packetTypeData.getPacketType().getId(user.getClientVersion());
            writeVarInt(id);
        } else {
            writeVarInt(packetTypeData.getNativePacketId());
        }
        write();
    }

    @ApiStatus.Internal
    public final void prepareForSend(Object channel, boolean outgoing) {
        prepareForSend(channel, outgoing, PacketEvents.getAPI().getInjector().isProxy());
    }

    public void read() {
    }

    public void write() {

    }

    //TODO Rename to copyFrom, as it copies data from the passed in wrapper.
    public void copy(T wrapper) {

    }

    //TODO public void transform(int protocolVersion) {}
    //Current idea change server version, but still think more

    public final void readEvent(ProtocolPacketEvent event) {
        try {
            PacketWrapper<?> last = event.getLastUsedWrapper();
            if (this.getClass().isInstance(last)) {
                copy((T) last);
            } else {
                read();
            }
        } catch (PacketProcessException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new PacketProcessException(exception);
        }
        event.setLastUsedWrapper(this);
    }

    public ClientVersion getClientVersion() {
        return clientVersion;
    }

    public void setClientVersion(ClientVersion clientVersion) {
        this.clientVersion = clientVersion;
    }

    public final ServerVersion getServerVersion() {
        return serverVersion;
    }

    public void setServerVersion(ServerVersion serverVersion) {
        this.serverVersion = serverVersion;
    }

    public Object getBuffer() {
        return buffer;
    }

    public void setBuffer(Object buffer) {
        this.buffer = buffer;
        this.binaryBuffer = new BinaryBuffer(buffer);
    }

    /**
     * Gets the Packet ID for the current platform version
     *
     * @return Packet ID
     * @deprecated Use {@link #getNativePacketId()}
     */
    @Deprecated
    public int getPacketId() {
        return getNativePacketId();
    }

    /**
     * Sets the Packet ID for the current platform version
     *
     * @deprecated Use {@link #setNativePacketId(int)}
     */
    @Deprecated
    public void setPacketId(int packetID) {
        setNativePacketId(packetID);
    }

    public int getNativePacketId() {
        return packetTypeData.getNativePacketId();
    }

    public void setNativePacketId(int nativePacketId) {
        this.packetTypeData.setNativePacketId(nativePacketId);
    }

    @ApiStatus.Internal
    public PacketTypeData getPacketTypeData() {
        return packetTypeData;
    }

    public int getMaxMessageLength() {
        return serverVersion.isNewerThanOrEquals(ServerVersion.V_1_13) ? MODERN_MESSAGE_LENGTH : LEGACY_MESSAGE_LENGTH;
    }

    @Deprecated
    public void resetByteBuf() {
        ByteBufHelper.clear(buffer);
    }

    public void resetBuffer() {
        ByteBufHelper.clear(buffer);
        // TODO: Potentially use {@link BinaryBuffer#reset()} instead?
    }

    public byte readByte() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.BYTE);
        }
        return ByteBufHelper.readByte(buffer);
    }

    public void writeByte(int value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.BYTE, (byte) value);
            return;
        }
        ByteBufHelper.writeByte(buffer, value);
    }

    public short readUnsignedByte() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.UBYTE);
        }
        return ByteBufHelper.readUnsignedByte(buffer);
    }

    public boolean readBoolean() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.BOOLEAN);
        }
        return readByte() != 0;
    }

    public void writeBoolean(boolean value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.BOOLEAN, value);
            return;
        }
        writeByte(value ? 1 : 0);
    }

    public int readInt() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.INT);
        }
        return ByteBufHelper.readInt(buffer);
    }

    public void writeInt(int value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.INT, value);
            return;
        }
        ByteBufHelper.writeInt(buffer, value);
    }

    public long readUnsignedInt() {
        return ByteBufHelper.readUnsignedInt(buffer);
    }

    public int readMedium() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.MEDIUM);
        }
        return ByteBufHelper.readMedium(buffer);
    }

    public void writeMedium(int value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.MEDIUM, value);
            return;
        }
        ByteBufHelper.writeMedium(buffer, value);
    }

    public int readVarInt() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.VAR_INT);
        }
        int value = 0;
        int length = 0;
        byte currentByte;
        do {
            currentByte = readByte();
            value |= (currentByte & 0x7F) << (length * 7);
            length++;
            if (length > 5) {
                throw new RuntimeException("VarInt is too large. Must be smaller than 5 bytes.");
            }
        } while ((currentByte & 0x80) == 0x80);
        return value;
    }

    public void writeVarInt(int value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.VAR_INT, value);
            return;
        }
        /* Got this code/optimization from https://steinborn.me/posts/performance/how-fast-can-you-write-a-varint/
         * Copyright and permission notice above (above the class).
         * Steinborn's post says that the code is under the MIT, last accessed 29.06.2024.
         */
        if ((value & (0xFFFFFFFF << 7)) == 0) {
            writeByte(value);
        } else if ((value & (0xFFFFFFFF << 14)) == 0) {
            int w = (value & 0x7F | 0x80) << 8 | (value >>> 7);
            writeShort(w);
        } else if ((value & (0xFFFFFFFF << 21)) == 0) {
            int w = (value & 0x7F | 0x80) << 16 | ((value >>> 7) & 0x7F | 0x80) << 8 | (value >>> 14);
            writeMedium(w);
        } else if ((value & (0xFFFFFFFF << 28)) == 0) {
            int w = (value & 0x7F | 0x80) << 24 | (((value >>> 7) & 0x7F | 0x80) << 16)
                    | ((value >>> 14) & 0x7F | 0x80) << 8 | (value >>> 21);
            writeInt(w);
        } else {
            int w = (value & 0x7F | 0x80) << 24 | ((value >>> 7) & 0x7F | 0x80) << 16
                    | ((value >>> 14) & 0x7F | 0x80) << 8 | ((value >>> 21) & 0x7F | 0x80);
            writeInt(w);
            writeByte(value >>> 28);
        }
    }


    // TODO: Map types need to be checked further if Reader instances are required for serialization
    public <K, V> Map<K, V> readMap(Reader<K> keyFunction, Reader<V> valueFunction) {
        return this.readMap(keyFunction, valueFunction, Integer.MAX_VALUE);
    }

    // TODO: Map types need to be checked further if Reader instances are required for serialization
    public <K, V> Map<K, V> readMap(Reader<K> keyFunction, Reader<V> valueFunction, int maxSize) {
        int size = this.readVarInt();
        if (size > maxSize) {
            throw new RuntimeException(size + " elements exceeded max size of: " + maxSize);
        }
        this.checkElementCount(size);

        Map<K, V> map = new HashMap<>(Math.min(size, MAX_INITIAL_COLLECTION_CAPACITY));
        for (int i = 0; i < size; i++) {
            K key = keyFunction.apply(this);
            V value = valueFunction.apply(this);
            map.put(key, value);
        }
        return map;
    }

    // TODO: Map types need to be checked further if Writer instances are required for serialization
    public <K, V> void writeMap(Map<K, V> map, Writer<K> keyConsumer, Writer<V> valueConsumer) {
        writeVarInt(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            keyConsumer.accept(this, key);
            valueConsumer.accept(this, value);
        }
    }

    public VillagerData readVillagerData() {
        VillagerType type = this.readMappedEntity(VillagerTypes.getRegistry());
        VillagerProfession profession = this.readMappedEntity(VillagerProfessions.getRegistry());
        int level = readVarInt();
        return new VillagerData(type, profession, level);
    }

    public void writeVillagerData(VillagerData data) {
        this.writeMappedEntity(data.getType());
        this.writeMappedEntity(data.getProfession());
        writeVarInt(data.getLevel());
    }

    public ItemStack readItemStackModern() {
        return ItemStackSerialization.readModern(this);
    }

    public ItemStack readPresentItemStack() {
        ItemStack itemStack = this.readItemStack();
        if (itemStack.isEmpty()) {
            throw new RuntimeException("Empty ItemStack not allowed");
        }
        return itemStack;
    }

    public @NotNull ItemStack readItemStack() {
        return ItemStackSerialization.read(this);
    }

    // item stack serialization was basically completely rewritten in 1.20.5
    public void writeItemStackModern(ItemStack stack) {
        ItemStackSerialization.writeModern(this, stack);
    }

    public void writePresentItemStack(ItemStack itemStack) {
        if (itemStack == null || itemStack.isEmpty()) {
            throw new RuntimeException("Empty ItemStack not allowed");
        }
        this.writeItemStack(itemStack);
    }

    public void writeItemStack(ItemStack stack) {
        ItemStackSerialization.write(this, stack);
    }

    public NBTCompound readNBT() {
        return (NBTCompound) this.readNBTRaw();
    }

    public @Nullable NBT readNullableNBT() {
        NBT tag = this.readNBTRaw();
        return tag == NBTEnd.INSTANCE ? null : tag;
    }

    public NBT readNBTRaw() {
        return NBTCodec.readNBTFromBuffer(buffer, serverVersion);
    }

    public NBTCompound readUnlimitedNBT() {
        return (NBTCompound) this.readUnlimitedNBTRaw();
    }

    public NBT readUnlimitedNBTRaw() {
        return NBTCodec.readNBTFromBuffer(buffer, serverVersion, NBTLimiter.noop());
    }

    public void writeNBT(NBTCompound nbt) {
        this.writeNBTRaw(nbt);
    }

    public void writeNBTRaw(NBT nbt) {
        NBTCodec.writeNBTToBuffer(buffer, serverVersion, nbt);
    }

    public String readString() {
        return readString(32767);
    }

    public String readString(int maxLen) {
        int j = readVarInt();
        if (j > (long) maxLen * 4) {
            throw new RuntimeException("The received encoded string buffer length is longer than maximum allowed (" + j + " > " + (long) maxLen * 4 + ")");
        } else if (j < 0) {
            throw new RuntimeException("The received encoded string buffer length is less than zero! Weird string!");
        } else {
            int readableBytes = ByteBufHelper.readableBytes(this.buffer);
            if (j > readableBytes) {
                throw new RuntimeException("The received encoded string buffer length is longer than the remaining data (" + j + " > " + readableBytes + ")");
            }
            String s = ByteBufHelper.toString(buffer, ByteBufHelper.readerIndex(buffer), j, StandardCharsets.UTF_8);
            ByteBufHelper.readerIndex(buffer, ByteBufHelper.readerIndex(buffer) + j);
            if (s.length() > maxLen) {
                throw new RuntimeException("The received string length is longer than maximum allowed (" + j + " > " + maxLen + ")");
            } else {
                return s;
            }
        }
    }

    @Deprecated
    public String readComponentJSON() {
        // needs to be converted to nbt as of 1.20.3
        return this.getSerializers().asJson(this.readComponent());
    }

    public void writeString(String s) {
        writeString(s, 32767);
    }

    public void writeString(String s, int maxLen) {
        writeString(s, maxLen, true);
    }

    public void writeString(String s, int maxLen, boolean substr) {
        if (substr) {
            s = StringUtil.maximizeLength(s, maxLen);
        }
        byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
        if (!substr && bytes.length > maxLen) {
            throw new IllegalStateException("String too big (was " + bytes.length + " bytes encoded, max " + maxLen + ")");
        } else {
            writeVarInt(bytes.length);
            ByteBufHelper.writeBytes(buffer, bytes);
        }
    }

    public AdventureSerializer getSerializers() {
        return AdventureSerializer.serializer(this);
    }

    @Deprecated
    public void writeComponentJSON(String json) {
        // needs to be converted to nbt as of 1.20.3
        this.writeComponent(this.getSerializers().fromJson(json));
    }

    @ApiStatus.Internal
    public <V> V readComponentValue(ComponentType<V> type) {
        if (this.componentDepth >= MAX_COMPONENT_DEPTH) {
            throw new IllegalStateException("Component depth limit reached ("
                    + this.componentDepth + "/" + MAX_COMPONENT_DEPTH + ")");
        }
        this.componentDepth++;
        try {
            return type.read(this);
        } finally {
            this.componentDepth--;
        }
    }

    public Component readComponent() {
        return this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_3)
                ? this.readComponentAsNBT() : this.readComponentAsJSON();
    }

    public Component readComponentAsNBT() {
        return this.getSerializers().fromNbtTag(this.readNBTRaw(), this);
    }

    public Component readComponentAsJSON() {
        String jsonString = this.readString(this.getMaxMessageLength());
        return this.getSerializers().fromJson(jsonString);
    }

    public void writeComponent(Component component) {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_3)) {
            this.writeComponentAsNBT(component);
        } else {
            this.writeComponentAsJSON(component);
        }
    }

    public void writeComponentAsNBT(Component component) {
        this.writeNBTRaw(this.getSerializers().asNbtTag(component, this));
    }

    public void writeComponentAsJSON(Component component) {
        String jsonString = this.getSerializers().asJson(component);
        this.writeString(jsonString, this.getMaxMessageLength());
    }

    public Style readStyle() {
        return this.getSerializers().nbt().deserializeStyle(this.readNBT(), this);
    }

    public void writeStyle(Style style) {
        this.writeNBT(this.getSerializers().nbt().serializeStyle(style, this));
    }

    public ResourceLocation readIdentifier(int maxLen) {
        return new ResourceLocation(readString(maxLen));
    }

    public ResourceLocation readIdentifier() {
        return readIdentifier(32767);
    }

    public void writeIdentifier(ResourceLocation identifier, int maxLen) {
        writeString(identifier.toString(), maxLen);
    }

    public void writeIdentifier(ResourceLocation identifier) {
        writeIdentifier(identifier, 32767);
    }

    public int readUnsignedShort() {
        return ByteBufHelper.readUnsignedShort(buffer);
    }

    public short readShort() {
        return ByteBufHelper.readShort(buffer);
    }

    public void writeShort(int value) {
        ByteBufHelper.writeShort(buffer, value);
    }

    public void writeShortLE(int value) {
        ByteBufHelper.writeShortLE(buffer, value);
    }

    public int readVarShort() {
        int low = readUnsignedShort();
        int high = 0;
        if ((low & 0x8000) != 0) {
            low = low & 0x7FFF;
            high = readUnsignedByte();
        }
        return ((high & 0xFF) << 15) | low;
    }

    public void writeVarShort(int value) {
        int low = value & 0x7FFF;
        int high = (value & 0x7F8000) >> 15;
        if (high != 0) {
            low = low | 0x8000;
        }
        writeShort(low);
        if (high != 0) {
            writeByte(high);
        }
    }

    public long readLong() {
        return ByteBufHelper.readLong(buffer);
    }

    public void writeLong(long value) {
        ByteBufHelper.writeLong(buffer, value);
    }

    public long readVarLong() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.VAR_LONG);
        }
        long value = 0;
        int size = 0;
        byte currentByte;
        do {
            currentByte = readByte();
            value |= (long) (currentByte & 0x7F) << (size * 7);
            size++;
            if (size > 10) {
                throw new RuntimeException("VarLong is too large. Must be smaller than 10 bytes.");
            }
        } while ((currentByte & 0x80) == 0x80);
        return value;
    }

    public void writeVarLong(long l) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.VAR_LONG, l);
            return;
        }
        while ((l & ~0x7F) != 0) {
            this.writeByte((int) (l & 0x7F) | 0x80);
            l >>>= 7;
        }

        this.writeByte((int) l);
    }

    public float readFloat() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.FLOAT);
        }
        return ByteBufHelper.readFloat(buffer);
    }

    public void writeFloat(float value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.FLOAT, value);
            return;
        }
        ByteBufHelper.writeFloat(buffer, value);
    }

    public double readDouble() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.DOUBLE);
        }
        return ByteBufHelper.readDouble(buffer);
    }

    public void writeDouble(double value) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.DOUBLE, value);
            return;
        }
        ByteBufHelper.writeDouble(buffer, value);
    }

    public byte[] readRemainingBytes() {
        return readBytes(ByteBufHelper.readableBytes(buffer));
    }

    public byte[] readBytes(int size) {
        this.checkReadableLength(size, Byte.BYTES);
        byte[] bytes = new byte[size];
        ByteBufHelper.readBytes(buffer, bytes);
        return bytes;
    }

    private void checkReadableLength(int count, int bytesPerElement) {
        if (count < 0) {
            throw new RuntimeException("The received array length is less than zero! Weird array length: " + count);
        }
        long requiredBytes = (long) count * bytesPerElement;
        int readableBytes = ByteBufHelper.readableBytes(this.buffer);
        if (requiredBytes > readableBytes) {
            throw new RuntimeException("The received array length is longer than the remaining data (" + count + " elements > " + readableBytes + " bytes)");
        }
    }

    public void writeBytes(byte[] array) {
        ByteBufHelper.writeBytes(buffer, array);
    }

    public byte[] readByteArray(int maxLength) {
        int len = readVarInt();
        if (len > maxLength || len < 0) {
            throw new RuntimeException("The received byte array length is invalid (" + len + " > " + maxLength + " || " + len + " < 0)");
        }
        int readableBytes = ByteBufHelper.readableBytes(buffer);
        if (len > readableBytes) {
            throw new RuntimeException("The received byte array length is longer than the remaining data (" + len + " > " + readableBytes + ")");
        }
        return readBytes(len);
    }

    public byte[] readByteArray() {
        return readByteArray(ByteBufHelper.readableBytes(buffer));
    }

    public void writeByteArray(byte[] array) {
        writeVarInt(array.length);
        writeBytes(array);
    }

    public int[] readVarIntArray() {
        int size = readVarInt();
        this.checkReadableLength(size, 1);

        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = readVarInt();
        }
        return array;
    }

    public void writeVarIntArray(int[] array) {
        writeVarInt(array.length);
        for (int i : array) {
            writeVarInt(i);
        }
    }

    public long[] readLongArray(int size) {
        this.checkReadableLength(size, Long.BYTES);
        long[] array = new long[size];

        for (int i = 0; i < array.length; i++) {
            array[i] = readLong();
        }
        return array;
    }

    public byte[] readByteArrayOfSize(int size) {
        this.checkReadableLength(size, Byte.BYTES);
        byte[] array = new byte[size];
        ByteBufHelper.readBytes(buffer, array);
        return array;
    }

    public void writeByteArrayOfSize(byte[] array) {
        ByteBufHelper.writeBytes(buffer, array);
    }

    public int[] readVarIntArrayOfSize(int size) {
        this.checkReadableLength(size, 1);
        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            array[i] = readVarInt();
        }
        return array;
    }

    public void writeVarIntArrayOfSize(int[] array) {
        for (int i : array) {
            writeVarInt(i);
        }
    }

    public long[] readLongArray() {
        int size = readVarInt();
        this.checkReadableLength(size, Long.BYTES);
        return this.readLongArray(new long[size]);
    }

    public long[] readLongArray(long[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = readLong();
        }
        return array;
    }

    public void writeLongArray(long[] array) {
        writeVarInt(array.length);
        for (long l : array) {
            writeLong(l);
        }
    }

    public UUID readUUID() {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.UUID);
        }
        long mostSigBits = readLong();
        long leastSigBits = readLong();
        return new UUID(mostSigBits, leastSigBits);
    }

    public void writeUUID(UUID uuid) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.UUID, uuid);
            return;
        }
        writeLong(uuid.getMostSignificantBits());
        writeLong(uuid.getLeastSignificantBits());
    }

    public Vector3i readBlockPosition() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.BLOCK_POSITION);
        }
        long val = readLong();
        return new Vector3i(val, serverVersion);
    }

    public void writeBlockPosition(Vector3i pos) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.BLOCK_POSITION, pos);
            return;
        }
        long val = pos.getSerializedPosition(serverVersion);
        writeLong(val);
    }

    public GameMode readGameMode() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.GAME_MODE);
        }
        return GameMode.getById(readByte());
    }

    public void writeGameMode(@Nullable GameMode mode) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.GAME_MODE, mode);
            return;
        }
        int id = mode == null ? -1 : mode.getId();
        writeByte(id);
    }

    @SuppressWarnings("unchecked")
    public List<EntityData<?>> readEntityMetadata() {
        List<EntityData<?>> list = new ArrayList<>();
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_9)) {
            boolean v1_10 = serverVersion.isNewerThanOrEquals(ServerVersion.V_1_10);
            short index;
            while ((index = readUnsignedByte()) != 255) {
                int typeID = v1_10 ? readVarInt() : readUnsignedByte();
                EntityDataType<?> type = EntityDataTypes.getById(serverVersion.toClientVersion(), typeID);
                if (type == null) {
                    throw new IllegalStateException("Unknown entity metadata type id: " + typeID + " version " + serverVersion.toClientVersion());
                }
                list.add(new EntityData<>(index, (EntityDataType<Object>) type, type.read(this)));
            }
        } else {
            for (byte data = readByte(); data != Byte.MAX_VALUE; data = readByte()) {
                int typeID = (data & 0xE0) >> 5;
                int index = data & 0x1F;
                EntityDataType<?> type = EntityDataTypes.getById(serverVersion.toClientVersion(), typeID);
                EntityData<?> entityData = new EntityData<>(index, (EntityDataType<Object>) type, type.read(this));
                list.add(entityData);
            }
        }
        return list;
    }

    @SuppressWarnings("unchecked")
    public void writeEntityMetadata(List<EntityData<?>> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_9)) {
            boolean v1_10 = serverVersion.isNewerThanOrEquals(ServerVersion.V_1_10);
            for (EntityData<?> entityData : list) {
                writeByte(entityData.getIndex());
                if (v1_10) {
                    writeVarInt(entityData.getType().getId(serverVersion.toClientVersion()));
                } else {
                    writeByte(entityData.getType().getId(serverVersion.toClientVersion()));
                }
                ((EntityDataType<Object>) entityData.getType()).write(this, entityData.getValue());
            }
            writeByte(255); // End of metadata array
        } else {
            for (EntityData<?> entityData : list) {
                int typeID = entityData.getType().getId(serverVersion.toClientVersion());
                int index = entityData.getIndex();
                int data = (typeID << 5 | index & 31) & 255;
                writeByte(data);
                ((EntityDataType<Object>) entityData.getType()).write(this, entityData.getValue());
            }
            writeByte(127); // End of metadata array
        }
    }

    public void writeEntityMetadata(EntityMetadataProvider metadata) {
        writeEntityMetadata(metadata.entityData(serverVersion.toClientVersion()));
    }

    @Deprecated
    public Dimension readDimension() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.DIMENSION);
        }
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_5)) {
            return new Dimension(this.readVarInt());
        }
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)
                || this.serverVersion.isOlderThan(ServerVersion.V_1_16_2)) {
            Dimension dimension = new Dimension(new NBTCompound());
            dimension.setDimensionName(readIdentifier().toString());
            return dimension;
        } else {
            return new Dimension(readNBT());
        }
    }

    @Deprecated
    public void writeDimension(Dimension dimension) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.DIMENSION, dimension);
            return;
        }
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_5)) {
            this.writeVarInt(dimension.getId());
            return;
        }
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)
                || this.serverVersion.isOlderThan(ServerVersion.V_1_16_2)) {
            writeString(dimension.getDimensionName(), 32767);
        } else {
            writeNBT(dimension.getAttributes());
        }
    }

    public SaltSignature readSaltSignature() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.SALT_SIGNATURE);
        }
        long salt = readLong();
        byte[] signature;
        //1.19.3+
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            //Read optional signature
            if (readBoolean()) {
                signature = readBytes(256);
            } else {
                signature = new byte[0];
            }
        } else {
            signature = readByteArray(256);
        }
        return new SaltSignature(salt, signature);
    }

    public void writeSaltSignature(SaltSignature signature) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.SALT_SIGNATURE, signature);
            return;
        }
        writeLong(signature.getSalt());
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            boolean present = signature.getSignature().length != 0;
            writeBoolean(present);
            if (present) {
                writeBytes(signature.getSignature());
            }

        } else {
            writeByteArray(signature.getSignature());
        }
    }

    public PublicKey readPublicKey() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.PUBLIC_KEY);
        }
        return MinecraftEncryptionUtil.publicKey(readByteArray(512));
    }

    public void writePublicKey(PublicKey publicKey) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.PUBLIC_KEY, publicKey);
            return;
        }
        writeByteArray(publicKey.getEncoded());
    }

    public PublicProfileKey readPublicProfileKey() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.PUBLIC_PROFILE_KEY);
        }
        Instant expiresAt = readTimestamp();
        PublicKey key = readPublicKey();
        byte[] keySignature = readByteArray(4096);
        return new PublicProfileKey(expiresAt, key, keySignature);
    }

    public void writePublicProfileKey(PublicProfileKey key) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.PUBLIC_PROFILE_KEY, key);
            return;
        }
        writeTimestamp(key.getExpiresAt());
        writePublicKey(key.getKey());
        writeByteArray(key.getKeySignature());
    }

    public RemoteChatSession readRemoteChatSession() {
        return new RemoteChatSession(readUUID(), readPublicProfileKey());
    }

    public void writeRemoteChatSession(RemoteChatSession chatSession) {
        writeUUID(chatSession.getSessionId());
        writePublicProfileKey(chatSession.getPublicProfileKey());
    }

    public Instant readTimestamp() {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.TIMESTAMP);
        }
        return Instant.ofEpochMilli(readLong());
    }

    public void writeTimestamp(Instant timestamp) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.TIMESTAMP, timestamp);
            return;
        }
        writeLong(timestamp.toEpochMilli());
    }

    public SignatureData readSignatureData() {
        if (true) {
            return binaryBuffer.read(BinaryBuffer.SIGNATURE_DATA);
        }
        return new SignatureData(readTimestamp(), readPublicKey(), readByteArray(4096));
    }

    public void writeSignatureData(SignatureData signatureData) {

        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.SIGNATURE_DATA, signatureData);
            return;
        }
        writeTimestamp(signatureData.getTimestamp());
        writePublicKey(signatureData.getPublicKey());
        writeByteArray(signatureData.getSignature());
    }

    public static <K> IntFunction<K> limitValue(IntFunction<K> function, int limit) {
        return i -> {
            if (i > limit) {
                throw new RuntimeException("Value " + i + " is larger than limit " + limit);
            }
            return function.apply(i);
        };
    }

    public WorldBlockPosition readWorldBlockPosition() {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.WORLD_BLOCK_POSITION);
        }
        return new WorldBlockPosition(readIdentifier(), readBlockPosition());
    }

    public void writeWorldBlockPosition(WorldBlockPosition pos) {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.WORLD_BLOCK_POSITION, pos);
            return;
        }
        writeIdentifier(pos.getWorld());
        writeBlockPosition(pos.getBlockPosition());
    }

    public LastSeenMessages.Entry readLastSeenMessagesEntry() {
        return new LastSeenMessages.Entry(readUUID(), readByteArray());
    }

    public void writeLastMessagesEntry(LastSeenMessages.Entry entry) {
        writeUUID(entry.getUUID());
        writeByteArray(entry.getLastVerifier());
    }

    public LastSeenMessages.Update readLastSeenMessagesUpdate() {
        int signedMessages = this.readVarInt();
        BitSet seen = BitSet.valueOf(this.readBytes(3));
        byte checksum = this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_5) ? this.readByte() : (byte) 0;
        return new LastSeenMessages.Update(signedMessages, seen, checksum);
    }

    public void writeLastSeenMessagesUpdate(LastSeenMessages.Update update) {
        this.writeVarInt(update.getOffset());
        this.writeBytes(Arrays.copyOf(update.getAcknowledged().toByteArray(), 3));
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_5)) {
            this.writeByte(update.getChecksum());
        }
    }

    public LastSeenMessages.LegacyUpdate readLegacyLastSeenMessagesUpdate() {
        LastSeenMessages lastSeenMessages = readLastSeenMessages();
        LastSeenMessages.Entry lastReceived = readOptional(PacketWrapper::readLastSeenMessagesEntry);
        return new LastSeenMessages.LegacyUpdate(lastSeenMessages, lastReceived);
    }

    public void writeLegacyLastSeenMessagesUpdate(LastSeenMessages.LegacyUpdate legacyUpdate) {
        writeLastSeenMessages(legacyUpdate.getLastSeenMessages());
        writeOptional(legacyUpdate.getLastReceived(), PacketWrapper::writeLastMessagesEntry);
    }

    public MessageSignature readMessageSignature() {
        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) return new MessageSignature(readBytes(256));
        else return new MessageSignature(readByteArray());
    }

    public void writeMessageSignature(MessageSignature messageSignature) {
        writeBytes(messageSignature.getBytes());
    }


    public MessageSignature.Packed readMessageSignaturePacked() {
        int id = readVarInt() - 1;
        if (id == -1) {
            return new MessageSignature.Packed(new MessageSignature(readBytes(256)));
        }
        return new MessageSignature.Packed(id);
    }

    public void writeMessageSignaturePacked(MessageSignature.Packed messageSignaturePacked) {
        writeVarInt(messageSignaturePacked.getId() + 1);
        if (messageSignaturePacked.getFullSignature().isPresent()) {
            writeBytes(messageSignaturePacked.getFullSignature().get().getBytes());
        }
    }

    public LastSeenMessages.Packed readLastSeenMessagesPacked() {
        List<MessageSignature.Packed> packedMessageSignatures = readCollection(limitValue(ArrayList::new, 20), PacketWrapper::readMessageSignaturePacked);
        return new LastSeenMessages.Packed(packedMessageSignatures);
    }

    public void writeLastSeenMessagesPacked(LastSeenMessages.Packed lastSeenMessagesPacked) {
        writeCollection(lastSeenMessagesPacked.getPackedMessageSignatures(), PacketWrapper::writeMessageSignaturePacked);
    }

    public LastSeenMessages readLastSeenMessages() {
        List<LastSeenMessages.Entry> entries = readCollection(limitValue(ArrayList::new, 5),
                PacketWrapper::readLastSeenMessagesEntry);
        return new LastSeenMessages(entries);
    }

    public void writeLastSeenMessages(LastSeenMessages lastSeenMessages) {
        writeCollection(lastSeenMessages.getEntries(), PacketWrapper::writeLastMessagesEntry);
    }

    public List<SignedCommandArgument> readSignedCommandArguments() {
        return readCollection(limitValue(ArrayList::new, 8), (_packet) -> new SignedCommandArgument(readString(16), readMessageSignature()));
    }

    public void writeSignedCommandArguments(List<SignedCommandArgument> signedArguments) {
        writeCollection(signedArguments, (_packet, argument) -> {
            writeString(argument.getArgument(), 16);
            writeMessageSignature(argument.getSignature());
        });
    }

    public BitSet readBitSet() {
        return BitSet.valueOf(readLongArray());
    }

    public void writeBitSet(BitSet bitSet) {
        writeLongArray(bitSet.toLongArray());
    }

    public FilterMask readFilterMask() {
        FilterMaskType type = FilterMaskType.getById(readVarInt());
        switch (type) {
            case PARTIALLY_FILTERED:
                if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_3)) {
                    BitSet bitSet = BitSet.valueOf(this.readByteArray());
                    return new FilterMask(bitSet);
                }
                return new FilterMask(readBitSet());
            case PASS_THROUGH:
                return FilterMask.PASS_THROUGH;
            case FULLY_FILTERED:
                return FilterMask.FULLY_FILTERED;
            default:
                return null;
        }
    }

    public void writeFilterMask(FilterMask filterMask) {
        writeVarInt(filterMask.getType().getId());
        if (filterMask.getType() == FilterMaskType.PARTIALLY_FILTERED) {
            if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_3)) {
                this.writeByteArray(filterMask.getMask().toByteArray());
            } else {
                this.writeBitSet(filterMask.getMask());
            }
        }
    }

    public MerchantOffer readMerchantOffer() {
        ItemStack buyItemPrimary = MerchantItemCost.readItem(this);
        ItemStack sellItem = this.readItemStack();
        ItemStack buyItemSecondary = this.getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_20_5)
                || this.getServerVersion().isOlderThan(ServerVersion.V_1_19)
                ? this.readOptional(MerchantItemCost::readItem) : this.readItemStack();
        boolean tradeDisabled = readBoolean();
        int uses = readInt();
        int maxUses = readInt();
        int xp = readInt();
        int specialPrice = readInt();
        float priceMultiplier = readFloat();
        int demand = readInt();
        MerchantOffer data = MerchantOffer.of(buyItemPrimary, buyItemSecondary,
                sellItem, uses, maxUses, xp, specialPrice, priceMultiplier, demand);
        if (tradeDisabled) {
            data.setUses(data.getMaxUses());
        }
        return data;
    }

    public void writeMerchantOffer(MerchantOffer data) {
        MerchantItemCost.writeItem(this, data.getFirstInputItem());
        this.writeItemStack(data.getOutputItem());
        ItemStack buyItemSecondary = data.getSecondInputItem();
        // in this case writing empty itemstacks is just
        // as good as writing nothing according to vanilla server code
        if (buyItemSecondary != null && buyItemSecondary.isEmpty()) {
            buyItemSecondary = null;
        }
        if (this.getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_20_5)
                || this.getServerVersion().isOlderThan(ServerVersion.V_1_19)) {
            this.writeOptional(buyItemSecondary, MerchantItemCost::writeItem);
        } else {
            this.writeItemStack(buyItemSecondary);
        }
        writeBoolean(data.getUses() >= data.getMaxUses());
        writeInt(data.getUses());
        writeInt(data.getMaxUses());
        writeInt(data.getXp());
        writeInt(data.getSpecialPrice());
        writeFloat(data.getPriceMultiplier());
        writeInt(data.getDemand());
    }

    public ChatType.Bound readChatTypeBoundNetwork() {
        ChatType type = this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21)
                ? this.readMappedEntityOrDirect(ChatTypes.getRegistry(), ChatType::readDirect)
                : this.readMappedEntity(ChatTypes.getRegistry());
        Component name = readComponent();
        Component targetName = readOptional(PacketWrapper::readComponent);
        return new ChatType.Bound(type, name, targetName);
    }

    public void writeChatTypeBoundNetwork(ChatType.Bound chatFormatting) {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21)) {
            this.writeMappedEntityOrDirect(chatFormatting.getType(), ChatType::writeDirect);
        } else {
            this.writeMappedEntity(chatFormatting.getType());
        }
        writeComponent(chatFormatting.getName());
        writeOptional(chatFormatting.getTargetName(), PacketWrapper::writeComponent);
    }

    public Node readNode() {
        byte flags = readByte();
        int nodeType = flags & 0x03; // 0: root, 1: literal, 2: argument

        List<Integer> children = readList(PacketWrapper::readVarInt);

        int redirectNodeIndex = ((flags & 0x08) != 0) ? readVarInt() : 0;
        if (nodeType == 2) {
            String name = this.readString();
            Parser parser = this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)
                    ? this.readMappedEntity(Parsers::getById)
                    : Parsers.getByName(this.readIdentifier().toString());
            List<Object> properties = parser.readProperties(this).orElse(null);
            ResourceLocation suggestionType = null;
            List<String> suggestionValues = null;
            if ((flags & 0x10) != 0) {
                if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_4)) {
                    SuggestionType type = this.readMappedEntity(SuggestionTypes.getRegistry());
                    suggestionType = type.getName();
                    if (SuggestionTypes.LITERAL.equals(type)) {
                        suggestionValues = this.readList(PacketWrapper::readString);
                    }
                } else {
                    suggestionType = this.readIdentifier();
                }
            }
            return new Node(flags, children, redirectNodeIndex, name, parser, properties, suggestionType, suggestionValues);
        } else if (nodeType == 1) {
            String name = this.readString();
            return new Node(flags, children, redirectNodeIndex, name, (Parser) null, null, null);
        } else {
            return new Node(flags, children, redirectNodeIndex, null, (Parser) null, null, null);
        }
    }

    public void writeNode(Node node) {
        writeByte(node.getFlags());
        writeList(node.getChildren(), PacketWrapper::writeVarInt);
        if ((node.getFlags() & 0x08) != 0) {
            writeVarInt(node.getRedirectNodeIndex());
        }
        node.getName().ifPresent(this::writeString);
        if (node.getParser().isPresent()) {
            Parser parser = node.getParser().get();
            if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)) {
                this.writeMappedEntity(parser);
            } else {
                this.writeIdentifier(parser.getName());
            }
            if (node.getProperties().isPresent()) {
                parser.writeProperties(this, node.getProperties().get());
            }
        }
        if (node.getSuggestionsType().isPresent()) {
            ResourceLocation suggestionType = node.getSuggestionsType().get();
            if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_4)) {
                SuggestionType type = SuggestionTypes.getRegistry()
                        .getByName(this.serverVersion.toClientVersion(), suggestionType);
                if (type == null) {
                    throw new IllegalStateException("Unknown suggestion type " + suggestionType);
                }
                this.writeMappedEntity(type);
                if (SuggestionTypes.LITERAL.equals(type)) {
                    List<String> values = node.getSuggestionValues().orElse(Collections.emptyList());
                    this.writeList(values, PacketWrapper::writeString);
                }
            } else {
                this.writeIdentifier(suggestionType);
            }
        }
    }

    public KnownPack readKnownPack() {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return binaryBuffer.read(BinaryBuffer.KNOWN_PACK);
        }
        String namespace = this.readString();
        String id = this.readString();
        String version = this.readString();
        return new KnownPack(namespace, id, version);
    }

    public void writeKnownPack(KnownPack knownPack) {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            binaryBuffer.write(BinaryBuffer.KNOWN_PACK, knownPack);
            return;
        }
        this.writeString(knownPack.getNamespace());
        this.writeString(knownPack.getId());
        this.writeString(knownPack.getVersion());
    }

    public <T extends Enum<T>> EnumSet<T> readEnumSet(Class<T> enumClazz) {
        T[] values = enumClazz.getEnumConstants();
        byte[] bytes = new byte[-Math.floorDiv(-values.length, 8)];
        ByteBufHelper.readBytes(getBuffer(), bytes);
        BitSet bitSet = BitSet.valueOf(bytes);
        EnumSet<T> set = EnumSet.noneOf(enumClazz);
        for (int i = 0; i < values.length; i++) {
            if (bitSet.get(i)) {
                set.add(values[i]);
            }
        }
        return set;
    }

    public <T extends Enum<T>> void writeEnumSet(EnumSet<T> set, Class<T> enumClazz) {
        T[] values = enumClazz.getEnumConstants();
        BitSet bitSet = new BitSet(values.length);
        for (int i = 0; i < values.length; i++) {
            if (set.contains(values[i])) {
                bitSet.set(i);
            }
        }
        writeBytes(Arrays.copyOf(bitSet.toByteArray(), -Math.floorDiv(-values.length, 8)));
    }

    @Experimental
    public <U, V, R> U readMultiVersional(VersionComparison version, ServerVersion target, Reader<V> first, Reader<R> second) {
        if (serverVersion.is(version, target)) {
            return (U) first.apply(this);
        } else {
            return (U) second.apply(this);
        }
    }

    @Experimental
    public <V> void writeMultiVersional(VersionComparison version, ServerVersion target, V value, Writer<V> first, Writer<V> second) {
        if (serverVersion.is(version, target)) {
            first.accept(this, value);
        } else {
            second.accept(this, value);
        }
    }

    public <R> @Nullable R readOptional(Reader<R> reader) {
        return this.readBoolean() ? reader.apply(this) : null;
    }

    public <V> void writeOptional(@Nullable V value, Writer<V> writer) {
        if (value != null) {
            this.writeBoolean(true);
            writer.accept(this, value);
        } else {
            this.writeBoolean(false);
        }
    }

    public <R> Optional<R> readJavaOptional(Reader<R> reader) {
        return this.readBoolean() ? Optional.of(reader.apply(this)) : Optional.empty();
    }

    public <V> void writeJavaOptional(Optional<V> value, Writer<V> writer) {
        if (value.isPresent()) {
            this.writeBoolean(true);
            writer.accept(this, value.get());
        } else {
            this.writeBoolean(false);
        }
    }

    private int checkElementCount(int count) {
        int readableBytes = ByteBufHelper.readableBytes(this.buffer);
        if (count > readableBytes) {
            throw new IllegalStateException("Collection with size " + count
                    + " is bigger than allowed " + readableBytes);
        }
        return count;
    }

    public <K, C extends Collection<K>> C readCollection(IntFunction<C> function, Reader<K> reader) {
        int size = this.checkElementCount(this.readVarInt());
        return readFixedCollection(function, reader, size);
    }

    public <K, C extends Collection<K>> C readCollection(IntFunction<C> function, Reader<K> reader, int maxSize) {
        int size = this.readVarInt();
        if (size > maxSize) {
            throw new RuntimeException(size + " elements exceeded max size of: " + maxSize);
        }
        return readFixedCollection(function, reader, this.checkElementCount(size));
    }

    public  <K, C extends Collection<K>> C readFixedCollection(IntFunction<C> function, Reader<K> reader, int size) {
        Collection<K> collection = function.apply(Math.min(size, MAX_INITIAL_COLLECTION_CAPACITY));
        for (int i = 0; i < size; ++i) {
            collection.add(reader.apply(this));
        }
        return (C) collection;
    }

    public <K> void writeCollection(Collection<K> collection, Writer<K> writer) {
        this.writeVarInt(collection.size());
        for (K key : collection) {
            writer.accept(this, key);
        }
    }

    public <K> List<K> readList(Reader<K> reader) {
        return this.readCollection(ArrayList::new, reader);
    }

    public <K> List<K> readList(Reader<K> reader, int maxSize) {
        return this.readCollection(ArrayList::new, reader, maxSize);
    }

    public <K> void writeList(List<K> list, Writer<K> writer) {
        writeVarInt(list.size());
        for (K key : list) {
            writer.accept(this, key);
        }
    }

    public <K> Set<K> readSet(Reader<K> reader) {
        return this.readCollection(HashSet::new, reader);
    }

    public <K> Set<K> readSet(Reader<K> reader, int maxSize) {
        return this.readCollection(HashSet::new, reader, maxSize);
    }

    public <K> void writeSet(Set<K> set, Writer<K> writer) {
        this.writeVarInt(set.size());
        for (K key : set) {
            writer.accept(this, key);
        }
    }

    @SuppressWarnings("unchecked") // not unchecked
    public <K> K[] readArray(Reader<K> reader, Class<K> clazz) {
        int length = this.checkElementCount(this.readVarInt());
        List<K> values = new ArrayList<>(Math.min(length, MAX_INITIAL_COLLECTION_CAPACITY));
        for (int i = 0; i < length; i++) {
            values.add(reader.apply(this));
        }
        K[] array = (K[]) Array.newInstance(clazz, length);
        return values.toArray(array);
    }

    public <K> void writeArray(K[] array, Writer<K> writer) {
        this.writeVarInt(array.length);
        for (K element : array) {
            writer.accept(this, element);
        }
    }

    public <K> void writeFixedCollection(Collection<K> list, Writer<K> writer) {
        for (K key : list) {
            writer.accept(this, key);
        }
    }

    public <K> List<K> readFixedList(Reader<K> reader, int size) {
        return this.readFixedCollection(ArrayList::new, reader, size);
    }

    public <K> void writeFixedList(List<K> list, Writer<K> writer) {
        this.writeFixedCollection(list,writer);
    }

    public <Z extends Enum<?>> Z readEnum(Class<Z> clazz) {
        return this.readEnum(clazz.getEnumConstants());
    }

    public <Z extends Enum<?>> Z readEnum(Z[] values) {

        return values[this.readVarInt()];
    }

    public <Z extends Enum<?>> Z readEnum(Class<Z> clazz, Z fallback) {
        return this.readEnum(clazz.getEnumConstants(), fallback);
    }

    public <Z extends Enum<?>> Z readEnum(Z[] values, Z fallback) {
        int id = this.readVarInt();
        if (id < 0 || id >= values.length) {
            return fallback;
        }
        return values[id];
    }

    public void writeEnum(Enum<?> value) {
        this.writeVarInt(value.ordinal());
    }

    public <Z extends MappedEntity> Z readMappedEntity(BiFunction<ClientVersion, Integer, Z> getter) {
        int id = this.readVarInt();
        Z entity = getter.apply(this.serverVersion.toClientVersion(), id);
        if (entity == null) {
            throw new IllegalStateException("Can't find mapped entity with id " + id + " using " + getter);
        }
        return entity;
    }

    public <Z extends MappedEntity> Z replaceRegistry(IRegistry<Z> registry, Z entity) {
        IRegistry<Z> replacedRegistry = this.replaceRegistry(registry);
        if (replacedRegistry != registry) {
            return replacedRegistry.getByNameOrThrow(this.serverVersion.toClientVersion(), entity.getName());
        }
        return entity;
    }

    public <Z extends MappedEntity> IRegistry<Z> replaceRegistry(IRegistry<Z> registry) {
        return this.getRegistryHolder().getRegistryOr(registry, this.serverVersion.toClientVersion());
    }

    public IRegistryHolder getRegistryHolder() {
        // workaround to make packet wrappers work without user context on spigot/fabric servers
        // this will not work for bungee or velocity, as we need to have some reference to get
        // the actual cache key
        return this.user != null ? this.user : this.registries;
    }

    @ApiStatus.Internal
    public void setRegistryHolder(IRegistryHolder registries) {
        this.registries = registries;
    }

    public <Z extends MappedEntity> Z readMappedEntityOrDirect(
            BiFunction<ClientVersion, Integer, Z> getter, Reader<Z> directReader) {
        int id = this.readVarInt();
        if (id == 0) { // not registered in registry
            return directReader.apply(this);
        }
        Z entity = getter.apply(this.serverVersion.toClientVersion(), id - 1);
        if (entity == null) {
            throw new IllegalStateException("Can't find mapped entity with id " + id + " using " + getter);
        }
        return entity;
    }

    public <Z extends MappedEntity> Z readMappedEntity(IRegistry<Z> registry) {
        return this.readMappedEntity((BiFunction<ClientVersion, Integer, Z>) this.replaceRegistry(registry));
    }

    public <Z extends MappedEntity> Z readMappedEntityOrDirect(IRegistry<Z> registry, Reader<Z> directReader) {
        return this.readMappedEntityOrDirect((BiFunction<ClientVersion, Integer, Z>) this.replaceRegistry(registry), directReader);
    }

    public void writeMappedEntity(MappedEntity entity) {
        if (!entity.isRegistered()) {
            throw new IllegalArgumentException("Can't write id of unregistered entity "
                    + entity.getName() + " (" + entity + ")");
        }
        this.writeVarInt(entity.getId(this.serverVersion.toClientVersion()));
    }

    public <Z extends MappedEntity> void writeMappedEntityOrDirect(Z entity, Writer<Z> writer) {
        if (!entity.isRegistered()) {
            this.writeVarInt(0);
            writer.accept(this, entity);
            return;
        }
        int id = entity.getId(this.serverVersion.toClientVersion());
        this.writeVarInt(id + 1);
    }

    public int readContainerId() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2)) {
            return this.readVarInt();
        }
        return this.readUnsignedByte();
    }

    public void writeContainerId(int containerId) {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_21_2)) {
            this.writeVarInt(containerId);
        } else {
            this.writeByte(containerId);
        }
    }

    public <L, R> Either<L, R> readEither(Reader<L> leftReader, Reader<R> rightReader) {
        return this.readBoolean()
                ? Either.createLeft(leftReader.apply(this))
                : Either.createRight(rightReader.apply(this));
    }

    public <L, R> void writeEither(Either<L, R> either, Writer<L> leftWriter, Writer<R> rightWriter) {
        if (either.isLeft()) {
            this.writeBoolean(true);
            leftWriter.accept(this, either.getLeft());
        } else {
            this.writeBoolean(false);
            rightWriter.accept(this, either.getRight());
        }
    }

    public void writeRotation(float rotation) {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            this.binaryBuffer.write(BinaryBuffer.ROTATION, rotation);
            return;
        }
        this.writeByte((byte) MathUtil.floor(rotation * 256f / 360f));
    }

    public float readRotation() {
        if (PacketEvents.getAPI().getSettings().shouldUseBinaryBuffer()) {
            return this.binaryBuffer.read(BinaryBuffer.ROTATION);
        }
        return (float) (this.readByte() * 360) / 256f;
    }

    public @Nullable Integer readNullableVarInt() {
        int i = this.readVarInt();
        return i == 0 ? null : i - 1;
    }

    public void writeNullableVarInt(@Nullable Integer i) {
        this.writeVarInt(i == null ? 0 : i + 1);
    }

    public <Z> Z readLengthPrefixed(int maxLength, Reader<Z> reader) {
        int length = this.readVarInt();
        if (length < 0 || length > maxLength) {
            throw new RuntimeException("Buffer size " + length + " is larger than allowed limit of " + maxLength);
        }
        Object prevBuffer = this.buffer;
        try {
            // temporarily replace wrapped buffer with slice
            this.buffer = ByteBufHelper.readSlice(prevBuffer, length);
            return reader.apply(this);
        } finally {
            this.buffer = prevBuffer;
        }
    }

    public <Z> void writeLengthPrefixed(Z value, Writer<Z> writer) {
        Object payloadBuffer = ByteBufHelper.allocateNewBuffer(this.buffer);
        Object prevBuffer = this.buffer;
        try {
            try {
                // temporarily replace wrapped buffer with payload buffer
                this.buffer = payloadBuffer;
                writer.accept(this, value);
            } finally {
                this.buffer = prevBuffer;
            }
            // write length to real buffer and copy payload afterward
            this.writeVarInt(ByteBufHelper.readableBytes(payloadBuffer));
            ByteBufHelper.writeBytes(prevBuffer, payloadBuffer);
        } finally {
            ByteBufHelper.release(payloadBuffer);
        }
    }

    @FunctionalInterface
    public interface Reader<T> extends Function<PacketWrapper<?>, T> {
    }

    @FunctionalInterface
    public interface Writer<T> extends BiConsumer<PacketWrapper<?>, T> {
    }
}
