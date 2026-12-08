/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.netty;

import com.google.common.base.Preconditions;
import io.github.waterfallmc.waterfall.event.ConnectionInitEvent;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.ServerChannel;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollDatagramChannel;
import io.netty.channel.epoll.EpollDomainSocketChannel;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollServerDomainSocketChannel;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.handler.codec.haproxy.HAProxyMessageDecoder;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.util.AttributeKey;
import io.netty.util.internal.PlatformDependent;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import me.minebuilders.proxyfork.antiproxy.b;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.event.ClientConnectEvent;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.protocol.KickStringWriter;
import net.md_5.bungee.protocol.LegacyDecoder;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.Varint21LengthFieldExtraBufPrepender;
import net.md_5.bungee.protocol.Varint21LengthFieldPrepender;

public class PipelineUtils {
    public static final AttributeKey<ListenerInfo> LISTENER = AttributeKey.newInstance("ListerInfo");
    public static final ChannelInitializer<Channel> SERVER_CHILD = new ChannelInitializer<Channel>(){

        @Override
        protected void initChannel(Channel channel) throws Exception {
            Object object;
            Object object2;
            SocketAddress socketAddress = channel.remoteAddress() == null ? channel.parent().localAddress() : channel.remoteAddress();
            InetAddress inetAddress = ((InetSocketAddress)socketAddress).getAddress();
            String string = inetAddress.getHostAddress();
            int n2 = g.a().b();
            if (!g.a().aD() && !g.a().a(inetAddress)) {
                object2 = g.a().a(string);
                if (!channel.attr(LISTENER).get().isProxyProtocol() && CHANNEL_UTILITY.a(channel)) {
                    if (g.a().h()) {
                        ((G)object2).b(true);
                    } else {
                        CHANNEL_UTILITY.a(channel);
                        return;
                    }
                }
                if (((G)object2).b(inetAddress)) {
                    if (g.a().at()) {
                        System.out.println("[DEBUG] XCord throttled " + string);
                    }
                    CHANNEL_UTILITY.a(channel);
                    return;
                }
                if (n2 > g.a().z()) {
                    if (g.a().at()) {
                        System.out.println("[DEBUG] XCord throttled " + string + " (Change in xcord.yml) due to your 'new-connection-speed-threshold' threshold.");
                    }
                    CHANNEL_UTILITY.a(channel);
                    return;
                }
                if (BungeeCord.getInstance().getConnectionThrottle() != null && BungeeCord.getInstance().getConnectionThrottle().throttle(string)) {
                    if (g.a().at()) {
                        System.out.println("[DEBUG] Bungeecord throttled " + string + " (Change in bungee.yml)");
                    }
                    CHANNEL_UTILITY.a(channel);
                    return;
                }
                if (g.a().ak() && (g.a().aa() || g.a().ac() && g.a().a())) {
                    object = g.a().a("NA", string, true);
                    if (object == b.c) {
                        if (g.a().ad() || g.a().ae() && g.a().a()) {
                            g.a().a(inetAddress);
                        }
                        CHANNEL_UTILITY.a(channel);
                        return;
                    }
                    if (object == null && !g.a().ab()) {
                        g.a().a(new au("NA", string, (b2, throwable) -> {
                            if (channel.isActive() && b2 == b.c) {
                                channel.eventLoop().execute(() -> {
                                    if (channel.isActive()) {
                                        CHANNEL_UTILITY.a(channel);
                                    }
                                });
                            }
                        }));
                    }
                }
            }
            object2 = channel.attr(LISTENER).get();
            if (BungeeCord.getInstance().getPluginManager().getEventBus().isWatchedListenerActive(0) && BungeeCord.getInstance().getPluginManager().callEvent(new ClientConnectEvent(socketAddress, (ListenerInfo)object2)).isCancelled()) {
                CHANNEL_UTILITY.a(channel);
                return;
            }
            object = (arg_0, arg_1) -> 1.lambda$initChannel$2(channel, (ListenerInfo)object2, arg_0, arg_1);
            if (BungeeCord.getInstance().getPluginManager().getEventBus().isWatchedListenerActive(1)) {
                object.done(null, null);
            } else {
                ConnectionInitEvent connectionInitEvent = new ConnectionInitEvent(channel.remoteAddress(), (ListenerInfo)object2, (Callback<ConnectionInitEvent>)object);
                BungeeCord.getInstance().getPluginManager().callEvent(connectionInitEvent);
            }
        }

        @Override
        public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
            CHANNEL_UTILITY.a(channelHandlerContext.channel());
            if (g.a().at()) {
                throwable.printStackTrace();
            }
        }

