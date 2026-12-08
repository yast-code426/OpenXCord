/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class am
extends ae {
    public am() {
        this.b = "xcord.command.resetwhitelist";
        this.a = 0;
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        int n2 = g.a().a().a(Long.MAX_VALUE);
        commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.RED + " Whitelist reset (" + n2 + " entries)");
    }
}

