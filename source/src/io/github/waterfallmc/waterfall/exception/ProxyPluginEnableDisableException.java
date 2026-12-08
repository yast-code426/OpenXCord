/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import io.github.waterfallmc.waterfall.exception.ProxyPluginException;
import net.md_5.bungee.api.plugin.Plugin;

public class ProxyPluginEnableDisableException
extends ProxyPluginException {
    public ProxyPluginEnableDisableException(String string, Throwable throwable, Plugin plugin) {
        super(string, throwable, plugin);
    }

    public ProxyPluginEnableDisableException(Throwable throwable, Plugin plugin) {
        super(throwable, plugin);
    }

    protected ProxyPluginEnableDisableException(String string, Throwable throwable, boolean bl, boolean bl2, Plugin plugin) {
        super(string, throwable, bl, bl2, plugin);
    }
}

