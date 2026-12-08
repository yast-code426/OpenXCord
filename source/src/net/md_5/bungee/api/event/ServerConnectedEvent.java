/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.plugin.Event;

public class ServerConnectedEvent
extends Event {
    private final ProxiedPlayer player;
    private final Server server;

    public ServerConnectedEvent(ProxiedPlayer proxiedPlayer, Server server) {
        this.player = proxiedPlayer;
        this.server = server;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    public Server getServer() {
        return this.server;
    }

    public String toString() {
        return "ServerConnectedEvent(player=" + this.getPlayer() + ", server=" + this.getServer() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerConnectedEvent)) {
            return false;
        }
        ServerConnectedEvent serverConnectedEvent = (ServerConnectedEvent)object;
        if (!serverConnectedEvent.canEqual(this)) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = serverConnectedEvent.getPlayer();
        if (proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2)) {
            return false;
        }
        Server server = this.getServer();
        Server server2 = serverConnectedEvent.getServer();
        return !(server == null ? server2 != null : !server.equals(server2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerConnectedEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        Server server = this.getServer();
        n3 = n3 * 59 + (server == null ? 43 : server.hashCode());
        return n3;
    }
}

