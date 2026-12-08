/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class GameState
extends DefinedPacket {
    public static final short IMMEDIATE_RESPAWN = 11;
    private short state;
    private float value;

    @Override
    public void read(ByteBuf byteBuf) {
        this.state = byteBuf.readUnsignedByte();
        this.value = byteBuf.readFloat();
    }

    @Override
    public void write(ByteBuf byteBuf) {
        byteBuf.writeByte(this.state);
        byteBuf.writeFloat(this.value);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public short getState() {
        return this.state;
    }

    public float getValue() {
        return this.value;
    }

    public void setState(short s2) {
        this.state = s2;
    }

    public void setValue(float f2) {
        this.value = f2;
    }

    @Override
    public String toString() {
        return "GameState(state=" + this.getState() + ", value=" + this.getValue() + ")";
    }

    public GameState() {
    }

    public GameState(short s2, float f2) {
        this.state = s2;
        this.value = f2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof GameState)) {
            return false;
        }
        GameState gameState = (GameState)object;
        if (!gameState.canEqual(this)) {
            return false;
        }
        if (this.getState() != gameState.getState()) {
            return false;
        }
        return Float.compare(this.getValue(), gameState.getValue()) == 0;
    }

    protected boolean canEqual(Object object) {
        return object instanceof GameState;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getState();
        n3 = n3 * 59 + Float.floatToIntBits(this.getValue());
        return n3;
    }
}

