/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.protocol.packet.Handshake;

public class PlayerHandshakeEvent
extends Event {
    private final PendingConnection connection;
    private final Handshake handshake;

    public PlayerHandshakeEvent(PendingConnection pendingConnection, Handshake handshake) {
        this.connection = pendingConnection;
        this.handshake = handshake;
    }

    public PendingConnection getConnection() {
        return this.connection;
    }

    public Handshake getHandshake() {
        return this.handshake;
    }

    public String toString() {
        return "PlayerHandshakeEvent(connection=" + this.getConnection() + ", handshake=" + this.getHandshake() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerHandshakeEvent)) {
            return false;
        }
        PlayerHandshakeEvent playerHandshakeEvent = (PlayerHandshakeEvent)object;
        if (!playerHandshakeEvent.canEqual(this)) {
            return false;
        }
        PendingConnection pendingConnection = this.getConnection();
        PendingConnection pendingConnection2 = playerHandshakeEvent.getConnection();
        if (pendingConnection == null ? pendingConnection2 != null : !pendingConnection.equals(pendingConnection2)) {
            return false;
        }
        Handshake handshake = this.getHandshake();
        Handshake handshake2 = playerHandshakeEvent.getHandshake();
        return !(handshake == null ? handshake2 != null : !((Object)handshake).equals(handshake2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerHandshakeEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        PendingConnection pendingConnection = this.getConnection();
        n3 = n3 * 59 + (pendingConnection == null ? 43 : pendingConnection.hashCode());
        Handshake handshake = this.getHandshake();
        n3 = n3 * 59 + (handshake == null ? 43 : ((Object)handshake).hashCode());
        return n3;
    }
}

