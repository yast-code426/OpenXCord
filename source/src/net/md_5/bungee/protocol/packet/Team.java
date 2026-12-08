/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.Either;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Team
extends MultiVersionPacketV17 {
    private String name;
    private byte mode;
    private Either<String, BaseComponent> displayName;
    private Either<String, BaseComponent> prefix;
    private Either<String, BaseComponent> suffix;
    private String nameTagVisibility;
    private String collisionRule;
    private int color;
    private byte friendlyFire;
    private String[] players;

    public Team(String string) {
        this.name = string;
        this.mode = 1;
    }

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.name = Team.readString(byteBuf);
        this.mode = byteBuf.readByte();
        if (this.mode == 0 || this.mode == 2) {
            this.displayName = Team.readEitherBaseComponent(byteBuf, n2, true);
            this.prefix = Team.readEitherBaseComponent(byteBuf, n2, true);
            this.suffix = Team.readEitherBaseComponent(byteBuf, n2, true);
            this.friendlyFire = byteBuf.readByte();
        }
        if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            int n3 = byteBuf.readShort();
            this.players = new String[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                this.players[i2] = Team.readString(byteBuf);
            }
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Team.writeString(this.name, byteBuf);
        byteBuf.writeByte(this.mode);
        if (this.mode == 0 || this.mode == 2) {
            Team.writeEitherBaseComponent(this.displayName, byteBuf, n2);
            Team.writeEitherBaseComponent(this.prefix, byteBuf, n2);
            Team.writeEitherBaseComponent(this.suffix, byteBuf, n2);
            byteBuf.writeByte(this.friendlyFire);
        }
        if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            byteBuf.writeShort(this.players.length);
            for (String string : this.players) {
                Team.writeString(string, byteBuf);
            }
        }
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.name = Team.readString(byteBuf);
        this.mode = byteBuf.readByte();
        if (this.mode == 0 || this.mode == 2) {
            if (n2 < 393) {
                this.displayName = Team.readEitherBaseComponent(byteBuf, n2, true);
                this.prefix = Team.readEitherBaseComponent(byteBuf, n2, true);
                this.suffix = Team.readEitherBaseComponent(byteBuf, n2, true);
            } else {
                this.displayName = Team.readEitherBaseComponent(byteBuf, n2, false);
            }
            this.friendlyFire = byteBuf.readByte();
            this.nameTagVisibility = Team.readString(byteBuf);
            if (n2 >= 107) {
                this.collisionRule = Team.readString(byteBuf);
            }
            int n3 = this.color = n2 >= 393 ? Team.readVarInt(byteBuf) : (int)byteBuf.readByte();
            if (n2 >= 393) {
                this.prefix = Team.readEitherBaseComponent(byteBuf, n2, false);
                this.suffix = Team.readEitherBaseComponent(byteBuf, n2, false);
            }
        }
        if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            int n4 = Team.readVarInt(byteBuf);
            this.players = new String[n4];
            for (int i2 = 0; i2 < n4; ++i2) {
                this.players[i2] = Team.readString(byteBuf);
            }
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Team.writeString(this.name, byteBuf);
        byteBuf.writeByte(this.mode);
        if (this.mode == 0 || this.mode == 2) {
            Team.writeEitherBaseComponent(this.displayName, byteBuf, n2);
            if (n2 < 393) {
                Team.writeEitherBaseComponent(this.prefix, byteBuf, n2);
                Team.writeEitherBaseComponent(this.suffix, byteBuf, n2);
            }
            byteBuf.writeByte(this.friendlyFire);
            Team.writeString(this.nameTagVisibility, byteBuf);
            if (n2 >= 107) {
                Team.writeString(this.collisionRule, byteBuf);
            }
            if (n2 >= 393) {
                Team.writeVarInt(this.color, byteBuf);
                Team.writeEitherBaseComponent(this.prefix, byteBuf, n2);
                Team.writeEitherBaseComponent(this.suffix, byteBuf, n2);
            } else {
                byteBuf.writeByte(this.color);
            }
        }
        if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            Team.writeVarInt(this.players.length, byteBuf);
            for (String string : this.players) {
                Team.writeString(string, byteBuf);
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

    public byte getMode() {
        return this.mode;
    }

    public Either<String, BaseComponent> getDisplayName() {
        return this.displayName;
    }

    public Either<String, BaseComponent> getPrefix() {
        return this.prefix;
    }

    public Either<String, BaseComponent> getSuffix() {
        return this.suffix;
    }

    public String getNameTagVisibility() {
        return this.nameTagVisibility;
    }

    public String getCollisionRule() {
        return this.collisionRule;
    }

    public int getColor() {
        return this.color;
    }

    public byte getFriendlyFire() {
        return this.friendlyFire;
    }

    public String[] getPlayers() {
        return this.players;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setMode(byte by) {
        this.mode = by;
    }

    public void setDisplayName(Either<String, BaseComponent> either) {
        this.displayName = either;
    }

    public void setPrefix(Either<String, BaseComponent> either) {
        this.prefix = either;
    }

    public void setSuffix(Either<String, BaseComponent> either) {
        this.suffix = either;
    }

    public void setNameTagVisibility(String string) {
        this.nameTagVisibility = string;
    }

    public void setCollisionRule(String string) {
        this.collisionRule = string;
    }

    public void setColor(int n2) {
        this.color = n2;
    }

    public void setFriendlyFire(byte by) {
        this.friendlyFire = by;
    }

    public void setPlayers(String[] stringArray) {
        this.players = stringArray;
    }

    @Override
    public String toString() {
        return "Team(name=" + this.getName() + ", mode=" + this.getMode() + ", displayName=" + this.getDisplayName() + ", prefix=" + this.getPrefix() + ", suffix=" + this.getSuffix() + ", nameTagVisibility=" + this.getNameTagVisibility() + ", collisionRule=" + this.getCollisionRule() + ", color=" + this.getColor() + ", friendlyFire=" + this.getFriendlyFire() + ", players=" + Arrays.deepToString(this.getPlayers()) + ")";
    }

    public Team() {
    }

    public Team(String string, byte by, Either<String, BaseComponent> either, Either<String, BaseComponent> either2, Either<String, BaseComponent> either3, String string2, String string3, int n2, byte by2, String[] stringArray) {
        this.name = string;
        this.mode = by;
        this.displayName = either;
        this.prefix = either2;
        this.suffix = either3;
        this.nameTagVisibility = string2;
        this.collisionRule = string3;
        this.color = n2;
        this.friendlyFire = by2;
        this.players = stringArray;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Team)) {
            return false;
        }
        Team team = (Team)object;
        if (!team.canEqual(this)) {
            return false;
        }
        if (this.getMode() != team.getMode()) {
            return false;
        }
        if (this.getColor() != team.getColor()) {
            return false;
        }
        if (this.getFriendlyFire() != team.getFriendlyFire()) {
            return false;
        }
        String string = this.getName();
        String string2 = team.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Either<String, BaseComponent> either = this.getDisplayName();
        Either<String, BaseComponent> either2 = team.getDisplayName();
        if (either == null ? either2 != null : !((Object)either).equals(either2)) {
            return false;
        }
        Either<String, BaseComponent> either3 = this.getPrefix();
        Either<String, BaseComponent> either4 = team.getPrefix();
        if (either3 == null ? either4 != null : !((Object)either3).equals(either4)) {
            return false;
        }
        Either<String, BaseComponent> either5 = this.getSuffix();
        Either<String, BaseComponent> either6 = team.getSuffix();
        if (either5 == null ? either6 != null : !((Object)either5).equals(either6)) {
            return false;
        }
        String string3 = this.getNameTagVisibility();
        String string4 = team.getNameTagVisibility();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getCollisionRule();
        String string6 = team.getCollisionRule();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        return Arrays.deepEquals(this.getPlayers(), team.getPlayers());
    }

    protected boolean canEqual(Object object) {
        return object instanceof Team;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getMode();
        n3 = n3 * 59 + this.getColor();
        n3 = n3 * 59 + this.getFriendlyFire();
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        Either<String, BaseComponent> either = this.getDisplayName();
        n3 = n3 * 59 + (either == null ? 43 : ((Object)either).hashCode());
        Either<String, BaseComponent> either2 = this.getPrefix();
        n3 = n3 * 59 + (either2 == null ? 43 : ((Object)either2).hashCode());
        Either<String, BaseComponent> either3 = this.getSuffix();
        n3 = n3 * 59 + (either3 == null ? 43 : ((Object)either3).hashCode());
        String string2 = this.getNameTagVisibility();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getCollisionRule();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        n3 = n3 * 59 + Arrays.deepHashCode(this.getPlayers());
        return n3;
    }
}

