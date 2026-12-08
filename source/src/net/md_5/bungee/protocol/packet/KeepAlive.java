/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class KeepAlive
extends MultiVersionPacketV17 {
    private long randomId;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.randomId = byteBuf.readInt();
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.randomId = n2 >= 340 ? byteBuf.readLong() : (long)KeepAlive.readVarInt(byteBuf);
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        byteBuf.writeInt((int)this.randomId);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 340) {
            byteBuf.writeLong(this.randomId);
        } else {
            KeepAlive.writeVarInt((int)this.randomId, byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public long getRandomId() {
        return this.randomId;
    }

    public void setRandomId(long l2) {
        this.randomId = l2;
    }

    @Override
    public String toString() {
        return "KeepAlive(randomId=" + this.getRandomId() + ")";
    }

    public KeepAlive() {
    }

    public KeepAlive(long l2) {
        this.randomId = l2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof KeepAlive)) {
            return false;
        }
        KeepAlive keepAlive = (KeepAlive)object;
        if (!keepAlive.canEqual(this)) {
            return false;
        }
        return this.getRandomId() == keepAlive.getRandomId();
    }

    protected boolean canEqual(Object object) {
        return object instanceof KeepAlive;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getRandomId();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        return n3;
    }
}

