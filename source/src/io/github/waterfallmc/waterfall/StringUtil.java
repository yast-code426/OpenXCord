/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall;

public class StringUtil {
    public static boolean isBlank(String string) {
        if (string.isEmpty()) {
            return true;
        }
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (Character.isWhitespace(string.charAt(i2))) continue;
            return false;
        }
        return true;
    }

    private StringUtil() {
    }
}

