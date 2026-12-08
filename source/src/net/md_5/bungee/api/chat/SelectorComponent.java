/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import net.md_5.bungee.api.chat.BaseComponent;

public final class SelectorComponent
extends BaseComponent {
    private String selector;
    private BaseComponent separator;

    public SelectorComponent(SelectorComponent selectorComponent) {
        super(selectorComponent);
        this.setSelector(selectorComponent.getSelector());
        this.setSeparator(selectorComponent.getSeparator());
    }

    public SelectorComponent(String string) {
        this.setSelector(string);
    }

    @Override
    public SelectorComponent duplicate() {
        return new SelectorComponent(this);
    }

    @Override
    protected void toPlainText(StringBuilder stringBuilder) {
        stringBuilder.append(this.selector);
        super.toPlainText(stringBuilder);
    }

    @Override
    protected void toLegacyText(StringBuilder stringBuilder) {
        this.addFormat(stringBuilder);
        stringBuilder.append(this.selector);
        super.toLegacyText(stringBuilder);
    }

    public String getSelector() {
        return this.selector;
    }

    public BaseComponent getSeparator() {
        return this.separator;
    }

    public void setSelector(String string) {
        this.selector = string;
    }

    public void setSeparator(BaseComponent baseComponent) {
        this.separator = baseComponent;
    }

    @Override
    public String toString() {
        return "SelectorComponent(selector=" + this.getSelector() + ", separator=" + this.getSeparator() + ")";
    }

    public SelectorComponent(String string, BaseComponent baseComponent) {
        this.selector = string;
        this.separator = baseComponent;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SelectorComponent)) {
            return false;
        }
        SelectorComponent selectorComponent = (SelectorComponent)object;
        if (!selectorComponent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        String string = this.getSelector();
        String string2 = selectorComponent.getSelector();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        BaseComponent baseComponent = this.getSeparator();
        BaseComponent baseComponent2 = selectorComponent.getSeparator();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof SelectorComponent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        String string = this.getSelector();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        BaseComponent baseComponent = this.getSeparator();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }
}

