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

package com.github.retrooper.packetevents.wrapper.login.server;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.util.crypto.MinecraftEncryptionUtil;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.login.client.WrapperLoginClientEncryptionResponse;

import java.security.PublicKey;

/**
 * Mojang name: ClientboundKeyPacket (26.4+), ClientboundHelloPacket (-26.3)
 *
 * This packet is sent by the server to the client if the server is in online mode.
 * If the server is in offline mode, this packet won't be sent,
 * encryption won't be enabled and no authentication will be performed.
 *
 * @see WrapperLoginClientEncryptionResponse
 */
public class WrapperLoginServerEncryptionRequest extends PacketWrapper<WrapperLoginServerEncryptionRequest> {

    private String serverID;
    private byte[] publicKeyBytes;
    /**
     * @versions -26.3
     */
    private byte[] verifyToken;
    private boolean shouldAuthenticate;
    /**
     * @versions 26.4+
     */
    private long salt;

    public WrapperLoginServerEncryptionRequest(PacketSendEvent event) {
        super(event);
    }

    public WrapperLoginServerEncryptionRequest(String serverID, PublicKey publicKey, byte[] verifyToken) {
        this(serverID, publicKey.getEncoded(), verifyToken);
    }

    public WrapperLoginServerEncryptionRequest(String serverID, PublicKey publicKey, byte[] verifyToken, boolean shouldAuthenticate) {
        this(serverID, publicKey.getEncoded(), verifyToken, shouldAuthenticate);
    }

    public WrapperLoginServerEncryptionRequest(String serverID, byte[] publicKeyBytes, byte[] verifyToken) {
        this(serverID, publicKeyBytes, verifyToken, true);
    }

    public WrapperLoginServerEncryptionRequest(String serverID, byte[] publicKeyBytes, byte[] verifyToken, boolean shouldAuthenticate) {
        super(PacketType.Login.Server.ENCRYPTION_REQUEST);
        this.serverID = serverID;
        this.publicKeyBytes = publicKeyBytes;
        this.verifyToken = verifyToken;
        this.shouldAuthenticate = shouldAuthenticate;
    }

    /**
     * @versions 26.4+
     */
    public WrapperLoginServerEncryptionRequest(long salt, String serverID, PublicKey publicKey, boolean shouldAuthenticate) {
        this(salt, serverID, publicKey.getEncoded(), shouldAuthenticate);
    }

    /**
     * @versions 26.4+
     */
    public WrapperLoginServerEncryptionRequest(long salt, String serverID, byte[] publicKeyBytes, boolean shouldAuthenticate) {
        this(serverID, publicKeyBytes, new byte[0], shouldAuthenticate);
        this.salt = salt;
    }

    @Override
    public void read() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_4)) {
            this.salt = readLong();
            this.serverID = readString(20);
            this.publicKeyBytes = readByteArray(384);
            this.verifyToken = new byte[0];
            this.shouldAuthenticate = readBoolean();
            return;
        }
        this.serverID = readString(20);
        this.publicKeyBytes = readByteArray(512);
        this.verifyToken = readByteArray(ByteBufHelper.readableBytes(buffer));
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_5)) {
            this.shouldAuthenticate = readBoolean();
        }
    }

    @Override
    public void write() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_4)) {
            writeLong(this.salt);
            writeString(this.serverID, 20);
            writeByteArray(this.publicKeyBytes);
            writeBoolean(this.shouldAuthenticate);
            return;
        }
        writeString(this.serverID, 20);
        writeByteArray(this.publicKeyBytes);
        writeByteArray(this.verifyToken);
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_5)) {
            writeBoolean(this.shouldAuthenticate);
        }
    }

    @Override
    public void copy(WrapperLoginServerEncryptionRequest wrapper) {
        this.serverID = wrapper.serverID;
        this.publicKeyBytes = wrapper.publicKeyBytes;
        this.verifyToken = wrapper.verifyToken;
        this.shouldAuthenticate = wrapper.shouldAuthenticate;
        this.salt = wrapper.salt;
    }

    /**
     * This is an empty string on the vanilla client. (1.7.10 and above)
     *
     * @return Server ID
     */
    public String getServerId() {
        return serverID;
    }

    public void setServerId(String serverID) {
        this.serverID = serverID;
    }

    public byte[] getPublicKeyBytes() {
        return publicKeyBytes;
    }

    public void setPublicKeyBytes(byte[] publicKeyBytes) {
        this.publicKeyBytes = publicKeyBytes;
    }

    /**
     * The public key is in DER encoding format.
     * More technically, it is in ASN.1 format.
     * The public key will be encrypted by the client and
     * sent to the server via the {@link WrapperLoginClientEncryptionResponse} packet.
     *
     * @return Public key
     * @deprecated {@link MinecraftEncryptionUtil} is deprecated
     * @versions -26.3
     */
    @Deprecated
    public PublicKey getPublicKey() {
        return MinecraftEncryptionUtil.publicKey(publicKeyBytes);
    }

    public void setPublicKey(PublicKey publicKey) {
        this.publicKeyBytes = publicKey.getEncoded();
    }

    /**
     * The verify token will be encrypted by the client and
     * sent to the server via the {@link WrapperLoginClientEncryptionResponse} packet.
     *
     * @return Verify token
     */
    public byte[] getVerifyToken() {
        return verifyToken;
    }

    public void setVerifyToken(byte[] verifyToken) {
        this.verifyToken = verifyToken;
    }

    public boolean isShouldAuthenticate() {
        return this.shouldAuthenticate;
    }

    public void setShouldAuthenticate(boolean shouldAuthenticate) {
        this.shouldAuthenticate = shouldAuthenticate;
    }

    /**
     * @versions 26.4+
     */
    public long getSalt() {
        return this.salt;
    }

    /**
     * @versions 26.4+
     */
    public void setSalt(long salt) {
        this.salt = salt;
    }
}
