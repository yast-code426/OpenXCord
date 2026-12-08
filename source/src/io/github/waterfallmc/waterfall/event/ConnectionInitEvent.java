/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.event;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.event.AsyncEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class ConnectionInitEvent
extends AsyncEvent<ConnectionInitEvent>
implements Cancellable {
    private final SocketAddress remoteAddress;
    private final ListenerInfo listener;
    private boolean isCancelled = false;

    public ConnectionInitEvent(SocketAddress socketAddress, ListenerInfo listenerInfo, Callback<ConnectionInitEvent> callback) {
        super(callback);
        this.remoteAddress = socketAddress;
        this.listener = listenerInfo;
    }

    @Override
    public boolean isCancelled() {
        return this.isCancelled;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.isCancelled = bl;
    }

    @Deprecated
    public InetSocketAddress getRemoteAddress() {
        return (InetSocketAddress)this.remoteAddress;
    }

    public SocketAddress getRemoteSocketAddress() {
        return this.remoteAddress;
    }

    @Override
    public String toString() {
        return "ConnectionInitEvent(remoteAddress=" + this.getRemoteAddress() + ", listener=" + this.listener + ", isCancelled=" + this.isCancelled() + ")";
    }
}

