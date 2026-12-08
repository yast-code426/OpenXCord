/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ScoreboardScoreReset
extends DefinedPacket {
    private String itemName;
    private String scoreName;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.itemName = ScoreboardScoreReset.readString(byteBuf);
        this.scoreName = (String)this.readNullable(DefinedPacket::readString, byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ScoreboardScoreReset.writeString(this.itemName, byteBuf);
        this.writeNullable(this.scoreName, DefinedPacket::writeString, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getItemName() {
        return this.itemName;
    }

    public String getScoreName() {
        return this.scoreName;
    }

    public void setItemName(String string) {
        this.itemName = string;
    }

    public void setScoreName(String string) {
        this.scoreName = string;
    }

    @Override
    public String toString() {
        return "ScoreboardScoreReset(itemName=" + this.getItemName() + ", scoreName=" + this.getScoreName() + ")";
    }

    public ScoreboardScoreReset() {
    }

    public ScoreboardScoreReset(String string, String string2) {
        this.itemName = string;
        this.scoreName = string2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ScoreboardScoreReset)) {
            return false;
        }
        ScoreboardScoreReset scoreboardScoreReset = (ScoreboardScoreReset)object;
        if (!scoreboardScoreReset.canEqual(this)) {
            return false;
        }
        String string = this.getItemName();
        String string2 = scoreboardScoreReset.getItemName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getScoreName();
        String string4 = scoreboardScoreReset.getScoreName();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ScoreboardScoreReset;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getItemName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getScoreName();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n3;
    }
}

