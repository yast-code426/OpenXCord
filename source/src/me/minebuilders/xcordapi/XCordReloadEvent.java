/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.xcordapi;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Event;

public class XCordReloadEvent
extends Event {
    private final CommandSender reloader;

    public XCordReloadEvent(CommandSender commandSender) {
        this.reloader = commandSender;
    }

    public CommandSender getReloader() {
        return this.reloader;
    }

    public String toString() {
        return "XCordReloadEvent(reloader=" + this.getReloader() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof XCordReloadEvent)) {
            return false;
        }
        XCordReloadEvent xCordReloadEvent = (XCordReloadEvent)object;
        if (!xCordReloadEvent.canEqual(this)) {
            return false;
        }
        CommandSender commandSender = this.getReloader();
        CommandSender commandSender2 = xCordReloadEvent.getReloader();
        return !(commandSender == null ? commandSender2 != null : !commandSender.equals(commandSender2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof XCordReloadEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        CommandSender commandSender = this.getReloader();
        n3 = n3 * 59 + (commandSender == null ? 43 : commandSender.hashCode());
        return n3;
    }
}

