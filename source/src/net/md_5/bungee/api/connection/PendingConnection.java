/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Experimental
 */
package net.md_5.bungee.api.connection;

import java.net.InetSocketAddress;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.connection.Connection;
import org.jetbrains.annotations.ApiStatus;

public interface PendingConnection
extends Connection {
    public String getName();

    public int getVersion();

    public InetSocketAddress getVirtualHost();

    public ListenerInfo getListener();

    @Deprecated
    public String getUUID();

    public UUID getUniqueId();

    public void setUniqueId(UUID var1);

    public boolean isOnlineMode();

    public void setOnlineMode(boolean var1);

    public boolean isLegacy();

    @ApiStatus.Experimental
    public boolean isTransferred();

    @ApiStatus.Experimental
    public CompletableFuture<byte[]> retrieveCookie(String var1);
}

