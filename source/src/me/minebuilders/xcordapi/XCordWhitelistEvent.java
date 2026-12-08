/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.xcordapi;

import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class XCordWhitelistEvent
extends Event
implements Cancellable {
    private String player;
    private String ip;
    private long time;
    private boolean cancelled = false;

    public XCordWhitelistEvent(String string, String string2, long l2) {
        this.player = string;
        this.ip = string2;
        this.time = l2;
    }

    public String getPlayer() {
        return this.player;
    }

    public void setPlayer(String string) {
        this.player = string;
    }

    public String getIp() {
        return this.ip;
    }

    public void setIp(String string) {
        this.ip = string;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long l2) {
        this.time = l2;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public String toString() {
        return "XCordWhitelistEvent(player=" + this.getPlayer() + ", ip=" + this.getIp() + ", time=" + this.getTime() + ", cancelled=" + this.isCancelled() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof XCordWhitelistEvent)) {
            return false;
        }
        XCordWhitelistEvent xCordWhitelistEvent = (XCordWhitelistEvent)object;
        if (!xCordWhitelistEvent.canEqual(this)) {
            return false;
        }
        if (this.getTime() != xCordWhitelistEvent.getTime()) {
            return false;
        }
        if (this.isCancelled() != xCordWhitelistEvent.isCancelled()) {
            return false;
        }
        String string = this.getPlayer();
        String string2 = xCordWhitelistEvent.getPlayer();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getIp();
        String string4 = xCordWhitelistEvent.getIp();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof XCordWhitelistEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getTime();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        n3 = n3 * 59 + (this.isCancelled() ? 79 : 97);
        String string = this.getPlayer();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getIp();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n3;
    }
}

