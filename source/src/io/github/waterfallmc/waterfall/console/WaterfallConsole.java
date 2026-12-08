/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.console;

import io.github.waterfallmc.waterfall.console.ConsoleCommandCompleter;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.minecrell.terminalconsole.SimpleTerminalConsole;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;

public final class WaterfallConsole
extends SimpleTerminalConsole {
    @Override
    protected LineReader buildReader(LineReaderBuilder lineReaderBuilder) {
        ProxyServer proxyServer = ProxyServer.getInstance();
        return super.buildReader(lineReaderBuilder.appName(proxyServer.getName()).completer(new ConsoleCommandCompleter(proxyServer)));
    }

    @Override
    protected boolean isRunning() {
        return BungeeCord.getInstance().isRunning;
    }

    @Override
    protected void runCommand(String string) {
        ProxyServer proxyServer = ProxyServer.getInstance();
        if (!proxyServer.getPluginManager().dispatchCommand(proxyServer.getConsole(), string)) {
            proxyServer.getConsole().sendMessage(new ComponentBuilder("Command not found").color(ChatColor.RED).create());
        }
    }

    @Override
    protected void shutdown() {
        ProxyServer.getInstance().stop();
    }
}

