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
import net.md_5.bungee.protocol.ProtocolConstants;

class EntityMap_1_8
extends EntityMap {
    static final EntityMap_1_8 INSTANCE = new EntityMap_1_8();

    EntityMap_1_8() {
        this.addRewrite(4, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(10, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(11, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(12, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(13, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(14, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(15, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(16, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(17, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(18, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(20, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(21, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(22, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(23, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(24, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(25, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(26, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(27, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(28, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(29, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(30, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(32, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(37, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(44, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(67, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(73, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(2, ProtocolConstants.Direction.TO_SERVER, true);
        this.addRewrite(11, ProtocolConstants.Direction.TO_SERVER, true);
    }

    @Override
    @SuppressFBWarnings(value={"DLS_DEAD_LOCAL_STORE"})
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3) {
        super.rewriteClientbound(byteBuf, n2, n3);
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == 13) {
            DefinedPacket.readVarInt(byteBuf);
            EntityMap_1_8.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
        } else if (n5 == 27) {
            EntityMap_1_8.rewriteInt(byteBuf, n2, n3, n4 + n6 + 4);
        } else if (n5 == 19) {
            int n7 = DefinedPacket.readVarInt(byteBuf);
            int[] nArray = new int[n7];
            for (int i2 = 0; i2 < n7; ++i2) {
                nArray[i2] = DefinedPacket.readVarInt(byteBuf);
            }
            byteBuf.readerIndex(n4 + n6);
            byteBuf.writerIndex(n4 + n6);
            DefinedPacket.writeVarInt(n7, byteBuf);
            for (int n8 : nArray) {
                if (n8 == n2) {
                    n8 = n3;
                } else if (n8 == n3) {
                    n8 = n2;
                }
                DefinedPacket.writeVarInt(n8, byteBuf);
            }
        } else if (n5 == 14) {
            DefinedPacket.readVarInt(byteBuf);
            short s2 = byteBuf.readUnsignedByte();
            if (s2 == 60 || s2 == 90) {
                int n9;
                byteBuf.skipBytes(14);
                int n10 = byteBuf.readerIndex();
                int n11 = n9 = byteBuf.readInt();
                if (n9 == n2) {
                    n11 = n3;
                    byteBuf.setInt(n10, n11);
                } else if (n9 == n3) {
                    n11 = n2;
                    byteBuf.setInt(n10, n11);
                }
                if (n9 > 0 && n11 <= 0) {
                    byteBuf.writerIndex(byteBuf.writerIndex() - 6);
                } else if (n11 > 0 && n9 <= 0) {
                    byteBuf.ensureWritable(6);
                    byteBuf.writerIndex(byteBuf.writerIndex() + 6);
                }
            }
        } else if (n5 == 12) {
            DefinedPacket.readVarInt(byteBuf);
            int n12 = byteBuf.readerIndex() - n4 - n6;
            UUID uUID = DefinedPacket.readUUID(byteBuf);
            UserConnection userConnection = BungeeCord.getInstance().getPlayerByOfflineUUID(uUID);
            if (userConnection != null) {
                int n13 = byteBuf.writerIndex();
                byteBuf.readerIndex(n4);
                byteBuf.writerIndex(n4 + n6 + n12);
                DefinedPacket.writeUUID(userConnection.getUniqueId(), byteBuf);
                byteBuf.writerIndex(n13);
            }
        } else if (n5 == 66) {
            short s3 = byteBuf.readUnsignedByte();
            if (s3 == 1) {
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_8.rewriteInt(byteBuf, n2, n3, byteBuf.readerIndex());
            } else if (s3 == 2) {
                int n14 = byteBuf.readerIndex();
                EntityMap_1_8.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
                byteBuf.readerIndex(n14);
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_8.rewriteInt(byteBuf, n2, n3, byteBuf.readerIndex());
            }
        }
        byteBuf.readerIndex(n4);
    }

    @Override
    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3) {
        super.rewriteServerbound(byteBuf, n2, n3);
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == 24 && !BungeeCord.getInstance().getConfig().isIpForward()) {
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
}

