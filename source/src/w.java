/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class w {
    private static final Map<String, String> a = new ConcurrentHashMap<String, String>();

    public static String a(String string) {
        String string2 = a.get(string);
        if (string2 != null) {
            return string2;
        }
        a.put(string, string);
        return string;
    }
}

