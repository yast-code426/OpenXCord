/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.query;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import io.github.waterfallmc.waterfall.QueryResult;
import io.github.waterfallmc.waterfall.event.ProxyQueryEvent;
import io.github.waterfallmc.waterfall.utils.FastException;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.socket.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.stream.Collectors;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ListenerInfo;

public class QueryHandler
extends SimpleChannelInboundHandler<DatagramPacket> {
    private final ProxyServer bungee;
    private final ListenerInfo listener;
    private final Random random = new Random();
    private final Cache<InetAddress, QuerySession> sessions = CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
    private static FastException cachedNoSessionException = new FastException("No Session!");

    private void writeShort(ByteBuf byteBuf, int n2) {
        byteBuf.writeShortLE(n2);
    }

    private void writeNumber(ByteBuf byteBuf, int n2) {
        this.writeString(byteBuf, Integer.toString(n2));
    }

    private void writeString(ByteBuf byteBuf, String string) {
        for (char c2 : string.toCharArray()) {
            byteBuf.writeByte(c2);
        }
        byteBuf.writeByte(0);
    }

    @Override
    protected void channelRead0(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket) throws Exception {
        try {
            this.handleMessage(channelHandlerContext, datagramPacket);
        }
        catch (Throwable throwable) {
            this.bungee.getLogger().log(Level.WARNING, "Error whilst handling query packet from " + datagramPacket.sender(), throwable);
        }
    }

    private void handleMessage(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket) {
        int n2;
        ByteBuf byteBuf = (ByteBuf)datagramPacket.content();
        if (byteBuf.readUnsignedByte() != 254 || byteBuf.readUnsignedByte() != 253) {
            this.bungee.getLogger().log(Level.WARNING, "Query - Incorrect magic!: {0}", datagramPacket.sender());
            return;
        }
        ByteBuf byteBuf2 = channelHandlerContext.alloc().buffer();
        DatagramPacket datagramPacket2 = new DatagramPacket(byteBuf2, (InetSocketAddress)datagramPacket.sender());
        byte by = byteBuf.readByte();
        int n3 = byteBuf.readInt();
        if (by == 9) {
            byteBuf2.writeByte(9);
            byteBuf2.writeInt(n3);
            n2 = this.random.nextInt();
            this.sessions.put(((InetSocketAddress)datagramPacket.sender()).getAddress(), new QuerySession(n2, System.currentTimeMillis()));
            this.writeNumber(byteBuf2, n2);
        }
        if (by == 0) {
            n2 = byteBuf.readInt();
            QuerySession querySession = this.sessions.getIfPresent(((InetSocketAddress)datagramPacket.sender()).getAddress());
            if (querySession == null || querySession.getToken() != n2) {
                throw cachedNoSessionException;
            }
            List<String> list = this.bungee.getPlayers().stream().map(CommandSender::getName).collect(Collectors.toList());
            ProxyQueryEvent proxyQueryEvent = new ProxyQueryEvent(this.listener, new QueryResult(this.listener.getMotd(), "SMP", "Waterfall_Proxy", this.bungee.getOnlineCount(), this.listener.getMaxPlayers(), this.listener.getHost().getPort(), this.listener.getHost().getHostString(), "MINECRAFT", list, this.bungee.getGameVersion()));
            QueryResult queryResult = this.bungee.getPluginManager().callEvent(proxyQueryEvent).getResult();
            byteBuf2.writeByte(0);
            byteBuf2.writeInt(n3);
            if (byteBuf.readableBytes() == 0) {
                this.writeString(byteBuf2, queryResult.getMotd());
                this.writeString(byteBuf2, queryResult.getGameType());
                this.writeString(byteBuf2, queryResult.getWorldName());
                this.writeNumber(byteBuf2, queryResult.getOnlinePlayers());
                this.writeNumber(byteBuf2, queryResult.getMaxPlayers());
                this.writeShort(byteBuf2, queryResult.getPort());
                this.writeString(byteBuf2, queryResult.getAddress());
            } else if (byteBuf.readableBytes() == 4) {
                byteBuf2.writeBytes(new byte[]{115, 112, 108, 105, 116, 110, 117, 109, 0, -128, 0});
                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
                linkedHashMap.put("hostname", queryResult.getMotd());
                linkedHashMap.put("gametype", queryResult.getGameType());
                linkedHashMap.put("game_id", queryResult.getGameId());
                linkedHashMap.put("version", queryResult.getVersion());
                linkedHashMap.put("plugins", "");
                linkedHashMap.put("map", queryResult.getWorldName());
                linkedHashMap.put("numplayers", Integer.toString(queryResult.getOnlinePlayers()));
                linkedHashMap.put("maxplayers", Integer.toString(queryResult.getMaxPlayers()));
                linkedHashMap.put("hostport", Integer.toString(queryResult.getPort()));
                linkedHashMap.put("hostip", queryResult.getAddress());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    this.writeString(byteBuf2, (String)entry.getKey());
                    this.writeString(byteBuf2, (String)entry.getValue());
                }
                byteBuf2.writeByte(0);
                this.writeString(byteBuf2, "\u0001player_\u0000");
                queryResult.getPlayers().stream().forEach(string -> this.writeString(byteBuf2, (String)string));
                byteBuf2.writeByte(0);
            } else {
                throw new IllegalStateException("Invalid data request packet");
            }
        }
        channelHandlerContext.writeAndFlush(datagramPacket2);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
        this.bungee.getLogger().log(Level.WARNING, "Error whilst handling query packet from " + channelHandlerContext.channel().remoteAddress(), throwable);
    }

    public QueryHandler(ProxyServer proxyServer, ListenerInfo listenerInfo) {
        this.bungee = proxyServer;
        this.listener = listenerInfo;
    }

    private static class QuerySession {
        private final int token;
        private final long time;

        public QuerySession(int n2, long l2) {
            this.token = n2;
            this.time = l2;
        }

        public int getToken() {
            return this.token;
        }

        public long getTime() {
            return this.time;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof QuerySession)) {
                return false;
            }
            QuerySession querySession = (QuerySession)object;
            if (!querySession.canEqual(this)) {
                return false;
            }
            if (this.getToken() != querySession.getToken()) {
                return false;
            }
            return this.getTime() == querySession.getTime();
        }

        protected boolean canEqual(Object object) {
            return object instanceof QuerySession;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            n3 = n3 * 59 + this.getToken();
            long l2 = this.getTime();
            n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
            return n3;
        }

        public String toString() {
            return "QueryHandler.QuerySession(token=" + this.getToken() + ", time=" + this.getTime() + ")";
        }
    }
}

