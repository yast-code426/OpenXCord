/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import java.util.Arrays;

public class PlayerPublicKey {
    private final long expiry;
    private final byte[] key;
    private final byte[] signature;

    public PlayerPublicKey(long l2, byte[] byArray, byte[] byArray2) {
        this.expiry = l2;
        this.key = byArray;
        this.signature = byArray2;
    }

    public long getExpiry() {
        return this.expiry;
    }

    public byte[] getKey() {
        return this.key;
    }

    public byte[] getSignature() {
        return this.signature;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerPublicKey)) {
            return false;
        }
        PlayerPublicKey playerPublicKey = (PlayerPublicKey)object;
        if (!playerPublicKey.canEqual(this)) {
            return false;
        }
        if (this.getExpiry() != playerPublicKey.getExpiry()) {
            return false;
        }
        if (!Arrays.equals(this.getKey(), playerPublicKey.getKey())) {
            return false;
        }
        return Arrays.equals(this.getSignature(), playerPublicKey.getSignature());
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerPublicKey;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getExpiry();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        n3 = n3 * 59 + Arrays.hashCode(this.getKey());
        n3 = n3 * 59 + Arrays.hashCode(this.getSignature());
        return n3;
    }

    public String toString() {
        return "PlayerPublicKey(expiry=" + this.getExpiry() + ", key=" + Arrays.toString(this.getKey()) + ", signature=" + Arrays.toString(this.getSignature()) + ")";
    }
}

