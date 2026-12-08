/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.event.TargetedEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class ChatEvent
extends TargetedEvent
implements Cancellable {
    private boolean cancelled;
    private String message;

    public ChatEvent(Connection connection, Connection connection2, String string) {
        super(connection, connection2);
        this.message = string;
    }

    public boolean isCommand() {
        return this.message.length() > 0 && this.message.charAt(0) == '/';
    }

    public boolean isProxyCommand() {
        if (!this.isCommand()) {
            return false;
        }
        int n2 = this.message.indexOf(" ");
        String string = n2 == -1 ? this.message.substring(1) : this.message.substring(1, n2);
        CommandSender commandSender = this.getSender() instanceof CommandSender ? (CommandSender)((Object)this.getSender()) : null;
        return ProxyServer.getInstance().getPluginManager().isExecutableCommand(string, commandSender);
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public void setMessage(String string) {
        this.message = string;
    }

    @Override
    public String toString() {
        return "ChatEvent(super=" + super.toString() + ", cancelled=" + this.isCancelled() + ", message=" + this.getMessage() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ChatEvent)) {
            return false;
        }
        ChatEvent chatEvent = (ChatEvent)object;
        if (!chatEvent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        if (this.isCancelled() != chatEvent.isCancelled()) {
            return false;
        }
        String string = this.getMessage();
        String string2 = chatEvent.getMessage();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof ChatEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        String string = this.getMessage();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

