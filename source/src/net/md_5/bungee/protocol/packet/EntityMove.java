/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class EntityMove
extends MultiVersionPacketV17 {
    private int entityId;
    private short x;
    private short y;
    private short z;
    boolean onGround;

    @Override
    protected void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.entityId = byteBuf.readInt();
        this.x = byteBuf.readByte();
        this.y = byteBuf.readByte();
        this.z = byteBuf.readByte();
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.entityId = EntityMove.readVarInt(byteBuf);
        if (n2 <= 47) {
            this.x = byteBuf.readByte();
            this.y = byteBuf.readByte();
            this.z = byteBuf.readByte();
        } else {
            this.x = byteBuf.readShort();
            this.y = byteBuf.readShort();
            this.z = byteBuf.readShort();
        }
        this.onGround = byteBuf.readBoolean();
    }

    @Override
    protected void v17Write(ByteBuf byteBuf) {
        byteBuf.writeInt(this.entityId);
        byteBuf.writeByte(this.x);
        byteBuf.writeByte(this.y);
        byteBuf.writeByte(this.z);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        EntityMove.writeVarInt(this.entityId, byteBuf);
        if (n2 <= 47) {
            byteBuf.writeByte(this.x);
            byteBuf.writeByte(this.y);
            byteBuf.writeByte(this.z);
        } else {
            byteBuf.writeShort(this.x);
            byteBuf.writeShort(this.y);
            byteBuf.writeShort(this.z);
        }
        byteBuf.writeBoolean(this.onGround);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
    }

    public int getEntityId() {
        return this.entityId;
    }

    public short getX() {
        return this.x;
    }

    public short getY() {
        return this.y;
    }

    public short getZ() {
        return this.z;
    }

    public boolean isOnGround() {
        return this.onGround;
    }

    public void setEntityId(int n2) {
        this.entityId = n2;
    }

    public void setX(short s2) {
        this.x = s2;
    }

    public void setY(short s2) {
        this.y = s2;
    }

    public void setZ(short s2) {
        this.z = s2;
    }

    public void setOnGround(boolean bl) {
        this.onGround = bl;
    }

    @Override
    public String toString() {
        return "EntityMove(entityId=" + this.getEntityId() + ", x=" + this.getX() + ", y=" + this.getY() + ", z=" + this.getZ() + ", onGround=" + this.isOnGround() + ")";
    }

    public EntityMove() {
    }

    public EntityMove(int n2, short s2, short s3, short s4, boolean bl) {
        this.entityId = n2;
        this.x = s2;
        this.y = s3;
        this.z = s4;
        this.onGround = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EntityMove)) {
            return false;
        }
        EntityMove entityMove = (EntityMove)object;
        if (!entityMove.canEqual(this)) {
            return false;
        }
        if (this.getEntityId() != entityMove.getEntityId()) {
            return false;
        }
        if (this.getX() != entityMove.getX()) {
            return false;
        }
        if (this.getY() != entityMove.getY()) {
            return false;
        }
        if (this.getZ() != entityMove.getZ()) {
            return false;
        }
        return this.isOnGround() == entityMove.isOnGround();
    }

    protected boolean canEqual(Object object) {
        return object instanceof EntityMove;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getEntityId();
        n3 = n3 * 59 + this.getX();
        n3 = n3 * 59 + this.getY();
        n3 = n3 * 59 + this.getZ();
        n3 = n3 * 59 + (this.isOnGround() ? 79 : 97);
        return n3;
    }
}

