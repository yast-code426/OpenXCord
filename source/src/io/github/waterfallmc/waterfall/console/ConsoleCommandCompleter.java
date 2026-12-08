/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.console;

import java.util.List;
import net.md_5.bungee.api.ProxyServer;
import org.jline.reader.Candidate;
import org.jline.reader.Completer;
import org.jline.reader.LineReader;
import org.jline.reader.ParsedLine;

final class ConsoleCommandCompleter
implements Completer {
    private final ProxyServer proxy;

    ConsoleCommandCompleter(ProxyServer proxyServer) {
        this.proxy = proxyServer;
    }

    @Override
    public void complete(LineReader lineReader, ParsedLine parsedLine, List<Candidate> list) {
        List<String> list2 = this.proxy.getPluginManager().tabCompleteCommand(this.proxy.getConsole(), parsedLine.line());
        if (list2.isEmpty()) {
            return;
        }
        for (String string : list2) {
            list.add(new Candidate(string));
        }
    }
}

