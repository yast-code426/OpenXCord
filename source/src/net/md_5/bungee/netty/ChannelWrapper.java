/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.netty;

import com.google.common.base.Preconditions;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.SocketAddress;
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.compress.CompressFactory;
import net.md_5.bungee.jni.zlib.BungeeZlib;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.Kick;

public class ChannelWrapper {
    private final Channel ch;
    private final ChannelHandlerContext bossChannelContext;
    private SocketAddress remoteAddress;
    private volatile boolean closed;
    private volatile boolean closing;
    private boolean beingForward = false;

    public ChannelWrapper(ChannelHandlerContext channelHandlerContext) {
        this.ch = channelHandlerContext.channel();
        this.bossChannelContext = channelHandlerContext;
        this.remoteAddress = this.ch.remoteAddress() == null ? this.ch.parent().localAddress() : this.ch.remoteAddress();
    }

    public ChannelWrapper() {
        this.ch = null;
        this.bossChannelContext = null;
        this.remoteAddress = null;
    }

    public Protocol getDecodeProtocol() {
        return this.ch.pipeline().get(MinecraftDecoder.class).getProtocol();
    }

    public void setDecodeProtocol(Protocol protocol) {
        this.ch.pipeline().get(MinecraftDecoder.class).setProtocol(protocol);
    }

    public Protocol getEncodeProtocol() {
        return this.ch.pipeline().get(MinecraftEncoder.class).getProtocol();
    }

    public void setEncodeProtocol(Protocol protocol) {
        this.ch.pipeline().get(MinecraftEncoder.class).setProtocol(protocol);
    }

    public void setProtocol(Protocol protocol) {
        this.setDecodeProtocol(protocol);
        this.setEncodeProtocol(protocol);
    }

    public void setVersion(int n2) {
        this.ch.pipeline().get(MinecraftDecoder.class).setProtocolVersion(n2);
        this.ch.pipeline().get(MinecraftEncoder.class).setProtocolVersion(n2);
    }

    public int getEncodeVersion() {
        return this.ch.pipeline().get(MinecraftEncoder.class).getProtocolVersion();
    }

    public void write(Object object) {
        if (!this.closed) {
            Object object2;
            DefinedPacket definedPacket = null;
            if (object instanceof PacketWrapper) {
                object2 = (PacketWrapper)object;
                object2.setReleased(true);
                this.bossChannelContext.writeAndFlush(object2.buf, this.bossChannelContext.voidPromise());
                definedPacket = object2.packet;
            } else {
                this.bossChannelContext.writeAndFlush(object, this.bossChannelContext.voidPromise());
                if (object instanceof DefinedPacket) {
                    definedPacket = (DefinedPacket)object;
                }
            }
            if (definedPacket != null && (object2 = definedPacket.nextProtocol()) != null) {
                this.setEncodeProtocol((Protocol)((Object)object2));
            }
        }
    }

    public void writeBuffered(Object object) {
        if (!this.closed) {
            Object object2;
            DefinedPacket definedPacket = null;
            if (object instanceof PacketWrapper) {
                object2 = (PacketWrapper)object;
                object2.setReleased(true);
                this.bossChannelContext.write(object2.buf, this.bossChannelContext.voidPromise());
                definedPacket = object2.packet;
            } else {
                this.bossChannelContext.write(object, this.bossChannelContext.voidPromise());
                if (object instanceof DefinedPacket) {
                    definedPacket = (DefinedPacket)object;
                }
            }
            if (definedPacket != null && (object2 = definedPacket.nextProtocol()) != null) {
                this.setEncodeProtocol((Protocol)((Object)object2));
            }
        }
    }

    public void markClosed() {
        this.closing = true;
        this.closed = true;
    }

    public void close() {
        this.close(null);
    }

    public void close(Object object) {
        if (!this.closed) {
            this.closing = true;
            this.closed = true;
            if (object != null && this.ch.isActive()) {
                this.bossChannelContext.writeAndFlush(object).addListeners(new GenericFutureListener[]{ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE, ChannelFutureListener.CLOSE});
            } else {
                this.ch.close();
            }
        }
    }

    public void flush() {
        if (!this.closed) {
            this.bossChannelContext.flush();
        }
    }

    public void forceClose() {
        if (!this.closed) {
            this.closing = true;
            this.closed = true;
            this.ch.close();
        }
    }

    public void delayedClose(final Kick kick) {
        if (!this.closing) {
            this.closing = true;
            this.ch.eventLoop().schedule(new Runnable(){

                @Override
                public void run() {
                    ChannelWrapper.this.close(kick);
                }
            }, 250L, TimeUnit.MILLISECONDS);
        }
    }

    public void addBefore(String string, String string2, ChannelHandler channelHandler) {
        Preconditions.checkState(this.ch.eventLoop().inEventLoop(), "cannot add handler outside of event loop");
        this.ch.pipeline().flush();
        this.ch.pipeline().addBefore(string, string2, channelHandler);
    }

    public Channel getHandle() {
        return this.ch;
    }

    public void setCompressionThreshold(int n2) {
        if (n2 <= 0) {
            this.ch.pipeline().remove("compress");
            this.ch.pipeline().remove("decompress");
        } else {
            MessageToByteEncoder messageToByteEncoder;
            BungeeZlib bungeeZlib = CompressFactory.zlib.newInstance();
            if (g.a().G() && !aV.a(this.ch)) {
                messageToByteEncoder = new as(n2, bungeeZlib);
                this.ch.pipeline().remove("frame-prepender");
            } else {
                messageToByteEncoder = new ar(n2, bungeeZlib);
            }
            aq aq2 = new aq(n2, bungeeZlib);
            boolean bl = false;
            if (this.ch.pipeline().get("compress") == null) {
                this.addBefore("packet-encoder", "compress", messageToByteEncoder);
                bl = true;
            }
            if (this.ch.pipeline().get("decompress") == null) {
                this.addBefore("packet-decoder", "decompress", aq2);
                bl = true;
            }
            if (bl) {
                bungeeZlib.init(false, g.a().L() == -1 ? 5 : Math.min(Math.max(g.a().L(), 1), 12));
            }
        }
    }

    public Channel getChannel() {
        return this.ch;
    }

    public SocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }

    public void setRemoteAddress(SocketAddress socketAddress) {
        this.remoteAddress = socketAddress;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public boolean isClosing() {
        return this.closing;
    }

    public boolean isBeingForward() {
        return this.beingForward;
    }

    public void setBeingForward(boolean bl) {
        this.beingForward = bl;
    }
}

