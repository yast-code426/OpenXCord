/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class EntityEffect
extends MultiVersionPacketV17 {
    private int entityId;
    private int effectId;
    private int amplifier;
    private int duration;
    private boolean hideParticles;

    @Override
    protected void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.entityId = byteBuf.readInt();
        this.effectId = byteBuf.readUnsignedByte();
        this.amplifier = byteBuf.readUnsignedByte();
        this.duration = byteBuf.readShort();
    }

    @Override
    public void read(ByteBuf byteBuf) {
        this.entityId = EntityEffect.readVarInt(byteBuf);
        this.effectId = byteBuf.readUnsignedByte();
        this.amplifier = byteBuf.readUnsignedByte();
        this.duration = EntityEffect.readVarInt(byteBuf);
        this.hideParticles = byteBuf.readBoolean();
    }

    @Override
    protected void v17Write(ByteBuf byteBuf) {
        byteBuf.writeInt(this.effectId);
        byteBuf.writeByte(this.effectId);
        byteBuf.writeByte(this.amplifier);
        byteBuf.writeShort(this.duration);
    }

    @Override
    public void write(ByteBuf byteBuf) {
        EntityEffect.writeVarInt(this.entityId, byteBuf);
        byteBuf.writeByte(this.effectId);
        byteBuf.writeByte(this.amplifier);
        EntityEffect.writeVarInt(this.duration, byteBuf);
        byteBuf.writeBoolean(this.hideParticles);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public int getEffectId() {
        return this.effectId;
    }

    public int getAmplifier() {
        return this.amplifier;
    }

    public int getDuration() {
        return this.duration;
    }

    public boolean isHideParticles() {
        return this.hideParticles;
    }

    public void setEntityId(int n2) {
        this.entityId = n2;
    }

    public void setEffectId(int n2) {
        this.effectId = n2;
    }

    public void setAmplifier(int n2) {
        this.amplifier = n2;
    }

    public void setDuration(int n2) {
        this.duration = n2;
    }

    public void setHideParticles(boolean bl) {
        this.hideParticles = bl;
    }

    @Override
    public String toString() {
        return "EntityEffect(entityId=" + this.getEntityId() + ", effectId=" + this.getEffectId() + ", amplifier=" + this.getAmplifier() + ", duration=" + this.getDuration() + ", hideParticles=" + this.isHideParticles() + ")";
    }

    public EntityEffect() {
    }

    public EntityEffect(int n2, int n3, int n4, int n5, boolean bl) {
        this.entityId = n2;
        this.effectId = n3;
        this.amplifier = n4;
        this.duration = n5;
        this.hideParticles = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EntityEffect)) {
            return false;
        }
        EntityEffect entityEffect = (EntityEffect)object;
        if (!entityEffect.canEqual(this)) {
            return false;
        }
        if (this.getEntityId() != entityEffect.getEntityId()) {
            return false;
        }
        if (this.getEffectId() != entityEffect.getEffectId()) {
            return false;
        }
        if (this.getAmplifier() != entityEffect.getAmplifier()) {
            return false;
        }
        if (this.getDuration() != entityEffect.getDuration()) {
            return false;
        }
        return this.isHideParticles() == entityEffect.isHideParticles();
    }

    protected boolean canEqual(Object object) {
        return object instanceof EntityEffect;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getEntityId();
        n3 = n3 * 59 + this.getEffectId();
        n3 = n3 * 59 + this.getAmplifier();
        n3 = n3 * 59 + this.getDuration();
        n3 = n3 * 59 + (this.isHideParticles() ? 79 : 97);
        return n3;
    }
}

