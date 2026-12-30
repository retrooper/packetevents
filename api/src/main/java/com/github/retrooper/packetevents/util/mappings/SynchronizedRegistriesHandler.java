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

package com.github.retrooper.packetevents.util.mappings;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.protocol.chat.ChatType;
import com.github.retrooper.packetevents.protocol.chat.ChatTypes;
import com.github.retrooper.packetevents.protocol.dialog.Dialog;
import com.github.retrooper.packetevents.protocol.dialog.Dialogs;
import com.github.retrooper.packetevents.protocol.entity.cat.CatSoundVariant;
import com.github.retrooper.packetevents.protocol.entity.cat.CatSoundVariants;
import com.github.retrooper.packetevents.protocol.entity.cat.CatVariant;
import com.github.retrooper.packetevents.protocol.entity.cat.CatVariants;
import com.github.retrooper.packetevents.protocol.entity.chicken.ChickenSoundVariant;
import com.github.retrooper.packetevents.protocol.entity.chicken.ChickenSoundVariants;
import com.github.retrooper.packetevents.protocol.entity.chicken.ChickenVariant;
import com.github.retrooper.packetevents.protocol.entity.chicken.ChickenVariants;
import com.github.retrooper.packetevents.protocol.entity.cow.CowSoundVariant;
import com.github.retrooper.packetevents.protocol.entity.cow.CowSoundVariants;
import com.github.retrooper.packetevents.protocol.entity.cow.CowVariant;
import com.github.retrooper.packetevents.protocol.entity.cow.CowVariants;
import com.github.retrooper.packetevents.protocol.entity.frog.FrogVariant;
import com.github.retrooper.packetevents.protocol.entity.frog.FrogVariants;
import com.github.retrooper.packetevents.protocol.entity.nautilus.ZombieNautilusVariant;
import com.github.retrooper.packetevents.protocol.entity.nautilus.ZombieNautilusVariants;
import com.github.retrooper.packetevents.protocol.entity.pig.PigSoundVariant;
import com.github.retrooper.packetevents.protocol.entity.pig.PigSoundVariants;
import com.github.retrooper.packetevents.protocol.entity.pig.PigVariant;
import com.github.retrooper.packetevents.protocol.entity.pig.PigVariants;
import com.github.retrooper.packetevents.protocol.entity.sulfurcube.SulfurCubeArchtype;
import com.github.retrooper.packetevents.protocol.entity.sulfurcube.SulfurCubeArchtypes;
import com.github.retrooper.packetevents.protocol.entity.wolfvariant.WolfSoundVariant;
import com.github.retrooper.packetevents.protocol.entity.wolfvariant.WolfSoundVariants;
import com.github.retrooper.packetevents.protocol.entity.wolfvariant.WolfVariant;
import com.github.retrooper.packetevents.protocol.entity.wolfvariant.WolfVariants;
import com.github.retrooper.packetevents.protocol.item.banner.BannerPattern;
import com.github.retrooper.packetevents.protocol.item.banner.BannerPatterns;
import com.github.retrooper.packetevents.protocol.item.dispense.DispenseBehaviorEntry;
import com.github.retrooper.packetevents.protocol.item.dispense.DispenseBehaviors;
import com.github.retrooper.packetevents.protocol.item.blocktransformer.BlockTransformer;
import com.github.retrooper.packetevents.protocol.item.blocktransformer.BlockTransformers;
import com.github.retrooper.packetevents.protocol.item.enchantment.type.EnchantmentType;
import com.github.retrooper.packetevents.protocol.item.enchantment.type.EnchantmentTypes;
import com.github.retrooper.packetevents.protocol.item.instrument.Instrument;
import com.github.retrooper.packetevents.protocol.item.instrument.Instruments;
import com.github.retrooper.packetevents.protocol.item.jukebox.IJukeboxSong;
import com.github.retrooper.packetevents.protocol.item.jukebox.JukeboxSongs;
import com.github.retrooper.packetevents.protocol.item.trimmaterial.TrimMaterial;
import com.github.retrooper.packetevents.protocol.item.trimmaterial.TrimMaterials;
import com.github.retrooper.packetevents.protocol.item.trimpattern.TrimPattern;
import com.github.retrooper.packetevents.protocol.item.trimpattern.TrimPatterns;
import com.github.retrooper.packetevents.protocol.mapper.CopyableEntity;
import com.github.retrooper.packetevents.protocol.mapper.DeepComparableEntity;
import com.github.retrooper.packetevents.protocol.mapper.MappedEntity;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.nbt.NBTList;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.util.NbtDecoder;
import com.github.retrooper.packetevents.protocol.world.attributes.timelines.Timeline;
import com.github.retrooper.packetevents.protocol.world.attributes.timelines.Timelines;
import com.github.retrooper.packetevents.protocol.world.biome.Biome;
import com.github.retrooper.packetevents.protocol.world.biome.Biomes;
import com.github.retrooper.packetevents.protocol.world.blockentity.decopot.DecoratedPotPattern;
import com.github.retrooper.packetevents.protocol.world.blockentity.decopot.DecoratedPotPatterns;
import com.github.retrooper.packetevents.protocol.world.clock.WorldClock;
import com.github.retrooper.packetevents.protocol.world.clock.WorldClocks;
import com.github.retrooper.packetevents.protocol.world.damagetype.DamageType;
import com.github.retrooper.packetevents.protocol.world.damagetype.DamageTypes;
import com.github.retrooper.packetevents.protocol.world.generation.BlockStateProvider;
import com.github.retrooper.packetevents.protocol.world.generation.BlockStateProviders;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionType;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionTypes;
import com.github.retrooper.packetevents.protocol.world.painting.PaintingVariant;
import com.github.retrooper.packetevents.protocol.world.painting.PaintingVariants;
import com.github.retrooper.packetevents.protocol.world.states.type.BlockSoundSet;
import com.github.retrooper.packetevents.protocol.world.states.type.BlockSoundSets;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.configuration.server.WrapperConfigServerRegistryData.RegistryElement;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.stream.Stream;

