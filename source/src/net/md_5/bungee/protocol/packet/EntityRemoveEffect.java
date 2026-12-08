/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;

public class EntityRemoveEffect
extends MultiVersionPacketV17 {
    private int entityId;
    private int effectId;

    @Override
    public void read(ByteBuf byteBuf) {
        this.entityId = EntityRemoveEffect.readVarInt(byteBuf);
        this.effectId = byteBuf.readUnsignedByte();
    }

    @Override
    protected void v17Read(ByteBuf byteBuf) {
        this.entityId = byteBuf.readInt();
        this.effectId = byteBuf.readUnsignedByte();
    }

    @Override
    public void write(ByteBuf byteBuf) {
        EntityRemoveEffect.writeVarInt(this.entityId, byteBuf);
        byteBuf.writeByte(this.effectId);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    protected void v17Write(ByteBuf byteBuf) {
        byteBuf.writeInt(this.entityId);
        byteBuf.writeByte(this.effectId);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public int getEffectId() {
        return this.effectId;
    }

    public void setEntityId(int n2) {
        this.entityId = n2;
    }

    public void setEffectId(int n2) {
        this.effectId = n2;
    }

    @Override
    public String toString() {
        return "EntityRemoveEffect(entityId=" + this.getEntityId() + ", effectId=" + this.getEffectId() + ")";
    }

    public EntityRemoveEffect() {
    }

    public EntityRemoveEffect(int n2, int n3) {
        this.entityId = n2;
        this.effectId = n3;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EntityRemoveEffect)) {
            return false;
        }
        EntityRemoveEffect entityRemoveEffect = (EntityRemoveEffect)object;
        if (!entityRemoveEffect.canEqual(this)) {
            return false;
        }
        if (this.getEntityId() != entityRemoveEffect.getEntityId()) {
            return false;
        }
        return this.getEffectId() == entityRemoveEffect.getEffectId();
    }

    protected boolean canEqual(Object object) {
        return object instanceof EntityRemoveEffect;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getEntityId();
        n3 = n3 * 59 + this.getEffectId();
        return n3;
    }
}

