/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat.hover.content;

import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ItemTag;
import net.md_5.bungee.api.chat.hover.content.Content;

public class Item
extends Content {
    private String id;
    private int count = -1;
    private ItemTag tag;

    @Override
    public HoverEvent.Action requiredAction() {
        return HoverEvent.Action.SHOW_ITEM;
    }

    public String getId() {
        return this.id;
    }

    public int getCount() {
        return this.count;
    }

    public ItemTag getTag() {
        return this.tag;
    }

    public void setId(String string) {
        this.id = string;
    }

    public void setCount(int n2) {
        this.count = n2;
    }

    public void setTag(ItemTag itemTag) {
        this.tag = itemTag;
    }

    public Item(String string, int n2, ItemTag itemTag) {
        this.id = string;
        this.count = n2;
        this.tag = itemTag;
    }

    @Override
    public String toString() {
        return "Item(id=" + this.getId() + ", count=" + this.getCount() + ", tag=" + this.getTag() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Item)) {
            return false;
        }
        Item item = (Item)object;
        if (!item.canEqual(this)) {
            return false;
        }
        if (this.getCount() != item.getCount()) {
            return false;
        }
        String string = this.getId();
        String string2 = item.getId();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        ItemTag itemTag = this.getTag();
        ItemTag itemTag2 = item.getTag();
        return !(itemTag == null ? itemTag2 != null : !((Object)itemTag).equals(itemTag2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof Item;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getCount();
        String string = this.getId();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        ItemTag itemTag = this.getTag();
        n3 = n3 * 59 + (itemTag == null ? 43 : ((Object)itemTag).hashCode());
        return n3;
    }
}

