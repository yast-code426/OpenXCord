/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.zlib;

import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;
import me.minebuilders.natives.compression.LibNativeDeflate;
import me.minebuilders.natives.compression.LibNativeInflate;
import net.md_5.bungee.jni.zlib.BungeeZlib;

public class XCordNativeZLib
implements BungeeZlib {
    private final LibNativeInflate inflate = new LibNativeInflate();
    private final LibNativeDeflate deflate = new LibNativeDeflate();
    private long inflateCtx;
    private long deflateCtx;

    @Override
    public boolean requiresDirectMemory() {
        return true;
    }

    @Override
    public void init(boolean bl, int n2) {
        this.inflateCtx = this.inflate.init();
        this.deflateCtx = this.deflate.init(n2);
    }

    @Override
    public void free() {
        if (this.inflateCtx != 0L) {
            this.inflate.free(this.inflateCtx);
            this.deflate.free(this.deflateCtx);
            this.inflateCtx = 0L;
        }
    }

    @Override
    public void inflate(ByteBuf byteBuf, ByteBuf byteBuf2, int n2) throws DataFormatException {
        byteBuf.memoryAddress();
        byteBuf2.memoryAddress();
        byteBuf2.ensureWritable(n2);
        this.inflate.run(this.inflateCtx, byteBuf.memoryAddress() + (long)byteBuf.readerIndex(), byteBuf.readableBytes(), byteBuf2.memoryAddress() + (long)byteBuf2.writerIndex(), n2);
        byteBuf2.writerIndex(byteBuf2.writerIndex() + n2);
    }

    @Override
    public void deflate(ByteBuf byteBuf, ByteBuf byteBuf2) throws DataFormatException {
        while (true) {
            int n2;
            if ((n2 = this.deflate.run(this.deflateCtx, byteBuf.memoryAddress() + (long)byteBuf.readerIndex(), byteBuf.readableBytes(), byteBuf2.memoryAddress() + (long)byteBuf2.writerIndex(), byteBuf2.writableBytes())) > 0) {
                byteBuf2.writerIndex(byteBuf2.writerIndex() + n2);
                return;
            }
            byteBuf2.capacity(byteBuf2.capacity() * 2);
        }
    }
}

