/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.zlib;

import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import net.md_5.bungee.jni.zlib.BungeeZlib;

public class JavaZlib
implements BungeeZlib {
    private final byte[] buffer = new byte[8192];
    private Deflater deflater;
    private Inflater inflater;

    @Override
    public void init(boolean bl, int n2) {
        this.free();
        this.deflater = new Deflater(n2);
        this.inflater = new Inflater();
    }

    @Override
    public void free() {
        if (this.deflater != null) {
            this.deflater.end();
        }
        if (this.inflater != null) {
            this.inflater.end();
        }
    }

    @Override
    public boolean requiresDirectMemory() {
        return false;
    }

    @Override
    public void inflate(ByteBuf byteBuf, ByteBuf byteBuf2, int n2) throws DataFormatException {
        byte[] byArray = new byte[byteBuf.readableBytes()];
        byteBuf.readBytes(byArray);
        this.inflater.setInput(byArray);
        while (!this.inflater.finished() && this.inflater.getTotalIn() < byArray.length) {
            int n3 = this.inflater.inflate(this.buffer);
            byteBuf2.writeBytes(this.buffer, 0, n3);
        }
        this.inflater.reset();
    }

    @Override
    public void deflate(ByteBuf byteBuf, ByteBuf byteBuf2) throws DataFormatException {
        byte[] byArray = new byte[byteBuf.readableBytes()];
        byteBuf.readBytes(byArray);
        this.deflater.setInput(byArray);
        this.deflater.finish();
        while (!this.deflater.finished()) {
            int n2 = this.deflater.deflate(this.buffer);
            byteBuf2.writeBytes(this.buffer, 0, n2);
        }
        this.deflater.reset();
    }
}

