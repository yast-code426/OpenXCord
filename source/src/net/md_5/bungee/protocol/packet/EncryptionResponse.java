/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class EncryptionResponse
extends MultiVersionPacketV17 {
    private byte[] sharedSecret;
    private byte[] verifyToken;
    private EncryptionData encryptionData;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.sharedSecret = EncryptionResponse.v17readArray(byteBuf);
        this.verifyToken = EncryptionResponse.v17readArray(byteBuf);
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.sharedSecret = EncryptionResponse.readArray(byteBuf, 128);
        if (n2 < 759 || n2 >= 761 || byteBuf.readBoolean()) {
            this.verifyToken = EncryptionResponse.readArray(byteBuf, 128);
        } else {
            this.encryptionData = new EncryptionData(byteBuf.readLong(), EncryptionResponse.readArray(byteBuf));
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        EncryptionResponse.v17writeArray(this.sharedSecret, byteBuf, false);
        EncryptionResponse.v17writeArray(this.verifyToken, byteBuf, false);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        EncryptionResponse.writeArray(this.sharedSecret, byteBuf);
        if (this.verifyToken != null) {
            if (n2 >= 759 && n2 <= 761) {
                byteBuf.writeBoolean(true);
            }
            EncryptionResponse.writeArray(this.verifyToken, byteBuf);
        } else {
            byteBuf.writeLong(this.encryptionData.getSalt());
            EncryptionResponse.writeArray(this.encryptionData.getSignature(), byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public int expectedMaxLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 759) {
            return 900000;
        }
        return 500;
    }

    public byte[] getSharedSecret() {
        return this.sharedSecret;
    }

    public byte[] getVerifyToken() {
        return this.verifyToken;
    }

    public EncryptionData getEncryptionData() {
        return this.encryptionData;
    }

    public void setSharedSecret(byte[] byArray) {
        this.sharedSecret = byArray;
    }

    public void setVerifyToken(byte[] byArray) {
        this.verifyToken = byArray;
    }

    public void setEncryptionData(EncryptionData encryptionData) {
        this.encryptionData = encryptionData;
    }

    @Override
    public String toString() {
        return "EncryptionResponse(sharedSecret=" + Arrays.toString(this.getSharedSecret()) + ", verifyToken=" + Arrays.toString(this.getVerifyToken()) + ", encryptionData=" + this.getEncryptionData() + ")";
    }

    public EncryptionResponse() {
    }

    public EncryptionResponse(byte[] byArray, byte[] byArray2, EncryptionData encryptionData) {
        this.sharedSecret = byArray;
        this.verifyToken = byArray2;
        this.encryptionData = encryptionData;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EncryptionResponse)) {
            return false;
        }
        EncryptionResponse encryptionResponse = (EncryptionResponse)object;
        if (!encryptionResponse.canEqual(this)) {
            return false;
        }
        if (!Arrays.equals(this.getSharedSecret(), encryptionResponse.getSharedSecret())) {
            return false;
        }
        if (!Arrays.equals(this.getVerifyToken(), encryptionResponse.getVerifyToken())) {
            return false;
        }
        EncryptionData encryptionData = this.getEncryptionData();
        EncryptionData encryptionData2 = encryptionResponse.getEncryptionData();
        return !(encryptionData == null ? encryptionData2 != null : !((Object)encryptionData).equals(encryptionData2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof EncryptionResponse;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + Arrays.hashCode(this.getSharedSecret());
        n3 = n3 * 59 + Arrays.hashCode(this.getVerifyToken());
        EncryptionData encryptionData = this.getEncryptionData();
        n3 = n3 * 59 + (encryptionData == null ? 43 : ((Object)encryptionData).hashCode());
        return n3;
    }

    public static class EncryptionData {
        private final long salt;
        private final byte[] signature;

        public EncryptionData(long l2, byte[] byArray) {
            this.salt = l2;
            this.signature = byArray;
        }

        public long getSalt() {
            return this.salt;
        }

        public byte[] getSignature() {
            return this.signature;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof EncryptionData)) {
                return false;
            }
            EncryptionData encryptionData = (EncryptionData)object;
            if (!encryptionData.canEqual(this)) {
                return false;
            }
            if (this.getSalt() != encryptionData.getSalt()) {
                return false;
            }
            return Arrays.equals(this.getSignature(), encryptionData.getSignature());
        }

        protected boolean canEqual(Object object) {
            return object instanceof EncryptionData;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            long l2 = this.getSalt();
            n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
            n3 = n3 * 59 + Arrays.hashCode(this.getSignature());
            return n3;
        }

        public String toString() {
            return "EncryptionResponse.EncryptionData(salt=" + this.getSalt() + ", signature=" + Arrays.toString(this.getSignature()) + ")";
        }
    }
}

