/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.command;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Command;

public class CommandBungee
extends Command {
    public CommandBungee() {
        super("bungee");
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        commandSender.sendMessage(ChatColor.BLUE + "This server is running Travertine version " + ProxyServer.getInstance().getVersion() + " by md_5");
    }
}

