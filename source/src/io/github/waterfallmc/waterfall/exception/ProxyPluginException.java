/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import com.google.common.base.Preconditions;
import io.github.waterfallmc.waterfall.exception.ProxyException;
import net.md_5.bungee.api.plugin.Plugin;

public class ProxyPluginException
extends ProxyException {
    private final Plugin responsiblePlugin;

    public ProxyPluginException(String string, Throwable throwable, Plugin plugin) {
        super(string, throwable);
        this.responsiblePlugin = Preconditions.checkNotNull(plugin, "responsiblePlugin");
    }

    public ProxyPluginException(Throwable throwable, Plugin plugin) {
        super(throwable);
        this.responsiblePlugin = Preconditions.checkNotNull(plugin, "responsiblePlugin");
    }

    protected ProxyPluginException(String string, Throwable throwable, boolean bl, boolean bl2, Plugin plugin) {
        super(string, throwable, bl, bl2);
        this.responsiblePlugin = Preconditions.checkNotNull(plugin, "responsiblePlugin");
    }

    public Plugin getResponsiblePlugin() {
        return this.responsiblePlugin;
    }
}

