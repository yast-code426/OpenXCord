/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.event.AsyncEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class PreLoginEvent
extends AsyncEvent<PreLoginEvent>
implements Cancellable {
    private boolean cancelled;
    private BaseComponent reason;
    private final PendingConnection connection;

    public PreLoginEvent(PendingConnection pendingConnection, Callback<PreLoginEvent> callback) {
        super(callback);
        this.connection = pendingConnection;
    }

    @Deprecated
    public String getCancelReason() {
        return BaseComponent.toLegacyText(this.getReason());
    }

    @Deprecated
    public void setCancelReason(String string) {
        this.setReason(TextComponent.fromLegacy(string));
    }

    @Deprecated
    public BaseComponent[] getCancelReasonComponents() {
        return new BaseComponent[]{this.getReason()};
    }

    @Deprecated
    public void setCancelReason(BaseComponent ... baseComponentArray) {
        this.setReason(TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    public BaseComponent getReason() {
        return this.reason;
    }

    public PendingConnection getConnection() {
        return this.connection;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public void setReason(BaseComponent baseComponent) {
        this.reason = baseComponent;
    }

    @Override
    public String toString() {
        return "PreLoginEvent(cancelled=" + this.isCancelled() + ", reason=" + this.getReason() + ", connection=" + this.getConnection() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PreLoginEvent)) {
            return false;
        }
        PreLoginEvent preLoginEvent = (PreLoginEvent)object;
        if (!preLoginEvent.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != preLoginEvent.isCancelled()) {
            return false;
        }
        BaseComponent baseComponent = this.getReason();
        BaseComponent baseComponent2 = preLoginEvent.getReason();
        if (baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2)) {
            return false;
        }
        PendingConnection pendingConnection = this.getConnection();
        PendingConnection pendingConnection2 = preLoginEvent.getConnection();
        return !(pendingConnection == null ? pendingConnection2 != null : !pendingConnection.equals(pendingConnection2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof PreLoginEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        BaseComponent baseComponent = this.getReason();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        PendingConnection pendingConnection = this.getConnection();
        n3 = n3 * 59 + (pendingConnection == null ? 43 : pendingConnection.hashCode());
        return n3;
    }
}

