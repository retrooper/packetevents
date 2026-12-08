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

import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.netty.buffer.UnpooledByteBufAllocationHelper;
import com.github.retrooper.packetevents.protocol.component.ComponentType;
import com.github.retrooper.packetevents.protocol.component.ComponentTypes;
import com.github.retrooper.packetevents.protocol.component.ComponentValueRef;
import com.github.retrooper.packetevents.protocol.component.PatchableComponentMap;
import com.github.retrooper.packetevents.protocol.component.StaticComponentMap;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.mappings.GlobalRegistryHolder;
import com.github.retrooper.packetevents.util.mappings.IRegistry;
import com.github.retrooper.packetevents.util.mappings.IRegistryHolder;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class PatchableComponentMapTest extends BaseDummyAPITest {

    private static final IRegistryHolder CUSTOM_HOLDER = new IRegistryHolder() {
        @Override
        public @Nullable IRegistry<?> getRegistry(ResourceLocation registryKey) {
            return GlobalRegistryHolder.INSTANCE.getRegistry(registryKey);
        }

        @Override
        public @Nullable IRegistry<?> getRegistry(ResourceLocation registryKey, ClientVersion version) {
            return GlobalRegistryHolder.INSTANCE.getRegistry(registryKey, version);
        }
    };

    @Test
    @DisplayName("withRegistries uses the provided registry holder")
    public void testWithRegistriesUsesNewHolder() {
        ComponentValueRef<Integer> ref = registries -> registries == CUSTOM_HOLDER ? 42 : 1;
        Map<ComponentType<?>, Object> base = Collections.singletonMap(ComponentTypes.MAX_STACK_SIZE, ref);
        PatchableComponentMap map = new PatchableComponentMap(base, new HashMap<>(), GlobalRegistryHolder.INSTANCE);

        assertEquals(1, map.get(ComponentTypes.MAX_STACK_SIZE));

        PatchableComponentMap updated = map.withRegistries(CUSTOM_HOLDER);
        assertEquals(42, updated.get(ComponentTypes.MAX_STACK_SIZE));
        assertSame(updated, updated.withRegistries(CUSTOM_HOLDER));
    }

    @Test
    @DisplayName("read with empty patches preserves wrapper registry holder")
    public void testReadEmptyPatchesPreservesWrapperRegistries() {
        ComponentValueRef<Integer> ref = registries -> registries == CUSTOM_HOLDER ? 99 : 1;
        StaticComponentMap base = new StaticComponentMap(Collections.singletonMap(ComponentTypes.MAX_STACK_SIZE, ref));

        Object buf = UnpooledByteBufAllocationHelper.buffer();
        try {
            PacketWrapper<?> wrapper = PacketWrapper.createUniversalPacketWrapper(buf, ServerVersion.V_1_21_4);
            wrapper.setRegistryHolder(CUSTOM_HOLDER);
            wrapper.writeVarInt(0);
            wrapper.writeVarInt(0);

            PatchableComponentMap read = PatchableComponentMap.read(wrapper, base, false);
            assertEquals(99, read.get(ComponentTypes.MAX_STACK_SIZE));
        } finally {
            ByteBufHelper.release(buf);
        }
    }
}
