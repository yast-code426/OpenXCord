/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee.api.event;

import lombok.NonNull;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class ServerDisconnectEvent
extends Event {
    @NonNull
    private final ProxiedPlayer player;
    @NonNull
    private final ServerInfo target;

    @NonNull
    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    @NonNull
    public ServerInfo getTarget() {
        return this.target;
    }

    public ServerDisconnectEvent(@NonNull ProxiedPlayer proxiedPlayer, @NonNull ServerInfo serverInfo) {
        if (proxiedPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (serverInfo == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        this.player = proxiedPlayer;
        this.target = serverInfo;
    }

    public String toString() {
        return "ServerDisconnectEvent(player=" + this.getPlayer() + ", target=" + this.getTarget() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerDisconnectEvent)) {
            return false;
        }
        ServerDisconnectEvent serverDisconnectEvent = (ServerDisconnectEvent)object;
        if (!serverDisconnectEvent.canEqual(this)) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = serverDisconnectEvent.getPlayer();
        if (proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2)) {
            return false;
        }
        ServerInfo serverInfo = this.getTarget();
        ServerInfo serverInfo2 = serverDisconnectEvent.getTarget();
        return !(serverInfo == null ? serverInfo2 != null : !serverInfo.equals(serverInfo2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerDisconnectEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        ServerInfo serverInfo = this.getTarget();
        n3 = n3 * 59 + (serverInfo == null ? 43 : serverInfo.hashCode());
        return n3;
    }
}

