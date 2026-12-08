/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import java.util.List;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.event.TargetedEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class TabCompleteResponseEvent
extends TargetedEvent
implements Cancellable {
    private boolean cancelled;
    private final List<String> suggestions;

    public TabCompleteResponseEvent(Connection connection, Connection connection2, List<String> list) {
        super(connection, connection2);
        this.suggestions = list;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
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
        return "TabCompleteResponseEvent(super=" + super.toString() + ", cancelled=" + this.isCancelled() + ", suggestions=" + this.getSuggestions() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TabCompleteResponseEvent)) {
            return false;
        }
        TabCompleteResponseEvent tabCompleteResponseEvent = (TabCompleteResponseEvent)object;
        if (!tabCompleteResponseEvent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        if (this.isCancelled() != tabCompleteResponseEvent.isCancelled()) {
            return false;
        }
        List<String> list = this.getSuggestions();
        List<String> list2 = tabCompleteResponseEvent.getSuggestions();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof TabCompleteResponseEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        List<String> list = this.getSuggestions();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n3;
    }
}

