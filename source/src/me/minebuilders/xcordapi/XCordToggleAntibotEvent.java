/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.xcordapi;

import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class XCordToggleAntibotEvent
extends Event
implements Cancellable {
    private boolean toggleState;
    private int connectionsPerSecond;
    private boolean cancelled = false;
    private int blacklists;
    private int totalConnectionsDuringAttack;

    public XCordToggleAntibotEvent(boolean bl, int n2, int n3, int n4) {
        this.toggleState = bl;
        this.connectionsPerSecond = n2;
        this.blacklists = n3;
        this.totalConnectionsDuringAttack = n4;
    }

    public boolean isAntiBotToggledOn() {
        return this.toggleState;
    }

    public void setToggleState(boolean bl) {
        this.toggleState = bl;
    }

    public int getConnectionsPerSecond() {
        return this.connectionsPerSecond;
    }

    public void setConnectionsPerSecond(int n2) {
        this.connectionsPerSecond = n2;
    }

    public boolean isToggleState() {
        return this.toggleState;
    }

    public int getBlacklists() {
        return this.blacklists;
    }

    public int getTotalConnectionsDuringAttack() {
        return this.totalConnectionsDuringAttack;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public void setBlacklists(int n2) {
        this.blacklists = n2;
    }

    public void setTotalConnectionsDuringAttack(int n2) {
        this.totalConnectionsDuringAttack = n2;
    }

    public String toString() {
        return "XCordToggleAntibotEvent(toggleState=" + this.isToggleState() + ", connectionsPerSecond=" + this.getConnectionsPerSecond() + ", cancelled=" + this.isCancelled() + ", blacklists=" + this.getBlacklists() + ", totalConnectionsDuringAttack=" + this.getTotalConnectionsDuringAttack() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof XCordToggleAntibotEvent)) {
            return false;
        }
        XCordToggleAntibotEvent xCordToggleAntibotEvent = (XCordToggleAntibotEvent)object;
        if (!xCordToggleAntibotEvent.canEqual(this)) {
            return false;
        }
        if (this.isToggleState() != xCordToggleAntibotEvent.isToggleState()) {
            return false;
        }
        if (this.getConnectionsPerSecond() != xCordToggleAntibotEvent.getConnectionsPerSecond()) {
            return false;
        }
        if (this.isCancelled() != xCordToggleAntibotEvent.isCancelled()) {
            return false;
        }
        if (this.getBlacklists() != xCordToggleAntibotEvent.getBlacklists()) {
            return false;
        }
        return this.getTotalConnectionsDuringAttack() == xCordToggleAntibotEvent.getTotalConnectionsDuringAttack();
    }

    protected boolean canEqual(Object object) {
        return object instanceof XCordToggleAntibotEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isToggleState() ? 79 : 97);
        n3 = n3 * 59 + this.getConnectionsPerSecond();
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        n3 = n3 * 59 + this.getBlacklists();
        n3 = n3 * 59 + this.getTotalConnectionsDuringAttack();
        return n3;
    }
}

