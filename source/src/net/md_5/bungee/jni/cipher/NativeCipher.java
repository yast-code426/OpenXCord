/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.cipher;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.security.GeneralSecurityException;
import javax.crypto.SecretKey;
import net.md_5.bungee.jni.cipher.BungeeCipher;
import net.md_5.bungee.jni.cipher.NativeCipherImpl;

public class NativeCipher
implements BungeeCipher {
    private final NativeCipherImpl nativeCipher = new NativeCipherImpl();
    private long ctx;

    @Override
    public void init(boolean bl, SecretKey secretKey) throws GeneralSecurityException {
        Preconditions.checkArgument(secretKey.getEncoded().length == 16, "Invalid key size");
        this.free();
        this.ctx = this.nativeCipher.init(bl, secretKey.getEncoded());
    }

    @Override
    public void free() {
        if (this.ctx != 0L) {
            this.nativeCipher.free(this.ctx);
            this.ctx = 0L;
        }
    }

    @Override
    public void cipher(ByteBuf byteBuf, ByteBuf byteBuf2) throws GeneralSecurityException {
        byteBuf.memoryAddress();
        byteBuf2.memoryAddress();
        Preconditions.checkState(this.ctx != 0L, "Invalid pointer to AES key!");
        int n2 = byteBuf.readableBytes();
        if (n2 <= 0) {
            return;
        }
        byteBuf2.ensureWritable(n2);
        this.nativeCipher.cipher(this.ctx, byteBuf.memoryAddress() + (long)byteBuf.readerIndex(), byteBuf2.memoryAddress() + (long)byteBuf2.writerIndex(), n2);
        byteBuf.readerIndex(byteBuf.writerIndex());
        byteBuf2.writerIndex(byteBuf2.writerIndex() + n2);
    }

    @Override
    public ByteBuf cipher(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws GeneralSecurityException {
        int n2 = byteBuf.readableBytes();
        ByteBuf byteBuf2 = channelHandlerContext.alloc().directBuffer(n2);
        this.cipher(byteBuf, byteBuf2);
        return byteBuf2;
    }

    public NativeCipherImpl getNativeCipher() {
        return this.nativeCipher;
    }
}

