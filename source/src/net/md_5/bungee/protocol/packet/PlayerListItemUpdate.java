/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.EnumSet;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.PlayerPublicKey;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.PlayerListItem;

public class PlayerListItemUpdate
extends DefinedPacket {
    private EnumSet<Action> actions;
    private PlayerListItem.Item[] items;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.actions = PlayerListItemUpdate.readEnumSet(Action.class, byteBuf);
        this.items = new PlayerListItem.Item[DefinedPacket.readVarInt(byteBuf)];
        for (int i2 = 0; i2 < this.items.length; ++i2) {
            PlayerListItem.Item item = this.items[i2] = new PlayerListItem.Item();
            item.setUuid(DefinedPacket.readUUID(byteBuf));
            for (Action action : this.actions) {
                switch (action) {
                    case ADD_PLAYER: {
                        item.username = DefinedPacket.readString(byteBuf);
                        item.properties = DefinedPacket.readProperties(byteBuf);
                        break;
                    }
                    case INITIALIZE_CHAT: {
                        if (!byteBuf.readBoolean()) break;
                        item.chatSessionId = PlayerListItemUpdate.readUUID(byteBuf);
                        item.publicKey = new PlayerPublicKey(byteBuf.readLong(), PlayerListItemUpdate.readArray(byteBuf, 512), PlayerListItemUpdate.readArray(byteBuf, 4096));
                        break;
                    }
                    case UPDATE_GAMEMODE: {
                        item.gamemode = DefinedPacket.readVarInt(byteBuf);
                        break;
                    }
                    case UPDATE_LISTED: {
                        item.listed = byteBuf.readBoolean();
                        break;
                    }
                    case UPDATE_LATENCY: {
                        item.ping = DefinedPacket.readVarInt(byteBuf);
                        break;
                    }
                    case UPDATE_DISPLAY_NAME: {
                        if (!byteBuf.readBoolean()) break;
                        item.displayName = DefinedPacket.readBaseComponent(byteBuf, n2);
                    }
                }
            }
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        DefinedPacket.writeEnumSet(this.actions, Action.class, byteBuf);
        DefinedPacket.writeVarInt(this.items.length, byteBuf);
        for (PlayerListItem.Item item : this.items) {
            DefinedPacket.writeUUID(item.uuid, byteBuf);
            for (Action action : this.actions) {
                switch (action) {
                    case ADD_PLAYER: {
                        DefinedPacket.writeString(item.username, byteBuf);
                        DefinedPacket.writeProperties(item.properties, byteBuf);
                        break;
                    }
                    case INITIALIZE_CHAT: {
                        byteBuf.writeBoolean(item.chatSessionId != null);
                        if (item.chatSessionId == null) break;
                        PlayerListItemUpdate.writeUUID(item.chatSessionId, byteBuf);
                        byteBuf.writeLong(item.publicKey.getExpiry());
                        PlayerListItemUpdate.writeArray(item.publicKey.getKey(), byteBuf);
                        PlayerListItemUpdate.writeArray(item.publicKey.getSignature(), byteBuf);
                        break;
                    }
                    case UPDATE_GAMEMODE: {
                        DefinedPacket.writeVarInt(item.gamemode, byteBuf);
                        break;
                    }
                    case UPDATE_LISTED: {
                        byteBuf.writeBoolean(item.listed);
                        break;
                    }
                    case UPDATE_LATENCY: {
                        DefinedPacket.writeVarInt(item.ping, byteBuf);
                        break;
                    }
                    case UPDATE_DISPLAY_NAME: {
                        byteBuf.writeBoolean(item.displayName != null);
                        if (item.displayName == null) break;
                        DefinedPacket.writeBaseComponent(item.displayName, byteBuf, n2);
                    }
                }
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public EnumSet<Action> getActions() {
        return this.actions;
    }

    public PlayerListItem.Item[] getItems() {
        return this.items;
    }

    public void setActions(EnumSet<Action> enumSet) {
        this.actions = enumSet;
    }

    public void setItems(PlayerListItem.Item[] itemArray) {
        this.items = itemArray;
    }

    @Override
    public String toString() {
        return "PlayerListItemUpdate(actions=" + this.getActions() + ", items=" + Arrays.deepToString(this.getItems()) + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerListItemUpdate)) {
            return false;
        }
        PlayerListItemUpdate playerListItemUpdate = (PlayerListItemUpdate)object;
        if (!playerListItemUpdate.canEqual(this)) {
            return false;
        }
        EnumSet<Action> enumSet = this.getActions();
        EnumSet<Action> enumSet2 = playerListItemUpdate.getActions();
        if (enumSet == null ? enumSet2 != null : !((Object)enumSet).equals(enumSet2)) {
            return false;
        }
        return Arrays.deepEquals(this.getItems(), playerListItemUpdate.getItems());
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerListItemUpdate;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        EnumSet<Action> enumSet = this.getActions();
        n3 = n3 * 59 + (enumSet == null ? 43 : ((Object)enumSet).hashCode());
        n3 = n3 * 59 + Arrays.deepHashCode(this.getItems());
        return n3;
    }

    public static enum Action {
        ADD_PLAYER,
        INITIALIZE_CHAT,
        UPDATE_GAMEMODE,
        UPDATE_LISTED,
        UPDATE_LATENCY,
        UPDATE_DISPLAY_NAME;

    }
}

