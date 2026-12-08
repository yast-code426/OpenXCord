/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.NumberFormat;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ScoreboardScore
extends MultiVersionPacketV17 {
    private String itemName;
    private byte action;
    private String scoreName;
    private int value;
    private BaseComponent displayName;
    private NumberFormat numberFormat;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.itemName = ScoreboardScore.readString(byteBuf);
        this.action = byteBuf.readByte();
        if (this.action != 1) {
            this.scoreName = ScoreboardScore.readString(byteBuf);
            this.value = byteBuf.readInt();
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ScoreboardScore.writeString(this.itemName, byteBuf);
        byteBuf.writeByte(this.action);
        if (this.action != 1) {
            ScoreboardScore.writeString(this.scoreName, byteBuf);
            byteBuf.writeInt(this.value);
        }
    }

    @Override
    public void read(ByteBuf byteBuf2, ProtocolConstants.Direction direction, int n2) {
        this.itemName = ScoreboardScore.readString(byteBuf2);
        this.action = n2 >= 765 ? (byte)0 : byteBuf2.readByte();
        this.scoreName = ScoreboardScore.readString(byteBuf2);
        if (this.action != 1) {
            this.value = ScoreboardScore.readVarInt(byteBuf2);
        }
        if (n2 >= 765) {
            this.displayName = (BaseComponent)this.readNullable(byteBuf -> ScoreboardScore.readBaseComponent(byteBuf, n2), byteBuf2);
            this.numberFormat = (NumberFormat)this.readNullable(byteBuf -> ScoreboardScore.readNumberFormat(byteBuf, n2), byteBuf2);
        }
    }

    @Override
    public void write(ByteBuf byteBuf2, ProtocolConstants.Direction direction, int n2) {
        ScoreboardScore.writeString(this.itemName, byteBuf2);
        if (n2 < 765) {
            byteBuf2.writeByte(this.action);
        }
        ScoreboardScore.writeString(this.scoreName, byteBuf2);
        if (this.action != 1 || n2 >= 765) {
            ScoreboardScore.writeVarInt(this.value, byteBuf2);
        }
        if (n2 >= 765) {
            this.writeNullable(this.displayName, (baseComponent, byteBuf) -> DefinedPacket.writeBaseComponent(baseComponent, byteBuf, n2), byteBuf2);
            this.writeNullable(this.numberFormat, (numberFormat, byteBuf) -> DefinedPacket.writeNumberFormat(numberFormat, byteBuf, n2), byteBuf2);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getItemName() {
        return this.itemName;
    }

    public byte getAction() {
        return this.action;
    }

    public String getScoreName() {
        return this.scoreName;
    }

    public int getValue() {
        return this.value;
    }

    public BaseComponent getDisplayName() {
        return this.displayName;
    }

    public NumberFormat getNumberFormat() {
        return this.numberFormat;
    }

    public void setItemName(String string) {
        this.itemName = string;
    }

    public void setAction(byte by) {
        this.action = by;
    }

    public void setScoreName(String string) {
        this.scoreName = string;
    }

    public void setValue(int n2) {
        this.value = n2;
    }

    public void setDisplayName(BaseComponent baseComponent) {
        this.displayName = baseComponent;
    }

    public void setNumberFormat(NumberFormat numberFormat) {
        this.numberFormat = numberFormat;
    }

    @Override
    public String toString() {
        return "ScoreboardScore(itemName=" + this.getItemName() + ", action=" + this.getAction() + ", scoreName=" + this.getScoreName() + ", value=" + this.getValue() + ", displayName=" + this.getDisplayName() + ", numberFormat=" + this.getNumberFormat() + ")";
    }

    public ScoreboardScore() {
    }

    public ScoreboardScore(String string, byte by, String string2, int n2, BaseComponent baseComponent, NumberFormat numberFormat) {
        this.itemName = string;
        this.action = by;
        this.scoreName = string2;
        this.value = n2;
        this.displayName = baseComponent;
        this.numberFormat = numberFormat;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ScoreboardScore)) {
            return false;
        }
        ScoreboardScore scoreboardScore = (ScoreboardScore)object;
        if (!scoreboardScore.canEqual(this)) {
            return false;
        }
        if (this.getAction() != scoreboardScore.getAction()) {
            return false;
        }
        if (this.getValue() != scoreboardScore.getValue()) {
            return false;
        }
        String string = this.getItemName();
        String string2 = scoreboardScore.getItemName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getScoreName();
        String string4 = scoreboardScore.getScoreName();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        BaseComponent baseComponent = this.getDisplayName();
        BaseComponent baseComponent2 = scoreboardScore.getDisplayName();
        if (baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2)) {
            return false;
        }
        NumberFormat numberFormat = this.getNumberFormat();
        NumberFormat numberFormat2 = scoreboardScore.getNumberFormat();
        return !(numberFormat == null ? numberFormat2 != null : !((Object)numberFormat).equals(numberFormat2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ScoreboardScore;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getAction();
        n3 = n3 * 59 + this.getValue();
        String string = this.getItemName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getScoreName();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        BaseComponent baseComponent = this.getDisplayName();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        NumberFormat numberFormat = this.getNumberFormat();
        n3 = n3 * 59 + (numberFormat == null ? 43 : ((Object)numberFormat).hashCode());
        return n3;
    }
}

