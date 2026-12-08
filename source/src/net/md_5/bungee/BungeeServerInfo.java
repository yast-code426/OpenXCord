/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.common.base.Preconditions;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOption;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.connection.PingHandler;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.packet.PluginMessage;

public class BungeeServerInfo
implements ServerInfo {
    private final String name;
    private final SocketAddress socketAddress;
    private final Collection<ProxiedPlayer> players = new ArrayList<ProxiedPlayer>();
    private final String motd;
    private final boolean restricted;
    private final Queue<DefinedPacket> packetQueue = new LinkedList<DefinedPacket>();
    private long lastPing;
    private ServerPing cachedPing;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void addPlayer(ProxiedPlayer proxiedPlayer) {
        Collection<ProxiedPlayer> collection = this.players;
        synchronized (collection) {
            this.players.add(proxiedPlayer);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void removePlayer(ProxiedPlayer proxiedPlayer) {
        Collection<ProxiedPlayer> collection = this.players;
        synchronized (collection) {
            this.players.remove(proxiedPlayer);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Collection<ProxiedPlayer> getPlayers() {
        Collection<ProxiedPlayer> collection = this.players;
        synchronized (collection) {
            return Collections.unmodifiableCollection(new HashSet<ProxiedPlayer>(this.players));
        }
    }

    @Override
    public String getPermission() {
        return "bungeecord.server." + this.name;
    }

    @Override
    public boolean canAccess(CommandSender commandSender) {
        Preconditions.checkNotNull(commandSender, "player");
        return !this.restricted || commandSender.hasPermission(this.getPermission());
    }

    public boolean equals(Object object) {
        return object instanceof ServerInfo && Objects.equals(this.getAddress(), ((ServerInfo)object).getAddress());
    }

    public int hashCode() {
        return this.socketAddress.hashCode();
    }

    @Override
    public void sendData(String string, byte[] byArray) {
        this.sendData(string, byArray, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean sendData(String string, byte[] byArray, boolean bl) {
        Server server;
        Preconditions.checkNotNull(string, "channel");
        Preconditions.checkNotNull(byArray, "data");
        Collection<ProxiedPlayer> collection = this.players;
        synchronized (collection) {
            server = this.players.isEmpty() ? null : this.players.iterator().next().getServer();
        }
        if (server != null) {
            server.sendData(string, byArray);
            return true;
        }
        if (bl) {
            collection = this.packetQueue;
            synchronized (collection) {
                if (g.a().d() && this.packetQueue.size() > 500) {
                    g.a("[LeakWatch] Found a potential memory leak with BungeeServerInfo.sendData(String, byte[], boolean) - packetQueue is %d in length.", this.packetQueue.size());
                    g.a("[LeakWatch] Action taken: Cleared packetQueue.");
                    this.packetQueue.clear();
                }
                this.packetQueue.add(new PluginMessage(string, byArray, false));
            }
        }
        return false;
    }

    public void cachePing(ServerPing serverPing) {
        if (ProxyServer.getInstance().getConfig().getRemotePingCache() > 0) {
            this.cachedPing = serverPing;
            this.lastPing = System.currentTimeMillis();
        }
    }

    @Override
    public InetSocketAddress getAddress() {
        return (InetSocketAddress)this.socketAddress;
    }

    @Override
    public void ping(Callback<ServerPing> callback) {
        this.ping(callback, ProxyServer.getInstance().getProtocolVersion());
    }

    public void ping(final Callback<ServerPing> callback, final int n2) {
        Preconditions.checkNotNull(callback, "callback");
        int n3 = ProxyServer.getInstance().getConfig().getRemotePingCache();
        if (n3 > 0 && this.cachedPing != null && System.currentTimeMillis() - this.lastPing > (long)n3) {
            this.cachedPing = null;
        }
        if (this.cachedPing != null) {
            callback.done(this.cachedPing, null);
            return;
        }
        ChannelFutureListener channelFutureListener = new ChannelFutureListener(){

            @Override
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                if (channelFuture.isSuccess()) {
                    channelFuture.channel().pipeline().get(HandlerBoss.class).setHandler(new PingHandler(BungeeServerInfo.this, callback, n2));
                } else {
                    callback.done(null, channelFuture.cause());
                }
            }
        };
        Bootstrap bootstrap = ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().channel(PipelineUtils.getChannel(this.socketAddress))).group(BungeeCord.getInstance().workerEventLoopGroup)).handler(PipelineUtils.BASE)).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, BungeeCord.getInstance().getConfig().getRemotePingTimeout())).remoteAddress(this.socketAddress);
        if (this.socketAddress instanceof InetSocketAddress && ((InetSocketAddress)this.socketAddress).isUnresolved()) {
            bootstrap.resolver(aT.a());
        }
        if (g.a().w() && PipelineUtils.usingEpoll()) {
            bootstrap.option(ChannelOption.TCP_FASTOPEN_CONNECT, true);
        }
        bootstrap.connect().addListener(channelFutureListener);
    }

    public BungeeServerInfo(String string, SocketAddress socketAddress, String string2, boolean bl) {
        this.name = string;
        this.socketAddress = socketAddress;
        this.motd = string2;
        this.restricted = bl;
    }

    public String toString() {
        return "BungeeServerInfo(name=" + this.getName() + ", socketAddress=" + this.getSocketAddress() + ", restricted=" + this.isRestricted() + ")";
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public SocketAddress getSocketAddress() {
        return this.socketAddress;
    }

    @Override
    public String getMotd() {
        return this.motd;
    }

    @Override
    public boolean isRestricted() {
        return this.restricted;
    }

    public Queue<DefinedPacket> getPacketQueue() {
        return this.packetQueue;
    }
}

