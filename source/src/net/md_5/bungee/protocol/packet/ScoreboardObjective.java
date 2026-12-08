/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import java.util.Locale;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Either;
import net.md_5.bungee.protocol.NumberFormat;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ScoreboardObjective
extends MultiVersionPacketV17 {
    private String name;
    private Either<String, BaseComponent> value;
    private HealthDisplay type;
    private byte action;
    private NumberFormat numberFormat;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.name = ScoreboardObjective.readString(byteBuf);
        this.value = ScoreboardObjective.readEitherBaseComponent(byteBuf, n2, true);
        this.action = byteBuf.readByte();
        this.type = HealthDisplay.INTEGER;
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ScoreboardObjective.writeString(this.name, byteBuf);
        ScoreboardObjective.writeString(this.type.toString(), byteBuf);
        byteBuf.writeByte(this.action);
    }

    @Override
    public void read(ByteBuf byteBuf2, ProtocolConstants.Direction direction, int n2) {
        this.name = ScoreboardObjective.readString(byteBuf2);
        this.action = byteBuf2.readByte();
        if (this.action == 0 || this.action == 2) {
            if (n2 >= 393) {
                this.value = ScoreboardObjective.readEitherBaseComponent(byteBuf2, n2, false);
                this.type = HealthDisplay.values()[ScoreboardObjective.readVarInt(byteBuf2)];
            } else {
                this.value = ScoreboardObjective.readEitherBaseComponent(byteBuf2, n2, true);
                this.type = HealthDisplay.fromString(ScoreboardObjective.readString(byteBuf2));
            }
            if (n2 >= 765) {
                this.numberFormat = (NumberFormat)this.readNullable(byteBuf -> ScoreboardObjective.readNumberFormat(byteBuf, n2), byteBuf2);
            }
        }
    }

    @Override
    public void write(ByteBuf byteBuf2, ProtocolConstants.Direction direction, int n2) {
        ScoreboardObjective.writeString(this.name, byteBuf2);
        byteBuf2.writeByte(this.action);
        if (this.action == 0 || this.action == 2) {
            ScoreboardObjective.writeEitherBaseComponent(this.value, byteBuf2, n2);
            if (n2 >= 393) {
                ScoreboardObjective.writeVarInt(this.type.ordinal(), byteBuf2);
            } else {
                ScoreboardObjective.writeString(this.type.toString(), byteBuf2);
            }
            if (n2 >= 765) {
                this.writeNullable(this.numberFormat, (numberFormat, byteBuf) -> DefinedPacket.writeNumberFormat(numberFormat, byteBuf, n2), byteBuf2);
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getName() {
        return this.name;
    }

    public Either<String, BaseComponent> getValue() {
        return this.value;
    }

    public HealthDisplay getType() {
        return this.type;
    }

    public byte getAction() {
        return this.action;
    }

    public NumberFormat getNumberFormat() {
        return this.numberFormat;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setValue(Either<String, BaseComponent> either) {
        this.value = either;
    }

    public void setType(HealthDisplay healthDisplay) {
        this.type = healthDisplay;
    }

    public void setAction(byte by) {
        this.action = by;
    }

    public void setNumberFormat(NumberFormat numberFormat) {
        this.numberFormat = numberFormat;
    }

    @Override
    public String toString() {
        return "ScoreboardObjective(name=" + this.getName() + ", value=" + this.getValue() + ", type=" + (Object)((Object)this.getType()) + ", action=" + this.getAction() + ", numberFormat=" + this.getNumberFormat() + ")";
    }

    public ScoreboardObjective() {
    }

    public ScoreboardObjective(String string, Either<String, BaseComponent> either, HealthDisplay healthDisplay, byte by, NumberFormat numberFormat) {
        this.name = string;
        this.value = either;
        this.type = healthDisplay;
        this.action = by;
        this.numberFormat = numberFormat;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ScoreboardObjective)) {
            return false;
        }
        ScoreboardObjective scoreboardObjective = (ScoreboardObjective)object;
        if (!scoreboardObjective.canEqual(this)) {
            return false;
        }
        if (this.getAction() != scoreboardObjective.getAction()) {
            return false;
        }
        String string = this.getName();
        String string2 = scoreboardObjective.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Either<String, BaseComponent> either = this.getValue();
        Either<String, BaseComponent> either2 = scoreboardObjective.getValue();
        if (either == null ? either2 != null : !((Object)either).equals(either2)) {
            return false;
        }
        HealthDisplay healthDisplay = this.getType();
        HealthDisplay healthDisplay2 = scoreboardObjective.getType();
        if (healthDisplay == null ? healthDisplay2 != null : !((Object)((Object)healthDisplay)).equals((Object)healthDisplay2)) {
            return false;
        }
        NumberFormat numberFormat = this.getNumberFormat();
        NumberFormat numberFormat2 = scoreboardObjective.getNumberFormat();
        return !(numberFormat == null ? numberFormat2 != null : !((Object)numberFormat).equals(numberFormat2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ScoreboardObjective;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getAction();
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        Either<String, BaseComponent> either = this.getValue();
        n3 = n3 * 59 + (either == null ? 43 : ((Object)either).hashCode());
        HealthDisplay healthDisplay = this.getType();
        n3 = n3 * 59 + (healthDisplay == null ? 43 : ((Object)((Object)healthDisplay)).hashCode());
        NumberFormat numberFormat = this.getNumberFormat();
        n3 = n3 * 59 + (numberFormat == null ? 43 : ((Object)numberFormat).hashCode());
        return n3;
    }

    public static enum HealthDisplay {
        INTEGER,
        HEARTS;


        public String toString() {
            return super.toString().toLowerCase(Locale.ROOT);
        }

        public static HealthDisplay fromString(String string) {
            return HealthDisplay.valueOf(string.toUpperCase(Locale.ROOT));
        }
    }
}

