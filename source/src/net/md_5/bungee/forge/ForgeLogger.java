/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.forge;

import java.util.logging.Level;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.protocol.packet.PluginMessage;

final class ForgeLogger {
    static void logServer(LogDirection logDirection, String string, PluginMessage pluginMessage) {
        String string2 = logDirection == LogDirection.SENDING ? "Server -> Bungee" : "Server <- Bungee";
        String string3 = "[" + string + " " + string2 + "][" + logDirection.name() + ": " + ForgeLogger.getNameFromDiscriminator(pluginMessage.getTag(), pluginMessage) + "]";
        BungeeCord.getInstance().getLogger().log(Level.FINE, string3);
    }

    static void logClient(LogDirection logDirection, String string, PluginMessage pluginMessage) {
        String string2 = logDirection == LogDirection.SENDING ? "Client -> Bungee" : "Client <- Bungee";
        String string3 = "[" + string + " " + string2 + "][" + logDirection.name() + ": " + ForgeLogger.getNameFromDiscriminator(pluginMessage.getTag(), pluginMessage) + "]";
        BungeeCord.getInstance().getLogger().log(Level.FINE, string3);
    }

    private static String getNameFromDiscriminator(String string, PluginMessage pluginMessage) {
        byte by = pluginMessage.getData()[0];
        if (string.equals("FML|HS")) {
            switch (by) {
                case -2: {
                    return "Reset";
                }
                case -1: {
                    return "HandshakeAck";
                }
                case 0: {
                    return "ServerHello";
                }
                case 1: {
                    return "ClientHello";
                }
                case 2: {
                    return "ModList";
                }
                case 3: {
                    return "ModIdData";
                }
            }
            return "Unknown";
        }
        if (string.equals("FORGE")) {
            switch (by) {
                case 1: {
                    return "DimensionRegister";
                }
                case 2: {
                    return "FluidIdMap";
                }
            }
            return "Unknown";
        }
        return "UnknownChannel";
    }

    private ForgeLogger() {
    }

    public static enum LogDirection {
        SENDING,
        RECEIVED;

    }
}

