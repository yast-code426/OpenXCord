/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ComponentStyleBuilder;

public final class ComponentStyle
implements Cloneable {
    private ChatColor color;
    private String font;
    private Boolean bold;
    private Boolean italic;
    private Boolean underlined;
    private Boolean strikethrough;
    private Boolean obfuscated;

    public ChatColor getColor() {
        return this.color;
    }

    public boolean hasColor() {
        return this.color != null;
    }

    public String getFont() {
        return this.font;
    }

    public boolean hasFont() {
        return this.font != null;
    }

    public boolean isBold() {
        return this.bold != null && this.bold != false;
    }

    public Boolean isBoldRaw() {
        return this.bold;
    }

    public boolean isItalic() {
        return this.italic != null && this.italic != false;
    }

    public Boolean isItalicRaw() {
        return this.italic;
    }

    public boolean isUnderlined() {
        return this.underlined != null && this.underlined != false;
    }

    public Boolean isUnderlinedRaw() {
        return this.underlined;
    }

    public boolean isStrikethrough() {
        return this.strikethrough != null && this.strikethrough != false;
    }

    public Boolean isStrikethroughRaw() {
        return this.strikethrough;
    }

    public boolean isObfuscated() {
        return this.obfuscated != null && this.obfuscated != false;
    }

    public Boolean isObfuscatedRaw() {
        return this.obfuscated;
    }

    public boolean isEmpty() {
        return this.color == null && this.font == null && this.bold == null && this.italic == null && this.underlined == null && this.strikethrough == null && this.obfuscated == null;
    }

    public ComponentStyle clone() {
        return new ComponentStyle(this.color, this.font, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated);
    }

    public static ComponentStyleBuilder builder() {
        return new ComponentStyleBuilder();
    }

    public static ComponentStyleBuilder builder(ComponentStyle componentStyle) {
        return new ComponentStyleBuilder().color(componentStyle.color).font(componentStyle.font).bold(componentStyle.bold).italic(componentStyle.italic).underlined(componentStyle.underlined).strikethrough(componentStyle.strikethrough).obfuscated(componentStyle.obfuscated);
    }

    public void setColor(ChatColor chatColor) {
        this.color = chatColor;
    }

    public void setFont(String string) {
        this.font = string;
    }

    public void setBold(Boolean bl) {
        this.bold = bl;
    }

    public void setItalic(Boolean bl) {
        this.italic = bl;
    }

    public void setUnderlined(Boolean bl) {
        this.underlined = bl;
    }

    public void setStrikethrough(Boolean bl) {
        this.strikethrough = bl;
    }

    public void setObfuscated(Boolean bl) {
        this.obfuscated = bl;
    }

    public ComponentStyle(ChatColor chatColor, String string, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5) {
        this.color = chatColor;
        this.font = string;
        this.bold = bl;
        this.italic = bl2;
        this.underlined = bl3;
        this.strikethrough = bl4;
        this.obfuscated = bl5;
    }

    public ComponentStyle() {
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ComponentStyle)) {
            return false;
        }
        ComponentStyle componentStyle = (ComponentStyle)object;
        Boolean bl = this.bold;
        Boolean bl2 = componentStyle.bold;
        if (bl == null ? bl2 != null : !((Object)bl).equals(bl2)) {
            return false;
        }
        Boolean bl3 = this.italic;
        Boolean bl4 = componentStyle.italic;
        if (bl3 == null ? bl4 != null : !((Object)bl3).equals(bl4)) {
            return false;
        }
        Boolean bl5 = this.underlined;
        Boolean bl6 = componentStyle.underlined;
        if (bl5 == null ? bl6 != null : !((Object)bl5).equals(bl6)) {
            return false;
        }
        Boolean bl7 = this.strikethrough;
        Boolean bl8 = componentStyle.strikethrough;
        if (bl7 == null ? bl8 != null : !((Object)bl7).equals(bl8)) {
            return false;
        }
        Boolean bl9 = this.obfuscated;
        Boolean bl10 = componentStyle.obfuscated;
        if (bl9 == null ? bl10 != null : !((Object)bl9).equals(bl10)) {
            return false;
        }
        ChatColor chatColor = this.getColor();
        ChatColor chatColor2 = componentStyle.getColor();
        if (chatColor == null ? chatColor2 != null : !((Object)chatColor).equals(chatColor2)) {
            return false;
        }
        String string = this.getFont();
        String string2 = componentStyle.getFont();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        Boolean bl = this.bold;
        n3 = n3 * 59 + (bl == null ? 43 : ((Object)bl).hashCode());
        Boolean bl2 = this.italic;
        n3 = n3 * 59 + (bl2 == null ? 43 : ((Object)bl2).hashCode());
        Boolean bl3 = this.underlined;
        n3 = n3 * 59 + (bl3 == null ? 43 : ((Object)bl3).hashCode());
        Boolean bl4 = this.strikethrough;
        n3 = n3 * 59 + (bl4 == null ? 43 : ((Object)bl4).hashCode());
        Boolean bl5 = this.obfuscated;
        n3 = n3 * 59 + (bl5 == null ? 43 : ((Object)bl5).hashCode());
        ChatColor chatColor = this.getColor();
        n3 = n3 * 59 + (chatColor == null ? 43 : ((Object)chatColor).hashCode());
        String string = this.getFont();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

