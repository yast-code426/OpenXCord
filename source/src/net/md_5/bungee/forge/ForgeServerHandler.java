/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.forge;

import java.util.ArrayDeque;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.forge.ForgeLogger;
import net.md_5.bungee.forge.ForgeServerHandshakeState;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.protocol.packet.PluginMessage;

public class ForgeServerHandler {
    private final UserConnection con;
    private final ChannelWrapper ch;
    private final ServerInfo serverInfo;
    private ForgeServerHandshakeState state = ForgeServerHandshakeState.START;
    private boolean serverForge = false;
    private final ArrayDeque<PluginMessage> packetQueue = new ArrayDeque();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void handle(PluginMessage pluginMessage) throws IllegalArgumentException {
        if (!pluginMessage.getTag().equalsIgnoreCase("FML|HS") && !pluginMessage.getTag().equalsIgnoreCase("FORGE")) {
            throw new IllegalArgumentException("Expecting a Forge REGISTER or FML Handshake packet.");
        }
        pluginMessage.setAllowExtendedPacket(true);
        ForgeServerHandshakeState forgeServerHandshakeState = this.state;
        this.packetQueue.add(pluginMessage);
        this.state = (ForgeServerHandshakeState)this.state.send(pluginMessage, this.con);
        if (this.state == ForgeServerHandshakeState.DONE || this.state != forgeServerHandshakeState) {
            ArrayDeque<PluginMessage> arrayDeque = this.packetQueue;
            synchronized (arrayDeque) {
                while (!this.packetQueue.isEmpty()) {
                    ForgeLogger.logServer(ForgeLogger.LogDirection.SENDING, forgeServerHandshakeState.name(), this.packetQueue.getFirst());
                    this.con.getForgeClientHandler().receive(this.packetQueue.removeFirst());
                }
            }
        }
    }

    public void receive(PluginMessage pluginMessage) throws IllegalArgumentException {
        this.state = (ForgeServerHandshakeState)this.state.handle(pluginMessage, this.ch);
    }

    public void setServerAsForgeServer() {
        this.serverForge = true;
    }

    public ForgeServerHandler(UserConnection userConnection, ChannelWrapper channelWrapper, ServerInfo serverInfo) {
        this.con = userConnection;
        this.ch = channelWrapper;
        this.serverInfo = serverInfo;
    }

    public ChannelWrapper getCh() {
        return this.ch;
    }

    ServerInfo getServerInfo() {
        return this.serverInfo;
    }

    public ForgeServerHandshakeState getState() {
        return this.state;
    }

    public boolean isServerForge() {
        return this.serverForge;
    }
}

