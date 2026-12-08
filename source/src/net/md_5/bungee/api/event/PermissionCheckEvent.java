/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Event;

public class PermissionCheckEvent
extends Event {
    private final CommandSender sender;
    private final String permission;
    private boolean hasPermission;

    public boolean hasPermission() {
        return this.hasPermission;
    }

    public CommandSender getSender() {
        return this.sender;
    }

    public String getPermission() {
        return this.permission;
    }

    public void setHasPermission(boolean bl) {
        this.hasPermission = bl;
    }

    public PermissionCheckEvent(CommandSender commandSender, String string, boolean bl) {
        this.sender = commandSender;
        this.permission = string;
        this.hasPermission = bl;
    }

    public String toString() {
        return "PermissionCheckEvent(sender=" + this.getSender() + ", permission=" + this.getPermission() + ", hasPermission=" + this.hasPermission + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PermissionCheckEvent)) {
            return false;
        }
        PermissionCheckEvent permissionCheckEvent = (PermissionCheckEvent)object;
        if (!permissionCheckEvent.canEqual(this)) {
            return false;
        }
        if (this.hasPermission != permissionCheckEvent.hasPermission) {
            return false;
        }
        CommandSender commandSender = this.getSender();
        CommandSender commandSender2 = permissionCheckEvent.getSender();
        if (commandSender == null ? commandSender2 != null : !commandSender.equals(commandSender2)) {
            return false;
        }
        String string = this.getPermission();
        String string2 = permissionCheckEvent.getPermission();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof PermissionCheckEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.hasPermission ? 79 : 97);
        CommandSender commandSender = this.getSender();
        n3 = n3 * 59 + (commandSender == null ? 43 : commandSender.hashCode());
        String string = this.getPermission();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

