/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.util;

public class QuietException
extends RuntimeException {
    public QuietException(String string) {
        super(string);
    }

    @Override
    public Throwable initCause(Throwable throwable) {
        return this;
    }

    @Override
    public Throwable fillInStackTrace() {
        return this;
    }
}

