/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.netty;

import com.google.common.base.Preconditions;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.haproxy.HAProxyMessage;
import io.netty.handler.timeout.ReadTimeoutException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.logging.Level;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.connection.PingHandler;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.BadPacketException;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.util.QuietException;

public class HandlerBoss
extends ChannelInboundHandlerAdapter {
    private ChannelWrapper channel;
    private PacketHandler handler;

    public void setHandler(PacketHandler packetHandler) {
        Preconditions.checkArgument(packetHandler != null, "handler");
        this.handler = packetHandler;
    }

    @Override
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.handler != null) {
            this.channel = new ChannelWrapper(channelHandlerContext);
            this.handler.connected(this.channel);
            if (!(this.handler instanceof InitialHandler || this.handler instanceof PingHandler || g.a())) {
                ProxyServer.getInstance().getLogger().log(Level.INFO, "{0} has connected", this.handler);
            }
        } else {
            channelHandlerContext.fireChannelActive();
        }
    }

    public void replaceIPAddress(String string) throws Exception {
        InetSocketAddress inetSocketAddress = (InetSocketAddress)this.channel.getRemoteAddress();
        InetSocketAddress inetSocketAddress2 = new InetSocketAddress(string, inetSocketAddress.getPort());
        this.channel.setRemoteAddress(inetSocketAddress2);
    }

    @Override
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.handler != null) {
            this.channel.markClosed();
            this.handler.disconnected(this.channel);
            if (!(this.handler instanceof InitialHandler || this.handler instanceof PingHandler || g.a())) {
                ProxyServer.getInstance().getLogger().log(Level.INFO, "{0} has disconnected", this.handler);
            }
        } else {
            channelHandlerContext.fireChannelInactive();
        }
    }

    @Override
    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.handler != null) {
            this.handler.writabilityChanged(this.channel);
        } else {
            channelHandlerContext.fireChannelWritabilityChanged();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        Protocol protocol;
        if (object instanceof HAProxyMessage) {
            this.channel.setBeingForward(true);
            if (g.a().y()) {
                g.a().b(((InetSocketAddress)channelHandlerContext.channel().remoteAddress()).getAddress().getHostAddress());
            }
            HAProxyMessage hAProxyMessage = (HAProxyMessage)object;
            try {
                if (hAProxyMessage.sourceAddress() == null) return;
                InetSocketAddress inetSocketAddress = new InetSocketAddress(hAProxyMessage.sourceAddress(), hAProxyMessage.sourcePort());
                if (!g.a().a() || g.a().at()) {
                    ProxyServer.getInstance().getLogger().log(Level.FINE, "Set remote address via PROXY {0} -> {1}", new Object[]{this.channel.getRemoteAddress(), inetSocketAddress});
                }
                this.channel.setRemoteAddress(inetSocketAddress);
                InetAddress inetAddress = inetSocketAddress.getAddress();
                String string = inetAddress.getHostAddress();
                int n2 = g.a().a();
                if (!g.a().N() && g.a().M() && g.a().a(string)) {
                    if (g.a().at()) {
                        System.out.println("[DEBUG] GBlacklisted IP " + string + " was rejected.");
                    }
                    PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
                    return;
                }
                if (g.a().r() && ((j)g.a()).a() && g.a().a(string)) {
                    if (g.a().at()) {
                        System.out.println("[DEBUG] DoS-Filtered " + string);
                    }
                    PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
                    return;
                }
                if (g.a().a(inetAddress)) return;
                if (g.a().a(string)) {
                    if (g.a().at()) {
                        System.out.println("[DEBUG] Blacklisted IP " + string + " was rejected.");
                    }
                    PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
                    return;
                }
                G g2 = g.a().a(string);
                if (g2.b(inetAddress)) {
                    PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
                    return;
                }
                if (n2 <= g.a().z()) return;
                if (g.a().at()) {
                    System.out.println("[DEBUG] XCord throttled " + string + " (Change in xcord.yml) due to your 'new-connection-speed-threshold' threshold.");
                }
                PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
                return;
            }
            finally {
                hAProxyMessage.release();
            }
        }
        PacketWrapper packetWrapper = (PacketWrapper)object;
        if (packetWrapper.packet != null && (protocol = packetWrapper.packet.nextProtocol()) != null) {
            this.channel.setDecodeProtocol(protocol);
        }
        if (this.handler != null) {
            boolean bl = this.handler.shouldHandle(packetWrapper);
            try {
                if (bl && packetWrapper.packet != null) {
                    try {
                        packetWrapper.packet.handle(this.handler);
                    }
                    catch (CancelSendSignal cancelSendSignal) {
                        bl = false;
                    }
                }
                if (!bl) return;
                this.handler.handle(packetWrapper);
                return;
            }
            finally {
                packetWrapper.trySingleRelease();
            }
        }
        channelHandlerContext.fireChannelRead(object);
    }

    @Override
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.handler != null) {
            this.handler.readCompleted();
        } else {
            channelHandlerContext.fireChannelReadComplete();
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
        if (channelHandlerContext.channel().isActive()) {
            Object object;
            if (g.a().at()) {
                throwable.printStackTrace();
            }
            if ((throwable instanceof DecoderException || throwable instanceof IllegalStateException || throwable instanceof BadPacketException || throwable instanceof QuietException) && (object = this.channel.getRemoteAddress()) != null) {
                if ((this.handler == null || this.handler instanceof InitialHandler || this.handler instanceof PingHandler) && (!g.a().O() || g.a().a())) {
                    g.a().a((SocketAddress)object, F.o, throwable.getClass().getSimpleName());
                } else {
                    ProxyServer.getInstance().getLogger().log(Level.SEVERE, this.handler + " - exception caught Type: " + throwable.getClass().getSimpleName());
                }
            }
            if (!(this.handler instanceof PingHandler) && throwable instanceof ReadTimeoutException) {
                if (!g.a().a()) {
                    ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - read timed out", this.handler);
                }
                if (g.a().Z()) {
                    object = ((InetSocketAddress)this.channel.getRemoteAddress()).getAddress().getHostAddress();
                    G g2 = g.a().a((String)object);
                    long l2 = System.currentTimeMillis();
                    if (l2 - g2.a() <= g.a().c()) {
                        g.a().a(F.m, this.channel, 1, g.a().w(), "Time: " + (l2 - g2.a()));
                    }
                }
            }
            if (this.handler != null) {
                try {
                    this.handler.exception(throwable);
                }
                catch (Exception exception) {
                    ProxyServer.getInstance().getLogger().log(Level.SEVERE, this.handler + " - exception processing exception", exception);
                }
            }
            PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
        }
    }
}

