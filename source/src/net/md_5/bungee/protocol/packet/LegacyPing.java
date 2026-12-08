/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class LegacyPing
extends DefinedPacket {
    private final boolean v1_5;

    @Override
    public void read(ByteBuf byteBuf) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void write(ByteBuf byteBuf) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public boolean isV1_5() {
        return this.v1_5;
    }

    @Override
    public String toString() {
        return "LegacyPing(v1_5=" + this.isV1_5() + ")";
    }

    public LegacyPing(boolean bl) {
        this.v1_5 = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LegacyPing)) {
            return false;
        }
        LegacyPing legacyPing = (LegacyPing)object;
        if (!legacyPing.canEqual(this)) {
            return false;
        }
        return this.isV1_5() == legacyPing.isV1_5();
    }

    protected boolean canEqual(Object object) {
        return object instanceof LegacyPing;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isV1_5() ? 79 : 97);
        return n3;
    }
}

