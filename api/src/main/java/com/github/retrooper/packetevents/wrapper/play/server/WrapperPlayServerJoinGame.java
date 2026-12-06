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
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.nbt.NBTCompound;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.GameMode;
import com.github.retrooper.packetevents.protocol.world.Difficulty;
import com.github.retrooper.packetevents.protocol.world.Dimension;
import com.github.retrooper.packetevents.protocol.world.WorldBlockPosition;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionType;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionTypeRef;
import com.github.retrooper.packetevents.protocol.world.dimension.DimensionTypes;
import com.github.retrooper.packetevents.util.mappings.IRegistry;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerRespawn.FALLBACK_SEA_LEVEL;

/**
 * Mojang name: ClientboundLoginPacket
 */
public class WrapperPlayServerJoinGame extends PacketWrapper<WrapperPlayServerJoinGame> {

    private int entityID;
    private boolean hardcore;
    private GameMode gameMode;

    private @Nullable GameMode previousGameMode;

    private List<String> worldNames;
    private NBTCompound dimensionCodec;
    private DimensionTypeRef dimensionTypeRef;
    private Difficulty difficulty;
    private String worldName;
    private long hashedSeed;
    private int maxPlayers;
    private int viewDistance;
    private int simulationDistance;
    private boolean reducedDebugInfo;
    private boolean enableRespawnScreen;
    private boolean limitedCrafting;
    private boolean isDebug;
    private boolean isFlat;
    private WorldBlockPosition lastDeathPosition;
    private Integer portalCooldown;
    private int seaLevel;
    /**
     * @versions 26.2+
     */
    private boolean onlineMode;
    private boolean enforcesSecureChat;

    public WrapperPlayServerJoinGame(PacketSendEvent event) {
        super(event);
    }

