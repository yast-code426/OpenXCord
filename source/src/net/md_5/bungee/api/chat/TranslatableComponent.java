/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.TranslationProvider;
import net.md_5.bungee.chat.TranslationRegistry;

public final class TranslatableComponent
extends BaseComponent {
    private final Pattern format = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");
    private String translate;
    private List<BaseComponent> with;
    private String fallback;

    public TranslatableComponent(TranslatableComponent translatableComponent) {
        super(translatableComponent);
        this.setTranslate(translatableComponent.getTranslate());
        if (translatableComponent.getWith() != null) {
            ArrayList<BaseComponent> arrayList = new ArrayList<BaseComponent>();
            for (BaseComponent baseComponent : translatableComponent.getWith()) {
                arrayList.add(baseComponent.duplicate());
            }
            this.setWith(arrayList);
        }
    }

    public TranslatableComponent(String string, Object ... objectArray) {
        this.setTranslate(string);
        if (objectArray != null && objectArray.length != 0) {
            ArrayList<BaseComponent> arrayList = new ArrayList<BaseComponent>();
            for (Object object : objectArray) {
                if (object instanceof BaseComponent) {
                    arrayList.add((BaseComponent)object);
                    continue;
                }
                arrayList.add(new TextComponent(String.valueOf(object)));
            }
            this.setWith(arrayList);
        }
    }

    public TranslatableComponent(TranslationProvider translationProvider, Object ... objectArray) {
        this(translationProvider.getTranslationKey(), objectArray);
    }

    @Override
    public TranslatableComponent duplicate() {
        return new TranslatableComponent(this);
    }

    public void setWith(List<BaseComponent> list) {
        for (BaseComponent baseComponent : list) {
            baseComponent.parent = this;
        }
        this.with = list;
    }

    public void addWith(String string) {
        this.addWith(new TextComponent(string));
    }

    public void addWith(BaseComponent baseComponent) {
        if (this.with == null) {
            this.with = new ArrayList<BaseComponent>();
        }
        baseComponent.parent = this;
        this.with.add(baseComponent);
    }

    @Override
    protected void toPlainText(StringBuilder stringBuilder) {
        this.convert(stringBuilder, false);
        super.toPlainText(stringBuilder);
    }

    @Override
    protected void toLegacyText(StringBuilder stringBuilder) {
        this.convert(stringBuilder, true);
        super.toLegacyText(stringBuilder);
    }

    private void convert(StringBuilder stringBuilder, boolean bl) {
        String string = TranslationRegistry.INSTANCE.translate(this.translate);
        if (string.equals(this.translate) && this.fallback != null) {
            string = this.fallback;
        }
        Matcher matcher = this.format.matcher(string);
        int n2 = 0;
        int n3 = 0;
        while (matcher.find(n2)) {
            int n4 = matcher.start();
            if (n4 != n2) {
                if (bl) {
                    this.addFormat(stringBuilder);
                }
                stringBuilder.append(string.substring(n2, n4));
            }
            n2 = matcher.end();
            String string2 = matcher.group(2);
            switch (string2.charAt(0)) {
                case 'd': 
                case 's': {
                    String string3 = matcher.group(1);
                    BaseComponent baseComponent = this.with.get(string3 != null ? Integer.parseInt(string3) - 1 : n3++);
                    if (bl) {
                        baseComponent.toLegacyText(stringBuilder);
                        break;
                    }
                    baseComponent.toPlainText(stringBuilder);
                    break;
                }
                case '%': {
                    if (bl) {
                        this.addFormat(stringBuilder);
                    }
                    stringBuilder.append('%');
                }
            }
        }
        if (string.length() != n2) {
            if (bl) {
                this.addFormat(stringBuilder);
            }
            stringBuilder.append(string.substring(n2, string.length()));
        }
    }

    public Pattern getFormat() {
        return this.format;
    }

    public String getTranslate() {
        return this.translate;
    }

    public List<BaseComponent> getWith() {
        return this.with;
    }

    public String getFallback() {
        return this.fallback;
    }

    public void setTranslate(String string) {
        this.translate = string;
    }

    public void setFallback(String string) {
        this.fallback = string;
    }

    @Override
    public String toString() {
        return "TranslatableComponent(format=" + this.getFormat() + ", translate=" + this.getTranslate() + ", with=" + this.getWith() + ", fallback=" + this.getFallback() + ")";
    }

    public TranslatableComponent() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TranslatableComponent)) {
            return false;
        }
        TranslatableComponent translatableComponent = (TranslatableComponent)object;
        if (!translatableComponent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        Pattern pattern = this.getFormat();
        Pattern pattern2 = translatableComponent.getFormat();
        if (pattern == null ? pattern2 != null : !pattern.equals(pattern2)) {
            return false;
        }
        String string = this.getTranslate();
        String string2 = translatableComponent.getTranslate();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        List<BaseComponent> list = this.getWith();
        List<BaseComponent> list2 = translatableComponent.getWith();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        String string3 = this.getFallback();
        String string4 = translatableComponent.getFallback();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof TranslatableComponent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        Pattern pattern = this.getFormat();
        n3 = n3 * 59 + (pattern == null ? 43 : pattern.hashCode());
        String string = this.getTranslate();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        List<BaseComponent> list = this.getWith();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        String string2 = this.getFallback();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n3;
    }
}

