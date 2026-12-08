/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class EntityStatus
extends DefinedPacket {
    public static final byte DEBUG_INFO_REDUCED = 22;
    public static final byte DEBUG_INFO_NORMAL = 23;
    private int entityId;
    private byte status;

    @Override
    public void read(ByteBuf byteBuf) {
        this.entityId = byteBuf.readInt();
        this.status = byteBuf.readByte();
    }

    @Override
    public void write(ByteBuf byteBuf) {
        byteBuf.writeInt(this.entityId);
        byteBuf.writeByte(this.status);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public byte getStatus() {
        return this.status;
    }

    public void setEntityId(int n2) {
        this.entityId = n2;
    }

    public void setStatus(byte by) {
        this.status = by;
    }

    @Override
    public String toString() {
        return "EntityStatus(entityId=" + this.getEntityId() + ", status=" + this.getStatus() + ")";
    }

    public EntityStatus() {
    }

    public EntityStatus(int n2, byte by) {
        this.entityId = n2;
        this.status = by;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EntityStatus)) {
            return false;
        }
        EntityStatus entityStatus = (EntityStatus)object;
        if (!entityStatus.canEqual(this)) {
            return false;
        }
        if (this.getEntityId() != entityStatus.getEntityId()) {
            return false;
        }
        return this.getStatus() == entityStatus.getStatus();
    }

    protected boolean canEqual(Object object) {
        return object instanceof EntityStatus;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getEntityId();
        n3 = n3 * 59 + this.getStatus();
        return n3;
    }
}

