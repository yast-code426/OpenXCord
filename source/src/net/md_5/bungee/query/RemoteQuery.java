/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.query;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.EventLoopGroup;
import java.net.InetSocketAddress;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.query.QueryHandler;

public class RemoteQuery {
    private final ProxyServer bungee;
    private final ListenerInfo listener;

    public void start(Class<? extends Channel> clazz, InetSocketAddress inetSocketAddress, EventLoopGroup eventLoopGroup, ChannelFutureListener channelFutureListener) {
        ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().channel(clazz)).group(eventLoopGroup)).handler(new QueryHandler(this.bungee, this.listener))).localAddress(inetSocketAddress)).bind().addListener(channelFutureListener);
    }

    public RemoteQuery(ProxyServer proxyServer, ListenerInfo listenerInfo) {
        this.bungee = proxyServer;
        this.listener = listenerInfo;
    }
}

