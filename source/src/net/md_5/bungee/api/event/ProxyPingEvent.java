/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.event.AsyncEvent;

public class ProxyPingEvent
extends AsyncEvent<ProxyPingEvent> {
    private final PendingConnection connection;
    private ServerPing response;

    public ProxyPingEvent(PendingConnection pendingConnection, ServerPing serverPing, Callback<ProxyPingEvent> callback) {
        super(callback);
        this.connection = pendingConnection;
        this.response = serverPing;
    }

    public PendingConnection getConnection() {
        return this.connection;
    }

    public ServerPing getResponse() {
        return this.response;
    }

    public void setResponse(ServerPing serverPing) {
        this.response = serverPing;
    }

    @Override
    public String toString() {
        return "ProxyPingEvent(connection=" + this.getConnection() + ", response=" + this.getResponse() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ProxyPingEvent)) {
            return false;
        }
        ProxyPingEvent proxyPingEvent = (ProxyPingEvent)object;
        if (!proxyPingEvent.canEqual(this)) {
            return false;
        }
        PendingConnection pendingConnection = this.getConnection();
        PendingConnection pendingConnection2 = proxyPingEvent.getConnection();
        if (pendingConnection == null ? pendingConnection2 != null : !pendingConnection.equals(pendingConnection2)) {
            return false;
        }
        ServerPing serverPing = this.getResponse();
        ServerPing serverPing2 = proxyPingEvent.getResponse();
        return !(serverPing == null ? serverPing2 != null : !((Object)serverPing).equals(serverPing2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof ProxyPingEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        PendingConnection pendingConnection = this.getConnection();
        n3 = n3 * 59 + (pendingConnection == null ? 43 : pendingConnection.hashCode());
        ServerPing serverPing = this.getResponse();
        n3 = n3 * 59 + (serverPing == null ? 43 : ((Object)serverPing).hashCode());
        return n3;
    }
}

