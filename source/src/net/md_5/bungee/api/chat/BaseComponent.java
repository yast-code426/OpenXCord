/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import java.util.ArrayList;
import java.util.List;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;

public abstract class BaseComponent {
    BaseComponent parent;
    private ComponentStyle style = new ComponentStyle();
    private String insertion;
    private List<BaseComponent> extra;
    private ClickEvent clickEvent;
    private HoverEvent hoverEvent;
    private transient boolean reset;

    @Deprecated
    public BaseComponent() {
    }

    BaseComponent(BaseComponent baseComponent) {
        this.copyFormatting(baseComponent, ComponentBuilder.FormatRetention.ALL, true);
        if (baseComponent.getExtra() != null) {
            for (BaseComponent baseComponent2 : baseComponent.getExtra()) {
                this.addExtra(baseComponent2.duplicate());
            }
        }
    }

    public void copyFormatting(BaseComponent baseComponent) {
        this.copyFormatting(baseComponent, ComponentBuilder.FormatRetention.ALL, true);
    }

    public void copyFormatting(BaseComponent baseComponent, boolean bl) {
        this.copyFormatting(baseComponent, ComponentBuilder.FormatRetention.ALL, bl);
    }

    public void copyFormatting(BaseComponent baseComponent, ComponentBuilder.FormatRetention formatRetention, boolean bl) {
        if (formatRetention == ComponentBuilder.FormatRetention.EVENTS || formatRetention == ComponentBuilder.FormatRetention.ALL) {
            if (bl || this.clickEvent == null) {
                this.setClickEvent(baseComponent.getClickEvent());
            }
            if (bl || this.hoverEvent == null) {
                this.setHoverEvent(baseComponent.getHoverEvent());
            }
        }
        if (formatRetention == ComponentBuilder.FormatRetention.FORMATTING || formatRetention == ComponentBuilder.FormatRetention.ALL) {
            if (bl || !this.style.hasColor()) {
                this.setColor(baseComponent.getColorRaw());
            }
            if (bl || !this.style.hasFont()) {
                this.setFont(baseComponent.getFontRaw());
            }
            if (bl || this.style.isBoldRaw() == null) {
                this.setBold(baseComponent.isBoldRaw());
            }
            if (bl || this.style.isItalicRaw() == null) {
                this.setItalic(baseComponent.isItalicRaw());
            }
            if (bl || this.style.isUnderlinedRaw() == null) {
                this.setUnderlined(baseComponent.isUnderlinedRaw());
            }
            if (bl || this.style.isStrikethroughRaw() == null) {
                this.setStrikethrough(baseComponent.isStrikethroughRaw());
            }
            if (bl || this.style.isObfuscatedRaw() == null) {
                this.setObfuscated(baseComponent.isObfuscatedRaw());
            }
            if (bl || this.insertion == null) {
                this.setInsertion(baseComponent.getInsertion());
            }
        }
    }

    public void retain(ComponentBuilder.FormatRetention formatRetention) {
        if (formatRetention == ComponentBuilder.FormatRetention.FORMATTING || formatRetention == ComponentBuilder.FormatRetention.NONE) {
            this.setClickEvent(null);
            this.setHoverEvent(null);
        }
        if (formatRetention == ComponentBuilder.FormatRetention.EVENTS || formatRetention == ComponentBuilder.FormatRetention.NONE) {
            this.setColor(null);
            this.setBold(null);
            this.setItalic(null);
            this.setUnderlined(null);
            this.setStrikethrough(null);
            this.setObfuscated(null);
            this.setInsertion(null);
        }
    }

    public abstract BaseComponent duplicate();

    @Deprecated
    public BaseComponent duplicateWithoutFormatting() {
        BaseComponent baseComponent = this.duplicate();
        baseComponent.retain(ComponentBuilder.FormatRetention.NONE);
        return baseComponent;
    }

    public static String toLegacyText(BaseComponent ... baseComponentArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (BaseComponent baseComponent : baseComponentArray) {
            stringBuilder.append(baseComponent.toLegacyText());
        }
        return stringBuilder.toString();
    }

    public static String toPlainText(BaseComponent ... baseComponentArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (BaseComponent baseComponent : baseComponentArray) {
            stringBuilder.append(baseComponent.toPlainText());
        }
        return stringBuilder.toString();
    }

