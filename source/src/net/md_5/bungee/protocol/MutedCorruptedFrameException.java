/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.handler.codec.CorruptedFrameException;

public class MutedCorruptedFrameException
extends CorruptedFrameException {
    public static final MutedCorruptedFrameException INSTANCE = new MutedCorruptedFrameException();
    private static final long serialVersionUID = 3918052232492988408L;

    public MutedCorruptedFrameException() {
    }

    public MutedCorruptedFrameException(String string) {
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

