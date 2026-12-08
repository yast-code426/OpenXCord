/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.PlayerPosition;

public class PlayerPositionAndLook
extends PlayerPosition {
    private float yaw;
    private float pitch;
    private int teleportId;

    public PlayerPositionAndLook(double d2, double d3, double d4, float f2, float f3, int n2, boolean bl) {
        super(d2, d3, d4, bl);
        this.yaw = f2;
        this.pitch = f3;
        this.teleportId = n2;
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        byteBuf.writeDouble(this.x);
        if (n2 < 16) {
            byteBuf.writeDouble(this.y + (double)1.62f);
        } else {
            byteBuf.writeDouble(this.y);
        }
        byteBuf.writeDouble(this.z);
        byteBuf.writeFloat(this.yaw);
        byteBuf.writeFloat(this.pitch);
        if (n2 < 16) {
            byteBuf.writeBoolean(false);
        } else {
            byteBuf.writeByte(0);
        }
        if (n2 >= 107) {
            DefinedPacket.writeVarInt(this.teleportId, byteBuf);
        }
        if (n2 >= 755 && n2 < 762) {
            byteBuf.writeBoolean(false);
        }
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.x = byteBuf.readDouble();
        this.y = byteBuf.readDouble();
        if (n2 < 16) {
            byteBuf.readDouble();
        }
        this.z = byteBuf.readDouble();
        this.yaw = byteBuf.readFloat();
        this.pitch = byteBuf.readFloat();
        this.onGround = byteBuf.readBoolean();
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public String toString() {
        return "PlayerPositionAndLook{yaw=" + this.yaw + ", pitch=" + this.pitch + ", teleportId=" + this.teleportId + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", onGround=" + this.onGround + '}';
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public int getTeleportId() {
        return this.teleportId;
    }

    public void setYaw(float f2) {
        this.yaw = f2;
    }

    public void setPitch(float f2) {
        this.pitch = f2;
    }

    public void setTeleportId(int n2) {
        this.teleportId = n2;
    }

    public PlayerPositionAndLook() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerPositionAndLook)) {
            return false;
        }
        PlayerPositionAndLook playerPositionAndLook = (PlayerPositionAndLook)object;
        if (!playerPositionAndLook.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        if (Float.compare(this.getYaw(), playerPositionAndLook.getYaw()) != 0) {
            return false;
        }
        if (Float.compare(this.getPitch(), playerPositionAndLook.getPitch()) != 0) {
            return false;
        }
        return this.getTeleportId() == playerPositionAndLook.getTeleportId();
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof PlayerPositionAndLook;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        n3 = n3 * 59 + Float.floatToIntBits(this.getYaw());
        n3 = n3 * 59 + Float.floatToIntBits(this.getPitch());
        n3 = n3 * 59 + this.getTeleportId();
        return n3;
    }
}

