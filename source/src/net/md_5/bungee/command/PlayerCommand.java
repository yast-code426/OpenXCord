/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.command;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import java.util.Locale;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

@Deprecated
public abstract class PlayerCommand
extends Command
implements TabExecutor {
    public PlayerCommand(String string) {
        super(string);
    }

    public PlayerCommand(String string, String string2, String ... stringArray) {
        super(string, string2, stringArray);
    }

    @Override
    public Iterable<String> onTabComplete(CommandSender commandSender, String[] stringArray) {
        final String string = stringArray.length > 0 ? stringArray[stringArray.length - 1].toLowerCase(Locale.ROOT) : "";
        return Iterables.transform(Iterables.filter(ProxyServer.getInstance().getPlayers(), new Predicate<ProxiedPlayer>(){

            @Override
            public boolean apply(ProxiedPlayer proxiedPlayer) {
                return proxiedPlayer.getName().toLowerCase(Locale.ROOT).startsWith(string);
            }
        }), new Function<ProxiedPlayer, String>(){

            @Override
            public String apply(ProxiedPlayer proxiedPlayer) {
                return proxiedPlayer.getName();
            }
        });
    }
}

