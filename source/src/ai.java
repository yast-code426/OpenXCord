/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigInteger;
import java.net.InetAddress;
import me.minebuilders.proxyfork.antiproxy.AntiProxyWhitelistManager;
import net.md_5.bungee.api.CommandSender;

public class ai
extends ae {
    private final AntiProxyWhitelistManager a;

    public ai(AntiProxyWhitelistManager antiProxyWhitelistManager) {
        this.a = antiProxyWhitelistManager;
        this.b = "xcord.command.whitelistproxy";
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        commandSender.sendMessage("Whitelisted IPv4 addresses:");
        for (int n2 : this.a.getWhitelistedIps().toArray()) {
            byte[] byArray = BigInteger.valueOf(n2).toByteArray();
            try {
                InetAddress inetAddress = InetAddress.getByAddress(byArray);
                commandSender.sendMessage(" > " + inetAddress.getHostAddress());
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        commandSender.sendMessage("Whitelisted Usernames/IPv6:");
        Object object = this.a.getWhitelistedUsernames().iterator();
        while (object.hasNext()) {
            String string = (String)object.next();
            commandSender.sendMessage(" > " + string);
        }
    }
}

