/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import net.md_5.bungee.api.chat.BaseComponent;

public final class KeybindComponent
extends BaseComponent {
    private String keybind;

    public KeybindComponent(KeybindComponent keybindComponent) {
        super(keybindComponent);
        this.setKeybind(keybindComponent.getKeybind());
    }

    public KeybindComponent(String string) {
        this.setKeybind(string);
    }

    @Override
    public KeybindComponent duplicate() {
        return new KeybindComponent(this);
    }

    @Override
    protected void toPlainText(StringBuilder stringBuilder) {
        stringBuilder.append(this.getKeybind());
        super.toPlainText(stringBuilder);
    }

    @Override
    protected void toLegacyText(StringBuilder stringBuilder) {
        this.addFormat(stringBuilder);
        stringBuilder.append(this.getKeybind());
        super.toLegacyText(stringBuilder);
    }

    public String getKeybind() {
        return this.keybind;
    }

    public void setKeybind(String string) {
        this.keybind = string;
    }

    @Override
    public String toString() {
        return "KeybindComponent(keybind=" + this.getKeybind() + ")";
    }

    public KeybindComponent() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof KeybindComponent)) {
            return false;
        }
        KeybindComponent keybindComponent = (KeybindComponent)object;
        if (!keybindComponent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        String string = this.getKeybind();
        String string2 = keybindComponent.getKeybind();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof KeybindComponent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        String string = this.getKeybind();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

