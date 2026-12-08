/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.handler.codec.DecoderException;

public class FastDecoderException
extends DecoderException {
    public FastDecoderException(String string, Throwable throwable) {
        super(string, throwable);
    }

    public FastDecoderException(String string) {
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

