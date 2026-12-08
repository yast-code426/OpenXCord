/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.command;

import java.util.HashSet;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Command;

public class CommandPerms
extends Command {
    public CommandPerms() {
        super("perms");
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        HashSet<String> hashSet = new HashSet<String>();
        for (String string : commandSender.getGroups()) {
            hashSet.addAll(ProxyServer.getInstance().getConfigurationAdapter().getPermissions(string));
        }
        commandSender.sendMessage(ProxyServer.getInstance().getTranslation("command_perms_groups", Util.csv(commandSender.getGroups())));
        for (String string : hashSet) {
            commandSender.sendMessage(ProxyServer.getInstance().getTranslation("command_perms_permission", string));
        }
    }
}

