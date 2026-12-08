/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class ServerKickEvent
extends Event
implements Cancellable {
    private boolean cancelled;
    private final ProxiedPlayer player;
    private final ServerInfo kickedFrom;
    private BaseComponent reason;
    private ServerInfo cancelServer;
    private State state;
    private Cause cause;

    @Deprecated
    public ServerKickEvent(ProxiedPlayer proxiedPlayer, BaseComponent[] baseComponentArray, ServerInfo serverInfo) {
        this(proxiedPlayer, baseComponentArray, serverInfo, State.UNKNOWN);
    }

    @Deprecated
    public ServerKickEvent(ProxiedPlayer proxiedPlayer, BaseComponent[] baseComponentArray, ServerInfo serverInfo, State state) {
        this(proxiedPlayer, proxiedPlayer.getServer().getInfo(), baseComponentArray, serverInfo, state);
    }

    @Deprecated
    public ServerKickEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo, BaseComponent[] baseComponentArray, ServerInfo serverInfo2, State state) {
        this(proxiedPlayer, serverInfo, TextComponent.fromArray(baseComponentArray), serverInfo2, state, Cause.UNKNOWN);
    }

    public ServerKickEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo, BaseComponent baseComponent, ServerInfo serverInfo2, State state) {
        this(proxiedPlayer, serverInfo, baseComponent, serverInfo2, state, Cause.UNKNOWN);
    }

    public ServerKickEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo, BaseComponent[] baseComponentArray, ServerInfo serverInfo2, State state, Cause cause) {
        this(proxiedPlayer, serverInfo, TextComponent.fromArray(baseComponentArray), serverInfo2, state, cause);
    }

    public ServerKickEvent(ProxiedPlayer proxiedPlayer, ServerInfo serverInfo, BaseComponent baseComponent, ServerInfo serverInfo2, State state, Cause cause) {
        this.player = proxiedPlayer;
        this.kickedFrom = serverInfo;
        this.reason = baseComponent;
        this.cancelServer = serverInfo2;
        this.state = state;
        this.cause = cause;
    }

    @Deprecated
    public String getKickReason() {
        return BaseComponent.toLegacyText(this.getReason());
    }

    @Deprecated
    public void setKickReason(String string) {
        this.setReason(TextComponent.fromLegacy(string));
    }

    @Deprecated
    public BaseComponent[] getKickReasonComponent() {
        return new BaseComponent[]{this.getReason()};
    }

    @Deprecated
    public void setKickReasonComponent(BaseComponent[] baseComponentArray) {
        this.setReason(TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public ProxiedPlayer getPlayer() {
        return this.player;
    }

    public ServerInfo getKickedFrom() {
        return this.kickedFrom;
    }

    public BaseComponent getReason() {
        return this.reason;
    }

    public ServerInfo getCancelServer() {
        return this.cancelServer;
    }

    public State getState() {
        return this.state;
    }

    public Cause getCause() {
        return this.cause;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public void setReason(BaseComponent baseComponent) {
        this.reason = baseComponent;
    }

    public void setCancelServer(ServerInfo serverInfo) {
        this.cancelServer = serverInfo;
    }

    public void setState(State state) {
        this.state = state;
    }

    public void setCause(Cause cause) {
        this.cause = cause;
    }

    public String toString() {
        return "ServerKickEvent(cancelled=" + this.isCancelled() + ", player=" + this.getPlayer() + ", kickedFrom=" + this.getKickedFrom() + ", reason=" + this.getReason() + ", cancelServer=" + this.getCancelServer() + ", state=" + (Object)((Object)this.getState()) + ", cause=" + (Object)((Object)this.getCause()) + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerKickEvent)) {
            return false;
        }
        ServerKickEvent serverKickEvent = (ServerKickEvent)object;
        if (!serverKickEvent.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != serverKickEvent.isCancelled()) {
            return false;
        }
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        ProxiedPlayer proxiedPlayer2 = serverKickEvent.getPlayer();
        if (proxiedPlayer == null ? proxiedPlayer2 != null : !proxiedPlayer.equals(proxiedPlayer2)) {
            return false;
        }
        ServerInfo serverInfo = this.getKickedFrom();
        ServerInfo serverInfo2 = serverKickEvent.getKickedFrom();
        if (serverInfo == null ? serverInfo2 != null : !serverInfo.equals(serverInfo2)) {
            return false;
        }
        BaseComponent baseComponent = this.getReason();
        BaseComponent baseComponent2 = serverKickEvent.getReason();
        if (baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2)) {
            return false;
        }
        ServerInfo serverInfo3 = this.getCancelServer();
        ServerInfo serverInfo4 = serverKickEvent.getCancelServer();
        if (serverInfo3 == null ? serverInfo4 != null : !serverInfo3.equals(serverInfo4)) {
            return false;
        }
        State state = this.getState();
        State state2 = serverKickEvent.getState();
        if (state == null ? state2 != null : !((Object)((Object)state)).equals((Object)state2)) {
            return false;
        }
        Cause cause = this.getCause();
        Cause cause2 = serverKickEvent.getCause();
        return !(cause == null ? cause2 != null : !((Object)((Object)cause)).equals((Object)cause2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerKickEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        ProxiedPlayer proxiedPlayer = this.getPlayer();
        n3 = n3 * 59 + (proxiedPlayer == null ? 43 : proxiedPlayer.hashCode());
        ServerInfo serverInfo = this.getKickedFrom();
        n3 = n3 * 59 + (serverInfo == null ? 43 : serverInfo.hashCode());
        BaseComponent baseComponent = this.getReason();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        ServerInfo serverInfo2 = this.getCancelServer();
        n3 = n3 * 59 + (serverInfo2 == null ? 43 : serverInfo2.hashCode());
        State state = this.getState();
        n3 = n3 * 59 + (state == null ? 43 : ((Object)((Object)state)).hashCode());
        Cause cause = this.getCause();
        n3 = n3 * 59 + (cause == null ? 43 : ((Object)((Object)cause)).hashCode());
        return n3;
    }

    public static enum State {
        CONNECTING,
        CONNECTED,
        UNKNOWN;

    }

    public static enum Cause {
        SERVER,
        LOST_CONNECTION,
        EXCEPTION,
        UNKNOWN;

    }
}

