/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import com.google.common.base.Preconditions;
import io.github.waterfallmc.waterfall.exception.ProxyPluginException;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Plugin;

public class ProxyPluginMessageException
extends ProxyPluginException {
    private final ProxiedPlayer player;
    private final String channel;
    private final byte[] data;

    public ProxyPluginMessageException(String string, Throwable throwable, Plugin plugin, ProxiedPlayer proxiedPlayer, String string2, byte[] byArray) {
        super(string, throwable, plugin);
        this.player = Preconditions.checkNotNull(proxiedPlayer, "player");
        this.channel = Preconditions.checkNotNull(string2, "channel");
        this.data = Preconditions.checkNotNull(byArray, "data");
    }

    public ProxyPluginMessageException(Throwable throwable, Plugin plugin, ProxiedPlayer proxiedPlayer, String string, byte[] byArray) {
        super(throwable, plugin);
        this.player = Preconditions.checkNotNull(proxiedPlayer, "player");
        this.channel = Preconditions.checkNotNull(string, "channel");
        this.data = Preconditions.checkNotNull(byArray, "data");
    }

    protected ProxyPluginMessageException(String string, Throwable throwable, boolean bl, boolean bl2, Plugin plugin, ProxiedPlayer proxiedPlayer, String string2, byte[] byArray) {
        super(string, throwable, bl, bl2, plugin);
        this.player = Preconditions.checkNotNull(proxiedPlayer, "player");
        this.channel = Preconditions.checkNotNull(string2, "channel");
        this.data = Preconditions.checkNotNull(byArray, "data");
    }

    public String getChannel() {
        return this.channel;
    }

    public byte[] getData() {
        return this.data;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }
}

