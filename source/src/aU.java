/*
 * Decompiled with CFR 0.152.
 */
import java.util.NavigableMap;
import java.util.TreeMap;

public class aU<V> {
    private final NavigableMap<Integer, V> a = new TreeMap<Integer, V>();

    public aU(V v2) {
        this.a.put(0, v2);
    }

    public void a(int n2, V v2) {
        this.a.put(n2, v2);
    }

    public V a(int n2) {
        return this.a.floorEntry(n2).getValue();
    }
}

