/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api;

import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

public class Stopwatch<K> {
    private Map<K, Long> startTimeMap = new ConcurrentHashMap<K, Long>();
    private Map<K, Long> endTimeMap = new ConcurrentHashMap<K, Long>();

    public void start(K k2) {
        this.startTimeMap.put(k2, System.nanoTime());
    }

    public void stop(K k2) {
        this.endTimeMap.put(k2, System.nanoTime());
    }

    public SortedSet<Map.Entry<K, Double>> getDeltas() {
        HashMap<K, Double> hashMap = new HashMap<K, Double>();
        for (Map.Entry<K, Long> entry3 : this.startTimeMap.entrySet()) {
            Long l2 = this.endTimeMap.get(entry3.getKey());
            if (l2 == null) continue;
            hashMap.put(entry3.getKey(), (double)(l2 - entry3.getValue()) / 1000000.0);
        }
        TreeSet treeSet = new TreeSet((entry, entry2) -> Double.compare((Double)entry2.getValue(), (Double)entry.getValue()));
        treeSet.addAll(hashMap.entrySet());
        return treeSet;
    }
}

