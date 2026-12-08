/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.utils;

import java.util.Arrays;
import java.util.Objects;

public class Hex {
    private static final char[] ENCODE_TABLE = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final byte[] DECODE_TABLE = new byte[128];

    public static byte[] decode(CharSequence charSequence) {
        byte[] byArray = new byte[charSequence.length() >> 1];
        Hex.decode(charSequence, 0, byArray, 0, byArray.length);
        return byArray;
    }

    public static void decode(final char[] cArray, final int n2, byte[] byArray, int n3, int n4) {
        Hex.decode(new CharSequence(){

            @Override
            public int length() {
                return cArray.length;
            }

            @Override
            public char charAt(int n22) {
                return cArray[n22];
            }

            @Override
            public CharSequence subSequence(int n22, int n3) {
                return this.toString().substring(n22, n3);
            }

            @Override
            public String toString() {
                return new String(cArray, n2, cArray.length);
            }
        });
    }

    public static void decode(CharSequence charSequence, int n2, byte[] byArray, int n3, int n4) {
        Objects.requireNonNull(charSequence, "Null chars");
        Objects.requireNonNull(byArray, "Null destination");
        int n5 = charSequence.length();
        if ((n5 & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters: " + n5);
        }
        if (n4 < n5 - n2 >> 1) {
            throw new IllegalArgumentException("Too many bytes to fill with " + n5 + " characters: " + n4);
        }
        if (n3 < 0 || n2 < 0 || n4 < 0 || n4 * 2 > n5 - n2 || n4 > byArray.length - n3) {
            throw new IndexOutOfBoundsException();
        }
        int n6 = n2;
        for (int i2 = 0; i2 < n4; ++i2) {
            char c2 = charSequence.charAt(n6++);
            char c3 = charSequence.charAt(n6++);
            byArray[i2 + n3] = (byte)(Hex.toDigit(c2) << 4 | Hex.toDigit(c3));
        }
    }

    public static String encodeString(byte[] byArray) {
        return new String(Hex.encode(byArray));
    }

    public static char[] encode(byte[] byArray) {
        char[] cArray = new char[byArray.length << 1];
        Hex.encode(cArray, 0, byArray, 0, byArray.length);
        return cArray;
    }

    public static void encode(char[] cArray, int n2, byte[] byArray, int n3, int n4) {
        Objects.requireNonNull(cArray, "Null chars");
        Objects.requireNonNull(byArray, "Null bytes");
        if (n3 < 0 || n2 < 0 || n4 < 0 || n4 * 2 > cArray.length - n2 || n4 > byArray.length - n3) {
            throw new IndexOutOfBoundsException();
        }
        if (n4 == 0) {
            return;
        }
        int n5 = n2;
        for (int i2 = 0; i2 < n4; ++i2) {
            byte by = byArray[i2 + n3];
            cArray[n5++] = Hex.fromDigit((byte)(by >> 4 & 0xF));
            cArray[n5++] = Hex.fromDigit((byte)(by & 0xF));
        }
    }

    public static byte toDigit(char c2) {
        byte by = c2 < DECODE_TABLE.length ? DECODE_TABLE[c2] : (byte)-1;
        if (by < 0) {
            throw new IllegalArgumentException("Invalid character " + c2);
        }
        return by;
    }

    private static char fromDigit(byte by) {
        assert ((by & 0xF) == by) : "Out of range " + by;
        return ENCODE_TABLE[by];
    }

    static {
        Arrays.fill(DECODE_TABLE, (byte)-1);
        for (int i2 = 0; i2 < ENCODE_TABLE.length; ++i2) {
            char c2 = ENCODE_TABLE[i2];
            Hex.DECODE_TABLE[c2] = (byte)i2;
            char c3 = Character.toUpperCase(c2);
            if (c3 == c2) continue;
            Hex.DECODE_TABLE[c3] = (byte)i2;
        }
    }
}

