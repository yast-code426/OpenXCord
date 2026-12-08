/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import net.md_5.bungee.api.CommandSender;

public abstract class Command {
    private final String name;
    private final String permission;
    private final String[] aliases;
    private String permissionMessage;

    public Command(String string) {
        this(string, null, new String[0]);
    }

    public Command(String string, String string2, String ... stringArray) {
        Preconditions.checkArgument(string != null, "name");
        this.name = string;
        this.permission = string2;
        this.aliases = stringArray;
        this.permissionMessage = null;
    }

    public abstract void execute(CommandSender var1, String[] var2);

    public boolean hasPermission(CommandSender commandSender) {
        return this.permission == null || this.permission.isEmpty() || commandSender.hasPermission(this.permission);
    }

    public String getName() {
        return this.name;
    }

    public String getPermission() {
        return this.permission;
    }

    public String[] getAliases() {
        return this.aliases;
    }

    public String getPermissionMessage() {
        return this.permissionMessage;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Command)) {
            return false;
        }
        Command command = (Command)object;
        if (!command.canEqual(this)) {
            return false;
        }
        String string = this.getName();
        String string2 = command.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getPermission();
        String string4 = command.getPermission();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        if (!Arrays.deepEquals(this.getAliases(), command.getAliases())) {
            return false;
        }
        String string5 = this.getPermissionMessage();
        String string6 = command.getPermissionMessage();
        return !(string5 == null ? string6 != null : !string5.equals(string6));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Command;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getPermission();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        n3 = n3 * 59 + Arrays.deepHashCode(this.getAliases());
        String string3 = this.getPermissionMessage();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        return n3;
    }

    public String toString() {
        return "Command(name=" + this.getName() + ", permission=" + this.getPermission() + ", aliases=" + Arrays.deepToString(this.getAliases()) + ", permissionMessage=" + this.getPermissionMessage() + ")";
    }

    protected void setPermissionMessage(String string) {
        this.permissionMessage = string;
    }
}

