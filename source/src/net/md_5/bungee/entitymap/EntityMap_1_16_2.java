/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee.entitymap;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.entitymap.EntityMap;
import net.md_5.bungee.protocol.DefinedPacket;

class EntityMap_1_16_2
extends EntityMap {
    static final EntityMap_1_16_2 INSTANCE_1_16_2 = new EntityMap_1_16_2(4, 45);
    static final EntityMap_1_16_2 INSTANCE_1_17 = new EntityMap_1_16_2(4, 45);
    static final EntityMap_1_16_2 INSTANCE_1_18 = new EntityMap_1_16_2(4, 45);
    static final EntityMap_1_16_2 INSTANCE_1_19 = new EntityMap_1_16_2(2, 47);
    static final EntityMap_1_16_2 INSTANCE_1_19_1 = new EntityMap_1_16_2(2, 48);
    static final EntityMap_1_16_2 INSTANCE_1_19_4 = new EntityMap_1_16_2(3, 48);
    static final EntityMap_1_16_2 INSTANCE_1_20_2 = new EntityMap_1_16_2(-1, 51);
    static final EntityMap_1_16_2 INSTANCE_1_20_3 = new EntityMap_1_16_2(-1, 52);
    static final EntityMap_1_16_2 INSTANCE_1_20_5 = new EntityMap_1_16_2(-1, 54);
    private final int spawnPlayerId;
    private final int spectateId;

    @Override
    @SuppressFBWarnings(value={"DLS_DEAD_LOCAL_STORE"})
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3, int n4) {
        int n5 = byteBuf.readerIndex();
        int n6 = DefinedPacket.readVarInt(byteBuf);
        int n7 = byteBuf.readerIndex() - n5;
        if (n6 == this.spawnPlayerId) {
            DefinedPacket.readVarInt(byteBuf);
            int n8 = byteBuf.readerIndex() - n5 - n7;
            UUID uUID = DefinedPacket.readUUID(byteBuf);
            UserConnection userConnection = BungeeCord.getInstance().getPlayerByOfflineUUID(uUID);
            if (userConnection != null) {
                int n9 = byteBuf.writerIndex();
                byteBuf.readerIndex(n5);
                byteBuf.writerIndex(n5 + n7 + n8);
                DefinedPacket.writeUUID(userConnection.getUniqueId(), byteBuf);
                byteBuf.writerIndex(n9);
            }
        }
        byteBuf.readerIndex(n5);
    }

    @Override
    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3) {
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == this.spectateId) {
            UUID uUID = DefinedPacket.readUUID(byteBuf);
            ProxiedPlayer proxiedPlayer = BungeeCord.getInstance().getPlayer(uUID);
            if (proxiedPlayer != null) {
                int n7 = byteBuf.writerIndex();
                byteBuf.readerIndex(n4);
                byteBuf.writerIndex(n4 + n6);
                DefinedPacket.writeUUID(((UserConnection)proxiedPlayer).getPendingConnection().getOfflineId(), byteBuf);
                byteBuf.writerIndex(n7);
            }
        }
        byteBuf.readerIndex(n4);
    }

    private EntityMap_1_16_2(int n2, int n3) {
        this.spawnPlayerId = n2;
        this.spectateId = n3;
    }
}

