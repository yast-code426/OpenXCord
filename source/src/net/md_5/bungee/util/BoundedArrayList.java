/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.util;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;

public class BoundedArrayList<E>
extends ArrayList<E> {
    private final int maxSize;

    public BoundedArrayList(int n2) {
        this.maxSize = n2;
    }

    private void checkSize(int n2) {
        Preconditions.checkState(this.size() + n2 <= this.maxSize, "Adding %s elements would exceed capacity of %s", n2, this.maxSize);
    }

    @Override
    public boolean add(E e2) {
        this.checkSize(1);
        return super.add(e2);
    }

    @Override
    public void add(int n2, E e2) {
        this.checkSize(1);
        super.add(n2, e2);
    }

    @Override
    public boolean addAll(Collection<? extends E> collection) {
        this.checkSize(collection.size());
        return super.addAll(collection);
    }

    @Override
    public boolean addAll(int n2, Collection<? extends E> collection) {
        this.checkSize(collection.size());
        return super.addAll(n2, collection);
    }
}

