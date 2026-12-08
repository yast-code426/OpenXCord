/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.http;

import com.google.common.base.Preconditions;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.http.DefaultHttpRequest;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpVersion;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.http.HttpInitializer;
import net.md_5.bungee.netty.PipelineUtils;

public class HttpClient {
    public static final int TIMEOUT = 10000;
    private static final Cache<String, InetAddress> addressCache = CacheBuilder.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();

    public static void get(String string, EventLoop eventLoop, final Callback<String> callback) {
        Preconditions.checkNotNull(string, "url");
        Preconditions.checkNotNull(eventLoop, "eventLoop");
        Preconditions.checkNotNull(callback, "callBack");
        final URI uRI = URI.create(string);
        Preconditions.checkNotNull(uRI.getScheme(), "scheme");
        Preconditions.checkNotNull(uRI.getHost(), "host");
        boolean bl = uRI.getScheme().equals("https");
        int n2 = uRI.getPort();
        if (n2 == -1) {
            switch (uRI.getScheme()) {
                case "http": {
                    n2 = 80;
                    break;
                }
                case "https": {
                    n2 = 443;
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown scheme " + uRI.getScheme());
                }
            }
        }
        Object object = new ChannelFutureListener(){

            @Override
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                if (channelFuture.isSuccess()) {
                    String string = uRI.getRawPath() + (uRI.getRawQuery() == null ? "" : "?" + uRI.getRawQuery());
                    DefaultHttpRequest defaultHttpRequest = new DefaultHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.GET, string);
                    defaultHttpRequest.headers().set((CharSequence)HttpHeaderNames.HOST, (Object)uRI.getHost());
                    channelFuture.channel().writeAndFlush(defaultHttpRequest);
                } else {
                    addressCache.invalidate(uRI.getHost());
                    callback.done(null, channelFuture.cause());
                }
            }
        };
        if (ProxyServer.getInstance().getConfig().isUseNettyDnsResolver()) {
            HttpClient.getWithNettyResolver(eventLoop, uRI, n2, (ChannelFutureListener)object, callback, bl);
        } else {
            HttpClient.getWithDefaultResolver(eventLoop, uRI, n2, (ChannelFutureListener)object, callback, bl);
        }
    }

    private static void getWithNettyResolver(EventLoop eventLoop, URI uRI, int n2, ChannelFutureListener channelFutureListener, Callback<String> callback, boolean bl) {
        InetSocketAddress inetSocketAddress = InetSocketAddress.createUnresolved(uRI.getHost(), n2);
        ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().channel(PipelineUtils.getChannel(null))).group(eventLoop)).handler(new HttpInitializer(callback, bl, uRI.getHost(), n2))).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000)).resolver(aT.a()).remoteAddress(inetSocketAddress).connect().addListener(channelFutureListener);
    }

    private static void getWithDefaultResolver(EventLoop eventLoop, URI uRI, int n2, ChannelFutureListener channelFutureListener, Callback<String> callback, boolean bl) {
        InetAddress inetAddress = addressCache.getIfPresent(uRI.getHost());
        if (inetAddress == null) {
            try {
                inetAddress = InetAddress.getByName(uRI.getHost());
            }
            catch (UnknownHostException unknownHostException) {
                callback.done(null, unknownHostException);
                return;
            }
            addressCache.put(uRI.getHost(), inetAddress);
        }
        ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().channel(PipelineUtils.getChannel(null))).group(eventLoop)).handler(new HttpInitializer(callback, bl, uRI.getHost(), n2))).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000)).remoteAddress(inetAddress, n2).connect().addListener(channelFutureListener);
    }

    private HttpClient() {
    }
}

