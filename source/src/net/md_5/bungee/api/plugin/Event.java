/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Cancellable;

public abstract class Event {
    public void postCall() {
    }

    public final boolean callEvent() {
        ProxyServer.getInstance().getPluginManager().callEvent(this);
        if (this instanceof Cancellable) {
            return !((Cancellable)((Object)this)).isCancelled();
        }
        return true;
    }
}