    @Deprecated
    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, Dimension dimension,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimension.asDimensionTypeRef(),
                difficulty, worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo, enableRespawnScreen,
                isDebug, isFlat, lastDeathPosition, portalCooldown);
    }

    @Deprecated
    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, Dimension dimension,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimension.asDimensionTypeRef(), difficulty,
                worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo,
                enableRespawnScreen, limitedCrafting, isDebug, isFlat, lastDeathPosition,
                portalCooldown);
    }

    @Deprecated
    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, Dimension dimension,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown, boolean enforcesSecureChat
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec,
                dimension.asDimensionTypeRef(), difficulty, worldName, hashedSeed, maxPlayers, viewDistance,
                simulationDistance, reducedDebugInfo, enableRespawnScreen, limitedCrafting,
                isDebug, isFlat, lastDeathPosition, portalCooldown, enforcesSecureChat);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionType dimensionType,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, (DimensionTypeRef) null,
                difficulty, worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo, enableRespawnScreen,
                isDebug, isFlat, lastDeathPosition, portalCooldown);
        this.dimensionTypeRef = dimensionType.asRef(this);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionType dimensionType,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, (DimensionTypeRef) null, difficulty,
                worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo,
                enableRespawnScreen, limitedCrafting, isDebug, isFlat, lastDeathPosition,
                portalCooldown);
        this.dimensionTypeRef = dimensionType.asRef(this);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionType dimensionType,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown, boolean enforcesSecureChat
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimensionType,
                difficulty, worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo,
                enableRespawnScreen, limitedCrafting, isDebug, isFlat, lastDeathPosition,
                portalCooldown, FALLBACK_SEA_LEVEL, enforcesSecureChat);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionType dimensionType,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown, int seaLevel, boolean enforcesSecureChat
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, (DimensionTypeRef) null,
                difficulty, worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo,
                enableRespawnScreen, limitedCrafting, isDebug, isFlat, lastDeathPosition,
                portalCooldown, seaLevel, enforcesSecureChat);
        this.dimensionTypeRef = dimensionType.asRef(this);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionTypeRef dimensionTypeRef,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimensionTypeRef,
                difficulty, worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo, enableRespawnScreen,
                false, isDebug, isFlat, lastDeathPosition, portalCooldown);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionTypeRef dimensionTypeRef,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimensionTypeRef, difficulty,
                worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo,
                enableRespawnScreen, limitedCrafting, isDebug, isFlat, lastDeathPosition,
                portalCooldown, false);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionTypeRef dimensionTypeRef,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown, boolean enforcesSecureChat
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimensionTypeRef, difficulty,
                worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo,
                enableRespawnScreen, limitedCrafting, isDebug, isFlat, lastDeathPosition,
                portalCooldown, FALLBACK_SEA_LEVEL, enforcesSecureChat);
    }

    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionTypeRef dimensionTypeRef,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown, int seaLevel, boolean enforcesSecureChat
    ) {
        this(entityID, hardcore, gameMode, previousGameMode, worldNames, dimensionCodec, dimensionTypeRef,
                difficulty, worldName, hashedSeed, maxPlayers, viewDistance, simulationDistance, reducedDebugInfo, enableRespawnScreen,
                limitedCrafting, isDebug, isFlat, lastDeathPosition, portalCooldown, seaLevel, true, enforcesSecureChat);
    }

    /**
     * @versions 26.2+
     */
    public WrapperPlayServerJoinGame(
            int entityID, boolean hardcore, GameMode gameMode,
            @Nullable GameMode previousGameMode, List<String> worldNames,
            NBTCompound dimensionCodec, DimensionTypeRef dimensionTypeRef,
            Difficulty difficulty, String worldName, long hashedSeed,
            int maxPlayers, int viewDistance, int simulationDistance,
            boolean reducedDebugInfo, boolean enableRespawnScreen, boolean limitedCrafting,
            boolean isDebug, boolean isFlat, WorldBlockPosition lastDeathPosition,
            @Nullable Integer portalCooldown, int seaLevel, boolean onlineMode, boolean enforcesSecureChat
    ) {
        super(PacketType.Play.Server.JOIN_GAME);
        this.entityID = entityID;
        this.hardcore = hardcore;
        this.gameMode = gameMode;
        this.previousGameMode = previousGameMode;
        this.worldNames = worldNames;
        this.dimensionCodec = dimensionCodec;
        this.dimensionTypeRef = dimensionTypeRef;
        this.difficulty = difficulty;
        this.worldName = worldName;
        this.hashedSeed = hashedSeed;
        this.maxPlayers = maxPlayers;
        this.viewDistance = viewDistance;
        this.simulationDistance = simulationDistance;
        this.reducedDebugInfo = reducedDebugInfo;
        this.enableRespawnScreen = enableRespawnScreen;
        this.limitedCrafting = limitedCrafting;
        this.isDebug = isDebug;
        this.isFlat = isFlat;
        this.lastDeathPosition = lastDeathPosition;
        this.portalCooldown = portalCooldown;
        this.seaLevel = seaLevel;
        this.onlineMode = onlineMode;
        this.enforcesSecureChat = enforcesSecureChat;
    }

    @Override
    public void read() {
        entityID = readInt();
        hardcore = readBoolean();
        int worldCount = readVarInt();
        worldNames = new ArrayList<>(worldCount);
        for (int i = 0; i < worldCount; i++) {
            worldNames.add(readString());
        }
        this.maxPlayers = this.readVarInt();
        viewDistance = readVarInt();
        simulationDistance = readVarInt();
        reducedDebugInfo = readBoolean();
        enableRespawnScreen = readBoolean();
        limitedCrafting = readBoolean();
        this.dimensionTypeRef = DimensionTypeRef.read(this);
        worldName = readString();
        hashedSeed = readLong();
        gameMode = readGameMode();
        if (this.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_3)) {
            int modeId = this.readVarInt();
            this.previousGameMode = modeId == 0 ? null : GameMode.getById(modeId - 1);
        } else {
            this.previousGameMode = this.readGameMode();
        }
        isDebug = readBoolean();
        isFlat = readBoolean();
        lastDeathPosition = readOptional(PacketWrapper::readWorldBlockPosition);
        portalCooldown = readVarInt();
        this.seaLevel = this.readVarInt();
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_2)) {
            this.onlineMode = this.readBoolean();
        }
        this.enforcesSecureChat = this.readBoolean();
    }

    @Override
    public void write() {
        writeInt(entityID);
        writeBoolean(hardcore);
        writeVarInt(worldNames.size());
        for (String name : worldNames) {
            writeString(name);
        }
        this.writeVarInt(this.maxPlayers);
        writeVarInt(viewDistance);
        writeVarInt(simulationDistance);
        writeBoolean(reducedDebugInfo);
        writeBoolean(enableRespawnScreen);
        writeBoolean(limitedCrafting);
        DimensionTypeRef.write(this, this.dimensionTypeRef);
        writeString(worldName);
        writeLong(hashedSeed);
        writeGameMode(gameMode);
        if (this.getServerVersion().isNewerThanOrEquals(ServerVersion.V_26_3)) {
            this.writeVarInt(this.previousGameMode != null ? this.previousGameMode.getId() + 1 : 0);
        } else {
            this.writeGameMode(this.previousGameMode);
        }
        writeBoolean(isDebug);
        writeBoolean(isFlat);
        writeOptional(lastDeathPosition, PacketWrapper::writeWorldBlockPosition);
        int pCooldown = portalCooldown != null ? portalCooldown : 0;
        writeVarInt(pCooldown);
        this.writeVarInt(this.seaLevel);
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_2)) {
            this.writeBoolean(this.onlineMode);
        }
        writeBoolean(enforcesSecureChat);
    }

    @Override
    public void copy(WrapperPlayServerJoinGame wrapper) {
        entityID = wrapper.entityID;
        hardcore = wrapper.hardcore;
        gameMode = wrapper.gameMode;
        previousGameMode = wrapper.previousGameMode;
        worldNames = wrapper.worldNames;
        dimensionCodec = wrapper.dimensionCodec;
        dimensionTypeRef = wrapper.dimensionTypeRef;
        difficulty = wrapper.difficulty;
        worldName = wrapper.worldName;
        hashedSeed = wrapper.hashedSeed;
        maxPlayers = wrapper.maxPlayers;
        viewDistance = wrapper.viewDistance;
        simulationDistance = wrapper.simulationDistance;
        reducedDebugInfo = wrapper.reducedDebugInfo;
        enableRespawnScreen = wrapper.enableRespawnScreen;
        limitedCrafting = wrapper.limitedCrafting;
        isDebug = wrapper.isDebug;
        isFlat = wrapper.isFlat;
        lastDeathPosition = wrapper.lastDeathPosition;
        portalCooldown = wrapper.portalCooldown;
        seaLevel = wrapper.seaLevel;
        onlineMode = wrapper.onlineMode;
        enforcesSecureChat = wrapper.enforcesSecureChat;
    }

    public int getEntityId() {
        return entityID;
    }

    public void setEntityId(int entityID) {
        this.entityID = entityID;
    }

    public boolean isHardcore() {
        return hardcore;
    }

    public void setHardcore(boolean hardcore) {
        this.hardcore = hardcore;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }

    @Nullable
    public GameMode getPreviousGameMode() {
        return previousGameMode;
    }

    public void setPreviousGameMode(@Nullable GameMode previousGameMode) {
        this.previousGameMode = previousGameMode;
    }

    public List<String> getWorldNames() {
        return worldNames;
    }

    public void setWorldNames(List<String> worldNames) {
        this.worldNames = worldNames;
    }

    public NBTCompound getDimensionCodec() {
        return dimensionCodec;
    }

    public void setDimensionCodec(NBTCompound dimensionCodec) {
        this.dimensionCodec = dimensionCodec;
    }

    public DimensionTypeRef getDimensionTypeRef() {
        return this.dimensionTypeRef;
    }

    public void setDimensionTypeRef(DimensionTypeRef dimensionTypeRef) {
        this.dimensionTypeRef = dimensionTypeRef;
    }

    public DimensionType getDimensionType() {
        IRegistry<DimensionType> registry = this.replaceRegistry(DimensionTypes.getRegistry());
        return this.dimensionTypeRef.resolve(registry, this);
    }

    public void setDimensionType(DimensionType dimensionType) {
        this.dimensionTypeRef = dimensionType.asRef(this);
    }

    @Deprecated
    public Dimension getDimension() {
        return Dimension.fromDimensionTypeRef(this.dimensionTypeRef);
    }

    @Deprecated
    public void setDimension(Dimension dimension) {
        this.dimensionTypeRef = dimension.asDimensionTypeRef();
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public String getWorldName() {
        return worldName;
    }

    public void setWorldName(String worldName) {
        this.worldName = worldName;
    }

    public long getHashedSeed() {
        return hashedSeed;
    }

    public void setHashedSeed(long hashedSeed) {
        this.hashedSeed = hashedSeed;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public int getViewDistance() {
        return viewDistance;
    }

    public void setViewDistance(int viewDistance) {
        this.viewDistance = viewDistance;
    }

    public int getSimulationDistance() {
        return simulationDistance;
    }

    public void setSimulationDistance(int simulationDistance) {
        this.simulationDistance = simulationDistance;
    }

    public boolean isReducedDebugInfo() {
        return reducedDebugInfo;
    }

    public void setReducedDebugInfo(boolean reducedDebugInfo) {
        this.reducedDebugInfo = reducedDebugInfo;
    }

    public boolean isRespawnScreenEnabled() {
        return enableRespawnScreen;
    }

    public void setRespawnScreenEnabled(boolean enableRespawnScreen) {
        this.enableRespawnScreen = enableRespawnScreen;
    }

    public boolean isLimitedCrafting() {
        return this.limitedCrafting;
    }

    public void setLimitedCrafting(boolean limitedCrafting) {
        this.limitedCrafting = limitedCrafting;
    }

    public boolean isDebug() {
        return isDebug;
    }

    public void setDebug(boolean isDebug) {
        this.isDebug = isDebug;
    }

    public boolean isFlat() {
        return isFlat;
    }

    public void setFlat(boolean isFlat) {
        this.isFlat = isFlat;
    }

    public @Nullable WorldBlockPosition getLastDeathPosition() {
        return lastDeathPosition;
    }

    public void setLastDeathPosition(@Nullable WorldBlockPosition lastDeathPosition) {
        this.lastDeathPosition = lastDeathPosition;
    }

    public Optional<Integer> getPortalCooldown() {
        return Optional.ofNullable(portalCooldown);
    }

    public void setPortalCooldown(int portalCooldown) {
        this.portalCooldown = portalCooldown;
    }

    public int getSeaLevel() {
        return this.seaLevel;
    }

    public void setSeaLevel(int seaLevel) {
        this.seaLevel = seaLevel;
    }

    public boolean isOnlineMode() {
        return this.onlineMode;
    }

    public void setOnlineMode(boolean onlineMode) {
        this.onlineMode = onlineMode;
    }

    public boolean isEnforcesSecureChat() {
        return this.enforcesSecureChat;
    }

    public void setEnforcesSecureChat(boolean enforcesSecureChat) {
        this.enforcesSecureChat = enforcesSecureChat;
    }
}
