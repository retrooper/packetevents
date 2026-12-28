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

package com.github.retrooper.packetevents.protocol.chat.message.reader.impl;

import com.github.retrooper.packetevents.protocol.chat.ChatType;
import com.github.retrooper.packetevents.protocol.chat.ChatTypes;
import com.github.retrooper.packetevents.protocol.chat.message.ChatMessage;
import com.github.retrooper.packetevents.protocol.chat.message.ChatMessageLegacy;
import com.github.retrooper.packetevents.protocol.chat.message.reader.ChatMessageProcessor;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.google.gson.JsonObject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ChatMessageProcessorLegacy implements ChatMessageProcessor {
    @Override
    public ChatMessage readChatMessage(@NotNull PacketWrapper<?> wrapper) {
        Component chatContent = wrapper.readComponent();
        ChatType type = wrapper.readMappedEntity(ChatTypes.getRegistry());
        return new ChatMessageLegacy(chatContent, type);
    }

    @Override
    public void writeChatMessage(@NotNull PacketWrapper<?> wrapper, @NotNull ChatMessage data) {
        Component content = data.getChatContent();
        if (data.getType() == ChatTypes.GAME_INFO && isPureTextComponent(content)) {
            String legacyChatContent = wrapper.getSerializers().asLegacy(content);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("text", legacyChatContent);
            wrapper.writeString(jsonObject.toString(), wrapper.getMaxMessageLength());
        } else {
            wrapper.writeComponent(content);
        }
        wrapper.writeMappedEntity(data.getType());
    }

    private static boolean isPureTextComponent(@Nullable Component component) {
        if (!(component instanceof TextComponent)) {
            return false;
        }
        for (Component child : component.children()) {
            if (!isPureTextComponent(child)) {
                return false;
            }
        }
        return true;
    }
}
