/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat.hover.content;

import java.util.Arrays;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.hover.content.Content;

public class Text
extends Content {
    private final Object value;

    public Text(BaseComponent[] baseComponentArray) {
        this.value = baseComponentArray;
    }

    public Text(BaseComponent baseComponent) {
        this(new BaseComponent[]{baseComponent});
    }

    public Text(String string) {
        this.value = string;
    }

    @Override
    public HoverEvent.Action requiredAction() {
        return HoverEvent.Action.SHOW_TEXT;
    }

    @Override
    public boolean equals(Object object) {
        if (this.value instanceof BaseComponent[]) {
            return object instanceof Text && ((Text)object).value instanceof BaseComponent[] && Arrays.equals((BaseComponent[])this.value, (BaseComponent[])((Text)object).value);
        }
        return this.value.equals(object);
    }

    @Override
    public int hashCode() {
        return this.value instanceof BaseComponent[] ? Arrays.hashCode((BaseComponent[])this.value) : this.value.hashCode();
    }

    public Object getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return "Text(value=" + this.getValue() + ")";
    }
}

