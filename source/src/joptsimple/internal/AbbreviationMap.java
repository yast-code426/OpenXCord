/*
 * Decompiled with CFR 0.152.
 */
package joptsimple.internal;

import java.util.Map;
import java.util.TreeMap;
import joptsimple.internal.OptionNameMap;

public class AbbreviationMap<V>
implements OptionNameMap<V> {
    private final Map<Character, AbbreviationMap<V>> children = new TreeMap<Character, AbbreviationMap<V>>();
    private String key;
    private V value;
    private int keysBeyond;

    @Override
    public boolean contains(String string) {
        return this.get(string) != null;
    }

    @Override
    public V get(String string) {
        char[] cArray = AbbreviationMap.charsOf(string);
        AbbreviationMap<V> abbreviationMap = this;
        for (char c2 : cArray) {
            abbreviationMap = abbreviationMap.children.get(Character.valueOf(c2));
            if (abbreviationMap != null) continue;
            return null;
        }
        return abbreviationMap.value;
    }

    @Override
    public void put(String string, V v2) {
        if (v2 == null) {
            throw new NullPointerException();
        }
        if (string.length() == 0) {
            throw new IllegalArgumentException();
        }
        char[] cArray = AbbreviationMap.charsOf(string);
        this.add(cArray, v2, 0, cArray.length);
    }

    @Override
    public void putAll(Iterable<String> iterable, V v2) {
        for (String string : iterable) {
            this.put(string, v2);
        }
    }

    private boolean add(char[] cArray, V v2, int n2, int n3) {
        boolean bl;
        if (n2 == n3) {
            this.value = v2;
            boolean bl2 = this.key != null;
            this.key = new String(cArray);
            return !bl2;
        }
        char c2 = cArray[n2];
        AbbreviationMap<V> abbreviationMap = this.children.get(Character.valueOf(c2));
        if (abbreviationMap == null) {
            abbreviationMap = new AbbreviationMap<V>();
            this.children.put(Character.valueOf(c2), abbreviationMap);
        }
        if (bl = super.add(cArray, v2, n2 + 1, n3)) {
            ++this.keysBeyond;
        }
        if (this.key == null) {
            this.value = this.keysBeyond > 1 ? null : v2;
        }
        return bl;
    }

    @Override
    public void remove(String string) {
        if (string.length() == 0) {
            throw new IllegalArgumentException();
        }
        char[] cArray = AbbreviationMap.charsOf(string);
        this.remove(cArray, 0, cArray.length);
    }

    private boolean remove(char[] cArray, int n2, int n3) {
        if (n2 == n3) {
            return this.removeAtEndOfKey();
        }
        char c2 = cArray[n2];
        AbbreviationMap<V> abbreviationMap = this.children.get(Character.valueOf(c2));
        if (abbreviationMap == null || !super.remove(cArray, n2 + 1, n3)) {
            return false;
        }
        --this.keysBeyond;
        if (abbreviationMap.keysBeyond == 0) {
            this.children.remove(Character.valueOf(c2));
        }
        if (this.keysBeyond == 1 && this.key == null) {
            this.setValueToThatOfOnlyChild();
        }
        return true;
    }

    private void setValueToThatOfOnlyChild() {
        Map.Entry<Character, AbbreviationMap<V>> entry = this.children.entrySet().iterator().next();
        AbbreviationMap<V> abbreviationMap = entry.getValue();
        this.value = abbreviationMap.value;
    }

    private boolean removeAtEndOfKey() {
        if (this.key == null) {
            return false;
        }
        this.key = null;
        if (this.keysBeyond == 1) {
            this.setValueToThatOfOnlyChild();
        } else {
            this.value = null;
        }
        return true;
    }

    @Override
    public Map<String, V> toJavaUtilMap() {
        TreeMap treeMap = new TreeMap();
        this.addToMappings(treeMap);
        return treeMap;
    }

    private void addToMappings(Map<String, V> map) {
        if (this.key != null) {
            map.put(this.key, this.value);
        }
        for (AbbreviationMap<V> abbreviationMap : this.children.values()) {
            super.addToMappings(map);
        }
    }

    private static char[] charsOf(String string) {
        char[] cArray = new char[string.length()];
        string.getChars(0, string.length(), cArray, 0);
        return cArray;
    }
}

