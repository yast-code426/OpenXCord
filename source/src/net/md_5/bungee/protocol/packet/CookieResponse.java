/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class CookieResponse
extends DefinedPacket {
    private String cookie;
    private byte[] data;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.cookie = CookieResponse.readString(byteBuf);
        this.data = (byte[])this.readNullable(DefinedPacket::readArray, byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        CookieResponse.writeString(this.cookie, byteBuf);
        this.writeNullable(this.data, DefinedPacket::writeArray, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getCookie() {
        return this.cookie;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setCookie(String string) {
        this.cookie = string;
    }

    public void setData(byte[] byArray) {
        this.data = byArray;
    }

    @Override
    public String toString() {
        return "CookieResponse(cookie=" + this.getCookie() + ", data=" + Arrays.toString(this.getData()) + ")";
    }

    public CookieResponse() {
    }

    public CookieResponse(String string, byte[] byArray) {
        this.cookie = string;
        this.data = byArray;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CookieResponse)) {
            return false;
        }
        CookieResponse cookieResponse = (CookieResponse)object;
        if (!cookieResponse.canEqual(this)) {
            return false;
        }
        String string = this.getCookie();
        String string2 = cookieResponse.getCookie();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        return Arrays.equals(this.getData(), cookieResponse.getData());
    }

    protected boolean canEqual(Object object) {
        return object instanceof CookieResponse;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getCookie();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getData());
        return n3;
    }
}

