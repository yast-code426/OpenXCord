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
import net.md_5.bungee.connection.LoginResult;

public class LoginEvent
extends AsyncEvent<LoginEvent>
implements Cancellable {
    private boolean cancelled;
    private BaseComponent reason;
    private LoginResult loginResult;
    private final PendingConnection connection;

    public LoginEvent(PendingConnection pendingConnection, Callback<LoginEvent> callback) {
        super(callback);
        this.connection = pendingConnection;
    }

    public LoginEvent(PendingConnection pendingConnection, Callback<LoginEvent> callback, LoginResult loginResult) {
        super(callback);
        this.connection = pendingConnection;
        this.loginResult = loginResult;
    }

    @Deprecated
    public String getCancelReason() {
        return TextComponent.toLegacyText(this.getReason());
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

    public LoginResult getLoginResult() {
        return this.loginResult;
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

    public void setLoginResult(LoginResult loginResult) {
        this.loginResult = loginResult;
    }

    @Override
    public String toString() {
        return "LoginEvent(cancelled=" + this.isCancelled() + ", reason=" + this.getReason() + ", loginResult=" + this.getLoginResult() + ", connection=" + this.getConnection() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginEvent)) {
            return false;
        }
        LoginEvent loginEvent = (LoginEvent)object;
        if (!loginEvent.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != loginEvent.isCancelled()) {
            return false;
        }
        BaseComponent baseComponent = this.getReason();
        BaseComponent baseComponent2 = loginEvent.getReason();
        if (baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2)) {
            return false;
        }
        LoginResult loginResult = this.getLoginResult();
        LoginResult loginResult2 = loginEvent.getLoginResult();
        if (loginResult == null ? loginResult2 != null : !((Object)loginResult).equals(loginResult2)) {
            return false;
        }
        PendingConnection pendingConnection = this.getConnection();
        PendingConnection pendingConnection2 = loginEvent.getConnection();
        return !(pendingConnection == null ? pendingConnection2 != null : !pendingConnection.equals(pendingConnection2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof LoginEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        BaseComponent baseComponent = this.getReason();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        LoginResult loginResult = this.getLoginResult();
        n3 = n3 * 59 + (loginResult == null ? 43 : ((Object)loginResult).hashCode());
        PendingConnection pendingConnection = this.getConnection();
        n3 = n3 * 59 + (pendingConnection == null ? 43 : pendingConnection.hashCode());
        return n3;
    }
}

