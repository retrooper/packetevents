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

import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.component.builtin.item.ItemSwingAnimation;
import com.github.retrooper.packetevents.protocol.item.type.ItemTypes;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.InteractionHand;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.protocol.sound.SoundCategory;
import com.github.retrooper.packetevents.protocol.world.states.WrappedBlockState;
import com.github.retrooper.packetevents.protocol.world.states.defaulttags.BlockTags;
import com.github.retrooper.packetevents.protocol.world.states.defaulttags.ItemTags;
import com.github.retrooper.packetevents.protocol.world.states.type.PushReaction;
import com.github.retrooper.packetevents.protocol.world.states.type.StateTypes;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.PacketTransformationUtil;
import com.github.retrooper.packetevents.util.Vector3i;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.configuration.server.WrapperConfigServerUpdateTags;
import com.github.retrooper.packetevents.wrapper.play.client.CrossVersionClientPackets;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientAnimation;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientAttack;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerBlockChange;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityAnimation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerMultiBlockChange;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPostEffects;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerStopSound;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSwingAnimation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerTags;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VersionedApiTest extends BaseDummyAPITest {

    @Test
    @DisplayName("Verify ItemType versioned max amount and durability")
    public void testItemTypeVersionedAccessors() {
        assertEquals(64, ItemTypes.STONE.getMaxAmount(ClientVersion.V_1_21_11));
        assertEquals(64, ItemTypes.STONE.getMaxAmount(ClientVersion.V_26_3));
        assertEquals(64, ItemTypes.STONE.getMaxAmount(null));
        assertEquals(64, ItemTypes.STONE.getMaxAmount(ClientVersion.UNKNOWN));

        assertEquals(1, ItemTypes.OAK_BOAT.getMaxAmount(ClientVersion.V_1_21_11));
        assertEquals(0, ItemTypes.STONE.getMaxDurability(ClientVersion.V_1_21_11));
        assertEquals(1561, ItemTypes.DIAMOND_PICKAXE.getMaxDurability(ClientVersion.V_1_21_11));
        assertEquals(1561, ItemTypes.DIAMOND_PICKAXE.getMaxDurability(ClientVersion.V_26_3));
    }

    @Test
    @DisplayName("Verify MappedEntity#isRegistered across supported versions")
    public void testMappedEntityIsRegistered() {
        assertTrue(StateTypes.STONE.getMapped().isRegistered(ClientVersion.V_1_21_11));
        assertTrue(StateTypes.STONE.getMapped().isRegistered(ClientVersion.V_26_3));

        assertFalse(StateTypes.GOLDEN_DANDELION.getMapped().isRegistered(ClientVersion.V_1_21_11));
        assertTrue(StateTypes.GOLDEN_DANDELION.getMapped().isRegistered(ClientVersion.V_26_1));

        assertFalse(StateTypes.SULFUR.getMapped().isRegistered(ClientVersion.V_26_1));
        assertTrue(StateTypes.SULFUR.getMapped().isRegistered(ClientVersion.V_26_2));

        assertFalse(StateTypes.POPLAR_PLANKS.getMapped().isRegistered(ClientVersion.V_26_2));
        assertTrue(StateTypes.POPLAR_PLANKS.getMapped().isRegistered(ClientVersion.V_26_3));

        assertFalse(ItemTypes.GOLDEN_DANDELION.isRegistered(ClientVersion.V_1_21_11));
        assertTrue(ItemTypes.GOLDEN_DANDELION.isRegistered(ClientVersion.V_26_1));
    }

    @Test
    @DisplayName("Verify StateType physics and PushReaction properties")
    public void testStateTypePhysicsAndPushReaction() {
        assertEquals(0.6f, StateTypes.STONE.getFriction());
        assertEquals(0.98f, StateTypes.ICE.getFriction(ClientVersion.V_1_21_11));
        assertEquals(0.98f, StateTypes.PACKED_ICE.getFriction(ClientVersion.V_26_3));
        assertEquals(0.8f, StateTypes.SLIME_BLOCK.getFriction(ClientVersion.V_26_3));
        assertEquals(0.989f, StateTypes.BLUE_ICE.getFriction(ClientVersion.V_26_3));

        assertEquals(1.0f, StateTypes.STONE.getSpeedFactor());
        assertEquals(0.4f, StateTypes.SOUL_SAND.getSpeedFactor(ClientVersion.V_1_21_11));
        assertEquals(0.4f, StateTypes.HONEY_BLOCK.getSpeedFactor(ClientVersion.V_26_3));

        assertEquals(1.0f, StateTypes.STONE.getJumpFactor());
        assertEquals(0.5f, StateTypes.HONEY_BLOCK.getJumpFactor(ClientVersion.V_26_3));

        assertEquals(PushReaction.NORMAL, StateTypes.STONE.getPushReaction());
        assertEquals(PushReaction.DESTROY, StateTypes.WATER.getPushReaction(ClientVersion.V_26_3));
        assertEquals(PushReaction.PUSH_ONLY, StateTypes.WHITE_GLAZED_TERRACOTTA.getPushReaction(ClientVersion.V_26_3));
        assertEquals(PushReaction.BLOCK, StateTypes.PISTON.getPushReaction(ClientVersion.V_26_3));

        assertEquals(PushReaction.NORMAL, StateTypes.OBSIDIAN.getPushReaction(ClientVersion.V_1_21_11));
        assertEquals(PushReaction.NORMAL, StateTypes.OBSIDIAN.getPushReaction(ClientVersion.V_26_2));
        assertEquals(PushReaction.BLOCK, StateTypes.OBSIDIAN.getPushReaction(ClientVersion.V_26_3));
        assertEquals(PushReaction.BLOCK, StateTypes.OBSIDIAN.getPushReaction());
        assertEquals(PushReaction.BLOCK, StateTypes.OBSIDIAN.getPushReaction(null));
        assertEquals(PushReaction.BLOCK, StateTypes.OBSIDIAN.getPushReaction(ClientVersion.UNKNOWN));
    }

    @Test
    @DisplayName("Verify versioned BlockTags and ItemTags lookups")
    public void testVersionedTags() {
        assertTrue(BlockTags.MINEABLE_WITH_PICKAXE.contains(StateTypes.STONE, ClientVersion.V_1_21_11));
        assertFalse(BlockTags.MINEABLE_WITH_PICKAXE.contains(StateTypes.SULFUR, ClientVersion.V_1_21_11));
        assertFalse(BlockTags.MINEABLE_WITH_PICKAXE.contains(StateTypes.SULFUR, ClientVersion.V_26_1));
        assertTrue(BlockTags.MINEABLE_WITH_PICKAXE.contains(StateTypes.SULFUR, ClientVersion.V_26_2));
        assertTrue(BlockTags.MINEABLE_WITH_PICKAXE.contains(StateTypes.SULFUR, ClientVersion.V_26_3));

        assertFalse(BlockTags.MINEABLE_WITH_PICKAXE.getStates(ClientVersion.V_1_21_11).contains(StateTypes.SULFUR));
        assertTrue(BlockTags.MINEABLE_WITH_PICKAXE.getStates(ClientVersion.V_26_2).contains(StateTypes.SULFUR));

        assertFalse(ItemTags.FLOWERS.contains(ItemTypes.GOLDEN_DANDELION, ClientVersion.V_1_21_11));
        assertTrue(ItemTags.FLOWERS.contains(ItemTypes.GOLDEN_DANDELION, ClientVersion.V_26_1));
        assertFalse(ItemTags.FLOWERS.getItems(ClientVersion.V_1_21_11).contains(ItemTypes.GOLDEN_DANDELION));
        assertTrue(ItemTags.FLOWERS.getItems(ClientVersion.V_26_1).contains(ItemTypes.GOLDEN_DANDELION));
    }

    @Test
    @DisplayName("Verify 100% wrapper coverage for Configuration and Play packet types")
    public void testFullPacketWrapperCoverage() {
        for (PacketTypeCommon type : PacketType.Configuration.Client.values()) {
            assertNotNull(type.getWrapperClass(), "Missing wrapper for Configuration.Client." + type.getName());
        }
        for (PacketTypeCommon type : PacketType.Configuration.Server.values()) {
            assertNotNull(type.getWrapperClass(), "Missing wrapper for Configuration.Server." + type.getName());
        }
        for (PacketTypeCommon type : PacketType.Play.Client.values()) {
            assertNotNull(type.getWrapperClass(), "Missing wrapper for Play.Client." + type.getName());
        }
        for (PacketTypeCommon type : PacketType.Play.Server.values()) {
            assertNotNull(type.getWrapperClass(), "Missing wrapper for Play.Server." + type.getName());
        }
    }

    @Test
    @DisplayName("Verify WrapperPlayServerStopSound wire round-trip")
    public void testStopSoundRoundTrip() {
        assertStopSoundRoundTrip(SoundCategory.MUSIC, new ResourceLocation("minecraft:music.menu"));
        assertStopSoundRoundTrip(SoundCategory.BLOCK, null);
        assertStopSoundRoundTrip(null, new ResourceLocation("minecraft:entity.pig.ambient"));
        assertStopSoundRoundTrip(null, null);
    }

    private static void assertStopSoundRoundTrip(SoundCategory source, ResourceLocation soundName) {
        ByteBuf buf = Unpooled.buffer();
        try {
            WrapperPlayServerStopSound writer = new WrapperPlayServerStopSound(source, soundName);
            writer.setServerVersion(ServerVersion.V_26_3);
            writer.setBuffer(buf);
            writer.write();

            WrapperPlayServerStopSound reader = new WrapperPlayServerStopSound((SoundCategory) null, null);
            reader.setServerVersion(ServerVersion.V_26_3);
            reader.setBuffer(buf);
            reader.read();

            assertEquals(source, reader.getSource());
            assertEquals(soundName, reader.getSoundName());
            assertEquals(0, buf.readableBytes());
        } finally {
            buf.release();
        }
    }

    @Test
    @DisplayName("Verify WrapperConfigServerUpdateTags wire round-trip")
    public void testConfigUpdateTagsRoundTrip() {
        Map<ResourceLocation, List<WrapperPlayServerTags.Tag>> tagMap = new LinkedHashMap<>();
        tagMap.put(
                new ResourceLocation("minecraft:block"),
                Collections.singletonList(new WrapperPlayServerTags.Tag("minecraft:mineable/pickaxe", Arrays.asList(1, 2, 3)))
        );

        ByteBuf buf = Unpooled.buffer();
        try {
            WrapperConfigServerUpdateTags writer = new WrapperConfigServerUpdateTags(tagMap);
            writer.setServerVersion(ServerVersion.V_26_3);
            writer.setBuffer(buf);
            writer.write();

            WrapperConfigServerUpdateTags reader = new WrapperConfigServerUpdateTags((Map<ResourceLocation, List<WrapperPlayServerTags.Tag>>) null);
            reader.setServerVersion(ServerVersion.V_26_3);
            reader.setBuffer(buf);
            reader.read();

            assertEquals(1, reader.getTagMap().size());
            List<WrapperPlayServerTags.Tag> blockTags = reader.getTagMap().get(new ResourceLocation("minecraft:block"));
            assertNotNull(blockTags);
            assertEquals(1, blockTags.size());
            assertEquals(new ResourceLocation("minecraft:mineable/pickaxe"), blockTags.get(0).getKey());
            assertEquals(Arrays.asList(1, 2, 3), blockTags.get(0).getValues());
            assertEquals(0, buf.readableBytes());
        } finally {
            buf.release();
        }
    }

    @Test
    @DisplayName("Verify PacketTypeCommon#isSupported and prepareForSend fail-fast")
    public void testPacketSupportAndFailFast() {
        assertFalse(PacketType.Play.Server.POST_EFFECTS.isSupported(ClientVersion.V_1_21_11));
        assertTrue(PacketType.Play.Server.POST_EFFECTS.isSupported(ClientVersion.V_26_3));
        assertTrue(PacketType.Play.Client.ANIMATION.isSupported(ClientVersion.V_26_2));
        assertFalse(PacketType.Play.Client.ANIMATION.isSupported(ClientVersion.V_26_3));
        assertFalse(PacketType.Play.Client.PUNCH.isSupported(ClientVersion.V_26_2));
        assertTrue(PacketType.Play.Client.PUNCH.isSupported(ClientVersion.V_26_3));

        ByteBuf buf = Unpooled.buffer();
        try {
            WrapperPlayServerPostEffects unsupported = new WrapperPlayServerPostEffects(Collections.emptyList());
            unsupported.setServerVersion(ServerVersion.V_1_21_11);
            unsupported.setBuffer(buf);
            unsupported.getNativePacketId();
            assertThrows(IllegalStateException.class, () -> unsupported.prepareForSend(null, true, false));
        } finally {
            buf.release();
        }
    }

    @Test
    @DisplayName("Verify bidirectional ENTITY_ANIMATION <-> SWING_ANIMATION transforms")
    public void testBidirectionalSwingTransform() {
        WrapperPlayServerEntityAnimation legacySwing = new WrapperPlayServerEntityAnimation(
                42, WrapperPlayServerEntityAnimation.EntityAnimationType.SWING_OFF_HAND);
        legacySwing.setServerVersion(ServerVersion.V_26_3);
        PacketWrapper<?>[] toModern = PacketTransformationUtil.transform(legacySwing);
        assertEquals(1, toModern.length);
        WrapperPlayServerSwingAnimation modern = assertInstanceOf(WrapperPlayServerSwingAnimation.class, toModern[0]);
        assertEquals(42, modern.getEntityId());
        assertEquals(InteractionHand.OFF_HAND, modern.getHand());
        assertEquals(ItemSwingAnimation.DEFAULT, modern.getAnimation());

        WrapperPlayServerSwingAnimation modernSwing = new WrapperPlayServerSwingAnimation(
                77, InteractionHand.MAIN_HAND, ItemSwingAnimation.DEFAULT);
        modernSwing.setServerVersion(ServerVersion.V_1_21_11);
        PacketWrapper<?>[] toLegacy = PacketTransformationUtil.transform(modernSwing);
        assertEquals(1, toLegacy.length);
        WrapperPlayServerEntityAnimation legacy = assertInstanceOf(WrapperPlayServerEntityAnimation.class, toLegacy[0]);
        assertEquals(77, legacy.getEntityId());
        assertEquals(WrapperPlayServerEntityAnimation.EntityAnimationType.SWING_MAIN_ARM, legacy.getType());

        WrapperPlayServerEntityAnimation crit = new WrapperPlayServerEntityAnimation(
                10, WrapperPlayServerEntityAnimation.EntityAnimationType.CRITICAL_HIT);
        crit.setServerVersion(ServerVersion.V_26_3);
        assertEquals(crit, PacketTransformationUtil.transform(crit)[0]);
    }

    @Test
    @DisplayName("Verify WrappedBlockState cross-version global ID resolution in block change wrappers")
    public void testCrossVersionBlockStateRemapping() {
        WrappedBlockState heavyCore12111 = StateTypes.HEAVY_CORE.createBlockState(ClientVersion.V_1_21_11);
        assertEquals(29500, heavyCore12111.getGlobalId());
        assertEquals(35552, heavyCore12111.getGlobalId(ClientVersion.V_26_3));
        assertEquals(-1, StateTypes.POPLAR_PLANKS.createBlockState(ClientVersion.V_26_3).getGlobalId(ClientVersion.V_1_21_11));

        ByteBuf buf = Unpooled.buffer();
        try {
            WrapperPlayServerBlockChange writer = new WrapperPlayServerBlockChange(new Vector3i(1, 64, 2), heavyCore12111);
            writer.setServerVersion(ServerVersion.V_26_3);
            writer.setBuffer(buf);
            writer.write();

            WrapperPlayServerBlockChange reader = new WrapperPlayServerBlockChange(new Vector3i(0, 0, 0), 0);
            reader.setServerVersion(ServerVersion.V_26_3);
            reader.setBuffer(buf);
            reader.read();

            assertEquals(35552, reader.getBlockId());
            assertEquals(StateTypes.HEAVY_CORE, reader.getBlockState().getType());
        } finally {
            buf.release();
        }

        ByteBuf multiBuf = Unpooled.buffer();
        try {
            WrapperPlayServerMultiBlockChange.EncodedBlock encoded =
                    new WrapperPlayServerMultiBlockChange.EncodedBlock(heavyCore12111, 3, 65, 4);
            WrapperPlayServerMultiBlockChange writer = new WrapperPlayServerMultiBlockChange(
                    new Vector3i(0, 4, 0), true, new WrapperPlayServerMultiBlockChange.EncodedBlock[]{encoded});
            writer.setServerVersion(ServerVersion.V_26_3);
            writer.setBuffer(multiBuf);
            writer.write();

            WrapperPlayServerMultiBlockChange reader = new WrapperPlayServerMultiBlockChange(
                    new Vector3i(0, 0, 0), false, new WrapperPlayServerMultiBlockChange.EncodedBlock[0]);
            reader.setServerVersion(ServerVersion.V_26_3);
            reader.setBuffer(multiBuf);
            reader.read();

            assertEquals(1, reader.getBlocks().length);
            assertEquals(35552, reader.getBlocks()[0].getBlockId());
        } finally {
            multiBuf.release();
        }
    }

    @Test
    @DisplayName("Verify CrossVersionClientPackets helpers and getWireVersion")
    public void testCrossVersionClientPacketHelpers() {
        assertTrue(CrossVersionClientPackets.isArmSwing(PacketType.Play.Client.ANIMATION));
        assertTrue(CrossVersionClientPackets.isArmSwing(PacketType.Play.Client.PUNCH));
        assertFalse(CrossVersionClientPackets.isArmSwing(PacketType.Play.Client.ATTACK));

        assertTrue(CrossVersionClientPackets.isAttackPacketType(PacketType.Play.Client.ATTACK));
        assertTrue(CrossVersionClientPackets.isAttackPacketType(PacketType.Play.Client.INTERACT_ENTITY));

        User user12111 = new User(null, ConnectionState.PLAY, ClientVersion.V_1_21_11, null);

        ByteBuf animBuf = Unpooled.buffer();
        try {
            WrapperPlayClientAnimation anim = new WrapperPlayClientAnimation(InteractionHand.OFF_HAND);
            anim.setServerVersion(ServerVersion.V_1_21_11);
            anim.setBuffer(animBuf);
            anim.write();

            PacketReceiveEvent event = createReceiveEvent(
                    PacketType.Play.Client.ANIMATION, ServerVersion.V_1_21_11, user12111, animBuf);
            assertEquals(ClientVersion.V_1_21_11, event.getWireVersion());
            assertEquals(InteractionHand.OFF_HAND, CrossVersionClientPackets.readArmSwingHand(event));
        } finally {
            animBuf.release();
        }

        ByteBuf punchBuf = Unpooled.buffer();
        try {
            PacketReceiveEvent event = createReceiveEvent(
                    PacketType.Play.Client.PUNCH, ServerVersion.V_26_3, user12111, punchBuf);
            assertEquals(ClientVersion.V_26_3, event.getWireVersion());
            assertEquals(InteractionHand.MAIN_HAND, CrossVersionClientPackets.readArmSwingHand(event));
        } finally {
            punchBuf.release();
        }

        ByteBuf attackBuf = Unpooled.buffer();
        try {
            WrapperPlayClientAttack attack = new WrapperPlayClientAttack(99);
            attack.setServerVersion(ServerVersion.V_26_3);
            attack.setBuffer(attackBuf);
            attack.write();

            PacketReceiveEvent event = createReceiveEvent(
                    PacketType.Play.Client.ATTACK, ServerVersion.V_26_3, user12111, attackBuf);
            assertEquals(OptionalInt.of(99), CrossVersionClientPackets.readAttackEntityId(event));
        } finally {
            attackBuf.release();
        }

        ByteBuf interactAttackBuf = Unpooled.buffer();
        try {
            WrapperPlayClientInteractEntity interact = new WrapperPlayClientInteractEntity(
                    55, WrapperPlayClientInteractEntity.InteractAction.ATTACK, null, null, false);
            interact.setServerVersion(ServerVersion.V_1_21_11);
            interact.setBuffer(interactAttackBuf);
            interact.write();

            PacketReceiveEvent event = createReceiveEvent(
                    PacketType.Play.Client.INTERACT_ENTITY, ServerVersion.V_1_21_11, user12111, interactAttackBuf);
            assertEquals(OptionalInt.of(55), CrossVersionClientPackets.readAttackEntityId(event));
        } finally {
            interactAttackBuf.release();
        }
    }

    private static PacketReceiveEvent createReceiveEvent(
            PacketTypeCommon packetType, ServerVersion wireVersion, User user, ByteBuf buf
    ) {
        return new PacketReceiveEvent(
                packetType.getId(wireVersion.toClientVersion()),
                packetType, wireVersion, null, user, null, buf
        ) {
        };
    }
}
