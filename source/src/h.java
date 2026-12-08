/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.chat.ComponentSerializer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h {
    private final String a;
    private final BaseComponent[] a;
    private final String b;

    public h(String string) {
        this.a = TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', string));
        this.a = ComponentSerializer.toString(this.a);
        this.b = TextComponent.toLegacyText(this.a);
    }

    public BaseComponent[] a() {
        return this.a;
    }

    public String a() {
        return this.b;
    }
}

