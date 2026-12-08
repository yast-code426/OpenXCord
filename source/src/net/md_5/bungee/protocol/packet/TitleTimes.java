/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TitleTimes
extends DefinedPacket {
    private int fadeIn;
    private int stay;
    private int fadeOut;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.fadeIn = byteBuf.readInt();
        this.stay = byteBuf.readInt();
        this.fadeOut = byteBuf.readInt();
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        byteBuf.writeInt(this.fadeIn);
        byteBuf.writeInt(this.stay);
        byteBuf.writeInt(this.fadeOut);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getFadeIn() {
        return this.fadeIn;
    }

    public int getStay() {
        return this.stay;
    }

    public int getFadeOut() {
        return this.fadeOut;
    }

    public void setFadeIn(int n2) {
        this.fadeIn = n2;
    }

    public void setStay(int n2) {
        this.stay = n2;
    }

    public void setFadeOut(int n2) {
        this.fadeOut = n2;
    }

    @Override
    public String toString() {
        return "TitleTimes(fadeIn=" + this.getFadeIn() + ", stay=" + this.getStay() + ", fadeOut=" + this.getFadeOut() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TitleTimes)) {
            return false;
        }
        TitleTimes titleTimes = (TitleTimes)object;
        if (!titleTimes.canEqual(this)) {
            return false;
        }
        if (this.getFadeIn() != titleTimes.getFadeIn()) {
            return false;
        }
        if (this.getStay() != titleTimes.getStay()) {
            return false;
        }
        return this.getFadeOut() == titleTimes.getFadeOut();
    }

    protected boolean canEqual(Object object) {
        return object instanceof TitleTimes;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getFadeIn();
        n3 = n3 * 59 + this.getStay();
        n3 = n3 * 59 + this.getFadeOut();
        return n3;
    }
}

