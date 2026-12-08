/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import java.util.logging.LogRecord;
import java.util.logging.Logger;
import net.md_5.bungee.api.plugin.Plugin;

public class PluginLogger
extends Logger {
    private final String pluginName;

    protected PluginLogger(Plugin plugin) {
        super(plugin.getClass().getCanonicalName(), null);
        this.pluginName = "[" + plugin.getDescription().getName() + "] ";
        this.setParent(plugin.getProxy().getLogger());
    }

    @Override
    public void log(LogRecord logRecord) {
        logRecord.setMessage(this.pluginName + logRecord.getMessage());
        super.log(logRecord);
    }
}

