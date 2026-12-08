/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class StoreCookie
extends DefinedPacket {
    private String key;
    private byte[] data;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.key = StoreCookie.readString(byteBuf);
        this.data = StoreCookie.readArray(byteBuf, 5120);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        StoreCookie.writeString(this.key, byteBuf);
        StoreCookie.writeArray(this.data, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getKey() {
        return this.key;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setKey(String string) {
        this.key = string;
    }

    public void setData(byte[] byArray) {
        this.data = byArray;
    }

    @Override
    public String toString() {
        return "StoreCookie(key=" + this.getKey() + ", data=" + Arrays.toString(this.getData()) + ")";
    }

    public StoreCookie() {
    }

    public StoreCookie(String string, byte[] byArray) {
        this.key = string;
        this.data = byArray;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof StoreCookie)) {
            return false;
        }
        StoreCookie storeCookie = (StoreCookie)object;
        if (!storeCookie.canEqual(this)) {
            return false;
        }
        String string = this.getKey();
        String string2 = storeCookie.getKey();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        return Arrays.equals(this.getData(), storeCookie.getData());
    }

    protected boolean canEqual(Object object) {
        return object instanceof StoreCookie;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getKey();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getData());
        return n3;
    }
}

