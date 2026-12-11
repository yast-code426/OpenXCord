package me.minebuilders.xcordapi.command;

import java.util.Random;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.event.ProxyReloadEvent;
import net.md_5.bungee.api.plugin.Command;
import me.minebuilders.xcordapi.XCordAPI;
import me.minebuilders.xcordapi.XCordReloadEvent;
import me.minebuilders.xcordapi.XCordToggleAntibotEvent;
import me.minebuilders.xcordapi.XCordWhitelistEvent;

/**
 * XCord-compatible operator commands available on the 26.4 OpenXCord build.
 */
public class CommandXCord extends Command
{

    public CommandXCord()
    {
        super( "xcord" );
    }

    @Override
    public void execute(CommandSender sender, String[] args)
    {
        if (args.length == 0)
        {
            sendHelp(sender);
            return;
        }

        String sub = args[0].toLowerCase();
        switch (sub)
        {
            case "reload":
                reload(sender);
                break;
            case "clearblacklist":
                XCordAPI.getWhitelistManager().clearBlacklist();
                sender.sendMessage(ChatColor.GREEN + "XCord blacklist cleared.");
                break;
            case "clearwhitelist":
                XCordAPI.getWhitelistManager().clearWhitelist();
                sender.sendMessage(ChatColor.GREEN + "XCord whitelist cleared.");
                break;
            case "whitelist":
                whitelist(sender, args);
                break;
            case "testcompression":
                testCompression(sender, args);
                break;
            case "testmemory":
                CommandTestMemory.printMemory(sender);
                break;
            case "timedelayedevents":
                CommandTimedDelayedEvents.printStatus(sender);
                break;
            case "antibot":
                toggleAntiBot(sender, args);
                break;
            case "security":
                security(sender, args);
                break;
            default:
                sendHelp(sender);
                break;
        }
    }

    private void reload(CommandSender sender)
    {
        BungeeCord.getInstance().startListeners();
        XCordAPI.getSecurityManager().reload();
        BungeeCord.getInstance().getPluginManager().callEvent(new ProxyReloadEvent(sender));
        BungeeCord.getInstance().getPluginManager().callEvent(new XCordReloadEvent(sender));
        sender.sendMessage(ChatColor.GREEN + "OpenXCord / XCord-compatible state reloaded.");
    }

    private void whitelist(CommandSender sender, String[] args)
    {
        if (args.length < 2)
        {
            sender.sendMessage(ChatColor.RED + "Usage: /xcord whitelist <player> [days] [ip]");
            return;
        }

        String player = args[1];
        long days = 0;
        String ip = null;
        if (args.length >= 3)
        {
            try
            {
                days = Long.parseLong(args[2]);
            }
            catch (NumberFormatException ex)
            {
                ip = args[2];
            }
        }
        if (args.length >= 4)
        {
            ip = args[3];
        }

        long expiresAt = days > 0 ? System.currentTimeMillis() + days * 86_400_000L : 0L;
        XCordWhitelistEvent event = new XCordWhitelistEvent(player, ip, expiresAt);
        BungeeCord.getInstance().getPluginManager().callEvent(event);
        if (event.isCancelled())
        {
            sender.sendMessage(ChatColor.RED + "Whitelist request was cancelled by a plugin.");
            return;
        }

        XCordAPI.getWhitelistManager().addWhitelist(player, ip, expiresAt);
        sender.sendMessage(ChatColor.GREEN + "Added " + player + " to whitelist" + (ip != null ? " for IP " + ip : "") + ".");
    }

