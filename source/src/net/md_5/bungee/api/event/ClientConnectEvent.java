/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import java.net.SocketAddress;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class ClientConnectEvent
extends Event
implements Cancellable {
    private boolean cancelled;
    private final SocketAddress socketAddress;
    private final ListenerInfo listener;

    public ClientConnectEvent(SocketAddress socketAddress, ListenerInfo listenerInfo) {
        this.socketAddress = socketAddress;
        this.listener = listenerInfo;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public SocketAddress getSocketAddress() {
        return this.socketAddress;
    }

    public ListenerInfo getListener() {
        return this.listener;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public String toString() {
        return "ClientConnectEvent(cancelled=" + this.isCancelled() + ", socketAddress=" + this.getSocketAddress() + ", listener=" + this.getListener() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClientConnectEvent)) {
            return false;
        }
        ClientConnectEvent clientConnectEvent = (ClientConnectEvent)object;
        if (!clientConnectEvent.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != clientConnectEvent.isCancelled()) {
            return false;
        }
        SocketAddress socketAddress = this.getSocketAddress();
        SocketAddress socketAddress2 = clientConnectEvent.getSocketAddress();
        if (socketAddress == null ? socketAddress2 != null : !socketAddress.equals(socketAddress2)) {
            return false;
        }
        ListenerInfo listenerInfo = this.getListener();
        ListenerInfo listenerInfo2 = clientConnectEvent.getListener();
        return !(listenerInfo == null ? listenerInfo2 != null : !((Object)listenerInfo).equals(listenerInfo2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ClientConnectEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        SocketAddress socketAddress = this.getSocketAddress();
        n3 = n3 * 59 + (socketAddress == null ? 43 : socketAddress.hashCode());
        ListenerInfo listenerInfo = this.getListener();
        n3 = n3 * 59 + (listenerInfo == null ? 43 : ((Object)listenerInfo).hashCode());
        return n3;
    }
}

