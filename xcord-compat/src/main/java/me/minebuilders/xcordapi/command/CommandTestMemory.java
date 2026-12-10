package me.minebuilders.xcordapi.command;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

/**
 * Lightweight memory diagnostic retained from the legacy /testmemory command.
 */
public class CommandTestMemory extends Command
{

    public CommandTestMemory()
    {
        super( "testmemory" );
    }

    @Override
    public void execute(CommandSender sender, String[] args)
    {
        printMemory(sender);
    }

    static void printMemory(CommandSender sender)
    {
        Runtime runtime = Runtime.getRuntime();
        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        long used = total - free;
        long max = runtime.maxMemory();

        sender.sendMessage(ChatColor.BLUE + "Memory: used " + format(used) + " / total " + format(total) + " / max " + format(max));
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans())
        {
            sender.sendMessage(ChatColor.YELLOW + gc.getName() + ": " + gc.getCollectionCount() + " collections, last duration " + gc.getCollectionTime() + " ms");
        }
    }

    private static String format(long bytes)
    {
        double mb = bytes / 1024.0 / 1024.0;
        return String.format("%.2f MiB", mb);
    }
}
