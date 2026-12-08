/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.tab;

import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;
import net.md_5.bungee.tab.TabList;

public class ServerUnique
extends TabList {
    protected final Collection<UUID> uuids = new HashSet<UUID>();

    public ServerUnique(ProxiedPlayer proxiedPlayer) {
        super(proxiedPlayer);
    }

    @Override
    public void onUpdate(PlayerListItem playerListItem) {
        for (PlayerListItem.Item item : playerListItem.getItems()) {
            if (playerListItem.getAction() == PlayerListItem.Action.ADD_PLAYER) {
                this.uuids.add(item.getUuid());
                continue;
            }
            if (playerListItem.getAction() != PlayerListItem.Action.REMOVE_PLAYER) continue;
            this.uuids.remove(item.getUuid());
        }
        this.player.unsafe().sendPacket(playerListItem);
    }

    @Override
    public void onUpdate(PlayerListItemRemove playerListItemRemove) {
        for (UUID uUID : playerListItemRemove.getUuids()) {
            this.uuids.remove(uUID);
        }
        this.player.unsafe().sendPacket(playerListItemRemove);
    }

    @Override
    public void onUpdate(PlayerListItemUpdate playerListItemUpdate) {
        for (PlayerListItem.Item item : playerListItemUpdate.getItems()) {
            for (PlayerListItemUpdate.Action action : playerListItemUpdate.getActions()) {
                if (action != PlayerListItemUpdate.Action.ADD_PLAYER) continue;
                this.uuids.add(item.getUuid());
            }
        }
        this.player.unsafe().sendPacket(playerListItemUpdate);
    }

    @Override
    public void onPingChange(int n2) {
    }

    @Override
    public void onServerChange() {
        if (this.player.getPendingConnection().getVersion() >= 761) {
            PlayerListItemRemove playerListItemRemove = new PlayerListItemRemove();
            playerListItemRemove.setUuids((UUID[])this.uuids.stream().toArray(UUID[]::new));
            this.player.unsafe().sendPacket(playerListItemRemove);
        } else {
            PlayerListItem playerListItem = new PlayerListItem();
            playerListItem.setAction(PlayerListItem.Action.REMOVE_PLAYER);
            PlayerListItem.Item[] itemArray = new PlayerListItem.Item[this.uuids.size()];
            int n2 = 0;
            for (UUID uUID : this.uuids) {
                int n3 = n2++;
                PlayerListItem.Item item = new PlayerListItem.Item();
                itemArray[n3] = item;
                PlayerListItem.Item item2 = item;
                item2.setUuid(uUID);
            }
            playerListItem.setItems(itemArray);
            this.player.unsafe().sendPacket(playerListItem);
        }
        this.uuids.clear();
    }

    @Override
    public void onConnect() {
    }

    @Override
    public void onDisconnect() {
    }
}