    public void setStyle(ComponentStyle componentStyle) {
        this.style = componentStyle != null ? componentStyle.clone() : new ComponentStyle();
    }

    public void setColor(ChatColor chatColor) {
        this.style.setColor(chatColor);
    }

    public ChatColor getColor() {
        if (!this.style.hasColor()) {
            if (this.parent == null) {
                return ChatColor.WHITE;
            }
            return this.parent.getColor();
        }
        return this.style.getColor();
    }

    public ChatColor getColorRaw() {
        return this.style.getColor();
    }

    public void setFont(String string) {
        this.style.setFont(string);
    }

    public String getFont() {
        if (!this.style.hasFont()) {
            if (this.parent == null) {
                return null;
            }
            return this.parent.getFont();
        }
        return this.style.getFont();
    }

    public String getFontRaw() {
        return this.style.getFont();
    }

    public void setBold(Boolean bl) {
        this.style.setBold(bl);
    }

    public boolean isBold() {
        if (this.style.isBoldRaw() == null) {
            return this.parent != null && this.parent.isBold();
        }
        return this.style.isBold();
    }

    public Boolean isBoldRaw() {
        return this.style.isBoldRaw();
    }

    public void setItalic(Boolean bl) {
        this.style.setItalic(bl);
    }

    public boolean isItalic() {
        if (this.style.isItalicRaw() == null) {
            return this.parent != null && this.parent.isItalic();
        }
        return this.style.isItalic();
    }

    public Boolean isItalicRaw() {
        return this.style.isItalicRaw();
    }

    public void setUnderlined(Boolean bl) {
        this.style.setUnderlined(bl);
    }

    public boolean isUnderlined() {
        if (this.style.isUnderlinedRaw() == null) {
            return this.parent != null && this.parent.isUnderlined();
        }
        return this.style.isUnderlined();
    }

    public Boolean isUnderlinedRaw() {
        return this.style.isUnderlinedRaw();
    }

    public void setStrikethrough(Boolean bl) {
        this.style.setStrikethrough(bl);
    }

    public boolean isStrikethrough() {
        if (this.style.isStrikethroughRaw() == null) {
            return this.parent != null && this.parent.isStrikethrough();
        }
        return this.style.isStrikethrough();
    }

    public Boolean isStrikethroughRaw() {
        return this.style.isStrikethroughRaw();
    }

    public void setObfuscated(Boolean bl) {
        this.style.setObfuscated(bl);
    }

    public boolean isObfuscated() {
        if (this.style.isObfuscatedRaw() == null) {
            return this.parent != null && this.parent.isObfuscated();
        }
        return this.style.isObfuscated();
    }

    public Boolean isObfuscatedRaw() {
        return this.style.isObfuscatedRaw();
    }

    public void applyStyle(ComponentStyle componentStyle) {
        if (componentStyle.hasColor()) {
            this.setColor(componentStyle.getColor());
        }
        if (componentStyle.hasFont()) {
            this.setFont(componentStyle.getFont());
        }
        if (componentStyle.isBoldRaw() != null) {
            this.setBold(componentStyle.isBoldRaw());
        }
        if (componentStyle.isItalicRaw() != null) {
            this.setItalic(componentStyle.isItalicRaw());
        }
        if (componentStyle.isUnderlinedRaw() != null) {
            this.setUnderlined(componentStyle.isUnderlinedRaw());
        }
        if (componentStyle.isStrikethroughRaw() != null) {
            this.setStrikethrough(componentStyle.isStrikethroughRaw());
        }
        if (componentStyle.isObfuscatedRaw() != null) {
            this.setObfuscated(componentStyle.isObfuscatedRaw());
        }
    }

    public void setExtra(List<BaseComponent> list) {
        for (BaseComponent baseComponent : list) {
            baseComponent.parent = this;
        }
        this.extra = list;
    }

    public void addExtra(String string) {
        this.addExtra(new TextComponent(string));
    }

    public void addExtra(BaseComponent baseComponent) {
        if (this.extra == null) {
            this.extra = new ArrayList<BaseComponent>();
        }
        baseComponent.parent = this;
        this.extra.add(baseComponent);
    }

    public boolean hasStyle() {
        return !this.style.isEmpty();
    }

    public boolean hasFormatting() {
        return this.hasStyle() || this.insertion != null || this.hoverEvent != null || this.clickEvent != null;
    }

