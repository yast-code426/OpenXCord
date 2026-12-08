/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api;

import com.google.common.base.Preconditions;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ReconnectHandler;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public abstract class AbstractReconnectHandler
implements ReconnectHandler {
    @Override
    public ServerInfo getServer(ProxiedPlayer proxiedPlayer) {
        ServerInfo serverInfo = AbstractReconnectHandler.getForcedHost(proxiedPlayer.getPendingConnection());
        if (serverInfo == null) {
            serverInfo = this.getStoredServer(proxiedPlayer);
            if (serverInfo == null) {
                serverInfo = ProxyServer.getInstance().getServerInfo(proxiedPlayer.getPendingConnection().getListener().getDefaultServer());
            }
            Preconditions.checkState(serverInfo != null, "Default server not defined");
        }
        return serverInfo;
    }

    public static ServerInfo getForcedHost(PendingConnection pendingConnection) {
        if (pendingConnection.getVirtualHost() == null) {
            return null;
        }
        String string = pendingConnection.getListener().getForcedHosts().get(pendingConnection.getVirtualHost().getHostString());
        if (string == null && pendingConnection.getListener().isForceDefault()) {
            string = pendingConnection.getListener().getDefaultServer();
        }
        return ProxyServer.getInstance().getServerInfo(string);
    }

    protected abstract ServerInfo getStoredServer(ProxiedPlayer var1);
}

