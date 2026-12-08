/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SetCompression
extends DefinedPacket {
    private int threshold;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.threshold = DefinedPacket.readVarInt(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        DefinedPacket.writeVarInt(this.threshold, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getThreshold() {
        return this.threshold;
    }

    public void setThreshold(int n2) {
        this.threshold = n2;
    }

    @Override
    public String toString() {
        return "SetCompression(threshold=" + this.getThreshold() + ")";
    }

    public SetCompression() {
    }

    public SetCompression(int n2) {
        this.threshold = n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SetCompression)) {
            return false;
        }
        SetCompression setCompression = (SetCompression)object;
        if (!setCompression.canEqual(this)) {
            return false;
        }
        return this.getThreshold() == setCompression.getThreshold();
    }

    protected boolean canEqual(Object object) {
        return object instanceof SetCompression;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getThreshold();
        return n3;
    }
}

