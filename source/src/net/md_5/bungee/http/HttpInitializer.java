/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.http;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.SslHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLEngine;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.http.HttpHandler;

public class HttpInitializer
extends ChannelInitializer<Channel> {
    private final Callback<String> callback;
    private final boolean ssl;
    private final String host;
    private final int port;

    @Override
    protected void initChannel(Channel channel) throws Exception {
        channel.pipeline().addLast("timeout", (ChannelHandler)new ReadTimeoutHandler(10000L, TimeUnit.MILLISECONDS));
        if (this.ssl) {
            SSLEngine sSLEngine = SslContextBuilder.forClient().build().newEngine(channel.alloc(), this.host, this.port);
            channel.pipeline().addLast("ssl", (ChannelHandler)new SslHandler(sSLEngine));
        }
        channel.pipeline().addLast("http", (ChannelHandler)new HttpClientCodec());
        channel.pipeline().addLast("handler", (ChannelHandler)new HttpHandler(this.callback));
    }

    public HttpInitializer(Callback<String> callback, boolean bl, String string, int n2) {
        this.callback = callback;
        this.ssl = bl;
        this.host = string;
        this.port = n2;
    }
}

