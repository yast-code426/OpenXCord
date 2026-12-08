/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import java.util.List;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.event.TargetedEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class TabCompleteEvent
extends TargetedEvent
implements Cancellable {
    private boolean cancelled;
    private final String cursor;
    private final List<String> suggestions;

    public TabCompleteEvent(Connection connection, Connection connection2, String string, List<String> list) {
        super(connection, connection2);
        this.cursor = string;
        this.suggestions = list;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public String getCursor() {
        return this.cursor;
    }

    public List<String> getSuggestions() {
        return this.suggestions;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    @Override
    public String toString() {
        return "TabCompleteEvent(super=" + super.toString() + ", cancelled=" + this.isCancelled() + ", cursor=" + this.getCursor() + ", suggestions=" + this.getSuggestions() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TabCompleteEvent)) {
            return false;
        }
        TabCompleteEvent tabCompleteEvent = (TabCompleteEvent)object;
        if (!tabCompleteEvent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        if (this.isCancelled() != tabCompleteEvent.isCancelled()) {
            return false;
        }
        String string = this.getCursor();
        String string2 = tabCompleteEvent.getCursor();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        List<String> list = this.getSuggestions();
        List<String> list2 = tabCompleteEvent.getSuggestions();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof TabCompleteEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        String string = this.getCursor();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        List<String> list = this.getSuggestions();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n3;
    }
}

