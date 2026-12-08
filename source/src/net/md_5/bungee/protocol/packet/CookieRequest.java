/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class CookieRequest
extends DefinedPacket {
    private String cookie;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.cookie = CookieRequest.readString(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        CookieRequest.writeString(this.cookie, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getCookie() {
        return this.cookie;
    }

    public void setCookie(String string) {
        this.cookie = string;
    }

    @Override
    public String toString() {
        return "CookieRequest(cookie=" + this.getCookie() + ")";
    }

    public CookieRequest() {
    }

    public CookieRequest(String string) {
        this.cookie = string;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CookieRequest)) {
            return false;
        }
        CookieRequest cookieRequest = (CookieRequest)object;
        if (!cookieRequest.canEqual(this)) {
            return false;
        }
        String string = this.getCookie();
        String string2 = cookieRequest.getCookie();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof CookieRequest;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getCookie();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

