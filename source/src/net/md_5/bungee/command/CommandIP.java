/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.command;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.command.PlayerCommand;

public class CommandIP
extends PlayerCommand {
    public CommandIP() {
        super("ip", "bungeecord.command.ip", new String[0]);
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 1) {
            commandSender.sendMessage(ProxyServer.getInstance().getTranslation("username_needed", new Object[0]));
            return;
        }
        ProxiedPlayer proxiedPlayer = ProxyServer.getInstance().getPlayer(stringArray[0]);
        if (proxiedPlayer == null) {
            commandSender.sendMessage(ProxyServer.getInstance().getTranslation("user_not_online", new Object[0]));
        } else {
            commandSender.sendMessage(ProxyServer.getInstance().getTranslation("command_ip", stringArray[0], proxiedPlayer.getSocketAddress()));
        }
    }
}

