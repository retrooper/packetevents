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

package com.github.retrooper.packetevents.protocol.world.generation;

import com.github.retrooper.packetevents.protocol.mapper.CopyableEntity;
import com.github.retrooper.packetevents.protocol.mapper.DeepComparableEntity;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntity;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntityRef;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.nbt.NBTString;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtCodecs;
import com.github.retrooper.packetevents.protocol.util.NbtMapCodec;
import com.github.retrooper.packetevents.protocol.world.generation.provider.SimpleStateProvider;
import com.github.retrooper.packetevents.protocol.world.states.BlockStateCodec;
import com.github.retrooper.packetevents.protocol.world.states.WrappedBlockState;
import com.github.retrooper.packetevents.util.mappings.IRegistry;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

/**
 * @versions 26.3+
 */
@NullMarked
public interface BlockStateProvider extends MappedEntity, CopyableEntity<BlockStateProvider>, DeepComparableEntity {

    NbtCodec<BlockStateProvider> TYPED_CODEC = new NbtMapCodec<BlockStateProvider>() {
        @Override
        public BlockStateProvider decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            BlockStateProviderType<?> type = tag.getOrThrow("type", BlockStateProviderType.CODEC, wrapper);
            return type.getCodec().decode(tag, wrapper);
        }

        @Override
        @SuppressWarnings("unchecked") // not unchecked
        public void encode(NBTCompound tag, PacketWrapper<?> wrapper, BlockStateProvider value) throws NbtCodecException {
            ((BlockStateProviderType<BlockStateProvider>) value.getType()).getCodec().encode(tag, wrapper, value);
            tag.set("type", value.getType(), BlockStateProviderType.CODEC, wrapper);
        }
    }.codec();
    NbtCodec<BlockStateProvider> DIRECT_CODEC = new NbtCodec<BlockStateProvider>() {
        @Override
        public BlockStateProvider decode(NBT tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            try {
                return TYPED_CODEC.decode(tag, wrapper);
            } catch (NbtCodecException ignored) {
            }
            WrappedBlockState state = BlockStateCodec.FULL_CODEC.decode(tag, wrapper);
            return new SimpleStateProvider(state);
        }

        @Override
        public NBT encode(PacketWrapper<?> wrapper, BlockStateProvider value) throws NbtCodecException {
            if (value instanceof SimpleStateProvider) {
                WrappedBlockState state = ((SimpleStateProvider) value).getState();
                return BlockStateCodec.FULL_CODEC.encode(wrapper, state);
            }
            return TYPED_CODEC.encode(wrapper, value);
        }
    };
    NbtCodec<BlockStateProvider> CODEC = NbtCodecs.registryOrDirect(DIRECT_CODEC, BlockStateProviders::getRegistry);
    /**
     * Used for providers inside of other providers; these may reference a provider which
     * hasn't been registered yet, so references are only looked up once they are accessed.
     */
    @ApiStatus.Internal
    NbtCodec<MappedEntityRef<BlockStateProvider>> REF_CODEC = new NbtCodec<MappedEntityRef<BlockStateProvider>>() {
        @Override
        public MappedEntityRef<BlockStateProvider> decode(NBT tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            if (tag instanceof NBTString) {
                String name = ((NBTString) tag).getValue();
                ClientVersion version = wrapper.getServerVersion().toClientVersion();
                IRegistry<BlockStateProvider> registry = wrapper.replaceRegistry(BlockStateProviders.getRegistry());
                return new MappedEntityRef.Nbt<>(tag, () -> registry.getByNameOrThrow(version, name));
            }
            return new MappedEntityRef.Static<>(DIRECT_CODEC.decode(tag, wrapper));
        }

        @Override
        public NBT encode(PacketWrapper<?> wrapper, MappedEntityRef<BlockStateProvider> value) throws NbtCodecException {
            return CODEC.encode(wrapper, value.get());
        }
    };

    BlockStateProviderType<?> getType();
}
