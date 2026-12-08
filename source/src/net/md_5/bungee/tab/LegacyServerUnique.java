/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.tab;

import java.util.Collection;
import java.util.HashSet;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;
import net.md_5.bungee.tab.ServerUnique;

public class LegacyServerUnique
extends ServerUnique {
    private final Collection<String> names = new HashSet<String>();

    public LegacyServerUnique(ProxiedPlayer proxiedPlayer) {
        super(proxiedPlayer);
    }

    @Override
    public void onUpdate(PlayerListItem playerListItem) {
        for (PlayerListItem.Item item : playerListItem.getItems()) {
            PlayerListItem playerListItem2 = new PlayerListItem();
            playerListItem2.setAction(playerListItem.getAction());
            playerListItem2.setItems(new PlayerListItem.Item[]{item});
            if (playerListItem.getAction() == PlayerListItem.Action.ADD_PLAYER) {
                if (!this.names.add(item.getUsername())) continue;
                this.player.unsafe().sendPacket(playerListItem2);
                continue;
            }
            if (playerListItem.getAction() == PlayerListItem.Action.REMOVE_PLAYER) {
                if (!this.names.remove(item.getUsername())) continue;
                this.player.unsafe().sendPacket(playerListItem2);
                continue;
            }
            this.player.unsafe().sendPacket(playerListItem2);
        }
    }

    @Override
    public void onUpdate(PlayerListItemRemove playerListItemRemove) {
    }

    @Override
    public void onUpdate(PlayerListItemUpdate playerListItemUpdate) {
    }

    @Override
    public void onPingChange(int n2) {
    }

    @Override
    public void onServerChange() {
        for (String string : this.names) {
            PlayerListItem playerListItem = new PlayerListItem();
            playerListItem.setAction(PlayerListItem.Action.REMOVE_PLAYER);
            PlayerListItem.Item[] itemArray = new PlayerListItem.Item[1];
            PlayerListItem.Item item = itemArray[0] = new PlayerListItem.Item();
            item.setDisplayName(null);
            item.setUsername(string);
            playerListItem.setItems(itemArray);
            this.player.unsafe().sendPacket(playerListItem);
        }
        this.names.clear();
        this.uuids.clear();
    }

    @Override
    public void onConnect() {
    }

    @Override
    public void onDisconnect() {
    }
}

