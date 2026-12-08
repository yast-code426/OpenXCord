/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee.api;

import lombok.NonNull;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.event.ServerConnectEvent;

public class ServerConnectRequest {
    @NonNull
    private final ServerInfo target;
    @NonNull
    private final ServerConnectEvent.Reason reason;
    private final Callback<Result> callback;
    private int connectTimeout;
    private boolean retry;

    ServerConnectRequest(@NonNull ServerInfo serverInfo, @NonNull ServerConnectEvent.Reason reason, Callback<Result> callback, int n2, boolean bl) {
        if (serverInfo == null) {
            throw new NullPointerException("target is marked non-null but is null");
        }
        if (reason == null) {
            throw new NullPointerException("reason is marked non-null but is null");
        }
        this.target = serverInfo;
        this.reason = reason;
        this.callback = callback;
        this.connectTimeout = n2;
        this.retry = bl;
    }

    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public ServerInfo getTarget() {
        return this.target;
    }

    @NonNull
    public ServerConnectEvent.Reason getReason() {
        return this.reason;
    }

    public Callback<Result> getCallback() {
        return this.callback;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public boolean isRetry() {
        return this.retry;
    }

    public void setConnectTimeout(int n2) {
        this.connectTimeout = n2;
    }

    public void setRetry(boolean bl) {
        this.retry = bl;
    }

    public static class Builder {
        private ServerInfo target;
        private ServerConnectEvent.Reason reason;
        private Callback<Result> callback;
        private boolean retry;
        private int connectTimeout = ProxyServer.getInstance().getConfig().getServerConnectTimeout();

        Builder() {
        }

        public Builder target(@NonNull ServerInfo serverInfo) {
            if (serverInfo == null) {
                throw new NullPointerException("target is marked non-null but is null");
            }
            this.target = serverInfo;
            return this;
        }

        public Builder reason(@NonNull ServerConnectEvent.Reason reason) {
            if (reason == null) {
                throw new NullPointerException("reason is marked non-null but is null");
            }
            this.reason = reason;
            return this;
        }

        public Builder callback(Callback<Result> callback) {
            this.callback = callback;
            return this;
        }

        public Builder connectTimeout(int n2) {
            this.connectTimeout = n2;
            return this;
        }

        public Builder retry(boolean bl) {
            this.retry = bl;
            return this;
        }

        public ServerConnectRequest build() {
            return new ServerConnectRequest(this.target, this.reason, this.callback, this.connectTimeout, this.retry);
        }

        public String toString() {
            return "ServerConnectRequest.Builder(target=" + this.target + ", reason=" + (Object)((Object)this.reason) + ", callback=" + this.callback + ", connectTimeout=" + this.connectTimeout + ", retry=" + this.retry + ")";
        }
    }

    public static enum Result {
        EVENT_CANCEL,
        ALREADY_CONNECTED,
        ALREADY_CONNECTING,
        SUCCESS,
        FAIL;

    }
}

