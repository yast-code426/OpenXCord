/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.zlib;

import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;

public interface BungeeZlib {
    public boolean requiresDirectMemory();

    public void init(boolean var1, int var2);

    public void free();

    public void inflate(ByteBuf var1, ByteBuf var2, int var3) throws DataFormatException;

    public void deflate(ByteBuf var1, ByteBuf var2) throws DataFormatException;
}

