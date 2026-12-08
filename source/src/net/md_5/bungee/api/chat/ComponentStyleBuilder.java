/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ComponentStyle;

public final class ComponentStyleBuilder {
    private ChatColor color;
    private String font;
    private Boolean bold;
    private Boolean italic;
    private Boolean underlined;
    private Boolean strikethrough;
    private Boolean obfuscated;

    public ComponentStyleBuilder color(ChatColor chatColor) {
        this.color = chatColor;
        return this;
    }

    public ComponentStyleBuilder font(String string) {
        this.font = string;
        return this;
    }

    public ComponentStyleBuilder bold(Boolean bl) {
        this.bold = bl;
        return this;
    }

    public ComponentStyleBuilder italic(Boolean bl) {
        this.italic = bl;
        return this;
    }

    public ComponentStyleBuilder underlined(Boolean bl) {
        this.underlined = bl;
        return this;
    }

    public ComponentStyleBuilder strikethrough(Boolean bl) {
        this.strikethrough = bl;
        return this;
    }

    public ComponentStyleBuilder obfuscated(Boolean bl) {
        this.obfuscated = bl;
        return this;
    }

    public ComponentStyle build() {
        return new ComponentStyle(this.color, this.font, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated);
    }
}

