/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

public final class ClickEvent {
    private final Action action;
    private final String value;

    public Action getAction() {
        return this.action;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return "ClickEvent(action=" + (Object)((Object)this.getAction()) + ", value=" + this.getValue() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClickEvent)) {
            return false;
        }
        ClickEvent clickEvent = (ClickEvent)object;
        Action action = this.getAction();
        Action action2 = clickEvent.getAction();
        if (action == null ? action2 != null : !((Object)((Object)action)).equals((Object)action2)) {
            return false;
        }
        String string = this.getValue();
        String string2 = clickEvent.getValue();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        Action action = this.getAction();
        n3 = n3 * 59 + (action == null ? 43 : ((Object)((Object)action)).hashCode());
        String string = this.getValue();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }

    public ClickEvent(Action action, String string) {
        this.action = action;
        this.value = string;
    }

    public static enum Action {
        OPEN_URL,
        OPEN_FILE,
        RUN_COMMAND,
        SUGGEST_COMMAND,
        CHANGE_PAGE,
        COPY_TO_CLIPBOARD;

    }
}

