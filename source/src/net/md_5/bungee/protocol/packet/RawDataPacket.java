/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class RawDataPacket
extends DefinedPacket {
    private ByteBuf rawData;

    public RawDataPacket(ByteBuf byteBuf) {
        this.rawData = byteBuf;
    }

    public RawDataPacket() {
    }

    public ByteBuf getRawData() {
        return this.rawData;
    }

    @Override
    public void read(ByteBuf byteBuf) {
        this.rawData = byteBuf.copy();
        this.rawData.retain();
    }

    @Override
    public void write(ByteBuf byteBuf) {
        byteBuf.writeBytes(this.rawData.slice());
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof RawDataPacket) {
            return ((RawDataPacket)object).rawData.equals(this.rawData);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.rawData.hashCode();
    }

    @Override
    public String toString() {
        return "xxx";
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
    }
}

