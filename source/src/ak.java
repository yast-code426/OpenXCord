/*
 * Decompiled with CFR 0.152.
 */
import me.minebuilders.proxyfork.antiproxy.AntiProxyWhitelistManager;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class ak
extends ae {
    private final AntiProxyWhitelistManager a;

    public ak(AntiProxyWhitelistManager antiProxyWhitelistManager) {
        this.a = antiProxyWhitelistManager;
        this.a = "<ip/username>";
        this.b = "xcord.command.whitelistproxy";
        this.a = (AntiProxyWhitelistManager)true;
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        this.a.whitelistEntry(stringArray[0]);
        commandSender.sendMessage(ChatColor.GRAY + stringArray[0] + " has been added to the anti-vpn/proxy whitelist...");
    }
}

