/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.command;

import com.google.common.base.Joiner;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

public class CommandEnd
extends Command {
    public CommandEnd() {
        super("end", "bungeecord.command.end", new String[0]);
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length == 0) {
            BungeeCord.getInstance().stop();
        } else {
            BungeeCord.getInstance().stop(Joiner.on(' ').join(stringArray));
        }
    }
}

