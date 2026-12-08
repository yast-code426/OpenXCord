/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ClearTitles
extends DefinedPacket {
    private boolean reset;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.reset = byteBuf.readBoolean();
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        byteBuf.writeBoolean(this.reset);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public boolean isReset() {
        return this.reset;
    }

    public void setReset(boolean bl) {
        this.reset = bl;
    }

    @Override
    public String toString() {
        return "ClearTitles(reset=" + this.isReset() + ")";
    }

    public ClearTitles() {
    }

    public ClearTitles(boolean bl) {
        this.reset = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClearTitles)) {
            return false;
        }
        ClearTitles clearTitles = (ClearTitles)object;
        if (!clearTitles.canEqual(this)) {
            return false;
        }
        return this.isReset() == clearTitles.isReset();
    }

    protected boolean canEqual(Object object) {
        return object instanceof ClearTitles;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isReset() ? 79 : 97);
        return n3;
    }
}

