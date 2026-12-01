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

package com.github.retrooper.packetevents.protocol.world.states.type;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.protocol.mapper.AbstractMappedEntity;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.util.NbtCodec;
import com.github.retrooper.packetevents.protocol.util.NbtCodecs;
import com.github.retrooper.packetevents.protocol.world.MaterialType;
import com.github.retrooper.packetevents.protocol.world.states.WrappedBlockState;
import com.github.retrooper.packetevents.util.mappings.TypesBuilderData;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class StateType {

    public static final NbtCodec<Mapped> MAPPED_CODEC = NbtCodecs.forRegistry(StateTypes.getRegistry());
    public static final NbtCodec<StateType> CODEC = MAPPED_CODEC.apply(Mapped::getStateType, StateType::getMapped);

    private final Mapped mapped;

    private final float blastResistance;
    private final float hardness;
    private final boolean isSolid;
    private final boolean isBlocking;
    private final boolean isAir;
    private final boolean requiresCorrectTool;
    private final boolean exceedsCube;
    private final MaterialType materialType;
    private final VersionedFloat @Nullable [] blastResistanceOverrides;
    private final VersionedFloat @Nullable [] hardnessOverrides;
    private final VersionedBoolean @Nullable [] requiresCorrectToolOverrides;

    @ApiStatus.Internal
    public StateType(
            TypesBuilderData typeData,
            float blastResistance, float hardness, boolean isSolid,
            boolean isBlocking, boolean isAir, boolean requiresCorrectTool,
            boolean isShapeExceedsCube, MaterialType materialType
    ) {
        this(
                typeData, blastResistance, hardness, isSolid, isBlocking, isAir,
                requiresCorrectTool, isShapeExceedsCube, materialType, null, null, null
        );
    }

    StateType(
            TypesBuilderData typeData,
            float blastResistance, float hardness, boolean isSolid,
            boolean isBlocking, boolean isAir, boolean requiresCorrectTool,
            boolean isShapeExceedsCube, MaterialType materialType,
            VersionedFloat @Nullable [] blastResistanceOverrides,
            VersionedFloat @Nullable [] hardnessOverrides,
            VersionedBoolean @Nullable [] requiresCorrectToolOverrides
    ) {
        this.mapped = new Mapped(typeData);
        this.blastResistance = blastResistance;
        this.hardness = hardness;
        this.isSolid = isSolid;
        this.isBlocking = isBlocking;
        this.isAir = isAir;
        this.requiresCorrectTool = requiresCorrectTool;
        this.exceedsCube = isShapeExceedsCube;
        this.materialType = materialType;
        this.blastResistanceOverrides = blastResistanceOverrides;
        this.hardnessOverrides = hardnessOverrides;
        this.requiresCorrectToolOverrides = requiresCorrectToolOverrides;
    }

    public Mapped getMapped() {
        return this.mapped;
    }

    public WrappedBlockState createBlockState() {
        return WrappedBlockState.getDefaultState(PacketEvents.getAPI().getServerManager().getVersion().toClientVersion(), this);
    }

    public WrappedBlockState createBlockState(ClientVersion version) {
        return WrappedBlockState.getDefaultState(version, this);
    }

    public String getName() {
        return this.mapped.getName().getKey();
    }

    /**
     * Returns this block's blast resistance for the latest supported Minecraft version.
     *
     * @see #getBlastResistance(ClientVersion)
     */
    public float getBlastResistance() {
        return blastResistance;
    }

    /**
     * Returns this block's blast resistance for the given client version.
     * Passing {@code null} or {@link ClientVersion#UNKNOWN} returns the value for the latest supported version.
     */
    public float getBlastResistance(@Nullable ClientVersion version) {
        return resolveFloat(version, blastResistanceOverrides, blastResistance);
    }

    /**
     * Returns this block's hardness (destroy time) for the latest supported Minecraft version.
     *
     * @see #getHardness(ClientVersion)
     */
    public float getHardness() {
        return hardness;
    }

    /**
     * Returns this block's hardness (destroy time) for the given client version.
     * Passing {@code null} or {@link ClientVersion#UNKNOWN} returns the value for the latest supported version.
     */
    public float getHardness(@Nullable ClientVersion version) {
        return resolveFloat(version, hardnessOverrides, hardness);
    }

    public boolean isSolid() {
        return isSolid;
    }

    public boolean isBlocking() {
        return isBlocking;
    }

    public boolean isAir() {
        return isAir;
    }

    /**
     * Returns whether this block requires the correct tool to drop items and mine at full speed
     * in the latest supported Minecraft version.
     *
     * @see #isRequiresCorrectTool(ClientVersion)
     */
    public boolean isRequiresCorrectTool() {
        return requiresCorrectTool;
    }

    /**
     * Returns whether this block requires the correct tool to drop items and mine at full speed
     * for the given client version.
     * Passing {@code null} or {@link ClientVersion#UNKNOWN} returns the value for the latest supported version.
     */
    public boolean isRequiresCorrectTool(@Nullable ClientVersion version) {
        return resolveBoolean(version, requiresCorrectToolOverrides, requiresCorrectTool);
    }

    private static float resolveFloat(
            @Nullable ClientVersion version,
            VersionedFloat @Nullable [] overrides,
            float fallback
    ) {
        if (overrides == null || version == null || version == ClientVersion.UNKNOWN) {
            return fallback;
        }
        for (VersionedFloat override : overrides) {
            if (version.isOlderThan(override.beforeVersion)) {
                return override.value;
            }
        }
        return fallback;
    }

    private static boolean resolveBoolean(
            @Nullable ClientVersion version,
            VersionedBoolean @Nullable [] overrides,
            boolean fallback
    ) {
        if (overrides == null || version == null || version == ClientVersion.UNKNOWN) {
            return fallback;
        }
        for (VersionedBoolean override : overrides) {
            if (version.isOlderThan(override.beforeVersion)) {
                return override.value;
            }
        }
        return fallback;
    }

    static ClientVersion requireThresholdVersion(ClientVersion beforeVersion) {
        Objects.requireNonNull(beforeVersion, "beforeVersion");
        if (!beforeVersion.isRelease()) {
            throw new IllegalArgumentException("Override threshold must be a supported release version, got: " + beforeVersion);
        }
        return beforeVersion;
    }

    static VersionedFloat @Nullable [] sortFloatOverrides(@Nullable List<VersionedFloat> overrides) {
        if (overrides == null || overrides.isEmpty()) {
            return null;
        }
        VersionedFloat[] sorted = overrides.toArray(new VersionedFloat[0]);
        Arrays.sort(sorted, Comparator.comparingInt(o -> o.beforeVersion.getProtocolVersion()));
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i - 1].beforeVersion.getProtocolVersion() == sorted[i].beforeVersion.getProtocolVersion()) {
                throw new IllegalArgumentException("Duplicate override threshold version: " + sorted[i].beforeVersion);
            }
        }
        return sorted;
    }

    static VersionedBoolean @Nullable [] sortBooleanOverrides(@Nullable List<VersionedBoolean> overrides) {
        if (overrides == null || overrides.isEmpty()) {
            return null;
        }
        VersionedBoolean[] sorted = overrides.toArray(new VersionedBoolean[0]);
        Arrays.sort(sorted, Comparator.comparingInt(o -> o.beforeVersion.getProtocolVersion()));
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i - 1].beforeVersion.getProtocolVersion() == sorted[i].beforeVersion.getProtocolVersion()) {
                throw new IllegalArgumentException("Duplicate override threshold version: " + sorted[i].beforeVersion);
            }
        }
        return sorted;
    }

    public boolean isReplaceable() {
        switch (getMaterialType()) {
            case AIR:
            case STRUCTURAL_AIR:
            case REPLACEABLE_PLANT:
            case REPLACEABLE_FIREPROOF_PLANT:
            case REPLACEABLE_WATER_PLANT:
            case WATER:
            case BUBBLE_COLUMN:
            case LAVA:
            case TOP_SNOW:
            case FIRE:
                return true;
            default:
                return false;
        }
    }

    public boolean exceedsCube() {
        return exceedsCube;
    }

    public MaterialType getMaterialType() {
        return materialType;
    }

    @Override
    public String toString() {
        return getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StateType stateType = (StateType) o;
        return Float.compare(blastResistance, stateType.blastResistance) == 0
                && Float.compare(hardness, stateType.hardness) == 0
                && isSolid == stateType.isSolid
                && isBlocking == stateType.isBlocking
                && isAir == stateType.isAir
                && requiresCorrectTool == stateType.requiresCorrectTool
                && exceedsCube == stateType.exceedsCube
                && Objects.equals(getName(), stateType.getName())
                && materialType == stateType.materialType
                && Arrays.equals(blastResistanceOverrides, stateType.blastResistanceOverrides)
                && Arrays.equals(hardnessOverrides, stateType.hardnessOverrides)
                && Arrays.equals(requiresCorrectToolOverrides, stateType.requiresCorrectToolOverrides);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(getName());
        result = 31 * result + Float.hashCode(blastResistance);
        result = 31 * result + Float.hashCode(hardness);
        result = 31 * result + Boolean.hashCode(isSolid);
        result = 31 * result + Boolean.hashCode(isBlocking);
        result = 31 * result + Boolean.hashCode(isAir);
        result = 31 * result + Boolean.hashCode(requiresCorrectTool);
        result = 31 * result + Boolean.hashCode(exceedsCube);
        result = 31 * result + Objects.hashCode(materialType);
        result = 31 * result + Arrays.hashCode(blastResistanceOverrides);
        result = 31 * result + Arrays.hashCode(hardnessOverrides);
        result = 31 * result + Arrays.hashCode(requiresCorrectToolOverrides);
        return result;
    }

    static final class VersionedFloat {
        final ClientVersion beforeVersion;
        final float value;

        VersionedFloat(ClientVersion beforeVersion, float value) {
            this.beforeVersion = requireThresholdVersion(beforeVersion);
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof VersionedFloat)) return false;
            VersionedFloat that = (VersionedFloat) o;
            return beforeVersion == that.beforeVersion && Float.compare(value, that.value) == 0;
        }

        @Override
        public int hashCode() {
            return 31 * beforeVersion.hashCode() + Float.hashCode(value);
        }
    }

    static final class VersionedBoolean {
        final ClientVersion beforeVersion;
        final boolean value;

        VersionedBoolean(ClientVersion beforeVersion, boolean value) {
            this.beforeVersion = requireThresholdVersion(beforeVersion);
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof VersionedBoolean)) return false;
            VersionedBoolean that = (VersionedBoolean) o;
            return beforeVersion == that.beforeVersion && value == that.value;
        }

        @Override
        public int hashCode() {
            return 31 * beforeVersion.hashCode() + Boolean.hashCode(value);
        }
    }

    public final class Mapped extends AbstractMappedEntity {

        @ApiStatus.Internal
        public Mapped(@Nullable TypesBuilderData data) {
            super(data);
        }

        public StateType getStateType() {
            return StateType.this;
        }
    }
}
