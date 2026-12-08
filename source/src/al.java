/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class al
extends ae {
    public al() {
        this.b = "xcord.command.resetblacklist";
        this.a = 0;
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        int n2 = g.a().a().getEstimatedSize();
        g.a().c();
        commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.RED + " X Blacklist reset (" + n2 + " entries)");
    }
}