    private void toggleAntiBot(CommandSender sender, String[] args)
    {
        if (args.length < 2)
        {
            sender.sendMessage(ChatColor.RED + "Usage: /xcord antibot <on|off>");
            return;
        }

        boolean enabled = args[1].equalsIgnoreCase("on") || args[1].equalsIgnoreCase("true");
        XCordToggleAntibotEvent event = new XCordToggleAntibotEvent(enabled, 0, 0, 0);
        BungeeCord.getInstance().getPluginManager().callEvent(event);
        if (event.isCancelled())
        {
            sender.sendMessage(ChatColor.RED + "Anti-bot toggle was cancelled by a plugin.");
            return;
        }

        XCordAPI.setAntiBotEnabled(event.isAntiBotToggledOn());
        sender.sendMessage(ChatColor.GREEN + "Anti-bot compatibility layer is now " + (XCordAPI.isAntiBotEnabled() ? "enabled" : "disabled") + ".");
    }

    private void testCompression(CommandSender sender, String[] args)
    {
        int seconds = 5;
        int minSize = 65_536;
        try
        {
            if (args.length >= 2)
            {
                seconds = Math.max(1, Integer.parseInt(args[1]));
            }
            if (args.length >= 3)
            {
                minSize = Math.max(1_024, Integer.parseInt(args[2]));
            }
        }
        catch (NumberFormatException ex)
        {
            sender.sendMessage(ChatColor.RED + "Usage: /xcord testcompression <seconds> [minSize]");
            return;
        }

        byte[] data = new byte[Math.min(1 << 20, minSize)];
        new Random().nextBytes(data);
        long end = System.nanoTime() + seconds * 1_000_000_000L;
        int rounds = 0;
        long compressedBytes = 0;
        long uncompressedBytes = 0;

        while (System.nanoTime() < end)
        {
            Deflater deflater = new Deflater(Deflater.BEST_SPEED);
            deflater.setInput(data);
            deflater.finish();
            byte[] out = new byte[data.length / 2 + 64];
            int compressed = deflater.deflate(out, 0, out.length, Deflater.FULL_FLUSH);
            deflater.end();

            Inflater inflater = new Inflater();
            inflater.setInput(out, 0, compressed);
            byte[] back = new byte[data.length];
            int inflated;
            try
            {
                inflated = inflater.inflate(back);
            }
            catch (java.util.zip.DataFormatException ex)
            {
                inflater.end();
                sender.sendMessage(ChatColor.RED + "Compression test failed: " + ex.getMessage());
                return;
            }
            inflater.end();

            rounds++;
            compressedBytes += compressed;
            uncompressedBytes += inflated;
        }

        double ratio = uncompressedBytes == 0 ? 0 : (double) compressedBytes / uncompressedBytes;
        sender.sendMessage(ChatColor.GREEN + "Compression test: " + rounds + " rounds, ratio " + String.format("%.2f", ratio) + ", JDK zlib only; legacy native XCord compression is not bundled.");
    }

    private void security(CommandSender sender, String[] args)
    {
        if (args.length >= 2 && "reload".equalsIgnoreCase( args[1] ))
        {
            XCordAPI.getSecurityManager().reload();
            sender.sendMessage(ChatColor.GREEN + "OpenXCord security configuration reloaded.");
            return;
        }
        sender.sendMessage(ChatColor.BLUE + XCordAPI.getSecurityManager().status());
    }

    private void sendHelp(CommandSender sender)
    {
        sender.sendMessage(ChatColor.BLUE + "OpenXCord XCord-compatible commands:");
        sender.sendMessage(ChatColor.YELLOW + "/xcord reload");
        sender.sendMessage(ChatColor.YELLOW + "/xcord clearblacklist");
        sender.sendMessage(ChatColor.YELLOW + "/xcord clearwhitelist");
        sender.sendMessage(ChatColor.YELLOW + "/xcord whitelist <player> [days] [ip]");
        sender.sendMessage(ChatColor.YELLOW + "/xcord testcompression <seconds> [minSize]");
        sender.sendMessage(ChatColor.YELLOW + "/xcord testmemory");
        sender.sendMessage(ChatColor.YELLOW + "/xcord timedelayedevents");
        sender.sendMessage(ChatColor.YELLOW + "/xcord security status|reload");
        sender.sendMessage(ChatColor.YELLOW + "/xvpn whitelist|unwhitelist|list|clearcache");
    }
}
