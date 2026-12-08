/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Event;

public class ProxyReloadEvent
extends Event {
    private final CommandSender sender;

    public CommandSender getSender() {
        return this.sender;
    }

    public ProxyReloadEvent(CommandSender commandSender) {
        this.sender = commandSender;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ProxyReloadEvent)) {
            return false;
        }
        ProxyReloadEvent proxyReloadEvent = (ProxyReloadEvent)object;
        if (!proxyReloadEvent.canEqual(this)) {
            return false;
        }
        CommandSender commandSender = this.getSender();
        CommandSender commandSender2 = proxyReloadEvent.getSender();
        return !(commandSender == null ? commandSender2 != null : !commandSender.equals(commandSender2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ProxyReloadEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        CommandSender commandSender = this.getSender();
        n3 = n3 * 59 + (commandSender == null ? 43 : commandSender.hashCode());
        return n3;
    }
}

