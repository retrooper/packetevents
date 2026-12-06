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

package com.github.retrooper.packetevents.wrapper.play.server;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.attribute.Attribute;
import com.github.retrooper.packetevents.protocol.attribute.Attributes;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class WrapperPlayServerUpdateAttributes extends PacketWrapper<WrapperPlayServerUpdateAttributes> {

    private int entityID;
    private List<Property> properties;

    public WrapperPlayServerUpdateAttributes(PacketSendEvent event) {
        super(event);
    }

    public WrapperPlayServerUpdateAttributes(int entityID, List<Property> properties) {
        super(PacketType.Play.Server.UPDATE_ATTRIBUTES);
        this.entityID = entityID;
        this.properties = properties;
    }

    @Override
    public void read() {
        entityID = readVarInt();
        readProperties();
    }

    protected void readProperties() {
        int propertyCount = readVarInt();
        properties = new ArrayList<>(propertyCount);
        for (int i = 0; i < propertyCount; i++) {
            Attribute attribute = this.readMappedEntity(Attributes::getById);
            double value = readDouble();
            int modifiersLength = readVarInt();
            List<PropertyModifier> modifiers = new ArrayList<>(modifiersLength);
            for (int j = 0; j < modifiersLength; j++) {
                ResourceLocation name = this.readIdentifier();
                UUID uuid = PropertyModifier.generateSemiUniqueId(name);
                double amount = readDouble();
                byte operationIndex = readByte();
                PropertyModifier.Operation operation = PropertyModifier.Operation.VALUES[operationIndex];
                modifiers.add(new PropertyModifier(name, uuid, amount, operation));
            }
            this.properties.add(new Property(attribute, value, modifiers));
        }
    }

    @Override
    public void write() {
        writeVarInt(entityID);
        writeVarInt(properties.size());
        for (Property property : properties) {
            this.writeVarInt(property.getAttribute().getId(this.serverVersion.toClientVersion()));
            writeDouble(property.value);
            writeVarInt(property.modifiers.size());
            for (PropertyModifier modifier : property.modifiers) {
                this.writeIdentifier(modifier.name);
                writeDouble(modifier.amount);
                writeByte(modifier.operation.ordinal());
            }
        }
    }

    @Override
    public void copy(WrapperPlayServerUpdateAttributes wrapper) {
        entityID = wrapper.entityID;
        properties = wrapper.properties;
    }

    public int getEntityId() {
        return entityID;
    }

    public void setEntityId(int entityID) {
        this.entityID = entityID;
    }

    public List<Property> getProperties() {
        return properties;
    }

    public void setProperties(List<Property> properties) {
        this.properties = properties;
    }

    public static class PropertyModifier {
        public enum Operation {
            ADDITION,
            MULTIPLY_BASE,
            MULTIPLY_TOTAL;

            public static final Operation[] VALUES = values();
        }

        private ResourceLocation name; // added in 1.21
        private UUID uuid; // removed in 1.21
        private double amount;
        private Operation operation;

        public PropertyModifier(UUID uuid, double amount, Operation operation) {
            this(new ResourceLocation(uuid.toString()), uuid, amount, operation);
        }

        public PropertyModifier(ResourceLocation name, double amount, Operation operation) {
            this(name, generateSemiUniqueId(name), amount, operation);
        }

        public PropertyModifier(ResourceLocation name, UUID uuid, double amount, Operation operation) {
            this.name = name;
            this.uuid = uuid;
            this.amount = amount;
            this.operation = operation;
        }

        @ApiStatus.Internal
        public static UUID generateSemiUniqueId(ResourceLocation name) {
            String extendedName = "packetevents_" + name.toString();
            return UUID.nameUUIDFromBytes(extendedName.getBytes(StandardCharsets.UTF_8));
        }

        // added in 1.21
        public ResourceLocation getName() {
            return this.name;
        }

        // added in 1.21
        public void setName(ResourceLocation name) {
            this.name = name;
            this.uuid = generateSemiUniqueId(name);
        }

        @ApiStatus.Obsolete // unused since 1.21
        public UUID getUUID() {
            return uuid;
        }

        @ApiStatus.Obsolete // unused since 1.21
        public void setUUID(UUID uuid) {
            this.name = new ResourceLocation(uuid.toString());
            this.uuid = uuid;
        }

        public void setNameAndUUID(ResourceLocation name, UUID uuid) {
            this.name = name;
            this.uuid = uuid;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }

        public Operation getOperation() {
            return operation;
        }

        public void setOperation(Operation operation) {
            this.operation = operation;
        }
    }

    public static class Property {

        private Attribute attribute;
        private double value;
        private List<PropertyModifier> modifiers;
        private transient Double calculatedValue = null;

        @Deprecated
        public Property(String key, double value, List<PropertyModifier> modifiers) {
            this(Attributes.getByName(key), value, modifiers);
        }

        public Property(Attribute attribute, double value, List<PropertyModifier> modifiers) {
            this.attribute = attribute;
            this.value = value;
            this.modifiers = modifiers;
        }

        public double calcValue() {
            if (this.calculatedValue == null) {
                this.calculatedValue = this.calcValue0();
            }
            return this.calculatedValue;
        }

        public double calcValue0() {
            double base = this.getValue();
            for (PropertyModifier modifier : this.modifiers) {
                if (modifier.getOperation() == PropertyModifier.Operation.ADDITION) {
                    base += modifier.getAmount();
                }
            }
            double value = base;
            for (PropertyModifier modifier : this.modifiers) {
                if (modifier.getOperation() == PropertyModifier.Operation.MULTIPLY_BASE) {
                    value += base * modifier.getAmount();
                }
            }
            for (PropertyModifier modifier : this.modifiers) {
                if (modifier.getOperation() == PropertyModifier.Operation.MULTIPLY_TOTAL) {
                    value *= 1d + modifier.getAmount();
                }
            }
            return this.attribute.sanitizeValue(value);
        }

        public Attribute getAttribute() {
            return this.attribute;
        }

        public void setAttribute(Attribute attribute) {
            this.attribute = attribute;
        }

        @Deprecated
        public String getKey() {
            return this.getAttribute().getName().toString();
        }

        @Deprecated
        public void setKey(String key) {
            this.setAttribute(Attributes.getByName(key));
        }

        public double getValue() {
            return value;
        }

        public void setValue(double value) {
            this.value = value;
            this.setDirty();
        }

        public void addModifier(PropertyModifier modifier) {
            this.modifiers.add(modifier);
            this.setDirty();
        }

        public boolean removeModifier(ResourceLocation modifierId) {
            return this.removeModifierIf(modifier -> modifierId.equals(modifier.getName()));
        }

        @ApiStatus.Obsolete
        public boolean removeModifier(UUID modifierId) {
            return this.removeModifierIf(modifier -> modifierId.equals(modifier.getUUID()));
        }

        @ApiStatus.Obsolete
        public boolean removeModifier(ResourceLocation modifierId, UUID modifierUId) {
            return this.removeModifierIf(modifier -> modifierUId.equals(modifier.getUUID())
                    || modifierId.equals(modifier.getName()));
        }

        public boolean removeModifierIf(Predicate<PropertyModifier> predicate) {
            boolean ret = this.modifiers.removeIf(predicate);
            if (ret) this.setDirty();
            return ret;
        }

        public List<PropertyModifier> getModifiers() {
            return modifiers;
        }

        public void setModifiers(List<PropertyModifier> modifiers) {
            this.modifiers = modifiers;
            this.setDirty();
        }

        public void setDirty() {
            this.calculatedValue = null;
        }
    }
}
