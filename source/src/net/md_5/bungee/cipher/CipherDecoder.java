/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.cipher;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import net.md_5.bungee.jni.cipher.BungeeCipher;

public class CipherDecoder
extends MessageToMessageDecoder<ByteBuf> {
    private final BungeeCipher cipher;

    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        list.add(this.cipher.cipher(channelHandlerContext, byteBuf));
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.cipher.free();
    }

    public CipherDecoder(BungeeCipher bungeeCipher) {
        this.cipher = bungeeCipher;
    }
}

