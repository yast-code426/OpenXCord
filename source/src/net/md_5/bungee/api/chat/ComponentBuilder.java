/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.TranslationProvider;

public final class ComponentBuilder {
    private int cursor = -1;
    private final List<BaseComponent> parts = new ArrayList<BaseComponent>();
    private BaseComponent dummy;

    private ComponentBuilder(BaseComponent[] baseComponentArray) {
        for (BaseComponent baseComponent : baseComponentArray) {
            this.parts.add(baseComponent.duplicate());
        }
        this.resetCursor();
    }

    public ComponentBuilder(ComponentBuilder componentBuilder) {
        this(componentBuilder.parts.toArray(new BaseComponent[0]));
    }

    public ComponentBuilder(String string) {
        this(new TextComponent(string));
    }

    public ComponentBuilder(BaseComponent baseComponent) {
        this(new BaseComponent[]{baseComponent});
    }

    private BaseComponent getDummy() {
        if (this.dummy == null) {
            this.dummy = new BaseComponent(){

                @Override
                public BaseComponent duplicate() {
                    return this;
                }
            };
        }
        return this.dummy;
    }

    public ComponentBuilder resetCursor() {
        this.cursor = this.parts.size() - 1;
        return this;
    }

    public ComponentBuilder setCursor(int n2) throws IndexOutOfBoundsException {
        if (this.cursor != n2 && (n2 < 0 || n2 >= this.parts.size())) {
            throw new IndexOutOfBoundsException("Cursor out of bounds (expected between 0 + " + (this.parts.size() - 1) + ")");
        }
        this.cursor = n2;
        return this;
    }

    public ComponentBuilder append(BaseComponent baseComponent) {
        return this.append(baseComponent, FormatRetention.ALL);
    }

    public ComponentBuilder append(BaseComponent baseComponent, FormatRetention formatRetention) {
        BaseComponent baseComponent2;
        BaseComponent baseComponent3 = baseComponent2 = this.parts.isEmpty() ? null : this.parts.get(this.parts.size() - 1);
        if (baseComponent2 == null) {
            baseComponent2 = this.dummy;
            this.dummy = null;
        }
        if (baseComponent2 != null && !baseComponent.isReset()) {
            baseComponent.copyFormatting(baseComponent2, formatRetention, false);
        }
        this.parts.add(baseComponent);
        this.resetCursor();
        return this;
    }

    public ComponentBuilder append(BaseComponent[] baseComponentArray) {
        return this.append(baseComponentArray, FormatRetention.ALL);
    }

    public ComponentBuilder append(BaseComponent[] baseComponentArray, FormatRetention formatRetention) {
        Preconditions.checkArgument(baseComponentArray.length != 0, "No components to append");
        for (BaseComponent baseComponent : baseComponentArray) {
            this.append(baseComponent, formatRetention);
        }
        return this;
    }

    public ComponentBuilder append(TranslationProvider translationProvider) {
        return this.append(translationProvider, FormatRetention.ALL);
    }

    public ComponentBuilder append(TranslationProvider translationProvider, FormatRetention formatRetention) {
        return this.append(translationProvider.asTranslatableComponent(), formatRetention);
    }

    public ComponentBuilder append(String string) {
        return this.append(string, FormatRetention.ALL);
    }

    public ComponentBuilder appendLegacy(String string) {
        return this.append(TextComponent.fromLegacyText(string));
    }

    public ComponentBuilder append(String string, FormatRetention formatRetention) {
        return this.append(new TextComponent(string), formatRetention);
    }

    public ComponentBuilder append(Joiner joiner) {
        return joiner.join(this, FormatRetention.ALL);
    }

    public ComponentBuilder append(Joiner joiner, FormatRetention formatRetention) {
        return joiner.join(this, formatRetention);
    }

    public void removeComponent(int n2) throws IndexOutOfBoundsException {
        if (this.parts.remove(n2) != null) {
            this.resetCursor();
        }
    }

    public BaseComponent getComponent(int n2) throws IndexOutOfBoundsException {
        return this.parts.get(n2);
    }

    public BaseComponent getCurrentComponent() {
        return this.cursor == -1 ? this.getDummy() : this.parts.get(this.cursor);
    }

    public ComponentBuilder color(ChatColor chatColor) {
        this.getCurrentComponent().setColor(chatColor);
        return this;
    }

    public ComponentBuilder font(String string) {
        this.getCurrentComponent().setFont(string);
        return this;
    }

    public ComponentBuilder bold(boolean bl) {
        this.getCurrentComponent().setBold(bl);
        return this;
    }

    public ComponentBuilder italic(boolean bl) {
        this.getCurrentComponent().setItalic(bl);
        return this;
    }

    public ComponentBuilder underlined(boolean bl) {
        this.getCurrentComponent().setUnderlined(bl);
        return this;
    }

    public ComponentBuilder strikethrough(boolean bl) {
        this.getCurrentComponent().setStrikethrough(bl);
        return this;
    }

    public ComponentBuilder obfuscated(boolean bl) {
        this.getCurrentComponent().setObfuscated(bl);
        return this;
    }

    public ComponentBuilder style(ComponentStyle componentStyle) {
        this.getCurrentComponent().applyStyle(componentStyle);
        return this;
    }

    public ComponentBuilder insertion(String string) {
        this.getCurrentComponent().setInsertion(string);
        return this;
    }

    public ComponentBuilder event(ClickEvent clickEvent) {
        this.getCurrentComponent().setClickEvent(clickEvent);
        return this;
    }

    public ComponentBuilder event(HoverEvent hoverEvent) {
        this.getCurrentComponent().setHoverEvent(hoverEvent);
        return this;
    }

    public ComponentBuilder reset() {
        return this.retain(FormatRetention.NONE);
    }

    public ComponentBuilder retain(FormatRetention formatRetention) {
        this.getCurrentComponent().retain(formatRetention);
        return this;
    }

    public BaseComponent build() {
        TextComponent textComponent = new TextComponent();
        if (!this.parts.isEmpty()) {
            ArrayList<BaseComponent> arrayList = new ArrayList<BaseComponent>(this.parts);
            arrayList.replaceAll(BaseComponent::duplicate);
            textComponent.setExtra(arrayList);
        }
        return textComponent;
    }

    public BaseComponent[] create() {
        BaseComponent[] baseComponentArray = new BaseComponent[this.parts.size()];
        int n2 = 0;
        for (BaseComponent baseComponent : this.parts) {
            baseComponentArray[n2++] = baseComponent.duplicate();
        }
        return baseComponentArray;
    }

    public ComponentBuilder() {
    }

    public int getCursor() {
        return this.cursor;
    }

    public List<BaseComponent> getParts() {
        return this.parts;
    }

    public static enum FormatRetention {
        NONE,
        FORMATTING,
        EVENTS,
        ALL;

    }

    public static interface Joiner {
        public ComponentBuilder join(ComponentBuilder var1, FormatRetention var2);
    }
}

