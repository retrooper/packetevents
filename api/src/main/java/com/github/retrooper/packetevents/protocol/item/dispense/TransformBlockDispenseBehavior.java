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

package com.github.retrooper.packetevents.protocol.item.dispense;

import com.github.retrooper.packetevents.protocol.item.blocktransformer.BlockTransformer;
import com.github.retrooper.packetevents.protocol.item.blocktransformer.BlockTransformers;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecException;
import com.github.retrooper.packetevents.protocol.util.NbtCodecs;
import com.github.retrooper.packetevents.protocol.util.NbtMapCodec;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.NullMarked;

import java.util.Objects;

/**
 * @versions 26.4+
 */
@NullMarked
public final class TransformBlockDispenseBehavior implements DispenseBehavior {

    private static final NbtCodec<BlockTransformer> TRANSFORMER_CODEC = new NbtCodec<BlockTransformer>() {
        private @MonotonicNonNull NbtCodec<BlockTransformer> registryCodec;

        // resolve lazily to fix class loading order
        private NbtCodec<BlockTransformer> registryCodec() {
            NbtCodec<BlockTransformer> codec = this.registryCodec;
            if (codec == null) {
                codec = NbtCodecs.forRegistry(BlockTransformers.getRegistry());
                this.registryCodec = codec;
            }
            return codec;
        }

        @Override
        public BlockTransformer decode(NBT nbt, PacketWrapper<?> wrapper) throws NbtCodecException {
            return this.registryCodec().decode(nbt, wrapper);
        }

        @Override
        public NBT encode(PacketWrapper<?> wrapper, BlockTransformer value) throws NbtCodecException {
            return this.registryCodec().encode(wrapper, value);
        }
    };

    public static final NbtMapCodec<TransformBlockDispenseBehavior> MAP_CODEC = new NbtMapCodec<TransformBlockDispenseBehavior>() {
        @Override
        public TransformBlockDispenseBehavior decode(NBTCompound tag, PacketWrapper<?> wrapper) throws NbtCodecException {
            BlockTransformer transformer = tag.getOrThrow("transformer", TRANSFORMER_CODEC, wrapper);
            return new TransformBlockDispenseBehavior(transformer);
        }

        @Override
        public void encode(NBTCompound tag, PacketWrapper<?> wrapper, TransformBlockDispenseBehavior value) throws NbtCodecException {
            tag.set("transformer", value.transformer, TRANSFORMER_CODEC, wrapper);
        }
    };

    private final BlockTransformer transformer;

    public TransformBlockDispenseBehavior(BlockTransformer transformer) {
        this.transformer = transformer;
    }

    public BlockTransformer getTransformer() {
        return this.transformer;
    }

    @Override
    public DispenseBehaviorType<?> getType() {
        return DispenseBehaviorTypes.TRANSFORM_BLOCK;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TransformBlockDispenseBehavior)) return false;
        TransformBlockDispenseBehavior that = (TransformBlockDispenseBehavior) obj;
        return this.transformer.equals(that.transformer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.transformer);
    }
}
