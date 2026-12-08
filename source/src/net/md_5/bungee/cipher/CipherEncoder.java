/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.cipher;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.md_5.bungee.jni.cipher.BungeeCipher;

public class CipherEncoder
extends MessageToByteEncoder<ByteBuf> {
    private final BungeeCipher cipher;

    @Override
    protected void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        this.cipher.cipher(byteBuf, byteBuf2);
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.cipher.free();
    }

    public CipherEncoder(BungeeCipher bungeeCipher) {
        this.cipher = bungeeCipher;
    }
}

