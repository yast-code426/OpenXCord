/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee.connection;

import com.google.gson.Gson;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.Handshake;
import net.md_5.bungee.protocol.packet.StatusRequest;
import net.md_5.bungee.protocol.packet.StatusResponse;
import net.md_5.bungee.util.BufUtil;
import net.md_5.bungee.util.QuietException;

public class PingHandler
extends PacketHandler {
    private final ServerInfo target;
    private final Callback<ServerPing> callback;
    private final int protocol;
    private ChannelWrapper channel;

    @Override
    public void connected(ChannelWrapper channelWrapper) throws Exception {
        this.channel = channelWrapper;
        MinecraftEncoder minecraftEncoder = new MinecraftEncoder(Protocol.HANDSHAKE, false, this.protocol);
        channelWrapper.getHandle().pipeline().addAfter("frame-decoder", "packet-decoder", new MinecraftDecoder(Protocol.STATUS, false, ProxyServer.getInstance().getProtocolVersion(), g.a().F()));
        channelWrapper.getHandle().pipeline().addAfter("frame-prepender", "packet-encoder", minecraftEncoder);
        channelWrapper.write(new Handshake(this.protocol, this.target.getAddress().getHostString(), this.target.getAddress().getPort(), 1));
        minecraftEncoder.setProtocol(Protocol.STATUS);
        channelWrapper.write(new StatusRequest());
    }

    @Override
    public void exception(Throwable throwable) throws Exception {
        this.callback.done(null, throwable);
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        if (packetWrapper.packet == null) {
            throw new QuietException("Unexpected packet received during ping process! " + BufUtil.dump(packetWrapper.buf, 16));
        }
    }

    @Override
    @SuppressFBWarnings(value={"UWF_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR"})
    public void handle(StatusResponse statusResponse) throws Exception {
        Gson gson = this.protocol == 4 ? BungeeCord.getInstance().gsonLegacy : BungeeCord.getInstance().gson;
        ServerPing serverPing = gson.fromJson(statusResponse.getResponse(), ServerPing.class);
        ((BungeeServerInfo)this.target).cachePing(serverPing);
        this.callback.done(serverPing, null);
        this.channel.close();
    }

    @Override
    public String toString() {
        return "[Ping Handler] -> " + this.target.getName();
    }

    public PingHandler(ServerInfo serverInfo, Callback<ServerPing> callback, int n2) {
        this.target = serverInfo;
        this.callback = callback;
        this.protocol = n2;
    }
}

