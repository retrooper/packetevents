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

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.test.base.BaseDummyAPITest;
import com.github.retrooper.packetevents.util.adventure.AdventureSerializer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.HoverEvent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LegacyShowAchievementHoverTest extends BaseDummyAPITest {

    @Test
    @DisplayName("Read show_achievement hover events with a text component value (1.8 - 1.11)")
    public void testComponentValue() {
        // vanilla 1.8 - 1.11 serializes the achievement id as a text component
        String json = "{\"text\":\"[Taking Inventory]\",\"hoverEvent\":{\"action\":\"show_achievement\","
                + "\"value\":{\"text\":\"achievement.openInventory\"}}}";
        assertAchievementId(json, "achievement.openInventory");
    }

    @Test
    @DisplayName("Read show_achievement hover events with a string value")
    public void testStringValue() {
        String json = "{\"text\":\"[Taking Inventory]\",\"hoverEvent\":{\"action\":\"show_achievement\","
                + "\"value\":\"achievement.openInventory\"}}";
        assertAchievementId(json, "achievement.openInventory");
    }

    @SuppressWarnings("deprecation")
    private static void assertAchievementId(String json, String expectedId) {
        Component component = AdventureSerializer.serializer(ClientVersion.V_1_9).fromJson(json);
        HoverEvent<?> hoverEvent = component.hoverEvent();
        assertNotNull(hoverEvent);
        assertEquals(HoverEvent.Action.SHOW_ACHIEVEMENT, hoverEvent.action());
        assertEquals(expectedId, hoverEvent.value());
    }
}
