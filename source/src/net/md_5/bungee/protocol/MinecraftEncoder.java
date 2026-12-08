/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;

public class MinecraftEncoder
extends MessageToByteEncoder<DefinedPacket> {
    private Protocol protocol;
    private boolean server;
    private int protocolVersion;

    @Override
    protected void encode(ChannelHandlerContext channelHandlerContext, DefinedPacket definedPacket, ByteBuf byteBuf) throws Exception {
        Protocol.DirectionData directionData = this.server ? this.protocol.TO_CLIENT : this.protocol.TO_SERVER;
        aB.a(byteBuf, directionData.getId(definedPacket.getClass(), this.protocolVersion));
        definedPacket.write0(byteBuf, this.protocol, directionData.getDirection(), this.protocolVersion);
    }

    public MinecraftEncoder(Protocol protocol, boolean bl, int n2) {
        this.protocol = protocol;
        this.server = bl;
        this.protocolVersion = n2;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public void setProtocol(Protocol protocol) {
        this.protocol = protocol;
    }

    public void setProtocolVersion(int n2) {
        this.protocolVersion = n2;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }
}

