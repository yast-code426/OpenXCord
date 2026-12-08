/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import java.util.Arrays;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.event.TargetedEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class PluginMessageEvent
extends TargetedEvent
implements Cancellable {
    private boolean cancelled;
    private final String tag;
    private final byte[] data;

    public PluginMessageEvent(Connection connection, Connection connection2, String string, byte[] byArray) {
        super(connection, connection2);
        this.tag = string;
        this.data = byArray;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public String getTag() {
        return this.tag;
    }

    public byte[] getData() {
        return this.data;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    @Override
    public String toString() {
        return "PluginMessageEvent(super=" + super.toString() + ", cancelled=" + this.isCancelled() + ", tag=" + this.getTag() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PluginMessageEvent)) {
            return false;
        }
        PluginMessageEvent pluginMessageEvent = (PluginMessageEvent)object;
        if (!pluginMessageEvent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        if (this.isCancelled() != pluginMessageEvent.isCancelled()) {
            return false;
        }
        String string = this.getTag();
        String string2 = pluginMessageEvent.getTag();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        return Arrays.equals(this.getData(), pluginMessageEvent.getData());
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof PluginMessageEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        String string = this.getTag();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getData());
        return n3;
    }
}