@NullMarked
@ApiStatus.Internal
public final class SynchronizedRegistriesHandler {

    private static final boolean FORCE_PER_USER_REGISTRIES = Boolean.getBoolean("packetevents.force-per-user-registries");
    private static final Map<ResourceLocation, RegistryEntry<?>> REGISTRY_KEYS = new LinkedHashMap<>();

    static {
        // packetevents ignores a few unimportant registries which aren't used anywhere else in the protocol:
        // test_environment, test_instance
        //
        // registries are decoded in this order, so they have to come after the ones they reference
        Stream.of(
                new RegistryEntry<>(Biomes.getRegistry(), Biome.CODEC),
                new RegistryEntry<>(ChatTypes.getRegistry(), ChatType::decode),
                new RegistryEntry<>(TrimPatterns.getRegistry(), (NbtEntryDecoder<TrimPattern>) TrimPattern::decode),
                new RegistryEntry<>(TrimMaterials.getRegistry(), TrimMaterial.DIRECT_CODEC),
                new RegistryEntry<>(WolfVariants.getRegistry(), WolfVariant.CODEC),
                new RegistryEntry<>(WolfSoundVariants.getRegistry(), WolfSoundVariant.CODEC),
                new RegistryEntry<>(PigVariants.getRegistry(), PigVariant::decode),
                new RegistryEntry<>(FrogVariants.getRegistry(), FrogVariant::decode),
                new RegistryEntry<>(CatVariants.getRegistry(), CatVariant.CODEC),
                new RegistryEntry<>(CowVariants.getRegistry(), CowVariant.CODEC),
                new RegistryEntry<>(ChickenVariants.getRegistry(), ChickenVariant.CODEC),
                new RegistryEntry<>(ZombieNautilusVariants.getRegistry(), ZombieNautilusVariant::decode),
                new RegistryEntry<>(PaintingVariants.getRegistry(), PaintingVariant.CODEC),
                new RegistryEntry<>(WorldClocks.getRegistry(), WorldClock.DIRECT_CODEC),
                new RegistryEntry<>(Timelines.getRegistry(), Timeline.CODEC),
                new RegistryEntry<>(DimensionTypes.getRegistry(), DimensionType.CODEC),
                new RegistryEntry<>(DamageTypes.getRegistry(), DamageType.DIRECT_CODEC),
                new RegistryEntry<>(BannerPatterns.getRegistry(), BannerPattern::decode),
                new RegistryEntry<>(EnchantmentTypes.getRegistry(), (NbtEntryDecoder<EnchantmentType>) EnchantmentType::decode),
                new RegistryEntry<>(JukeboxSongs.getRegistry(), (NbtEntryDecoder<IJukeboxSong>) IJukeboxSong::decode),
                new RegistryEntry<>(Instruments.getRegistry(), (NbtEntryDecoder<Instrument>) Instrument::decode),
                new RegistryEntry<>(Dialogs.getRegistry(), Dialog::decodeDirect),
                new RegistryEntry<>(PigSoundVariants.getRegistry(), PigSoundVariant.CODEC),
                new RegistryEntry<>(CatSoundVariants.getRegistry(), CatSoundVariant.CODEC),
                new RegistryEntry<>(CowSoundVariants.getRegistry(), CowSoundVariant.CODEC),
                new RegistryEntry<>(ChickenSoundVariants.getRegistry(), ChickenSoundVariant.CODEC),
                new RegistryEntry<>(SulfurCubeArchtypes.getRegistry(), SulfurCubeArchtype.DIRECT_CODEC),
                new RegistryEntry<>(DecoratedPotPatterns.getRegistry(), DecoratedPotPattern.CODEC),
                new RegistryEntry<>(BlockStateProviders.getRegistry(), NbtEntryDecoder.fromDecoder(BlockStateProvider.DIRECT_CODEC), true),
                new RegistryEntry<>(BlockTransformers.getRegistry(), BlockTransformer.DIRECT_CODEC),
                new RegistryEntry<>(BlockSoundSets.getRegistry(), BlockSoundSet.DIRECT_CODEC),
                new RegistryEntry<>(DispenseBehaviors.getRegistry(), DispenseBehaviorEntry.DIRECT_CODEC)
        ).forEach(entry -> REGISTRY_KEYS.put(entry.getRegistryKey(), entry));
    }

