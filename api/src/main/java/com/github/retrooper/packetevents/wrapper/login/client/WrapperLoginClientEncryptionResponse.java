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

package com.github.retrooper.packetevents.wrapper.login.client;

import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.netty.buffer.ByteBufHelper;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.util.crypto.MinecraftEncryptionUtil;
import com.github.retrooper.packetevents.util.crypto.SaltSignature;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Optional;

public class WrapperLoginClientEncryptionResponse extends PacketWrapper<WrapperLoginClientEncryptionResponse> {

    /**
     * For 26.4 and newer: client public key bytes
     * Otherwise: encrypted shared secret
     */
    private byte[] keyBytes;
    /**
     * For 26.4 and newer: signature bytes
     * Otherwise: encrypted verification token
     */
    private byte[] signatureBytes;
    private SaltSignature saltSignature;

    public WrapperLoginClientEncryptionResponse(PacketReceiveEvent event) {
        super(event);
    }

    /**
     * @param keyBytes for 26.4+ client public key bytes, else encrypted shared secret
     * @param signatureBytes for 26.4+ signature bytes, else encrypted verification token
     */
    public WrapperLoginClientEncryptionResponse(ClientVersion clientVersion, byte[] keyBytes, byte[] signatureBytes) {
        super(PacketType.Login.Client.ENCRYPTION_RESPONSE.getId(), clientVersion);
        this.keyBytes = keyBytes;
        this.signatureBytes = signatureBytes;
    }

    @ApiStatus.Obsolete
    public WrapperLoginClientEncryptionResponse(ClientVersion clientVersion, SaltSignature saltSignature) {
        super(PacketType.Login.Client.ENCRYPTION_RESPONSE.getId(), clientVersion);
        this.saltSignature = saltSignature;
    }

    /**
     * @param keyBytes for 26.4+ client public key bytes, else encrypted shared secret
     * @param signatureBytes for 26.4+ signature bytes, else encrypted verification token
     */
    public WrapperLoginClientEncryptionResponse(byte[] keyBytes, byte[] signatureBytes) {
        super(PacketType.Login.Client.ENCRYPTION_RESPONSE.getId());
        this.keyBytes = keyBytes;
        this.signatureBytes = signatureBytes;
    }

    /**
     * @versions 26.4+
     */
    public WrapperLoginClientEncryptionResponse(PublicKey clientKey, byte[] signature) {
        this(clientKey.getEncoded(), signature);
    }

    @Override
    public void read() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_4)) {
            this.keyBytes = this.readByteArray(384);
            this.signatureBytes = this.readByteArrayOfSize(32);
            return;
        }
        this.keyBytes = this.readByteArray(ByteBufHelper.readableBytes(this.buffer));
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)
                && this.serverVersion.isOlderThanOrEquals(ServerVersion.V_1_19_2)
                && !this.readBoolean()) {
            this.saltSignature = this.readSaltSignature();
        } else {
            this.signatureBytes = this.readByteArray();
        }
    }

    @Override
    public void write() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_26_4)) {
            this.writeByteArray(this.keyBytes);
            this.writeByteArrayOfSize(this.signatureBytes);
            return;
        }
        this.writeByteArray(this.keyBytes);

        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19)
                && this.serverVersion.isOlderThanOrEquals(ServerVersion.V_1_19_2)) {
            this.writeBoolean(this.saltSignature == null);
            if (this.saltSignature != null) {
                this.writeSaltSignature(this.saltSignature);
            } else {
                this.writeByteArray(this.signatureBytes);
            }
        } else {
            this.writeByteArray(this.signatureBytes);
        }
    }

    @Override
    public void copy(WrapperLoginClientEncryptionResponse wrapper) {
        this.keyBytes = wrapper.keyBytes;
        this.signatureBytes = wrapper.signatureBytes;
        this.saltSignature = wrapper.saltSignature;
    }

    /**
     * @versions -26.3
     */
    public byte[] getEncryptedSharedSecret() {
        return this.keyBytes;
    }

    /**
     * @versions -26.3
     */
    public void setEncryptedSharedSecret(byte[] encryptedSharedSecret) {
        this.keyBytes = encryptedSharedSecret;
    }

    /**
     * @deprecated {@link MinecraftEncryptionUtil} is deprecated
     * @versions -26.3
     */
    @Deprecated
    public SecretKey getSecretKey(PrivateKey key) {
        byte[] data = getEncryptedSharedSecret();
        byte[] decryptedData = MinecraftEncryptionUtil.decrypt(key.getAlgorithm(), key, data);
        if (decryptedData != null) {
            return new SecretKeySpec(decryptedData, "AES");
        } else {
            return null;
        }
    }

    /**
     * @deprecated {@link MinecraftEncryptionUtil} is deprecated
     * @versions -26.3
     */
    @Deprecated
    public void setSharedKey(SecretKey key, PublicKey publicKey) {
        this.keyBytes = MinecraftEncryptionUtil.encrypt(publicKey.getAlgorithm(), publicKey, key.getEncoded());
    }

    /**
     * @versions -26.3
     */
    public Optional<byte[]> getEncryptedVerifyToken() {
        return Optional.ofNullable(this.signatureBytes);
    }

    /**
     * @versions -26.3
     */
    public void setEncryptedVerifyToken(byte[] encryptedVerifyToken) {
        this.signatureBytes = encryptedVerifyToken;
    }

    public Optional<SaltSignature> getSaltSignature() {
        return Optional.ofNullable(this.saltSignature);
    }

    public void setSaltSignature(@Nullable SaltSignature saltSignature) {
        this.saltSignature = saltSignature;
    }

    /**
     * @versions 26.4+
     */
    public byte[] getClientKeyBytes() {
        return this.keyBytes;
    }

    /**
     * @versions 26.4+
     */
    public void setClientKeyBytes(byte[] clientKeyBytes) {
        this.keyBytes = clientKeyBytes;
    }

    /**
     * @versions 26.4+
     */
    public byte[] getSignature() {
        return this.signatureBytes;
    }

    /**
     * @versions 26.4+
     */
    public void setSignature(byte[] signature) {
        this.signatureBytes = signature;
    }
}
