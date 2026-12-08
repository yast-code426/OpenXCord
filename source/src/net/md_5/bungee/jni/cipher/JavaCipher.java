/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.cipher;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.security.GeneralSecurityException;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import net.md_5.bungee.jni.cipher.BungeeCipher;

public class JavaCipher
implements BungeeCipher {
    private final Cipher cipher;
    private static final ThreadLocal<byte[]> heapInLocal = new EmptyByteThreadLocal();
    private static final ThreadLocal<byte[]> heapOutLocal = new EmptyByteThreadLocal();

    public JavaCipher() {
        try {
            this.cipher = Cipher.getInstance("AES/CFB8/NoPadding");
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new RuntimeException(generalSecurityException);
        }
    }

    @Override
    public void init(boolean bl, SecretKey secretKey) throws GeneralSecurityException {
        int n2 = bl ? 1 : 2;
        this.cipher.init(n2, (Key)secretKey, new IvParameterSpec(secretKey.getEncoded()));
    }

    @Override
    public void cipher(ByteBuf byteBuf, ByteBuf byteBuf2) throws ShortBufferException {
        int n2;
        int n3 = byteBuf.readableBytes();
        byte[] byArray = this.bufToByte(byteBuf);
        byte[] byArray2 = heapOutLocal.get();
        if (byArray2.length < (n2 = this.cipher.getOutputSize(n3))) {
            byArray2 = new byte[n2];
            heapOutLocal.set(byArray2);
        }
        byteBuf2.writeBytes(byArray2, 0, this.cipher.update(byArray, 0, n3, byArray2));
    }

    @Override
    public ByteBuf cipher(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws ShortBufferException {
        int n2 = byteBuf.readableBytes();
        byte[] byArray = this.bufToByte(byteBuf);
        ByteBuf byteBuf2 = channelHandlerContext.alloc().heapBuffer(this.cipher.getOutputSize(n2));
        byteBuf2.writerIndex(this.cipher.update(byArray, 0, n2, byteBuf2.array(), byteBuf2.arrayOffset()));
        return byteBuf2;
    }

    @Override
    public void free() {
    }

    private byte[] bufToByte(ByteBuf byteBuf) {
        int n2;
        byte[] byArray = heapInLocal.get();
        if (byArray.length < (n2 = byteBuf.readableBytes())) {
            byArray = new byte[n2];
            heapInLocal.set(byArray);
        }
        byteBuf.readBytes(byArray, 0, n2);
        return byArray;
    }

    private static class EmptyByteThreadLocal
    extends ThreadLocal<byte[]> {
        private EmptyByteThreadLocal() {
        }

        @Override
        protected byte[] initialValue() {
            return new byte[0];
        }
    }
}