        private static /* synthetic */ void lambda$initChannel$2(Channel channel, ListenerInfo listenerInfo, ConnectionInitEvent connectionInitEvent, Throwable throwable) {
            if (connectionInitEvent != null && connectionInitEvent.isCancelled()) {
                CHANNEL_UTILITY.a(channel);
                return;
            }
            try {
                CLIENT_BASE.initChannel(channel);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                channel.close();
                return;
            }
            if (!g.a().A()) {
                channel.pipeline().addBefore(PipelineUtils.FRAME_DECODER, PipelineUtils.LEGACY_DECODER, new LegacyDecoder());
            }
            channel.pipeline().addAfter(PipelineUtils.FRAME_DECODER, PipelineUtils.PACKET_DECODER, new MinecraftDecoder(Protocol.HANDSHAKE, true, ProxyServer.getInstance().getProtocolVersion(), g.a().F()));
            channel.pipeline().addAfter(PipelineUtils.FRAME_PREPENDER, PipelineUtils.PACKET_ENCODER, new MinecraftEncoder(Protocol.HANDSHAKE, true, ProxyServer.getInstance().getProtocolVersion()));
            channel.pipeline().addBefore(PipelineUtils.FRAME_PREPENDER, PipelineUtils.LEGACY_KICKER, legacyKicker);
            channel.pipeline().get(HandlerBoss.class).setHandler(new InitialHandler(BungeeCord.getInstance(), listenerInfo));
            if (listenerInfo.isProxyProtocol()) {
                channel.pipeline().addFirst(new HAProxyMessageDecoder());
            }
        }
    };
    public static final Base BASE = new Base();
    public static final Base CLIENT_BASE = new Base(true);
    private static final KickStringWriter legacyKicker = new KickStringWriter();
    public static final Varint21LengthFieldPrepender framePrepender = new Varint21LengthFieldPrepender();
    public static final Varint21LengthFieldExtraBufPrepender serverFramePrepender = new Varint21LengthFieldExtraBufPrepender();
    public static final Varint21LengthFieldPrepender framePrependerBackup = new Varint21LengthFieldPrepender();
    public static final String TIMEOUT_HANDLER = "timeout";
    public static final String PACKET_DECODER = "packet-decoder";
    public static final String PACKET_ENCODER = "packet-encoder";
    public static final String BOSS_HANDLER = "inbound-boss";
    public static final String ENCRYPT_HANDLER = "encrypt";
    public static final String DECRYPT_HANDLER = "decrypt";
    public static final String FRAME_DECODER = "frame-decoder";
    public static final String FRAME_PREPENDER = "frame-prepender";
    public static final String LEGACY_DECODER = "legacy-decoder";
    public static final String LEGACY_KICKER = "legacy-kick";
    private static boolean epoll;
    public static Z CHANNEL_UTILITY;
    private static final int LOW_MARK;
    private static final int HIGH_MARK;
    private static final WriteBufferWaterMark MARK;

    public static boolean isPublicIP(InetAddress inetAddress) {
        return !inetAddress.isAnyLocalAddress() && !inetAddress.isLoopbackAddress();
    }

    public static boolean usingEpoll() {
        return epoll;
    }

    public static EventLoopGroup newEventLoopGroup(int n2, ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return epoll ? new EpollEventLoopGroup(n2, threadFactory) : new NioEventLoopGroup(n2, threadFactory);
        }
        return epoll ? new EpollEventLoopGroup(n2) : new NioEventLoopGroup(n2);
    }

    public static Class<? extends ServerChannel> getServerChannel(SocketAddress socketAddress) {
        if (socketAddress instanceof DomainSocketAddress) {
            Preconditions.checkState(epoll, "Epoll required to have UNIX sockets");
            return EpollServerDomainSocketChannel.class;
        }
        return epoll ? EpollServerSocketChannel.class : NioServerSocketChannel.class;
    }

    public static Class<? extends Channel> getChannel(SocketAddress socketAddress) {
        if (socketAddress instanceof DomainSocketAddress) {
            Preconditions.checkState(epoll, "Epoll required to have UNIX sockets");
            return EpollDomainSocketChannel.class;
        }
        return epoll ? EpollSocketChannel.class : NioSocketChannel.class;
    }

    public static Class<? extends DatagramChannel> getDatagramChannel() {
        return epoll ? EpollDatagramChannel.class : NioDatagramChannel.class;
    }

    public static ChannelFactory<? extends DatagramChannel> getDatagramChannelFactory() {
        return epoll ? EpollDatagramChannel::new : NioDatagramChannel::new;
    }

    public static void setTimeoutHandler(Channel channel, long l2) {
        if (channel.pipeline().get(TIMEOUT_HANDLER) != null) {
            channel.pipeline().replace(TIMEOUT_HANDLER, TIMEOUT_HANDLER, (ChannelHandler)(g.a().p() ? new r(l2, TimeUnit.MILLISECONDS) : new ReadTimeoutHandler(l2, TimeUnit.MILLISECONDS)));
        }
    }

    static {
        if (!PlatformDependent.isWindows() && Boolean.parseBoolean(System.getProperty("bungee.epoll", "true"))) {
            ProxyServer.getInstance().getLogger().info("Not on Windows, attempting to use enhanced EpollEventLoop");
            epoll = Epoll.isAvailable();
            if (epoll) {
                ProxyServer.getInstance().getLogger().info("Epoll is working, utilising it!");
                CHANNEL_UTILITY = new aa();
            } else {
                ProxyServer.getInstance().getLogger().log(Level.WARNING, "Epoll is not working, falling back to NIO: {0}", Util.exception(Epoll.unavailabilityCause()));
                CHANNEL_UTILITY = new ab();
            }
        } else {
            CHANNEL_UTILITY = new ab();
        }
        LOW_MARK = Integer.getInteger("net.md_5.bungee.low_mark", 524288);
        HIGH_MARK = Integer.getInteger("net.md_5.bungee.high_mark", 0x200000);
        MARK = new WriteBufferWaterMark(LOW_MARK, HIGH_MARK);
    }

    public static final class Base
    extends ChannelInitializer<Channel> {
        private final boolean fromClient;

        public Base(boolean bl) {
            this.fromClient = bl;
        }

        public Base() {
            this(false);
        }

        @Override
        public void initChannel(Channel channel) throws Exception {
            try {
                channel.config().setOption(ChannelOption.IP_TOS, 24);
            }
            catch (ChannelException channelException) {
                // empty catch block
            }
            channel.config().setOption(ChannelOption.TCP_NODELAY, true);
            channel.config().setWriteBufferWaterMark(MARK);
            if (g.a().R() && this.fromClient) {
                channel.pipeline().addLast(PipelineUtils.FRAME_DECODER, (ChannelHandler)new o(g.a().p(), g.a().q()));
            } else {
                channel.pipeline().addLast(PipelineUtils.FRAME_DECODER, (ChannelHandler)new z());
            }
            if (this.fromClient) {
                long l2 = g.a().T() && (!g.a().U() || g.a().a()) ? (long)g.a().s() : (long)g.a().N();
                channel.pipeline().addLast(PipelineUtils.TIMEOUT_HANDLER, (ChannelHandler)(g.a().p() ? new r(l2, TimeUnit.MILLISECONDS) : new ReadTimeoutHandler(l2, TimeUnit.MILLISECONDS)));
            } else {
                channel.pipeline().addLast(PipelineUtils.TIMEOUT_HANDLER, (ChannelHandler)(g.a().p() ? new r(BungeeCord.getInstance().config.getTimeout(), TimeUnit.MILLISECONDS) : new ReadTimeoutHandler(BungeeCord.getInstance().config.getTimeout(), TimeUnit.MILLISECONDS)));
            }
            if (this.fromClient) {
                channel.pipeline().addLast(PipelineUtils.FRAME_PREPENDER, (ChannelHandler)framePrepender);
            } else {
                channel.pipeline().addLast(PipelineUtils.FRAME_PREPENDER, (ChannelHandler)serverFramePrepender);
            }
            channel.pipeline().addLast(PipelineUtils.BOSS_HANDLER, (ChannelHandler)new HandlerBoss());
        }
    }
}