    private SynchronizedRegistriesHandler() {
    }

    public static void init() {
        // check this class has been fully loaded
        if (REGISTRY_KEYS.isEmpty()) {
            throw new AssertionError();
        }
    }

    public static @Nullable RegistryEntry<?> getRegistryEntry(ResourceLocation registryKey) {
        return REGISTRY_KEYS.get(registryKey);
    }

    public static void handleRegistries(
            User user, PacketWrapper<?> wrapper,
            Map<ResourceLocation, List<RegistryElement>> registries
    ) {
        Object cacheKey = PacketEvents.getAPI().getServerManager().getRegistryCacheKey(
                user, wrapper.getServerVersion().toClientVersion());
        for (ResourceLocation registryName : REGISTRY_KEYS.keySet()) {
            List<RegistryElement> elements = registries.get(registryName);
            if (elements == null) {
                continue;
            }
            try {
                handleRegistry(user, wrapper, registryName, elements, cacheKey);
            } catch (Exception exception) {
                // one invalid registry shouldn't prevent the player from entering the play phase
                PacketEvents.getAPI().getLogManager().warn(exception.getMessage(), exception);
            }
        }
    }

    public static void handleRegistry(
            User user, PacketWrapper<?> wrapper,
            ResourceLocation registryName,
            List<RegistryElement> elements,
            @Nullable Object cacheKey
    ) {
        RegistryEntry<?> registryData = REGISTRY_KEYS.get(registryName);
        if (registryData == null) {
            return;
        }
        try {
            SimpleRegistry<?> syncedRegistry;
            if (FORCE_PER_USER_REGISTRIES || cacheKey == null) {
                syncedRegistry = registryData.createFromElements(elements, wrapper); // no caching
            } else {
                syncedRegistry = registryData.computeSyncedRegistry(cacheKey, () ->
                        registryData.createFromElements(elements, wrapper));
            }
            user.putRegistry(syncedRegistry);
        } catch (Exception exception) {
            throw new IllegalStateException("Error while reading registry " + registryName + " for " + user, exception);
        }
    }

