/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;

public final class TextComponent
extends BaseComponent {
    private static final Pattern url = Pattern.compile("^(?:(https?)://)?([-\\w_\\.]{2,}\\.[a-z]{2,4})(/\\S*)?$");
    private String text;

    public static BaseComponent fromLegacy(String string) {
        return TextComponent.fromLegacy(string, ChatColor.WHITE);
    }

    public static BaseComponent fromLegacy(String string, ChatColor chatColor) {
        ComponentBuilder componentBuilder = new ComponentBuilder();
        TextComponent.populateComponentStructure(string, chatColor, componentBuilder::append);
        return componentBuilder.build();
    }

    @Deprecated
    public static BaseComponent[] fromLegacyText(String string) {
        return TextComponent.fromLegacyText(string, ChatColor.WHITE);
    }

    @Deprecated
    public static BaseComponent[] fromLegacyText(String string, ChatColor chatColor) {
        ArrayList arrayList = new ArrayList();
        TextComponent.populateComponentStructure(string, chatColor, arrayList::add);
        return arrayList.toArray(new BaseComponent[0]);
    }

    private static void populateComponentStructure(String string, ChatColor chatColor, Consumer<BaseComponent> consumer) {
        StringBuilder stringBuilder = new StringBuilder();
        Object object = new TextComponent();
        Matcher matcher = url.matcher(string);
        for (int i2 = 0; i2 < string.length(); ++i2) {
            Object object2;
            char c2 = string.charAt(i2);
            if (c2 == '\u00a7') {
                ChatColor chatColor2;
                if (++i2 >= string.length()) break;
                c2 = string.charAt(i2);
                if (c2 >= 'A' && c2 <= 'Z') {
                    c2 = (char)(c2 + 32);
                }
                if (c2 == 'x' && i2 + 12 < string.length()) {
                    object2 = new StringBuilder("#");
                    for (int i3 = 0; i3 < 6; ++i3) {
                        ((StringBuilder)object2).append(string.charAt(i2 + 2 + i3 * 2));
                    }
                    try {
                        chatColor2 = ChatColor.of(((StringBuilder)object2).toString());
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        chatColor2 = null;
                    }
                    i2 += 12;
                } else {
                    chatColor2 = ChatColor.getByChar(c2);
                }
                if (chatColor2 == null) continue;
                if (stringBuilder.length() > 0) {
                    object2 = object;
                    object = new TextComponent((TextComponent)object2);
                    ((TextComponent)object2).setText(stringBuilder.toString());
                    stringBuilder = new StringBuilder();
                    consumer.accept((BaseComponent)object2);
                }
                if (chatColor2 == ChatColor.BOLD) {
                    ((BaseComponent)object).setBold(true);
                    continue;
                }
                if (chatColor2 == ChatColor.ITALIC) {
                    ((BaseComponent)object).setItalic(true);
                    continue;
                }
                if (chatColor2 == ChatColor.UNDERLINE) {
                    ((BaseComponent)object).setUnderlined(true);
                    continue;
                }
                if (chatColor2 == ChatColor.STRIKETHROUGH) {
                    ((BaseComponent)object).setStrikethrough(true);
                    continue;
                }
                if (chatColor2 == ChatColor.MAGIC) {
                    ((BaseComponent)object).setObfuscated(true);
                    continue;
                }
                if (chatColor2 == ChatColor.RESET) {
                    chatColor2 = chatColor;
                }
                object = new TextComponent();
                ((BaseComponent)object).setColor(chatColor2);
                ((BaseComponent)object).setReset(true);
                continue;
            }
            int n2 = string.indexOf(32, i2);
            if (n2 == -1) {
                n2 = string.length();
            }
            if (matcher.region(i2, n2).find()) {
                if (stringBuilder.length() > 0) {
                    object2 = object;
                    object = new TextComponent((TextComponent)object2);
                    ((TextComponent)object2).setText(stringBuilder.toString());
                    stringBuilder = new StringBuilder();
                    consumer.accept((BaseComponent)object2);
                }
                object2 = object;
                object = new TextComponent((TextComponent)object2);
                String string2 = string.substring(i2, n2);
                ((TextComponent)object).setText(string2);
                ((BaseComponent)object).setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, string2.startsWith("http") ? string2 : "http://" + string2));
                consumer.accept((BaseComponent)object);
                i2 += n2 - i2 - 1;
                object = object2;
                continue;
            }
            stringBuilder.append(c2);
        }
        ((TextComponent)object).setText(stringBuilder.toString());
        consumer.accept((BaseComponent)object);
    }

    public static BaseComponent fromArray(BaseComponent ... baseComponentArray) {
        if (baseComponentArray == null) {
            return null;
        }
        if (baseComponentArray.length == 1) {
            return baseComponentArray[0];
        }
        return new TextComponent(baseComponentArray);
    }

    public TextComponent() {
        this.text = "";
    }

    public TextComponent(TextComponent textComponent) {
        super(textComponent);
        this.setText(textComponent.getText());
    }

    public TextComponent(BaseComponent ... baseComponentArray) {
        this();
        if (baseComponentArray.length == 0) {
            return;
        }
        this.setExtra(new ArrayList<BaseComponent>(Arrays.asList(baseComponentArray)));
    }

    @Override
    public TextComponent duplicate() {
        return new TextComponent(this);
    }

    @Override
    protected void toPlainText(StringBuilder stringBuilder) {
        stringBuilder.append(this.text);
        super.toPlainText(stringBuilder);
    }

    @Override
    protected void toLegacyText(StringBuilder stringBuilder) {
        this.addFormat(stringBuilder);
        stringBuilder.append(this.text);
        super.toLegacyText(stringBuilder);
    }

    @Override
    public String toString() {
        return "TextComponent{text=" + this.text + ", " + super.toString() + '}';
    }

    public String getText() {
        return this.text;
    }

    public void setText(String string) {
        this.text = string;
    }

    public TextComponent(String string) {
        this.text = string;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TextComponent)) {
            return false;
        }
        TextComponent textComponent = (TextComponent)object;
        if (!textComponent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        String string = this.getText();
        String string2 = textComponent.getText();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof TextComponent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        String string = this.getText();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

