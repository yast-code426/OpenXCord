/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

public class BadPacketException
extends RuntimeException {
    private static final boolean PROCESS_TRACES = Boolean.getBoolean("waterfall.bad-packet-traces");

    public BadPacketException(String string) {
        super(string);
    }

    public BadPacketException(String string, Throwable throwable) {
        super(string, throwable);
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

