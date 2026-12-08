/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import io.github.waterfallmc.waterfall.exception.ProxyCommandException;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

public class ProxyTabCompleteException
extends ProxyCommandException {
    public ProxyTabCompleteException(String string, Throwable throwable, Command command, CommandSender commandSender, String[] stringArray) {
        super(string, throwable, command, commandSender, stringArray);
    }

    public ProxyTabCompleteException(Throwable throwable, Command command, CommandSender commandSender, String[] stringArray) {
        super(throwable, command, commandSender, stringArray);
    }

    protected ProxyTabCompleteException(String string, Throwable throwable, boolean bl, boolean bl2, Command command, CommandSender commandSender, String[] stringArray) {
        super(string, throwable, bl, bl2, command, commandSender, stringArray);
    }
}

