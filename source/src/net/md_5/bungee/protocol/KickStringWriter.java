/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

@ChannelHandler.Sharable
public class KickStringWriter
extends MessageToByteEncoder<String> {
    @Override
    protected void encode(ChannelHandlerContext channelHandlerContext, String string, ByteBuf byteBuf) throws Exception {
        byteBuf.writeByte(255);
        byteBuf.writeShort(string.length());
        for (char c2 : string.toCharArray()) {
            byteBuf.writeChar(c2);
        }
    }
}

