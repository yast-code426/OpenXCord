/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ClientSettings
extends MultiVersionPacketV17 {
    private String locale;
    private byte viewDistance;
    private int chatFlags;
    private boolean chatColours;
    private byte difficulty;
    private byte skinParts;
    private int mainHand;
    private boolean disableTextFiltering;
    private boolean allowServerListing;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.locale = aA.a(direction, ClientSettings.readString(byteBuf));
        this.viewDistance = byteBuf.readByte();
        this.chatFlags = byteBuf.readUnsignedByte();
        this.chatColours = byteBuf.readBoolean();
        this.skinParts = byteBuf.readByte();
        this.difficulty = byteBuf.readByte();
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.locale = aA.a(direction, ClientSettings.readString(byteBuf, 16));
        this.viewDistance = byteBuf.readByte();
        this.chatFlags = n2 >= 107 ? DefinedPacket.readVarInt(byteBuf) : (int)byteBuf.readUnsignedByte();
        this.chatColours = byteBuf.readBoolean();
        this.skinParts = byteBuf.readByte();
        if (n2 >= 107) {
            this.mainHand = DefinedPacket.readVarInt(byteBuf);
        }
        if (n2 >= 755) {
            this.disableTextFiltering = byteBuf.readBoolean();
        }
        if (n2 >= 757) {
            this.allowServerListing = byteBuf.readBoolean();
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ClientSettings.writeString(this.locale, byteBuf);
        byteBuf.writeByte(this.viewDistance);
        if (n2 >= 107) {
            DefinedPacket.writeVarInt(this.chatFlags, byteBuf);
        } else {
            byteBuf.writeByte(this.chatFlags);
        }
        byteBuf.writeBoolean(this.chatColours);
        byteBuf.writeByte(this.skinParts);
        if (n2 >= 107) {
            DefinedPacket.writeVarInt(this.mainHand, byteBuf);
        }
        if (n2 >= 755) {
            byteBuf.writeBoolean(this.disableTextFiltering);
        }
        if (n2 >= 757) {
            byteBuf.writeBoolean(this.allowServerListing);
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ClientSettings.writeString(this.locale, byteBuf);
        byteBuf.writeByte(this.viewDistance);
        byteBuf.writeByte(this.chatFlags);
        byteBuf.writeBoolean(this.chatColours);
        byteBuf.writeByte(this.skinParts);
        byteBuf.writeByte(this.difficulty);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getLocale() {
        return this.locale;
    }

    public byte getViewDistance() {
        return this.viewDistance;
    }

    public int getChatFlags() {
        return this.chatFlags;
    }

    public boolean isChatColours() {
        return this.chatColours;
    }

    public byte getDifficulty() {
        return this.difficulty;
    }

    public byte getSkinParts() {
        return this.skinParts;
    }

    public int getMainHand() {
        return this.mainHand;
    }

    public boolean isDisableTextFiltering() {
        return this.disableTextFiltering;
    }

    public boolean isAllowServerListing() {
        return this.allowServerListing;
    }

    public void setLocale(String string) {
        this.locale = string;
    }

    public void setViewDistance(byte by) {
        this.viewDistance = by;
    }

    public void setChatFlags(int n2) {
        this.chatFlags = n2;
    }

    public void setChatColours(boolean bl) {
        this.chatColours = bl;
    }

    public void setDifficulty(byte by) {
        this.difficulty = by;
    }

    public void setSkinParts(byte by) {
        this.skinParts = by;
    }

    public void setMainHand(int n2) {
        this.mainHand = n2;
    }

    public void setDisableTextFiltering(boolean bl) {
        this.disableTextFiltering = bl;
    }

    public void setAllowServerListing(boolean bl) {
        this.allowServerListing = bl;
    }

    @Override
    public String toString() {
        return "ClientSettings(locale=" + this.getLocale() + ", viewDistance=" + this.getViewDistance() + ", chatFlags=" + this.getChatFlags() + ", chatColours=" + this.isChatColours() + ", difficulty=" + this.getDifficulty() + ", skinParts=" + this.getSkinParts() + ", mainHand=" + this.getMainHand() + ", disableTextFiltering=" + this.isDisableTextFiltering() + ", allowServerListing=" + this.isAllowServerListing() + ")";
    }

    public ClientSettings() {
    }

    public ClientSettings(String string, byte by, int n2, boolean bl, byte by2, byte by3, int n3, boolean bl2, boolean bl3) {
        this.locale = string;
        this.viewDistance = by;
        this.chatFlags = n2;
        this.chatColours = bl;
        this.difficulty = by2;
        this.skinParts = by3;
        this.mainHand = n3;
        this.disableTextFiltering = bl2;
        this.allowServerListing = bl3;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClientSettings)) {
            return false;
        }
        ClientSettings clientSettings = (ClientSettings)object;
        if (!clientSettings.canEqual(this)) {
            return false;
        }
        if (this.getViewDistance() != clientSettings.getViewDistance()) {
            return false;
        }
        if (this.getChatFlags() != clientSettings.getChatFlags()) {
            return false;
        }
        if (this.isChatColours() != clientSettings.isChatColours()) {
            return false;
        }
        if (this.getDifficulty() != clientSettings.getDifficulty()) {
            return false;
        }
        if (this.getSkinParts() != clientSettings.getSkinParts()) {
            return false;
        }
        if (this.getMainHand() != clientSettings.getMainHand()) {
            return false;
        }
        if (this.isDisableTextFiltering() != clientSettings.isDisableTextFiltering()) {
            return false;
        }
        if (this.isAllowServerListing() != clientSettings.isAllowServerListing()) {
            return false;
        }
        String string = this.getLocale();
        String string2 = clientSettings.getLocale();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ClientSettings;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getViewDistance();
        n3 = n3 * 59 + this.getChatFlags();
        n3 = n3 * 59 + (this.isChatColours() ? 79 : 97);
        n3 = n3 * 59 + this.getDifficulty();
        n3 = n3 * 59 + this.getSkinParts();
        n3 = n3 * 59 + this.getMainHand();
        n3 = n3 * 59 + (this.isDisableTextFiltering() ? 79 : 97);
        n3 = n3 * 59 + (this.isAllowServerListing() ? 79 : 97);
        String string = this.getLocale();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

