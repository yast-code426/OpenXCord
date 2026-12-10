package me.minebuilders.xcordapi.command;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;
import me.minebuilders.xcordapi.XCordAPI;
import me.minebuilders.xcordapi.XCordProxyWhitelistManager;

/**
 * Legacy /xvpn whitelist command surface. The GeoIP/ASN/proxy detection backend was
 * not portable from the obfuscated 1.20.5-era source; only whitelist management remains.
 */
public class CommandXVpn extends Command
{

    public CommandXVpn()
    {
        super( "xvpn" );
    }

    @Override
    public void execute(CommandSender sender, String[] args)
    {
        XCordProxyWhitelistManager manager = XCordAPI.getProxyWhitelistManager();
        if (args.length == 0)
        {
            sender.sendMessage(ChatColor.YELLOW + "/xvpn whitelist <player|ip>");
            sender.sendMessage(ChatColor.YELLOW + "/xvpn unwhitelist <player|ip>");
            sender.sendMessage(ChatColor.YELLOW + "/xvpn list");
            sender.sendMessage(ChatColor.YELLOW + "/xvpn clearcache");
            return;
        }

        switch (args[0].toLowerCase())
        {
            case "whitelist":
                if (args.length < 2)
                {
                    sender.sendMessage(ChatColor.RED + "Usage: /xvpn whitelist <player|ip>");
                    return;
                }
                manager.whitelistEntry(args[1]);
                sender.sendMessage(ChatColor.GREEN + "Added " + args[1] + " to proxy/VPN whitelist.");
                break;
            case "unwhitelist":
                if (args.length < 2)
                {
                    sender.sendMessage(ChatColor.RED + "Usage: /xvpn unwhitelist <player|ip>");
                    return;
                }
                sender.sendMessage(manager.removeWhitelistedEntry(args[1]) ? ChatColor.GREEN + "Removed " + args[1] + "." : ChatColor.RED + "Not found: " + args[1]);
                break;
            case "list":
                sender.sendMessage(ChatColor.BLUE + "Proxy/VPN whitelist usernames: " + manager.getWhitelistedUsernames());
                sender.sendMessage(ChatColor.BLUE + "Proxy/VPN whitelist IPs: " + manager.getWhitelistedIps());
                break;
            case "clearcache":
                sender.sendMessage(ChatColor.YELLOW + "Legacy proxy detection cache is not bundled; nothing to clear.");
                break;
            default:
                sender.sendMessage(ChatColor.RED + "Unknown /xvpn subcommand: " + args[0]);
                break;
        }
    }
}
