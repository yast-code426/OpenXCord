/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class an
extends ae {
    public an() {
        this.b = "xcord.command.whitelistuser";
        this.a = 2;
        this.a = "<username> <ip> <time>";
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        String string = stringArray[0];
        String string2 = stringArray[1];
        if (!aS.a(string, false)) {
            throw new IllegalArgumentException(string + " contains illegal characters. Is this not a Minecraft name?");
        }
        if (!g.a().ao() && !aV.a(string2)) {
            throw new IllegalArgumentException(string2 + " is not a valid IPv4 IP address.");
        }
        long l2 = 0L;
        try {
            l2 = Long.parseLong(stringArray[2]);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (l2 <= 0L) {
            throw new IllegalArgumentException(stringArray[2] + " is not a valid amount of days.");
        }
        l2 = Math.min(2000L, l2);
        g.a().a().a(string, string2, l2 * 86400000L + System.currentTimeMillis());
        commandSender.sendMessage(ChatColor.GREEN + " Whitelisted " + string + " on IP " + string2 + " for " + l2 + " days! Warning, this is case sensitive.");
    }
}

