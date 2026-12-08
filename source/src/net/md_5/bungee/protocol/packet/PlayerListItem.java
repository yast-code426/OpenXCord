/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.UUID;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.PlayerPublicKey;
import net.md_5.bungee.protocol.Property;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerListItem
extends MultiVersionPacketV17 {
    private Action action;
    private Item[] items;

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.items = new Item[1];
        Item item = this.items[0] = new Item();
        item.displayName = DefinedPacket.readBaseComponent(byteBuf, n2);
        item.username = item.displayName.toLegacyText();
        this.action = !byteBuf.readBoolean() ? Action.REMOVE_PLAYER : Action.ADD_PLAYER;
        item.ping = byteBuf.readShort();
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.action = Action.values()[DefinedPacket.readVarInt(byteBuf)];
        this.items = new Item[DefinedPacket.readVarInt(byteBuf)];
        block6: for (int i2 = 0; i2 < this.items.length; ++i2) {
            Item item = this.items[i2] = new Item();
            item.setUuid(DefinedPacket.readUUID(byteBuf));
            switch (this.action) {
                case ADD_PLAYER: {
                    item.username = DefinedPacket.readString(byteBuf);
                    item.properties = DefinedPacket.readProperties(byteBuf);
                    item.gamemode = DefinedPacket.readVarInt(byteBuf);
                    item.ping = DefinedPacket.readVarInt(byteBuf);
                    if (byteBuf.readBoolean()) {
                        item.displayName = DefinedPacket.readBaseComponent(byteBuf, n2);
                    }
                    if (n2 < 759) continue block6;
                    item.publicKey = PlayerListItem.readPublicKey(byteBuf);
                    continue block6;
                }
                case UPDATE_GAMEMODE: {
                    item.gamemode = DefinedPacket.readVarInt(byteBuf);
                    continue block6;
                }
                case UPDATE_LATENCY: {
                    item.ping = DefinedPacket.readVarInt(byteBuf);
                    continue block6;
                }
                case UPDATE_DISPLAY_NAME: {
                    if (!byteBuf.readBoolean()) continue block6;
                    item.displayName = DefinedPacket.readBaseComponent(byteBuf, n2);
                }
            }
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Item item = this.items[0];
        if (item.displayName != null) {
            PlayerListItem.writeString(item.displayName.toLegacyText(), byteBuf);
        } else {
            PlayerListItem.writeString(item.username, byteBuf);
        }
        byteBuf.writeBoolean(this.action != Action.REMOVE_PLAYER);
        byteBuf.writeShort(item.ping == null ? 0 : item.ping);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        DefinedPacket.writeVarInt(this.action.ordinal(), byteBuf);
        DefinedPacket.writeVarInt(this.items.length, byteBuf);
        block6: for (Item item : this.items) {
            DefinedPacket.writeUUID(item.uuid, byteBuf);
            switch (this.action) {
                case ADD_PLAYER: {
                    DefinedPacket.writeString(item.username, byteBuf);
                    DefinedPacket.writeProperties(item.properties, byteBuf);
                    DefinedPacket.writeVarInt(item.gamemode, byteBuf);
                    DefinedPacket.writeVarInt(item.ping, byteBuf);
                    byteBuf.writeBoolean(item.displayName != null);
                    if (item.displayName != null) {
                        DefinedPacket.writeBaseComponent(item.displayName, byteBuf, n2);
                    }
                    if (n2 < 759) continue block6;
                    PlayerListItem.writePublicKey(item.publicKey, byteBuf);
                    continue block6;
                }
                case UPDATE_GAMEMODE: {
                    DefinedPacket.writeVarInt(item.gamemode, byteBuf);
                    continue block6;
                }
                case UPDATE_LATENCY: {
                    DefinedPacket.writeVarInt(item.ping, byteBuf);
                    continue block6;
                }
                case UPDATE_DISPLAY_NAME: {
                    byteBuf.writeBoolean(item.displayName != null);
                    if (item.displayName == null) continue block6;
                    DefinedPacket.writeBaseComponent(item.displayName, byteBuf, n2);
                }
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public Action getAction() {
        return this.action;
    }

    public Item[] getItems() {
        return this.items;
    }

    public void setAction(Action action) {
        this.action = action;
    }

    public void setItems(Item[] itemArray) {
        this.items = itemArray;
    }

    @Override
    public String toString() {
        return "PlayerListItem(action=" + (Object)((Object)this.getAction()) + ", items=" + Arrays.deepToString(this.getItems()) + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerListItem)) {
            return false;
        }
        PlayerListItem playerListItem = (PlayerListItem)object;
        if (!playerListItem.canEqual(this)) {
            return false;
        }
        Action action = this.getAction();
        Action action2 = playerListItem.getAction();
        if (action == null ? action2 != null : !((Object)((Object)action)).equals((Object)action2)) {
            return false;
        }
        return Arrays.deepEquals(this.getItems(), playerListItem.getItems());
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerListItem;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        Action action = this.getAction();
        n3 = n3 * 59 + (action == null ? 43 : ((Object)((Object)action)).hashCode());
        n3 = n3 * 59 + Arrays.deepHashCode(this.getItems());
        return n3;
    }

    public static class Item {
        UUID uuid;
        String username;
        Property[] properties;
        UUID chatSessionId;
        PlayerPublicKey publicKey;
        Boolean listed;
        Integer gamemode;
        Integer ping;
        BaseComponent displayName;

        public UUID getUuid() {
            return this.uuid;
        }

        public String getUsername() {
            return this.username;
        }

        public Property[] getProperties() {
            return this.properties;
        }

        public UUID getChatSessionId() {
            return this.chatSessionId;
        }

        public PlayerPublicKey getPublicKey() {
            return this.publicKey;
        }

        public Boolean getListed() {
            return this.listed;
        }

        public Integer getGamemode() {
            return this.gamemode;
        }

        public Integer getPing() {
            return this.ping;
        }

        public BaseComponent getDisplayName() {
            return this.displayName;
        }

        public void setUuid(UUID uUID) {
            this.uuid = uUID;
        }

        public void setUsername(String string) {
            this.username = string;
        }

        public void setProperties(Property[] propertyArray) {
            this.properties = propertyArray;
        }

        public void setChatSessionId(UUID uUID) {
            this.chatSessionId = uUID;
        }

        public void setPublicKey(PlayerPublicKey playerPublicKey) {
            this.publicKey = playerPublicKey;
        }

        public void setListed(Boolean bl) {
            this.listed = bl;
        }

        public void setGamemode(Integer n2) {
            this.gamemode = n2;
        }

        public void setPing(Integer n2) {
            this.ping = n2;
        }

        public void setDisplayName(BaseComponent baseComponent) {
            this.displayName = baseComponent;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof Item)) {
                return false;
            }
            Item item = (Item)object;
            if (!item.canEqual(this)) {
                return false;
            }
            Boolean bl = this.getListed();
            Boolean bl2 = item.getListed();
            if (bl == null ? bl2 != null : !((Object)bl).equals(bl2)) {
                return false;
            }
            Integer n2 = this.getGamemode();
            Integer n3 = item.getGamemode();
            if (n2 == null ? n3 != null : !((Object)n2).equals(n3)) {
                return false;
            }
            Integer n4 = this.getPing();
            Integer n5 = item.getPing();
            if (n4 == null ? n5 != null : !((Object)n4).equals(n5)) {
                return false;
            }
            UUID uUID = this.getUuid();
            UUID uUID2 = item.getUuid();
            if (uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2)) {
                return false;
            }
            String string = this.getUsername();
            String string2 = item.getUsername();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            if (!Arrays.deepEquals(this.getProperties(), item.getProperties())) {
                return false;
            }
            UUID uUID3 = this.getChatSessionId();
            UUID uUID4 = item.getChatSessionId();
            if (uUID3 == null ? uUID4 != null : !((Object)uUID3).equals(uUID4)) {
                return false;
            }
            PlayerPublicKey playerPublicKey = this.getPublicKey();
            PlayerPublicKey playerPublicKey2 = item.getPublicKey();
            if (playerPublicKey == null ? playerPublicKey2 != null : !((Object)playerPublicKey).equals(playerPublicKey2)) {
                return false;
            }
            BaseComponent baseComponent = this.getDisplayName();
            BaseComponent baseComponent2 = item.getDisplayName();
            return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof Item;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            Boolean bl = this.getListed();
            n3 = n3 * 59 + (bl == null ? 43 : ((Object)bl).hashCode());
            Integer n4 = this.getGamemode();
            n3 = n3 * 59 + (n4 == null ? 43 : ((Object)n4).hashCode());
            Integer n5 = this.getPing();
            n3 = n3 * 59 + (n5 == null ? 43 : ((Object)n5).hashCode());
            UUID uUID = this.getUuid();
            n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
            String string = this.getUsername();
            n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
            n3 = n3 * 59 + Arrays.deepHashCode(this.getProperties());
            UUID uUID2 = this.getChatSessionId();
            n3 = n3 * 59 + (uUID2 == null ? 43 : ((Object)uUID2).hashCode());
            PlayerPublicKey playerPublicKey = this.getPublicKey();
            n3 = n3 * 59 + (playerPublicKey == null ? 43 : ((Object)playerPublicKey).hashCode());
            BaseComponent baseComponent = this.getDisplayName();
            n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
            return n3;
        }

        public String toString() {
            return "PlayerListItem.Item(uuid=" + this.getUuid() + ", username=" + this.getUsername() + ", properties=" + Arrays.deepToString(this.getProperties()) + ", chatSessionId=" + this.getChatSessionId() + ", publicKey=" + this.getPublicKey() + ", listed=" + this.getListed() + ", gamemode=" + this.getGamemode() + ", ping=" + this.getPing() + ", displayName=" + this.getDisplayName() + ")";
        }
    }

    public static enum Action {
        ADD_PLAYER,
        UPDATE_GAMEMODE,
        UPDATE_LATENCY,
        UPDATE_DISPLAY_NAME,
        REMOVE_PLAYER;

    }
}

