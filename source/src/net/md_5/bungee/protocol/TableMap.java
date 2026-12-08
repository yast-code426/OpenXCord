/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class TableMap<T> {
    private T[] table;
    private T firstElement = null;
    private int firstReadableIndex = Integer.MAX_VALUE;

    public TableMap(int n2, Class<T> clazz) {
        this.table = (Object[])Array.newInstance(clazz, n2);
    }

    public void put(int n2, T t2) {
        Preconditions.checkArgument(n2 >= 0, n2 + " is below minimum range of 0");
        Preconditions.checkArgument(n2 < 35000, n2 + " is too large, consider using a hashmap instead");
        if (n2 + 1 > this.table.length) {
            this.grow(n2 + 1);
        }
        if (t2 != null && n2 < this.firstReadableIndex) {
            this.firstElement = t2;
            this.firstReadableIndex = n2;
        }
        this.table[n2] = t2;
    }

    public T getFirstElement() {
        return this.firstElement;
    }

    public boolean contains(int n2) {
        return n2 >= 0 && n2 < this.table.length && this.table[n2] != null;
    }

    public T get(int n2) {
        return n2 >= 0 && n2 < this.table.length ? (T)this.table[n2] : null;
    }

    public Collection<T> toCollection() {
        ArrayList<T> arrayList = new ArrayList<T>();
        for (T t2 : this.table) {
            if (t2 == null) continue;
            arrayList.add(t2);
        }
        return arrayList;
    }

    private void grow(int n2) {
        this.table = Arrays.copyOf(this.table, n2);
    }
}

