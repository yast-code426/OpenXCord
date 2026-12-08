/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat.hover.content;

import net.md_5.bungee.api.chat.HoverEvent;

public abstract class Content {
    public abstract HoverEvent.Action requiredAction();

    public void assertAction(HoverEvent.Action action) throws UnsupportedOperationException {
        if (action != this.requiredAction()) {
            throw new UnsupportedOperationException("Action " + (Object)((Object)action) + " not compatible! Expected " + (Object)((Object)this.requiredAction()));
        }
    }

    public String toString() {
        return "Content()";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Content)) {
            return false;
        }
        Content content = (Content)object;
        return content.canEqual(this);
    }

    protected boolean canEqual(Object object) {
        return object instanceof Content;
    }

    public int hashCode() {
        boolean bl = true;
        return 1;
    }
}

