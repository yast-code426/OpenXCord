/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.CorruptedFrameException;
import net.md_5.bungee.protocol.BadPacketException;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.FastDecoderException;
import net.md_5.bungee.protocol.MutedCorruptedFrameException;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class MinecraftDecoder
extends ChannelInboundHandlerAdapter {
    private Protocol protocol;
    private final boolean server;
    private int protocolVersion;
    private final boolean sliceByteBuf;
    private boolean supportsForge = false;
    public static final boolean DEBUG = Boolean.getBoolean("waterfall.packet-decode-logging");
    private static final CorruptedFrameException PACKET_LENGTH_OVERSIZED = new MutedCorruptedFrameException("A packet could not be decoded because it was too large. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");
    private static final MutedCorruptedFrameException PACKET_LENGTH_UNDERSIZED = new MutedCorruptedFrameException("A packet could not be decoded because it was smaller than allowed. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");
    private static final BadPacketException PACKET_NOT_READ_TO_END = new BadPacketException("Couldn't read all bytes from a packet. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");

    public MinecraftDecoder(Protocol protocol, boolean bl, int n2, boolean bl2) {
        this.protocol = protocol;
        this.server = bl;
        this.protocolVersion = n2;
        this.sliceByteBuf = bl2;
    }

    public MinecraftDecoder(Protocol protocol, boolean bl, int n2) {
        this(protocol, bl, n2, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        if (object instanceof ByteBuf) {
            ByteBuf byteBuf = (ByteBuf)object;
            if (!channelHandlerContext.channel().isActive() || !byteBuf.isReadable()) {
                byteBuf.release();
                return;
            } else {
                Protocol.DirectionData directionData = this.server ? this.protocol.TO_SERVER : this.protocol.TO_CLIENT;
                ByteBuf byteBuf2 = this.sliceByteBuf ? byteBuf.retainedSlice() : byteBuf.copy();
                int n2 = -1;
                try {
                    n2 = aB.a(byteBuf);
                    DefinedPacket definedPacket = directionData.createPacket(n2, this.protocolVersion, this.supportsForge);
                    if (definedPacket != null) {
                        this.doLengthSanityChecks(byteBuf, definedPacket, directionData.getDirection(), n2);
                        definedPacket.read0(byteBuf, this.protocol, directionData.getDirection(), this.protocolVersion);
                        if (byteBuf.isReadable()) {
                            if (DEBUG) throw new BadPacketException("Packet " + (Object)((Object)this.protocol) + ":" + (Object)((Object)directionData.getDirection()) + "/" + n2 + " (" + definedPacket.getClass().getSimpleName() + ") larger than expected, extra bytes: " + byteBuf.readableBytes());
                            throw PACKET_NOT_READ_TO_END;
                        }
                    } else {
                        byteBuf.skipBytes(byteBuf.readableBytes());
                    }
                    channelHandlerContext.fireChannelRead(new PacketWrapper(definedPacket, byteBuf2, this.protocol));
                    byteBuf2 = null;
                    return;
                }
                catch (Exception exception) {
                    String string;
                    if (!DEBUG) {
                        throw exception;
                    }
                    if (n2 != -1) {
                        string = "ID(" + Integer.toHexString(n2) + ")";
                        try {
                            DefinedPacket definedPacket = directionData.createPacket(n2, this.protocolVersion, this.supportsForge);
                            if (definedPacket == null) throw new FastDecoderException("Error decoding packet " + string, exception);
                            string = string + " Type(" + definedPacket.getClass() + ")";
                            throw new FastDecoderException("Error decoding packet " + string, exception);
                        }
                        catch (Exception exception2) {
                            string = string + " Type(Undefined)";
                        }
                        throw new FastDecoderException("Error decoding packet " + string, exception);
                    } else {
                        string = "Unknown, failed to decode packet ID";
                    }
                    throw new FastDecoderException("Error decoding packet " + string, exception);
                }
                finally {
                    if (byteBuf2 != null) {
                        byteBuf2.release();
                    }
                    byteBuf.release();
                }
            }
        } else {
            channelHandlerContext.fireChannelRead(object);
        }
    }

    private void doLengthSanityChecks(ByteBuf byteBuf, DefinedPacket definedPacket, ProtocolConstants.Direction direction, int n2) throws Exception {
        int n3 = definedPacket.expectedMinLength(byteBuf, direction, this.protocolVersion);
        int n4 = definedPacket.expectedMaxLength(byteBuf, direction, this.protocolVersion);
        if (n4 != -1 && byteBuf.readableBytes() > n4) {
            throw this.handleOverflow(definedPacket, n4, byteBuf.readableBytes(), n2);
        }
        if (byteBuf.readableBytes() < n3) {
            throw this.handleUnderflow(definedPacket, n4, byteBuf.readableBytes(), n2);
        }
    }

    private Exception handleOverflow(DefinedPacket definedPacket, int n2, int n3, int n4) {
        if (DEBUG) {
            throw new CorruptedFrameException("Packet " + definedPacket.getClass() + " " + n4 + " Protocol " + this.protocolVersion + " was too big (expected " + n2 + " bytes, got " + n3 + " bytes)");
        }
        return PACKET_LENGTH_OVERSIZED;
    }

    private Exception handleUnderflow(DefinedPacket definedPacket, int n2, int n3, int n4) {
        if (DEBUG) {
            throw new CorruptedFrameException("Packet " + definedPacket.getClass() + " " + n4 + " Protocol " + this.protocolVersion + " was too small (expected " + n2 + " bytes, got " + n3 + " bytes)");
        }
        return PACKET_LENGTH_UNDERSIZED;
    }

    public MinecraftDecoder(Protocol protocol, boolean bl, int n2, boolean bl2, boolean bl3) {
        this.protocol = protocol;
        this.server = bl;
        this.protocolVersion = n2;
        this.sliceByteBuf = bl2;
        this.supportsForge = bl3;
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

    public void setSupportsForge(boolean bl) {
        this.supportsForge = bl;
    }
}

