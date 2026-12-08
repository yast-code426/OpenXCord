/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerPosition
extends DefinedPacket {
    protected double x;
    protected double y;
    protected double z;
    protected boolean onGround;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.x = byteBuf.readDouble();
        this.y = byteBuf.readDouble();
        if (n2 <= 16) {
            byteBuf.readDouble();
        }
        this.z = byteBuf.readDouble();
        this.onGround = byteBuf.readBoolean();
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getZ() {
        return this.z;
    }

    public boolean isOnGround() {
        return this.onGround;
    }

    public void setX(double d2) {
        this.x = d2;
    }

    public void setY(double d2) {
        this.y = d2;
    }

    public void setZ(double d2) {
        this.z = d2;
    }

    public void setOnGround(boolean bl) {
        this.onGround = bl;
    }

    @Override
    public String toString() {
        return "PlayerPosition(x=" + this.getX() + ", y=" + this.getY() + ", z=" + this.getZ() + ", onGround=" + this.isOnGround() + ")";
    }

    public PlayerPosition() {
    }

    public PlayerPosition(double d2, double d3, double d4, boolean bl) {
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.onGround = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerPosition)) {
            return false;
        }
        PlayerPosition playerPosition = (PlayerPosition)object;
        if (!playerPosition.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getX(), playerPosition.getX()) != 0) {
            return false;
        }
        if (Double.compare(this.getY(), playerPosition.getY()) != 0) {
            return false;
        }
        if (Double.compare(this.getZ(), playerPosition.getZ()) != 0) {
            return false;
        }
        return this.isOnGround() == playerPosition.isOnGround();
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerPosition;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = Double.doubleToLongBits(this.getX());
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        long l3 = Double.doubleToLongBits(this.getY());
        n3 = n3 * 59 + (int)(l3 >>> 32 ^ l3);
        long l4 = Double.doubleToLongBits(this.getZ());
        n3 = n3 * 59 + (int)(l4 >>> 32 ^ l4);
        n3 = n3 * 59 + (this.isOnGround() ? 79 : 97);
        return n3;
    }
}

