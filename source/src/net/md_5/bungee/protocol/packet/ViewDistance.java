/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class ViewDistance
extends DefinedPacket {
    private int distance;

    @Override
    public void read(ByteBuf byteBuf) {
        this.distance = DefinedPacket.readVarInt(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf) {
        DefinedPacket.writeVarInt(this.distance, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getDistance() {
        return this.distance;
    }

    public void setDistance(int n2) {
        this.distance = n2;
    }

    @Override
    public String toString() {
        return "ViewDistance(distance=" + this.getDistance() + ")";
    }

    public ViewDistance() {
    }

    public ViewDistance(int n2) {
        this.distance = n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ViewDistance)) {
            return false;
        }
        ViewDistance viewDistance = (ViewDistance)object;
        if (!viewDistance.canEqual(this)) {
            return false;
        }
        return this.getDistance() == viewDistance.getDistance();
    }

    protected boolean canEqual(Object object) {
        return object instanceof ViewDistance;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getDistance();
        return n3;
    }
}

