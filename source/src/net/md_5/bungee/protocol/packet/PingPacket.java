/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PingPacket
extends DefinedPacket {
    private long time;

    @Override
    public void read(ByteBuf byteBuf) {
        this.time = byteBuf.readLong();
    }

    @Override
    public void write(ByteBuf byteBuf) {
        byteBuf.writeLong(this.time);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public int expectedMaxLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return 8;
    }

    @Override
    public int expectedMinLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return -1;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long l2) {
        this.time = l2;
    }

    @Override
    public String toString() {
        return "PingPacket(time=" + this.getTime() + ")";
    }

    public PingPacket() {
    }

    public PingPacket(long l2) {
        this.time = l2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PingPacket)) {
            return false;
        }
        PingPacket pingPacket = (PingPacket)object;
        if (!pingPacket.canEqual(this)) {
            return false;
        }
        return this.getTime() == pingPacket.getTime();
    }

    protected boolean canEqual(Object object) {
        return object instanceof PingPacket;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getTime();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        return n3;
    }
}

