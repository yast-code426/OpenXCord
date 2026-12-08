/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;
import net.md_5.bungee.protocol.Varint21LengthFieldPrepender;

@ChannelHandler.Sharable
public class Varint21LengthFieldExtraBufPrepender
extends MessageToMessageEncoder<ByteBuf> {
    @Override
    protected void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int n2 = byteBuf.readableBytes();
        ByteBuf byteBuf2 = channelHandlerContext.alloc().ioBuffer(Varint21LengthFieldPrepender.varintSize(n2));
        aB.a(byteBuf2, n2);
        list.add(byteBuf2);
        list.add(byteBuf.retain());
    }
}

