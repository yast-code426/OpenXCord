/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ScoreboardDisplay
extends DefinedPacket {
    private int position;
    private String name;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.position = n2 >= 764 ? ScoreboardDisplay.readVarInt(byteBuf) : (int)byteBuf.readByte();
        this.name = ScoreboardDisplay.readString(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 764) {
            ScoreboardDisplay.writeVarInt(this.position, byteBuf);
        } else {
            byteBuf.writeByte(this.position);
        }
        ScoreboardDisplay.writeString(this.name, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getPosition() {
        return this.position;
    }

    public String getName() {
        return this.name;
    }

    public void setPosition(int n2) {
        this.position = n2;
    }

    public void setName(String string) {
        this.name = string;
    }

    @Override
    public String toString() {
        return "ScoreboardDisplay(position=" + this.getPosition() + ", name=" + this.getName() + ")";
    }

    public ScoreboardDisplay() {
    }

    public ScoreboardDisplay(int n2, String string) {
        this.position = n2;
        this.name = string;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ScoreboardDisplay)) {
            return false;
        }
        ScoreboardDisplay scoreboardDisplay = (ScoreboardDisplay)object;
        if (!scoreboardDisplay.canEqual(this)) {
            return false;
        }
        if (this.getPosition() != scoreboardDisplay.getPosition()) {
            return false;
        }
        String string = this.getName();
        String string2 = scoreboardDisplay.getName();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ScoreboardDisplay;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getPosition();
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

