/*
 * Decompiled with CFR 0.152.
 */
public final class aS {
    public static boolean a(char c2) {
        return c2 != '\u00a7' && c2 >= ' ' && c2 != '\u007f';
    }

    private static boolean a(char c2, boolean bl) {
        if (bl) {
            return c2 >= 'a' && c2 <= 'z' || c2 >= '0' && c2 <= '9' || c2 >= 'A' && c2 <= 'Z' || c2 == '_' || c2 == '.' || c2 == '-';
        }
        return aS.a(c2) && c2 != ' ';
    }

    public static boolean a(String string, boolean bl) {
        if (string.isEmpty() || string.length() > 24) {
            return false;
        }
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (aS.a(string.charAt(i2), bl)) continue;
            return false;
        }
        return true;
    }
}

