/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.api.chat.hover.content.Entity;
import net.md_5.bungee.api.chat.hover.content.Item;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.md_5.bungee.chat.ComponentSerializer;

public final class HoverEvent {
    private final Action action;
    private final List<Content> contents;
    private boolean legacy = false;

    public HoverEvent(Action action, Content ... contentArray) {
        Preconditions.checkArgument(contentArray.length != 0, "Must contain at least one content");
        this.action = action;
        this.contents = new ArrayList<Content>();
        for (Content content : contentArray) {
            this.addContent(content);
        }
    }

    @Deprecated
    public HoverEvent(Action action, BaseComponent[] baseComponentArray) {
        this.action = action;
        this.contents = new ArrayList<Text>(Collections.singletonList(new Text(baseComponentArray)));
        this.legacy = true;
    }

    @Deprecated
    public BaseComponent[] getValue() {
        Content content = this.contents.get(0);
        if (content instanceof Text && ((Text)content).getValue() instanceof BaseComponent[]) {
            return (BaseComponent[])((Text)content).getValue();
        }
        TextComponent textComponent = new TextComponent(ComponentSerializer.toString(content));
        return new BaseComponent[]{textComponent};
    }

    public void addContent(Content content) throws UnsupportedOperationException {
        Preconditions.checkArgument(!this.legacy || this.contents.size() == 0, "Legacy HoverEvent may not have more than one content");
        content.assertAction(this.action);
        this.contents.add(content);
    }

    public static Class<?> getClass(Action action, boolean bl) {
        Preconditions.checkArgument(action != null, "action");
        switch (action) {
            case SHOW_TEXT: {
                return bl ? Text[].class : Text.class;
            }
            case SHOW_ENTITY: {
                return bl ? Entity[].class : Entity.class;
            }
            case SHOW_ITEM: {
                return bl ? Item[].class : Item.class;
            }
        }
        throw new UnsupportedOperationException("Action '" + action.name() + " not supported");
    }

    public Action getAction() {
        return this.action;
    }

    public List<Content> getContents() {
        return this.contents;
    }

    public boolean isLegacy() {
        return this.legacy;
    }

    public String toString() {
        return "HoverEvent(action=" + (Object)((Object)this.getAction()) + ", contents=" + this.getContents() + ", legacy=" + this.isLegacy() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof HoverEvent)) {
            return false;
        }
        HoverEvent hoverEvent = (HoverEvent)object;
        if (this.isLegacy() != hoverEvent.isLegacy()) {
            return false;
        }
        Action action = this.getAction();
        Action action2 = hoverEvent.getAction();
        if (action == null ? action2 != null : !((Object)((Object)action)).equals((Object)action2)) {
            return false;
        }
        List<Content> list = this.getContents();
        List<Content> list2 = hoverEvent.getContents();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isLegacy() ? 79 : 97);
        Action action = this.getAction();
        n3 = n3 * 59 + (action == null ? 43 : ((Object)((Object)action)).hashCode());
        List<Content> list = this.getContents();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n3;
    }

    public HoverEvent(Action action, List<Content> list) {
        this.action = action;
        this.contents = list;
    }

    public void setLegacy(boolean bl) {
        this.legacy = bl;
    }

    public static enum Action {
        SHOW_TEXT,
        SHOW_ITEM,
        SHOW_ENTITY,
        SHOW_ACHIEVEMENT;

    }
}

