/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

public class OverflowPacketException
extends RuntimeException {
    public OverflowPacketException(String string) {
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

