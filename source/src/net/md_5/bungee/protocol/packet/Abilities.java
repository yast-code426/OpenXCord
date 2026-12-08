/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Abilities
extends DefinedPacket {
    private byte flags;
    private float speed;
    private float other;

    public Abilities(byte by, float f2, float f3) {
        this.flags = by;
        this.speed = f2;
        this.other = f3;
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        byteBuf.writeByte(this.flags);
        byteBuf.writeFloat(this.speed);
        byteBuf.writeFloat(this.other);
    }

    public byte getFlags() {
        return this.flags;
    }

    public void setFlags(byte by) {
        this.flags = by;
    }

    public float getSpeed() {
        return this.speed;
    }

    public void setSpeed(float f2) {
        this.speed = f2;
    }

    public float getOther() {
        return this.other;
    }

    public void setOther(float f2) {
        this.other = f2;
    }

    @Override
    public String toString() {
        return "Abilities(flags=" + this.getFlags() + ", speed=" + this.getSpeed() + ", other=" + this.getOther() + ")";
    }

    public Abilities() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Abilities)) {
            return false;
        }
        Abilities abilities = (Abilities)object;
        if (!abilities.canEqual(this)) {
            return false;
        }
        if (this.getFlags() != abilities.getFlags()) {
            return false;
        }
        if (Float.compare(this.getSpeed(), abilities.getSpeed()) != 0) {
            return false;
        }
        return Float.compare(this.getOther(), abilities.getOther()) == 0;
    }

    protected boolean canEqual(Object object) {
        return object instanceof Abilities;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getFlags();
        n3 = n3 * 59 + Float.floatToIntBits(this.getSpeed());
        n3 = n3 * 59 + Float.floatToIntBits(this.getOther());
        return n3;
    }
}

