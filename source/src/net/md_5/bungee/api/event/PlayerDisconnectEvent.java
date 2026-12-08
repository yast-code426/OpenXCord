/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class PlayerDisconnectEvent
extends Event {
    private final ProxiedPlayer player;

    public PlayerDisconnectEvent(ProxiedPlayer proxiedPlayer) {
        this.player = proxiedPlayer;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    public String toString() {
        return "PlayerDisconnectEvent(player=" + this.getPlayer() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerDisconnectEvent)) {
            return false;
        }
        PlayerDisconnectEvent playerDisconnectEvent = (PlayerDisconnectEvent)object;
        if (!playerDisconnectEvent.canEqual(this)) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = playerDisconnectEvent.getPlayer();
        return !(proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerDisconnectEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        return n3;
    }
}

