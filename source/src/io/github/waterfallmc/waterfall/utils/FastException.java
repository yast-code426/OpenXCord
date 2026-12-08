/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.utils;

public class FastException
extends RuntimeException {
    public FastException(String string) {
        super(string);
    }

    @Override
    public synchronized Throwable initCause(Throwable throwable) {
        return this;
    }

    @Override
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}

