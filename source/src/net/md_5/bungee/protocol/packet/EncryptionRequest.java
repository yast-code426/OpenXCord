/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class EncryptionRequest
extends MultiVersionPacketV17 {
    private String serverId;
    private byte[] publicKey;
    private byte[] verifyToken;
    private boolean shouldAuthenticate;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.serverId = EncryptionRequest.readString(byteBuf);
        this.publicKey = EncryptionRequest.v17readArray(byteBuf);
        this.verifyToken = EncryptionRequest.v17readArray(byteBuf);
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        EncryptionRequest.writeString(this.serverId, byteBuf);
        EncryptionRequest.v17writeArray(this.publicKey, byteBuf, false);
        EncryptionRequest.v17writeArray(this.verifyToken, byteBuf, false);
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.serverId = EncryptionRequest.readString(byteBuf);
        this.publicKey = EncryptionRequest.readArray(byteBuf);
        this.verifyToken = EncryptionRequest.readArray(byteBuf);
        if (n2 >= 766) {
            this.shouldAuthenticate = byteBuf.readBoolean();
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        EncryptionRequest.writeString(this.serverId, byteBuf);
        EncryptionRequest.writeArray(this.publicKey, byteBuf);
        EncryptionRequest.writeArray(this.verifyToken, byteBuf);
        if (n2 >= 766) {
            byteBuf.writeBoolean(this.shouldAuthenticate);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getServerId() {
        return this.serverId;
    }

    public byte[] getPublicKey() {
        return this.publicKey;
    }

    public byte[] getVerifyToken() {
        return this.verifyToken;
    }

    public boolean isShouldAuthenticate() {
        return this.shouldAuthenticate;
    }

    public void setServerId(String string) {
        this.serverId = string;
    }

    public void setPublicKey(byte[] byArray) {
        this.publicKey = byArray;
    }

    public void setVerifyToken(byte[] byArray) {
        this.verifyToken = byArray;
    }

    public void setShouldAuthenticate(boolean bl) {
        this.shouldAuthenticate = bl;
    }

    @Override
    public String toString() {
        return "EncryptionRequest(serverId=" + this.getServerId() + ", publicKey=" + Arrays.toString(this.getPublicKey()) + ", verifyToken=" + Arrays.toString(this.getVerifyToken()) + ", shouldAuthenticate=" + this.isShouldAuthenticate() + ")";
    }

    public EncryptionRequest() {
    }

    public EncryptionRequest(String string, byte[] byArray, byte[] byArray2, boolean bl) {
        this.serverId = string;
        this.publicKey = byArray;
        this.verifyToken = byArray2;
        this.shouldAuthenticate = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EncryptionRequest)) {
            return false;
        }
        EncryptionRequest encryptionRequest = (EncryptionRequest)object;
        if (!encryptionRequest.canEqual(this)) {
            return false;
        }
        if (this.isShouldAuthenticate() != encryptionRequest.isShouldAuthenticate()) {
            return false;
        }
        String string = this.getServerId();
        String string2 = encryptionRequest.getServerId();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        if (!Arrays.equals(this.getPublicKey(), encryptionRequest.getPublicKey())) {
            return false;
        }
        return Arrays.equals(this.getVerifyToken(), encryptionRequest.getVerifyToken());
    }

    protected boolean canEqual(Object object) {
        return object instanceof EncryptionRequest;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isShouldAuthenticate() ? 79 : 97);
        String string = this.getServerId();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getPublicKey());
        n3 = n3 * 59 + Arrays.hashCode(this.getVerifyToken());
        return n3;
    }
}

