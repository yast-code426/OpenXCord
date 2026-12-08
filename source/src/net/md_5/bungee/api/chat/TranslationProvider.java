/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import net.md_5.bungee.api.chat.TranslatableComponent;

public interface TranslationProvider {
    public String getTranslationKey();

    default public TranslatableComponent asTranslatableComponent() {
        return this.asTranslatableComponent(null);
    }

    default public TranslatableComponent asTranslatableComponent(Object ... objectArray) {
        return new TranslatableComponent(this, objectArray);
    }
}

