/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.tab;

import java.util.Map;
import java.util.UUID;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.connection.LoginResult;
import net.md_5.bungee.protocol.Property;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;

public abstract class TabList {
    protected final ProxiedPlayer player;

    public abstract void onUpdate(PlayerListItem var1);

    public abstract void onUpdate(PlayerListItemRemove var1);

    public abstract void onUpdate(PlayerListItemUpdate var1);

    public abstract void onPingChange(int var1);

    public abstract void onServerChange();

    public abstract void onConnect();

    public abstract void onDisconnect();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static PlayerListItem rewrite(PlayerListItem playerListItem) {
        try {
            Map<UUID, UserConnection> map = BungeeCord.getInstance().retainAndGetOfflineUUIDMap();
            for (PlayerListItem.Item item : playerListItem.getItems()) {
                TabList.rewrite(item, map);
            }
        }
        finally {
            BungeeCord.getInstance().releaseOfflineUUIDMap();
        }
        return playerListItem;
    }

    public static PlayerListItemRemove rewrite(PlayerListItemRemove playerListItemRemove) {
        for (int i2 = 0; i2 < playerListItemRemove.getUuids().length; ++i2) {
            UserConnection userConnection = BungeeCord.getInstance().getPlayerByOfflineUUID(playerListItemRemove.getUuids()[i2]);
            if (userConnection == null) continue;
            playerListItemRemove.getUuids()[i2] = userConnection.getUniqueId();
        }
        return playerListItemRemove;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static PlayerListItemUpdate rewrite(PlayerListItemUpdate playerListItemUpdate) {
        try {
            Map<UUID, UserConnection> map = BungeeCord.getInstance().retainAndGetOfflineUUIDMap();
            for (PlayerListItem.Item item : playerListItemUpdate.getItems()) {
                TabList.rewrite(item, map);
            }
        }
        finally {
            BungeeCord.getInstance().releaseOfflineUUIDMap();
        }
        return playerListItemUpdate;
    }

    private static void rewrite(PlayerListItem.Item item, Map<UUID, UserConnection> map) {
        if (item.getUuid() == null) {
            return;
        }
        UserConnection userConnection = map.get(item.getUuid());
        if (userConnection != null) {
            item.setUuid(userConnection.getUniqueId());
            if (item.getProperties() != null) {
                LoginResult loginResult = userConnection.getPendingConnection().getLoginProfile();
                if (loginResult != null && loginResult.getProperties() != null) {
                    Property[] propertyArray = new Property[loginResult.getProperties().length];
                    for (int i2 = 0; i2 < propertyArray.length; ++i2) {
                        propertyArray[i2] = new Property(loginResult.getProperties()[i2].getName(), loginResult.getProperties()[i2].getValue(), loginResult.getProperties()[i2].getSignature());
                    }
                    item.setProperties(propertyArray);
                } else {
                    item.setProperties(new Property[0]);
                }
            }
            if (item.getGamemode() != null) {
                userConnection.setGamemode(item.getGamemode());
            }
            if (item.getPing() != null) {
                userConnection.setPing(item.getPing());
            }
        }
    }

    public TabList(ProxiedPlayer proxiedPlayer) {
        this.player = proxiedPlayer;
    }
}

