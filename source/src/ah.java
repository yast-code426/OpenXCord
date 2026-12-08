/*
 * Decompiled with CFR 0.152.
 */
import me.minebuilders.proxyfork.antiproxy.a;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class ah
extends ae {
    private final a a;

    public ah(a a2) {
        this.a = a2;
        this.b = "xcord.command.clearcache";
        this.a = (a)false;
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        this.a.b();
        commandSender.sendMessage(ChatColor.GRAY + "Flushed your anti-proxy/vpn cache.");
    }
}

