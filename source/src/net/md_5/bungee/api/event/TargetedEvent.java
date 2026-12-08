/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.plugin.Event;

public abstract class TargetedEvent
extends Event {
    private final Connection sender;
    private final Connection receiver;

    public Connection getSender() {
        return this.sender;
    }

    public Connection getReceiver() {
        return this.receiver;
    }

    public String toString() {
        return "TargetedEvent(sender=" + this.getSender() + ", receiver=" + this.getReceiver() + ")";
    }

    public TargetedEvent(Connection connection, Connection connection2) {
        this.sender = connection;
        this.receiver = connection2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TargetedEvent)) {
            return false;
        }
        TargetedEvent targetedEvent = (TargetedEvent)object;
        if (!targetedEvent.canEqual(this)) {
            return false;
        }
        Connection connection = this.getSender();
        Connection connection2 = targetedEvent.getSender();
        if (connection == null ? connection2 != null : !connection.equals(connection2)) {
            return false;
        }
        Connection connection3 = this.getReceiver();
        Connection connection4 = targetedEvent.getReceiver();
        return !(connection3 == null ? connection4 != null : !connection3.equals(connection4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof TargetedEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        Connection connection = this.getSender();
        n3 = n3 * 59 + (connection == null ? 43 : connection.hashCode());
        Connection connection2 = this.getReceiver();
        n3 = n3 * 59 + (connection2 == null ? 43 : connection2.hashCode());
        return n3;
    }
}

