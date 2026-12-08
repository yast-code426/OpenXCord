/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import io.github.waterfallmc.waterfall.console.WaterfallConsole;
import java.security.Security;
import java.util.Arrays;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.ProxyServer;

public class BungeeCordLauncher {
    public static void main(String[] stringArray) throws Exception {
        Security.setProperty("networkaddress.cache.ttl", "30");
        Security.setProperty("networkaddress.cache.negative.ttl", "10");
        if (System.getProperty("io.netty.allocator.maxOrder") == null) {
            System.setProperty("io.netty.allocator.maxOrder", "8");
        }
        if (System.getProperty("jdk.util.jar.enableMultiRelease") == null) {
            System.setProperty("jdk.util.jar.enableMultiRelease", "force");
        }
        OptionParser optionParser = new OptionParser();
        optionParser.allowsUnrecognizedOptions();
        optionParser.acceptsAll(Arrays.asList("help"), "Show the help");
        optionParser.acceptsAll(Arrays.asList("v", "version"), "Print version and exit");
        optionParser.acceptsAll(Arrays.asList("noconsole"), "Disable console input");
        OptionSet optionSet = optionParser.parse(stringArray);
        if (optionSet.has("help")) {
            optionParser.printHelpOn(System.out);
            return;
        }
        if (optionSet.has("version")) {
            System.out.println(BungeeCord.class.getPackage().getImplementationVersion());
            return;
        }
        BungeeCord bungeeCord = new BungeeCord();
        ProxyServer.setInstance(bungeeCord);
        bungeeCord.getLogger().info("Enabled Travertine (XCORD) version " + bungeeCord.getVersion());
        bungeeCord.start();
        if (!optionSet.has("noconsole")) {
            new WaterfallConsole().start();
        }
    }
}