    public static void handleLegacyRegistries(
            User user, PacketWrapper<?> wrapper,
            NBTCompound registryData
    ) {
        Object cacheKey = PacketEvents.getAPI().getServerManager().getRegistryCacheKey(
                user, wrapper.getServerVersion().toClientVersion());
        for (NBT tag : registryData.getTags().values()) {
            //On 1.16 they send an NBTList for dimension.
            if (tag instanceof NBTList) {
                @SuppressWarnings("unchecked")
                NBTList<NBTCompound> list = (NBTList<NBTCompound>) tag;
                handleRegistry(user, wrapper, DimensionTypes.getRegistry().getRegistryKey(),
                        RegistryElement.convertNbt(list), cacheKey);

            }
            //Newer versions
            else {
                NBTCompound compound = (NBTCompound) tag;
                // extract registry name
                ResourceLocation registryName = new ResourceLocation(compound.getStringTagValueOrThrow("type"));
                // extract registry entries
                NBTList<NBTCompound> nbtElements = compound.getCompoundListTagOrNull("value");
                if (nbtElements != null) {
                    // store registry elements
                    handleRegistry(user, wrapper, registryName,
                            RegistryElement.convertNbt(nbtElements), cacheKey);
                }
            }
        }
    }

    @ApiStatus.Internal
    @FunctionalInterface
    public interface LegacyNbtEntryDecoder<T> {

        T decode(NBT nbt, ClientVersion version, @Nullable TypesBuilderData data);

        default NbtEntryDecoder<T> upgrade() {
            return (nbt, wrapper, data) ->
                    this.decode(nbt, wrapper.getServerVersion().toClientVersion(), data);
        }
    }

    @ApiStatus.Internal
    @FunctionalInterface
    public interface NbtEntryDecoder<T> {

        static <T extends MappedEntity & CopyableEntity<T>> NbtEntryDecoder<T> fromDecoder(NbtDecoder<T> decoder) {
            return (tag, wrapper, data) -> decoder.decode(tag, wrapper).copy(data);
        }

        T decode(NBT tag, PacketWrapper<?> wrapper, @Nullable TypesBuilderData data);
    }

    @ApiStatus.Internal
    public static final class RegistryEntry<T extends MappedEntity & CopyableEntity<T> & DeepComparableEntity> {

        private final IRegistry<T> baseRegistry;
        private final NbtEntryDecoder<T> decoder;
        // whether entries hold references to other entries of this registry
        private final boolean selfReferencing;

        // each registry may have a synchronized registry cache, for convenience and enhanced performance
        //
        // the key to this cache depends on the platform - it may be a constant value for bukkit servers
        // or some backend server related value for proxy servers
        private final Map<Object, SimpleRegistry<T>> syncedRegistries = new ConcurrentHashMap<>(2);

        public RegistryEntry(
                IRegistry<T> baseRegistry,
                LegacyNbtEntryDecoder<T> decoder
        ) {
            this(baseRegistry, decoder.upgrade());
        }

        public RegistryEntry(
                IRegistry<T> baseRegistry,
                NbtDecoder<T> decoder
        ) {
            this(baseRegistry, NbtEntryDecoder.fromDecoder(decoder));
        }

        public RegistryEntry(
                IRegistry<T> baseRegistry,
                NbtEntryDecoder<T> decoder
        ) {
            this(baseRegistry, decoder, false);
        }

        public RegistryEntry(
                IRegistry<T> baseRegistry,
                NbtEntryDecoder<T> decoder,
                boolean selfReferencing
        ) {
            this.baseRegistry = baseRegistry;
            this.decoder = decoder;
            this.selfReferencing = selfReferencing;
        }

        public @Nullable SimpleRegistry<T> getSyncedRegistry(Object key) {
            return this.syncedRegistries.get(key);
        }

