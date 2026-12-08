/*
 * Decompiled with CFR 0.152.
 */
import me.minebuilders.proxyfork.antiproxy.AntiProxyWhitelistManager;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class aj
extends ae {
    private final AntiProxyWhitelistManager a;

    public aj(AntiProxyWhitelistManager antiProxyWhitelistManager) {
        this.a = antiProxyWhitelistManager;
        this.a = "<ip/username>";
        this.b = "xcord.command.whitelistproxy";
        this.a = (AntiProxyWhitelistManager)true;
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        if (this.a.removeWhitelistedEntry(stringArray[0])) {
            commandSender.sendMessage(ChatColor.RED + stringArray[0] + " has been removed from the anti-vpn/proxy whitelist...");
        } else {
            commandSender.sendMessage(ChatColor.RED + stringArray[0] + " was not whitelisted?");
        }
    }
}

