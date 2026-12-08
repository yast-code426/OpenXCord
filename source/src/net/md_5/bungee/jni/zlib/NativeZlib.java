/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.zlib;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;
import net.md_5.bungee.jni.zlib.BungeeZlib;
import net.md_5.bungee.jni.zlib.NativeCompressImpl;

public class NativeZlib
implements BungeeZlib {
    private final NativeCompressImpl nativeCompress = new NativeCompressImpl();
    private final NativeCompressImpl nativeDecompress = new NativeCompressImpl();
    private long compressCtx;
    private long dempressCtx;

    @Override
    public void init(boolean bl, int n2) {
        this.free();
        this.compressCtx = this.nativeCompress.init(true, n2);
        this.dempressCtx = this.nativeCompress.init(false, n2);
    }

    @Override
    public void free() {
        if (this.compressCtx != 0L) {
            this.nativeCompress.end(this.compressCtx, true);
            this.compressCtx = 0L;
        }
        if (this.dempressCtx != 0L) {
            this.nativeDecompress.end(this.dempressCtx, false);
            this.dempressCtx = 0L;
        }
        this.nativeCompress.consumed = 0;
        this.nativeCompress.finished = false;
        this.nativeDecompress.consumed = 0;
        this.nativeDecompress.finished = false;
    }

    @Override
    public boolean requiresDirectMemory() {
        return true;
    }

    @Override
    public void inflate(ByteBuf byteBuf, ByteBuf byteBuf2, int n2) throws DataFormatException {
        byteBuf.memoryAddress();
        byteBuf2.memoryAddress();
        Preconditions.checkState(this.dempressCtx != 0L, "Invalid pointer to compress!");
        while (!this.nativeDecompress.finished && byteBuf.isReadable()) {
            byteBuf2.ensureWritable(8192);
            int n3 = this.nativeDecompress.process(this.dempressCtx, byteBuf.memoryAddress() + (long)byteBuf.readerIndex(), byteBuf.readableBytes(), byteBuf2.memoryAddress() + (long)byteBuf2.writerIndex(), byteBuf2.writableBytes(), false);
            byteBuf.readerIndex(byteBuf.readerIndex() + this.nativeDecompress.consumed);
            byteBuf2.writerIndex(byteBuf2.writerIndex() + n3);
        }
        this.nativeDecompress.reset(this.dempressCtx, false);
        this.nativeDecompress.consumed = 0;
        this.nativeDecompress.finished = false;
    }

    @Override
    public void deflate(ByteBuf byteBuf, ByteBuf byteBuf2) throws DataFormatException {
        byteBuf.memoryAddress();
        byteBuf2.memoryAddress();
        Preconditions.checkState(this.compressCtx != 0L, "Invalid pointer to compress!");
        while (!this.nativeCompress.finished) {
            byteBuf2.ensureWritable(8192);
            int n2 = this.nativeCompress.process(this.compressCtx, byteBuf.memoryAddress() + (long)byteBuf.readerIndex(), byteBuf.readableBytes(), byteBuf2.memoryAddress() + (long)byteBuf2.writerIndex(), byteBuf2.writableBytes(), true);
            byteBuf.readerIndex(byteBuf.readerIndex() + this.nativeCompress.consumed);
            byteBuf2.writerIndex(byteBuf2.writerIndex() + n2);
        }
        this.nativeCompress.reset(this.compressCtx, true);
        this.nativeCompress.consumed = 0;
        this.nativeCompress.finished = false;
    }
}