        @SuppressWarnings("unchecked")
        public SimpleRegistry<T> computeSyncedRegistry(Object key, Supplier<SimpleRegistry<?>> registry) {
            return this.syncedRegistries.computeIfAbsent(key,
                    $ -> (SimpleRegistry<T>) registry.get());
        }

        private void handleElement(
                SimpleRegistry<T> registry,
                RegistryElement element,
                int id, PacketWrapper<?> wrapper
        ) {
            ResourceLocation elementName = element.getId();
            ClientVersion version = wrapper.getServerVersion().toClientVersion();
            TypesBuilderData data = new SimpleTypesBuilderData(elementName, id);

            if (element.getData() != null) {
                // data was provided, use registry element sent over network
                registry.define(elementName, id, this.decoder.decode(element.getData(), wrapper, data));
                return;
            }

            // fallback to looking up in vanilla registry;
            // this isn't a 100% valid solution, but a full solution to this
            // is not possible with Mojang's concept of known packs
            //
            // if packetevents isn't running on a proxy and two backend servers
            // share the same custom datapack, the entries wouldn't be sent as
            // the player would tell the server it already knows about them
            //
            // this will cause issues, especially when some datapack overrides world height
            // of a vanilla dimension - and this can't be fixed (unless I missed something)

            T baseEntry = this.baseRegistry.getByName(version, elementName);
            if (baseEntry != null) {
                registry.define(elementName, id, baseEntry.copy(data));
                return;
            }

            // can't find this element anywhere
            // TODO dummy values to make at least simple stuff work?
            PacketEvents.getAPI().getLogManager().warn("Unknown registry entry "
                    + elementName + " for " + this.getRegistryKey());
        }

        private void deduplicateElement(
                SimpleRegistry<T> registry,
                RegistryElement element,
                int id, ClientVersion version
        ) {
            T value = registry.getById(version, id);
            if (value == null) {
                return; // unknown element
            }
            ResourceLocation elementName = element.getId();
            T baseEntry = this.baseRegistry.getByName(version, elementName);
            if (element.getData() != null && baseEntry != null) {
                // only keep decoded value if it doesn't match the base
                // registry value; this ensures we don't save everything twice,
                // if it has been already stored in memory
                T copiedBaseEntry = baseEntry.copy(new SimpleTypesBuilderData(elementName, id));
                if (value.deepEquals(copiedBaseEntry)) {
                    value = copiedBaseEntry;
                }
            }
            registry.define(elementName, id, value);
        }

        private PacketWrapper<?> createSelfReferencingWrapper(SimpleRegistry<T> registry, PacketWrapper<?> wrapper) {
            IRegistryHolder holder = wrapper.getRegistryHolder();
            PacketWrapper<?> elementWrapper = new PacketWrapper<>(wrapper.getClientVersion(), wrapper.getServerVersion(), -2);
            elementWrapper.setRegistryHolder((registryKey, version) -> registryKey.equals(registry.getRegistryKey())
                    ? registry : holder.getRegistry(registryKey, version));
            return elementWrapper;
        }

        public SimpleRegistry<T> createFromElements(List<RegistryElement> elements, PacketWrapper<?> wrapper) {
            SimpleRegistry<T> registry = new SimpleRegistry<>(this.getRegistryKey());
            // references have to point to the registry which is currently being created
            PacketWrapper<?> elementWrapper = this.selfReferencing
                    ? this.createSelfReferencingWrapper(registry, wrapper) : wrapper;
            for (int id = 0; id < elements.size(); id++) {
                this.handleElement(registry, elements.get(id), id, elementWrapper);
            }
            // comparing entries resolves their references, which is only possible after all entries have been defined
            ClientVersion version = wrapper.getServerVersion().toClientVersion();
            for (int id = 0; id < elements.size(); id++) {
                this.deduplicateElement(registry, elements.get(id), id, version);
            }
            return registry;
        }

        public ResourceLocation getRegistryKey() {
            return this.baseRegistry.getRegistryKey();
        }
    }
}
