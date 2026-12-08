/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Location;
import net.md_5.bungee.protocol.ProtocolConstants;
import se.llbit.nbt.Tag;

public class Respawn
extends DefinedPacket {
    private Object dimension;
    private String worldName;
    private long seed;
    private short difficulty;
    private short gameMode;
    private short previousGameMode;
    private String levelType;
    private boolean debug;
    private boolean flat;
    private byte copyMeta;
    private Location deathLocation;
    private int portalCooldown;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 735) {
            this.dimension = n2 >= 751 && n2 < 759 ? Respawn.readTag(byteBuf, n2) : Respawn.readString(byteBuf);
            this.worldName = Respawn.readString(byteBuf);
        } else {
            this.dimension = byteBuf.readInt();
        }
        if (n2 >= 573) {
            this.seed = byteBuf.readLong();
        }
        if (n2 < 477) {
            this.difficulty = byteBuf.readUnsignedByte();
        }
        this.gameMode = byteBuf.readUnsignedByte();
        if (n2 >= 735) {
            this.previousGameMode = byteBuf.readUnsignedByte();
            this.debug = byteBuf.readBoolean();
            this.flat = byteBuf.readBoolean();
            if (n2 < 764) {
                this.copyMeta = byteBuf.readByte();
            }
        } else {
            this.levelType = Respawn.readString(byteBuf);
        }
        if (n2 >= 759 && byteBuf.readBoolean()) {
            this.deathLocation = new Location(Respawn.readString(byteBuf), byteBuf.readLong());
        }
        if (n2 >= 763) {
            this.portalCooldown = Respawn.readVarInt(byteBuf);
        }
        if (n2 >= 764) {
            this.copyMeta = byteBuf.readByte();
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 735) {
            if (n2 >= 751 && n2 < 759) {
                Respawn.writeTag((Tag)this.dimension, byteBuf, n2);
            } else {
                Respawn.writeString((String)this.dimension, byteBuf);
            }
            Respawn.writeString(this.worldName, byteBuf);
        } else {
            byteBuf.writeInt((Integer)this.dimension);
        }
        if (n2 >= 573) {
            byteBuf.writeLong(this.seed);
        }
        if (n2 < 477) {
            byteBuf.writeByte(this.difficulty);
        }
        byteBuf.writeByte(this.gameMode);
        if (n2 >= 735) {
            byteBuf.writeByte(this.previousGameMode);
            byteBuf.writeBoolean(this.debug);
            byteBuf.writeBoolean(this.flat);
            if (n2 < 764) {
                byteBuf.writeByte(this.copyMeta);
            }
        } else {
            Respawn.writeString(this.levelType, byteBuf);
        }
        if (n2 >= 759) {
            if (this.deathLocation != null) {
                byteBuf.writeBoolean(true);
                Respawn.writeString(this.deathLocation.getDimension(), byteBuf);
                byteBuf.writeLong(this.deathLocation.getPos());
            } else {
                byteBuf.writeBoolean(false);
            }
        }
        if (n2 >= 763) {
            Respawn.writeVarInt(this.portalCooldown, byteBuf);
        }
        if (n2 >= 764) {
            byteBuf.writeByte(this.copyMeta);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public Object getDimension() {
        return this.dimension;
    }

    public String getWorldName() {
        return this.worldName;
    }

    public long getSeed() {
        return this.seed;
    }

    public short getDifficulty() {
        return this.difficulty;
    }

    public short getGameMode() {
        return this.gameMode;
    }

    public short getPreviousGameMode() {
        return this.previousGameMode;
    }

    public String getLevelType() {
        return this.levelType;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isFlat() {
        return this.flat;
    }

    public byte getCopyMeta() {
        return this.copyMeta;
    }

    public Location getDeathLocation() {
        return this.deathLocation;
    }

    public int getPortalCooldown() {
        return this.portalCooldown;
    }

    public void setDimension(Object object) {
        this.dimension = object;
    }

    public void setWorldName(String string) {
        this.worldName = string;
    }

    public void setSeed(long l2) {
        this.seed = l2;
    }

    public void setDifficulty(short s2) {
        this.difficulty = s2;
    }

    public void setGameMode(short s2) {
        this.gameMode = s2;
    }

    public void setPreviousGameMode(short s2) {
        this.previousGameMode = s2;
    }

    public void setLevelType(String string) {
        this.levelType = string;
    }

    public void setDebug(boolean bl) {
        this.debug = bl;
    }

    public void setFlat(boolean bl) {
        this.flat = bl;
    }

    public void setCopyMeta(byte by) {
        this.copyMeta = by;
    }

    public void setDeathLocation(Location location) {
        this.deathLocation = location;
    }

    public void setPortalCooldown(int n2) {
        this.portalCooldown = n2;
    }

    @Override
    public String toString() {
        return "Respawn(dimension=" + this.getDimension() + ", worldName=" + this.getWorldName() + ", seed=" + this.getSeed() + ", difficulty=" + this.getDifficulty() + ", gameMode=" + this.getGameMode() + ", previousGameMode=" + this.getPreviousGameMode() + ", levelType=" + this.getLevelType() + ", debug=" + this.isDebug() + ", flat=" + this.isFlat() + ", copyMeta=" + this.getCopyMeta() + ", deathLocation=" + this.getDeathLocation() + ", portalCooldown=" + this.getPortalCooldown() + ")";
    }

    public Respawn() {
    }

    public Respawn(Object object, String string, long l2, short s2, short s3, short s4, String string2, boolean bl, boolean bl2, byte by, Location location, int n2) {
        this.dimension = object;
        this.worldName = string;
        this.seed = l2;
        this.difficulty = s2;
        this.gameMode = s3;
        this.previousGameMode = s4;
        this.levelType = string2;
        this.debug = bl;
        this.flat = bl2;
        this.copyMeta = by;
        this.deathLocation = location;
        this.portalCooldown = n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Respawn)) {
            return false;
        }
        Respawn respawn = (Respawn)object;
        if (!respawn.canEqual(this)) {
            return false;
        }
        if (this.getSeed() != respawn.getSeed()) {
            return false;
        }
        if (this.getDifficulty() != respawn.getDifficulty()) {
            return false;
        }
        if (this.getGameMode() != respawn.getGameMode()) {
            return false;
        }
        if (this.getPreviousGameMode() != respawn.getPreviousGameMode()) {
            return false;
        }
        if (this.isDebug() != respawn.isDebug()) {
            return false;
        }
        if (this.isFlat() != respawn.isFlat()) {
            return false;
        }
        if (this.getCopyMeta() != respawn.getCopyMeta()) {
            return false;
        }
        if (this.getPortalCooldown() != respawn.getPortalCooldown()) {
            return false;
        }
        Object object2 = this.getDimension();
        Object object3 = respawn.getDimension();
        if (object2 == null ? object3 != null : !object2.equals(object3)) {
            return false;
        }
        String string = this.getWorldName();
        String string2 = respawn.getWorldName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getLevelType();
        String string4 = respawn.getLevelType();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        Location location = this.getDeathLocation();
        Location location2 = respawn.getDeathLocation();
        return !(location == null ? location2 != null : !((Object)location).equals(location2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Respawn;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getSeed();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        n3 = n3 * 59 + this.getDifficulty();
        n3 = n3 * 59 + this.getGameMode();
        n3 = n3 * 59 + this.getPreviousGameMode();
        n3 = n3 * 59 + (this.isDebug() ? 79 : 97);
        n3 = n3 * 59 + (this.isFlat() ? 79 : 97);
        n3 = n3 * 59 + this.getCopyMeta();
        n3 = n3 * 59 + this.getPortalCooldown();
        Object object = this.getDimension();
        n3 = n3 * 59 + (object == null ? 43 : object.hashCode());
        String string = this.getWorldName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getLevelType();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        Location location = this.getDeathLocation();
        n3 = n3 * 59 + (location == null ? 43 : ((Object)location).hashCode());
        return n3;
    }
}

