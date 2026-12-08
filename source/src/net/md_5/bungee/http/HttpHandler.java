/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.http;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.LastHttpContent;
import java.nio.charset.Charset;
import net.md_5.bungee.api.Callback;

public class HttpHandler
extends SimpleChannelInboundHandler<HttpObject> {
    private final Callback<String> callback;
    private final StringBuilder buffer = new StringBuilder(640);

    @Override
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
        try {
            this.callback.done(null, throwable);
        }
        finally {
            channelHandlerContext.channel().pipeline().remove(this);
            channelHandlerContext.channel().close();
        }
    }

    @Override
    protected void channelRead0(ChannelHandlerContext channelHandlerContext, HttpObject httpObject) throws Exception {
        HttpObject httpObject2;
        if (httpObject instanceof HttpResponse) {
            httpObject2 = (HttpResponse)httpObject;
            int n2 = httpObject2.status().code();
            if (n2 == HttpResponseStatus.NO_CONTENT.code()) {
                this.done(channelHandlerContext);
                return;
            }
            if (n2 != HttpResponseStatus.OK.code()) {
                throw new IllegalStateException("Expected HTTP response 200 OK, got " + httpObject2.status());
            }
        }
        if (httpObject instanceof HttpContent) {
            httpObject2 = (HttpContent)httpObject;
            this.buffer.append(httpObject2.content().toString(Charset.forName("UTF-8")));
            if (httpObject instanceof LastHttpContent) {
                this.done(channelHandlerContext);
            }
        }
    }

    private void done(ChannelHandlerContext channelHandlerContext) {
        try {
            this.callback.done(this.buffer.toString(), null);
        }
        finally {
            channelHandlerContext.channel().pipeline().remove(this);
            channelHandlerContext.channel().close();
        }
    }

    public HttpHandler(Callback<String> callback) {
        this.callback = callback;
    }
}