    public String toPlainText() {
        StringBuilder stringBuilder = new StringBuilder();
        this.toPlainText(stringBuilder);
        return stringBuilder.toString();
    }

    void toPlainText(StringBuilder stringBuilder) {
        if (this.extra != null) {
            for (BaseComponent baseComponent : this.extra) {
                baseComponent.toPlainText(stringBuilder);
            }
        }
    }

    public String toLegacyText() {
        StringBuilder stringBuilder = new StringBuilder();
        this.toLegacyText(stringBuilder);
        return stringBuilder.toString();
    }

    void toLegacyText(StringBuilder stringBuilder) {
        if (this.extra != null) {
            for (BaseComponent baseComponent : this.extra) {
                baseComponent.toLegacyText(stringBuilder);
            }
        }
    }

    void addFormat(StringBuilder stringBuilder) {
        if (this.style.hasColor() || this.parent != null) {
            stringBuilder.append(this.getColor());
        }
        if (this.isBold()) {
            stringBuilder.append(ChatColor.BOLD);
        }
        if (this.isItalic()) {
            stringBuilder.append(ChatColor.ITALIC);
        }
        if (this.isUnderlined()) {
            stringBuilder.append(ChatColor.UNDERLINE);
        }
        if (this.isStrikethrough()) {
            stringBuilder.append(ChatColor.STRIKETHROUGH);
        }
        if (this.isObfuscated()) {
            stringBuilder.append(ChatColor.MAGIC);
        }
    }

    public void setInsertion(String string) {
        this.insertion = string;
    }

    public void setClickEvent(ClickEvent clickEvent) {
        this.clickEvent = clickEvent;
    }

    public void setHoverEvent(HoverEvent hoverEvent) {
        this.hoverEvent = hoverEvent;
    }

    public void setReset(boolean bl) {
        this.reset = bl;
    }

    public String toString() {
        return "BaseComponent(style=" + this.getStyle() + ", insertion=" + this.getInsertion() + ", extra=" + this.getExtra() + ", clickEvent=" + this.getClickEvent() + ", hoverEvent=" + this.getHoverEvent() + ", reset=" + this.isReset() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BaseComponent)) {
            return false;
        }
        BaseComponent baseComponent = (BaseComponent)object;
        if (!baseComponent.canEqual(this)) {
            return false;
        }
        ComponentStyle componentStyle = this.getStyle();
        ComponentStyle componentStyle2 = baseComponent.getStyle();
        if (componentStyle == null ? componentStyle2 != null : !((Object)componentStyle).equals(componentStyle2)) {
            return false;
        }
        String string = this.getInsertion();
        String string2 = baseComponent.getInsertion();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        List<BaseComponent> list = this.getExtra();
        List<BaseComponent> list2 = baseComponent.getExtra();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        ClickEvent clickEvent = this.getClickEvent();
        ClickEvent clickEvent2 = baseComponent.getClickEvent();
        if (clickEvent == null ? clickEvent2 != null : !((Object)clickEvent).equals(clickEvent2)) {
            return false;
        }
        HoverEvent hoverEvent = this.getHoverEvent();
        HoverEvent hoverEvent2 = baseComponent.getHoverEvent();
        return !(hoverEvent == null ? hoverEvent2 != null : !((Object)hoverEvent).equals(hoverEvent2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof BaseComponent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ComponentStyle componentStyle = this.getStyle();
        n3 = n3 * 59 + (componentStyle == null ? 43 : ((Object)componentStyle).hashCode());
        String string = this.getInsertion();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        List<BaseComponent> list = this.getExtra();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        ClickEvent clickEvent = this.getClickEvent();
        n3 = n3 * 59 + (clickEvent == null ? 43 : ((Object)clickEvent).hashCode());
        HoverEvent hoverEvent = this.getHoverEvent();
        n3 = n3 * 59 + (hoverEvent == null ? 43 : ((Object)hoverEvent).hashCode());
        return n3;
    }

    public ComponentStyle getStyle() {
        return this.style;
    }

    public String getInsertion() {
        return this.insertion;
    }

    public List<BaseComponent> getExtra() {
        return this.extra;
    }

    public ClickEvent getClickEvent() {
        return this.clickEvent;
    }

    public HoverEvent getHoverEvent() {
        return this.hoverEvent;
    }

    public boolean isReset() {
        return this.reset;
    }
}

