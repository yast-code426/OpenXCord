/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.utils;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Longs;
import io.github.waterfallmc.waterfall.utils.Hex;
import java.util.UUID;

public class UUIDUtils {
    private UUIDUtils() {
    }

    public static String undash(String string) {
        return new StringBuilder(32).append(string, 0, 8).append(string, 9, 13).append(string, 14, 18).append(string, 19, 23).append(string, 24, 36).toString();
    }

    public static String toMojangString(UUID uUID) {
        Preconditions.checkNotNull(uUID, "Null id");
        return Hex.encodeString(UUIDUtils.toBytes(uUID));
    }

    public static UUID fromString(String string) {
        Preconditions.checkNotNull(string, "Null string");
        if (string.length() == 36) {
            string = UUIDUtils.undash(string);
        } else if (string.length() != 32) {
            throw new IllegalArgumentException("Invalid UUID: " + string);
        }
        return UUIDUtils.fromMojangString0(string);
    }

    public static UUID fromMojangString(String string) {
        Preconditions.checkNotNull(string, "Null string");
        if (string.length() != 32) {
            throw new IllegalArgumentException("UUID not in mojang format: " + string);
        }
        return UUIDUtils.fromMojangString0(string);
    }

    private static UUID fromMojangString0(String string) {
        assert (string != null) : "Null string";
        assert (string.length() == 32) : "invalid length: " + string;
        try {
            return UUIDUtils.fromBytes(Hex.decode(string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IllegalArgumentException("Invalid UUID: " + string);
        }
    }

    public static byte[] toBytes(UUID uUID) {
        Preconditions.checkNotNull(uUID, "Null id");
        byte[] byArray = new byte[16];
        long l2 = uUID.getLeastSignificantBits();
        for (int i2 = 15; i2 >= 8; --i2) {
            byArray[i2] = (byte)(l2 & 0xFFL);
            l2 >>= 8;
        }
        long l3 = uUID.getMostSignificantBits();
        for (int i3 = 7; i3 >= 0; --i3) {
            byArray[i3] = (byte)(l3 & 0xFFL);
            l3 >>= 8;
        }
        return byArray;
    }

    public static UUID fromBytes(byte[] byArray) {
        Preconditions.checkNotNull(byArray, "Null bytes");
        if (byArray.length != 16) {
            throw new IllegalArgumentException("Invalid length: " + byArray.length);
        }
        long l2 = Longs.fromBytes(byArray[0], byArray[1], byArray[2], byArray[3], byArray[4], byArray[5], byArray[6], byArray[7]);
        long l3 = Longs.fromBytes(byArray[8], byArray[9], byArray[10], byArray[11], byArray[12], byArray[13], byArray[14], byArray[15]);
        return new UUID(l2, l3);
    }
}

