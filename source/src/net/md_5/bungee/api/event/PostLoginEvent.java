/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class PostLoginEvent
extends Event {
    private final ProxiedPlayer player;

    public PostLoginEvent(ProxiedPlayer proxiedPlayer) {
        this.player = proxiedPlayer;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    public String toString() {
        return "PostLoginEvent(player=" + this.getPlayer() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PostLoginEvent)) {
            return false;
        }
        PostLoginEvent postLoginEvent = (PostLoginEvent)object;
        if (!postLoginEvent.canEqual(this)) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = postLoginEvent.getPlayer();
        return !(proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof PostLoginEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        return n3;
    }
}

