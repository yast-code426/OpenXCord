/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class ServerSwitchEvent
extends Event {
    private final ProxiedPlayer player;
    private final ServerInfo from;

    public ServerSwitchEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo) {
        this.player = proxiedPlayer;
        this.from = serverInfo;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    public ServerInfo getFrom() {
        return this.from;
    }

    public String toString() {
        return "ServerSwitchEvent(player=" + this.getPlayer() + ", from=" + this.getFrom() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerSwitchEvent)) {
            return false;
        }
        ServerSwitchEvent serverSwitchEvent = (ServerSwitchEvent)object;
        if (!serverSwitchEvent.canEqual(this)) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = serverSwitchEvent.getPlayer();
        if (proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2)) {
            return false;
        }
        ServerInfo serverInfo = this.getFrom();
        ServerInfo serverInfo2 = serverSwitchEvent.getFrom();
        return !(serverInfo == null ? serverInfo2 != null : !serverInfo.equals(serverInfo2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerSwitchEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        ServerInfo serverInfo = this.getFrom();
        n3 = n3 * 59 + (serverInfo == null ? 43 : serverInfo.hashCode());
        return n3;
    }
}

