/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee.api.event;

import lombok.NonNull;
import net.md_5.bungee.api.ServerConnectRequest;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class ServerConnectEvent
extends Event
implements Cancellable {
    private final ProxiedPlayer player;
    @NonNull
    private ServerInfo target;
    private final Reason reason;
    private final ServerConnectRequest request;
    private boolean cancelled;

    @Deprecated
    public ServerConnectEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo) {
        this(proxiedPlayer, serverInfo, Reason.UNKNOWN);
    }

    @Deprecated
    public ServerConnectEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo, Reason reason) {
        this(proxiedPlayer, serverInfo, reason, null);
    }

    public ServerConnectEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo, Reason reason, ServerConnectRequest serverConnectRequest) {
        this.player = proxiedPlayer;
        this.target = serverInfo;
        this.reason = reason;
        this.request = serverConnectRequest;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    @NonNull
    public ServerInfo getTarget() {
        return this.target;
    }

    public Reason getReason() {
        return this.reason;
    }

    public ServerConnectRequest getRequest() {
        return this.request;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setTarget(@NonNull ServerInfo serverInfo) {
        if (serverInfo == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        this.target = serverInfo;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public String toString() {
        return "ServerConnectEvent(player=" + this.getPlayer() + ", target=" + this.getTarget() + ", reason=" + (Object)((Object)this.getReason()) + ", request=" + this.getRequest() + ", cancelled=" + this.isCancelled() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerConnectEvent)) {
            return false;
        }
        ServerConnectEvent serverConnectEvent = (ServerConnectEvent)object;
        if (!serverConnectEvent.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != serverConnectEvent.isCancelled()) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = serverConnectEvent.getPlayer();
        if (proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2)) {
            return false;
        }
        ServerInfo serverInfo = this.getTarget();
        ServerInfo serverInfo2 = serverConnectEvent.getTarget();
        if (serverInfo == null ? serverInfo2 != null : !serverInfo.equals(serverInfo2)) {
            return false;
        }
        Reason reason = this.getReason();
        Reason reason2 = serverConnectEvent.getReason();
        if (reason == null ? reason2 != null : !((Object)((Object)reason)).equals((Object)reason2)) {
            return false;
        }
        ServerConnectRequest serverConnectRequest = this.getRequest();
        ServerConnectRequest serverConnectRequest2 = serverConnectEvent.getRequest();
        return !(serverConnectRequest == null ? serverConnectRequest2 != null : !serverConnectRequest.equals(serverConnectRequest2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerConnectEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        ServerInfo serverInfo = this.getTarget();
        n3 = n3 * 59 + (serverInfo == null ? 43 : serverInfo.hashCode());
        Reason reason = this.getReason();
        n3 = n3 * 59 + (reason == null ? 43 : ((Object)((Object)reason)).hashCode());
        ServerConnectRequest serverConnectRequest = this.getRequest();
        n3 = n3 * 59 + (serverConnectRequest == null ? 43 : serverConnectRequest.hashCode());
        return n3;
    }

    public static enum Reason {
        LOBBY_FALLBACK,
        COMMAND,
        SERVER_DOWN_REDIRECT,
        KICK_REDIRECT,
        PLUGIN_MESSAGE,
        JOIN_PROXY,
        PLUGIN,
        UNKNOWN;

    }
}

