/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import com.google.common.base.Preconditions;
import io.github.waterfallmc.waterfall.exception.ProxyException;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

public class ProxyCommandException
extends ProxyException {
    private final Command command;
    private final CommandSender commandSender;
    private final String[] arguments;

    public ProxyCommandException(String string, Throwable throwable, Command command, CommandSender commandSender, String[] stringArray) {
        super(string, throwable);
        this.commandSender = Preconditions.checkNotNull(commandSender, "commandSender");
        this.arguments = Preconditions.checkNotNull(stringArray, "arguments");
        this.command = Preconditions.checkNotNull(command, "command");
    }

    public ProxyCommandException(Throwable throwable, Command command, CommandSender commandSender, String[] stringArray) {
        super(throwable);
        this.commandSender = Preconditions.checkNotNull(commandSender, "commandSender");
        this.arguments = Preconditions.checkNotNull(stringArray, "arguments");
        this.command = Preconditions.checkNotNull(command, "command");
    }

    protected ProxyCommandException(String string, Throwable throwable, boolean bl, boolean bl2, Command command, CommandSender commandSender, String[] stringArray) {
        super(string, throwable, bl, bl2);
        this.commandSender = Preconditions.checkNotNull(commandSender, "commandSender");
        this.arguments = Preconditions.checkNotNull(stringArray, "arguments");
        this.command = Preconditions.checkNotNull(command, "command");
    }

    public Command getCommand() {
        return this.command;
    }

    public CommandSender getCommandSender() {
        return this.commandSender;
    }

    public String[] getArguments() {
        return this.arguments;
    }
}

