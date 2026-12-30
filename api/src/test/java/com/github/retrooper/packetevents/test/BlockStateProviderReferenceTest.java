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

package com.github.retrooper.packetevents.test;

import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.nbt.NBTInt;
import com.github.retrooper.packetevents.protocol.nbt.NBTList;
import com.github.retrooper.packetevents.protocol.nbt.NBTString;
import com.github.retrooper.packetevents.protocol.nbt.NBTType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.world.generation.BlockStateProvider;
import com.github.retrooper.packetevents.protocol.world.generation.BlockStateProviders;
import com.github.retrooper.packetevents.protocol.world.generation.provider.CopyPropertiesProvider;
import com.github.retrooper.packetevents.protocol.world.generation.provider.RandomizedIntStateProvider;
import com.github.retrooper.packetevents.protocol.world.generation.provider.RotatedBlockProvider;
import com.github.retrooper.packetevents.protocol.world.generation.provider.RuleBasedStateProvider;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.mappings.IRegistry;
import com.github.retrooper.packetevents.util.mappings.SynchronizedRegistriesHandler;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.configuration.server.WrapperConfigServerRegistryData.RegistryElement;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class BlockStateProviderReferenceTest extends BaseDummyAPITest {

    private static final ClientVersion VERSION = ClientVersion.V_26_4_1;

    private User user;
    private PacketWrapper<?> wrapper;

    @BeforeEach
    public void setupUser() {
        this.user = new User(null, ConnectionState.CONFIGURATION, VERSION, null);
        this.wrapper = PacketWrapper.createDummyWrapper(VERSION);
        this.wrapper.setRegistryHolder(this.user);
    }

    private IRegistry<BlockStateProvider> load(RegistryElement... elements) {
        // no cache key, the registry shouldn't be shared between tests
        SynchronizedRegistriesHandler.handleRegistry(this.user, this.wrapper,
                BlockStateProviders.getRegistry().getRegistryKey(), Arrays.asList(elements), null);
        return this.user.getRegistryOr(BlockStateProviders.getRegistry(), VERSION);
    }

    private static RegistryElement element(String name, @Nullable NBT data) {
        return new RegistryElement(new ResourceLocation(name), data);
    }

    private static NBTCompound block(String name) {
        NBTCompound tag = new NBTCompound();
        tag.setTag("id", new NBTString(name));
        return tag;
    }

    private static NBTCompound provider(String type) {
        NBTCompound tag = new NBTCompound();
        tag.setTag("type", new NBTString(type));
        return tag;
    }

    private static NBTCompound provider(String type, String key, NBT source) {
        NBTCompound tag = provider(type);
        tag.setTag(key, source);
        return tag;
    }

    private static NBTCompound ruleBased(NBT then) {
        NBTCompound rule = new NBTCompound();
        rule.setTag("if_true", provider("minecraft:true"));
        rule.setTag("then", then);
        NBTList<NBTCompound> rules = new NBTList<>(NBTType.COMPOUND);
        rules.addTag(rule);
        return provider("minecraft:rule_based", "rules", rules);
    }

    @Test
    @DisplayName("Providers can reference providers sent after them")
    public void testForwardReference() {
        NBTString target = new NBTString("test:target");
        NBTCompound ruleBased = ruleBased(target);
        ruleBased.setTag("fallback", target);
        NBTCompound randomizedInt = provider("minecraft:randomized_int", "source", target);
        randomizedInt.setTag("property", new NBTString("age"));
        randomizedInt.setTag("values", new NBTInt(1));

        IRegistry<BlockStateProvider> registry = this.load(
                element("test:rule_based", ruleBased),
                element("test:copy_properties", provider("minecraft:copy_properties", "source", target)),
                element("test:randomized_int", randomizedInt),
                element("test:rotated", provider("minecraft:rotated", "state", target)),
                element("test:nested", provider("minecraft:copy_properties", "source",
                        provider("minecraft:rotated", "state", target))),
                element("test:target", block("minecraft:stone"))
        );

        BlockStateProvider expected = registry.getByNameOrThrow(VERSION, "test:target");
        RuleBasedStateProvider rules = (RuleBasedStateProvider) registry.getByNameOrThrow(VERSION, "test:rule_based");
        assertSame(expected, rules.getRules().get(0).getThen());
        assertSame(expected, rules.getFallback());
        assertSame(expected, ((CopyPropertiesProvider) registry.getByNameOrThrow(VERSION, "test:copy_properties")).getSource());
        assertSame(expected, ((RandomizedIntStateProvider) registry.getByNameOrThrow(VERSION, "test:randomized_int")).getSource());
        assertSame(expected, ((RotatedBlockProvider) registry.getByNameOrThrow(VERSION, "test:rotated")).getState());
        CopyPropertiesProvider nested = (CopyPropertiesProvider) registry.getByNameOrThrow(VERSION, "test:nested");
        assertSame(expected, ((RotatedBlockProvider) nested.getSource()).getState());
    }

    @Test
    @DisplayName("Providers can reference each other")
    public void testCircularReference() {
        NBTCompound firstTag = ruleBased(new NBTString("test:second"));
        IRegistry<BlockStateProvider> registry = this.load(
                element("test:first", firstTag),
                element("test:second", ruleBased(new NBTString("test:first"))),
                element("test:self", ruleBased(new NBTString("test:self")))
        );

        RuleBasedStateProvider first = (RuleBasedStateProvider) registry.getByNameOrThrow(VERSION, "test:first");
        RuleBasedStateProvider second = (RuleBasedStateProvider) registry.getByNameOrThrow(VERSION, "test:second");
        RuleBasedStateProvider self = (RuleBasedStateProvider) registry.getByNameOrThrow(VERSION, "test:self");
        assertSame(second, first.getRules().get(0).getThen());
        assertSame(first, second.getRules().get(0).getThen());
        assertSame(self, self.getRules().get(0).getThen());
        assertEquals(firstTag, BlockStateProvider.DIRECT_CODEC.encode(this.wrapper, first));
    }

    @Test
    @DisplayName("Replaced vanilla providers can reference other providers")
    public void testReplacedVanillaProvider() {
        // no data is sent for entries the client already knows about
        IRegistry<BlockStateProvider> registry = this.load(
                element("minecraft:podzol_beneath_tree", ruleBased(new NBTString("minecraft:soil_beneath_tree"))),
                element("minecraft:mangrove_propagule", ruleBased(new NBTString("minecraft:flower_plain"))),
                element("minecraft:soil_beneath_tree", null),
                element("minecraft:flower_plain", block("minecraft:stone"))
        );

        RuleBasedStateProvider podzol = (RuleBasedStateProvider) registry.getByNameOrThrow(VERSION, "minecraft:podzol_beneath_tree");
        assertSame(registry.getByNameOrThrow(VERSION, "minecraft:soil_beneath_tree"), podzol.getRules().get(0).getThen());
        // the replaced entry has to be used instead of the vanilla one
        RuleBasedStateProvider propagule = (RuleBasedStateProvider) registry.getByNameOrThrow(VERSION, "minecraft:mangrove_propagule");
        assertSame(registry.getByNameOrThrow(VERSION, "minecraft:flower_plain"), propagule.getRules().get(0).getThen());
    }

    @Test
    @DisplayName("Unchanged vanilla providers aren't stored twice")
    public void testUnchangedVanillaProvider() {
        RuleBasedStateProvider vanilla = (RuleBasedStateProvider) BlockStateProviders.SOIL_BENEATH_TREE;
        IRegistry<BlockStateProvider> registry = this.load(element("minecraft:soil_beneath_tree",
                BlockStateProvider.DIRECT_CODEC.encode(this.wrapper, vanilla)));

        RuleBasedStateProvider provider = (RuleBasedStateProvider) registry.getByName(VERSION, "minecraft:soil_beneath_tree");
        assertNotNull(provider);
        assertSame(vanilla.getRules().get(0), provider.getRules().get(0));
    }
}
