/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class ClientStatus
extends DefinedPacket {
    private byte payload;

    @Override
    public void read(ByteBuf byteBuf) {
        this.payload = byteBuf.readByte();
    }

    @Override
    public void write(ByteBuf byteBuf) {
        byteBuf.writeByte(this.payload);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public byte getPayload() {
        return this.payload;
    }

    public void setPayload(byte by) {
        this.payload = by;
    }

    @Override
    public String toString() {
        return "ClientStatus(payload=" + this.getPayload() + ")";
    }

    public ClientStatus() {
    }

    public ClientStatus(byte by) {
        this.payload = by;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClientStatus)) {
            return false;
        }
        ClientStatus clientStatus = (ClientStatus)object;
        if (!clientStatus.canEqual(this)) {
            return false;
        }
        return this.getPayload() == clientStatus.getPayload();
    }

    protected boolean canEqual(Object object) {
        return object instanceof ClientStatus;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getPayload();
        return n3;
    }
}

