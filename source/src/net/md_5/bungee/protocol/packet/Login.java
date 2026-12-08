/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.HashSet;
import java.util.Set;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Location;
import net.md_5.bungee.protocol.ProtocolConstants;
import se.llbit.nbt.Tag;

public class Login
extends DefinedPacket {
    private int entityId;
    private boolean hardcore;
    private short gameMode;
    private short previousGameMode;
    private Set<String> worldNames;
    private Tag dimensions;
    private Object dimension;
    private String worldName;
    private long seed;
    private short difficulty;
    private int maxPlayers;
    private String levelType;
    private int viewDistance;
    private int simulationDistance;
    private boolean reducedDebugInfo;
    private boolean normalRespawn;
    private boolean limitedCrafting;
    private boolean debug;
    private boolean flat;
    private Location deathLocation;
    private int portalCooldown;
    private boolean secureProfile;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.entityId = byteBuf.readInt();
        if (n2 >= 751) {
            this.hardcore = byteBuf.readBoolean();
        }
        if (n2 < 764) {
            this.gameMode = byteBuf.readUnsignedByte();
        }
        if (n2 >= 735) {
            if (n2 < 764) {
                this.previousGameMode = byteBuf.readUnsignedByte();
            }
            this.worldNames = new HashSet<String>();
            int n3 = Login.readVarInt(byteBuf);
            for (int i2 = 0; i2 < n3; ++i2) {
                this.worldNames.add(Login.readString(byteBuf));
            }
            if (n2 < 764) {
                this.dimensions = Login.readTag(byteBuf, n2);
            }
        }
        if (n2 >= 735) {
            if (n2 >= 751 && n2 < 759) {
                this.dimension = Login.readTag(byteBuf, n2);
            } else if (n2 < 764) {
                this.dimension = Login.readString(byteBuf);
            }
            if (n2 < 764) {
                this.worldName = Login.readString(byteBuf);
            }
        } else {
            this.dimension = n2 > 107 ? Integer.valueOf(byteBuf.readInt()) : Integer.valueOf(byteBuf.readByte());
        }
        if (n2 >= 573 && n2 < 764) {
            this.seed = byteBuf.readLong();
        }
        if (n2 < 477) {
            this.difficulty = byteBuf.readUnsignedByte();
        }
        this.maxPlayers = n2 >= 751 ? Login.readVarInt(byteBuf) : (int)byteBuf.readUnsignedByte();
        if (n2 < 735) {
            this.levelType = Login.readString(byteBuf);
        }
        if (n2 >= 477) {
            this.viewDistance = Login.readVarInt(byteBuf);
        }
        if (n2 >= 757) {
            this.simulationDistance = Login.readVarInt(byteBuf);
        }
        if (n2 >= 29) {
            this.reducedDebugInfo = byteBuf.readBoolean();
        }
        if (n2 >= 573) {
            this.normalRespawn = byteBuf.readBoolean();
        }
        if (n2 >= 764) {
            this.limitedCrafting = byteBuf.readBoolean();
            this.dimension = n2 >= 766 ? Integer.valueOf(Login.readVarInt(byteBuf)) : Login.readString(byteBuf);
            this.worldName = Login.readString(byteBuf);
            this.seed = byteBuf.readLong();
            this.gameMode = byteBuf.readUnsignedByte();
            this.previousGameMode = byteBuf.readByte();
        }
        if (n2 >= 735) {
            this.debug = byteBuf.readBoolean();
            this.flat = byteBuf.readBoolean();
        }
        if (n2 >= 759 && byteBuf.readBoolean()) {
            this.deathLocation = new Location(Login.readString(byteBuf), byteBuf.readLong());
        }
        if (n2 >= 763) {
            this.portalCooldown = Login.readVarInt(byteBuf);
        }
        if (n2 >= 766) {
            this.secureProfile = byteBuf.readBoolean();
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        byteBuf.writeInt(this.entityId);
        if (n2 >= 751) {
            byteBuf.writeBoolean(this.hardcore);
        }
        if (n2 < 764) {
            byteBuf.writeByte(this.gameMode);
        }
        if (n2 >= 735) {
            if (n2 < 764) {
                byteBuf.writeByte(this.previousGameMode);
            }
            Login.writeVarInt(this.worldNames.size(), byteBuf);
            for (String string : this.worldNames) {
                Login.writeString(string, byteBuf);
            }
            if (n2 < 764) {
                Login.writeTag(this.dimensions, byteBuf, n2);
            }
        }
        if (n2 >= 735) {
            if (n2 >= 751 && n2 < 759) {
                Login.writeTag((Tag)this.dimension, byteBuf, n2);
            } else if (n2 < 764) {
                Login.writeString((String)this.dimension, byteBuf);
            }
            if (n2 < 764) {
                Login.writeString(this.worldName, byteBuf);
            }
        } else if (n2 > 107) {
            byteBuf.writeInt((Integer)this.dimension);
        } else {
            byteBuf.writeByte((Integer)this.dimension);
        }
        if (n2 >= 573 && n2 < 764) {
            byteBuf.writeLong(this.seed);
        }
        if (n2 < 477) {
            byteBuf.writeByte(this.difficulty);
        }
        if (n2 >= 751) {
            Login.writeVarInt(this.maxPlayers, byteBuf);
        } else {
            byteBuf.writeByte(this.maxPlayers);
        }
        if (n2 < 735) {
            Login.writeString(this.levelType, byteBuf);
        }
        if (n2 >= 477) {
            Login.writeVarInt(this.viewDistance, byteBuf);
        }
        if (n2 >= 757) {
            Login.writeVarInt(this.simulationDistance, byteBuf);
        }
        if (n2 >= 29) {
            byteBuf.writeBoolean(this.reducedDebugInfo);
        }
        if (n2 >= 573) {
            byteBuf.writeBoolean(this.normalRespawn);
        }
        if (n2 >= 764) {
            byteBuf.writeBoolean(this.limitedCrafting);
            if (n2 >= 766) {
                Login.writeVarInt((Integer)this.dimension, byteBuf);
            } else {
                Login.writeString((String)this.dimension, byteBuf);
            }
            Login.writeString(this.worldName, byteBuf);
            byteBuf.writeLong(this.seed);
            byteBuf.writeByte(this.gameMode);
            byteBuf.writeByte(this.previousGameMode);
        }
        if (n2 >= 735) {
            byteBuf.writeBoolean(this.debug);
            byteBuf.writeBoolean(this.flat);
        }
        if (n2 >= 759) {
            if (this.deathLocation != null) {
                byteBuf.writeBoolean(true);
                Login.writeString(this.deathLocation.getDimension(), byteBuf);
                byteBuf.writeLong(this.deathLocation.getPos());
            } else {
                byteBuf.writeBoolean(false);
            }
        }
        if (n2 >= 763) {
            Login.writeVarInt(this.portalCooldown, byteBuf);
        }
        if (n2 >= 766) {
            byteBuf.writeBoolean(this.secureProfile);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public boolean isHardcore() {
        return this.hardcore;
    }

    public short getGameMode() {
        return this.gameMode;
    }

    public short getPreviousGameMode() {
        return this.previousGameMode;
    }

    public Set<String> getWorldNames() {
        return this.worldNames;
    }

    public Tag getDimensions() {
        return this.dimensions;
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

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public String getLevelType() {
        return this.levelType;
    }

    public int getViewDistance() {
        return this.viewDistance;
    }

    public int getSimulationDistance() {
        return this.simulationDistance;
    }

    public boolean isReducedDebugInfo() {
        return this.reducedDebugInfo;
    }

    public boolean isNormalRespawn() {
        return this.normalRespawn;
    }

    public boolean isLimitedCrafting() {
        return this.limitedCrafting;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isFlat() {
        return this.flat;
    }

    public Location getDeathLocation() {
        return this.deathLocation;
    }

    public int getPortalCooldown() {
        return this.portalCooldown;
    }

    public boolean isSecureProfile() {
        return this.secureProfile;
    }

    public void setEntityId(int n2) {
        this.entityId = n2;
    }

    public void setHardcore(boolean bl) {
        this.hardcore = bl;
    }

    public void setGameMode(short s2) {
        this.gameMode = s2;
    }

    public void setPreviousGameMode(short s2) {
        this.previousGameMode = s2;
    }

    public void setWorldNames(Set<String> set) {
        this.worldNames = set;
    }

    public void setDimensions(Tag tag) {
        this.dimensions = tag;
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

    public void setMaxPlayers(int n2) {
        this.maxPlayers = n2;
    }

    public void setLevelType(String string) {
        this.levelType = string;
    }

    public void setViewDistance(int n2) {
        this.viewDistance = n2;
    }

    public void setSimulationDistance(int n2) {
        this.simulationDistance = n2;
    }

    public void setReducedDebugInfo(boolean bl) {
        this.reducedDebugInfo = bl;
    }

    public void setNormalRespawn(boolean bl) {
        this.normalRespawn = bl;
    }

    public void setLimitedCrafting(boolean bl) {
        this.limitedCrafting = bl;
    }

    public void setDebug(boolean bl) {
        this.debug = bl;
    }

    public void setFlat(boolean bl) {
        this.flat = bl;
    }

    public void setDeathLocation(Location location) {
        this.deathLocation = location;
    }

    public void setPortalCooldown(int n2) {
        this.portalCooldown = n2;
    }

    public void setSecureProfile(boolean bl) {
        this.secureProfile = bl;
    }

    @Override
    public String toString() {
        return "Login(entityId=" + this.getEntityId() + ", hardcore=" + this.isHardcore() + ", gameMode=" + this.getGameMode() + ", previousGameMode=" + this.getPreviousGameMode() + ", worldNames=" + this.getWorldNames() + ", dimensions=" + this.getDimensions() + ", dimension=" + this.getDimension() + ", worldName=" + this.getWorldName() + ", seed=" + this.getSeed() + ", difficulty=" + this.getDifficulty() + ", maxPlayers=" + this.getMaxPlayers() + ", levelType=" + this.getLevelType() + ", viewDistance=" + this.getViewDistance() + ", simulationDistance=" + this.getSimulationDistance() + ", reducedDebugInfo=" + this.isReducedDebugInfo() + ", normalRespawn=" + this.isNormalRespawn() + ", limitedCrafting=" + this.isLimitedCrafting() + ", debug=" + this.isDebug() + ", flat=" + this.isFlat() + ", deathLocation=" + this.getDeathLocation() + ", portalCooldown=" + this.getPortalCooldown() + ", secureProfile=" + this.isSecureProfile() + ")";
    }

    public Login() {
    }

    public Login(int n2, boolean bl, short s2, short s3, Set<String> set, Tag tag, Object object, String string, long l2, short s4, int n3, String string2, int n4, int n5, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, Location location, int n6, boolean bl7) {
        this.entityId = n2;
        this.hardcore = bl;
        this.gameMode = s2;
        this.previousGameMode = s3;
        this.worldNames = set;
        this.dimensions = tag;
        this.dimension = object;
        this.worldName = string;
        this.seed = l2;
        this.difficulty = s4;
        this.maxPlayers = n3;
        this.levelType = string2;
        this.viewDistance = n4;
        this.simulationDistance = n5;
        this.reducedDebugInfo = bl2;
        this.normalRespawn = bl3;
        this.limitedCrafting = bl4;
        this.debug = bl5;
        this.flat = bl6;
        this.deathLocation = location;
        this.portalCooldown = n6;
        this.secureProfile = bl7;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Login)) {
            return false;
        }
        Login login = (Login)object;
        if (!login.canEqual(this)) {
            return false;
        }
        if (this.getEntityId() != login.getEntityId()) {
            return false;
        }
        if (this.isHardcore() != login.isHardcore()) {
            return false;
        }
        if (this.getGameMode() != login.getGameMode()) {
            return false;
        }
        if (this.getPreviousGameMode() != login.getPreviousGameMode()) {
            return false;
        }
        if (this.getSeed() != login.getSeed()) {
            return false;
        }
        if (this.getDifficulty() != login.getDifficulty()) {
            return false;
        }
        if (this.getMaxPlayers() != login.getMaxPlayers()) {
            return false;
        }
        if (this.getViewDistance() != login.getViewDistance()) {
            return false;
        }
        if (this.getSimulationDistance() != login.getSimulationDistance()) {
            return false;
        }
        if (this.isReducedDebugInfo() != login.isReducedDebugInfo()) {
            return false;
        }
        if (this.isNormalRespawn() != login.isNormalRespawn()) {
            return false;
        }
        if (this.isLimitedCrafting() != login.isLimitedCrafting()) {
            return false;
        }
        if (this.isDebug() != login.isDebug()) {
            return false;
        }
        if (this.isFlat() != login.isFlat()) {
            return false;
        }
        if (this.getPortalCooldown() != login.getPortalCooldown()) {
            return false;
        }
        if (this.isSecureProfile() != login.isSecureProfile()) {
            return false;
        }
        Set<String> set = this.getWorldNames();
        Set<String> set2 = login.getWorldNames();
        if (set == null ? set2 != null : !((Object)set).equals(set2)) {
            return false;
        }
        Tag tag = this.getDimensions();
        Tag tag2 = login.getDimensions();
        if (tag == null ? tag2 != null : !tag.equals(tag2)) {
            return false;
        }
        Object object2 = this.getDimension();
        Object object3 = login.getDimension();
        if (object2 == null ? object3 != null : !object2.equals(object3)) {
            return false;
        }
        String string = this.getWorldName();
        String string2 = login.getWorldName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getLevelType();
        String string4 = login.getLevelType();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        Location location = this.getDeathLocation();
        Location location2 = login.getDeathLocation();
        return !(location == null ? location2 != null : !((Object)location).equals(location2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Login;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getEntityId();
        n3 = n3 * 59 + (this.isHardcore() ? 79 : 97);
        n3 = n3 * 59 + this.getGameMode();
        n3 = n3 * 59 + this.getPreviousGameMode();
        long l2 = this.getSeed();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        n3 = n3 * 59 + this.getDifficulty();
        n3 = n3 * 59 + this.getMaxPlayers();
        n3 = n3 * 59 + this.getViewDistance();
        n3 = n3 * 59 + this.getSimulationDistance();
        n3 = n3 * 59 + (this.isReducedDebugInfo() ? 79 : 97);
        n3 = n3 * 59 + (this.isNormalRespawn() ? 79 : 97);
        n3 = n3 * 59 + (this.isLimitedCrafting() ? 79 : 97);
        n3 = n3 * 59 + (this.isDebug() ? 79 : 97);
        n3 = n3 * 59 + (this.isFlat() ? 79 : 97);
        n3 = n3 * 59 + this.getPortalCooldown();
        n3 = n3 * 59 + (this.isSecureProfile() ? 79 : 97);
        Set<String> set = this.getWorldNames();
        n3 = n3 * 59 + (set == null ? 43 : ((Object)set).hashCode());
        Tag tag = this.getDimensions();
        n3 = n3 * 59 + (tag == null ? 43 : tag.hashCode());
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

