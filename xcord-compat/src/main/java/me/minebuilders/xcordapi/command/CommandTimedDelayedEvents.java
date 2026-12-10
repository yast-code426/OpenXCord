package me.minebuilders.xcordapi.command;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

/**
 * Placeholder preserving the legacy command name. The legacy event-timing profiler
 * depended on obfuscated internal proxy classes and is not portable to the 26.4 baseline.
 */
public class CommandTimedDelayedEvents extends Command
{

    public CommandTimedDelayedEvents()
    {
        super( "timedelayedevents" );
    }

    @Override
    public void execute(CommandSender sender, String[] args)
    {
        printStatus(sender);
    }

    static void printStatus(CommandSender sender)
    {
        sender.sendMessage(ChatColor.BLUE + "Legacy delayed-event profiler: not ported in this clean-room 26.4 build.");
        sender.sendMessage(ChatColor.YELLOW + "Use proxy logs and JVM GC/thread diagnostics to inspect login or proxy delays.");
    }
}
