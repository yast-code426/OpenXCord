/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.LegacyHandshake;
import net.md_5.bungee.protocol.packet.LegacyPing;

public class LegacyDecoder
extends ByteToMessageDecoder {
    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (!byteBuf.isReadable()) {
            return;
        }
        byteBuf.markReaderIndex();
        short s2 = byteBuf.readUnsignedByte();
        if (s2 == 254) {
            list.add(new PacketWrapper(new LegacyPing(byteBuf.isReadable() && byteBuf.readUnsignedByte() == 1), Unpooled.EMPTY_BUFFER, Protocol.STATUS));
            return;
        }
        if (s2 == 2 && byteBuf.isReadable()) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            list.add(new PacketWrapper(new LegacyHandshake(), Unpooled.EMPTY_BUFFER, Protocol.STATUS));
            return;
        }
        byteBuf.resetReaderIndex();
        channelHandlerContext.pipeline().remove(this);
    }
}

