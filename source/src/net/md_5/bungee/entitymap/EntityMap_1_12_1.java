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

class EntityMap_1_12_1
extends EntityMap {
    static final EntityMap_1_12_1 INSTANCE = new EntityMap_1_12_1();

    EntityMap_1_12_1() {
        this.addRewrite(0, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(1, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(3, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(4, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(5, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(6, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(8, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(27, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(37, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(38, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(39, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(40, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(48, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(51, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(54, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(57, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(60, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(61, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(62, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(63, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(67, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(75, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(76, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(78, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(79, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(10, ProtocolConstants.Direction.TO_SERVER, true);
        this.addRewrite(21, ProtocolConstants.Direction.TO_SERVER, true);
    }

    @Override
    @SuppressFBWarnings(value={"DLS_DEAD_LOCAL_STORE"})
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3) {
        super.rewriteClientbound(byteBuf, n2, n3);
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        int n7 = byteBuf.readerIndex();
        switch (n5) {
            case 61: {
                EntityMap_1_12_1.rewriteInt(byteBuf, n2, n3, n4 + n6 + 4);
                break;
            }
            case 75: {
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_12_1.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
                break;
            }
            case 67: {
                DefinedPacket.readVarInt(byteBuf);
                n7 = byteBuf.readerIndex();
            }
            case 50: {
                int n8 = DefinedPacket.readVarInt(byteBuf);
                int[] nArray = new int[n8];
                for (int i2 = 0; i2 < n8; ++i2) {
                    nArray[i2] = DefinedPacket.readVarInt(byteBuf);
                }
                byteBuf.readerIndex(n7);
                byteBuf.writerIndex(n7);
                DefinedPacket.writeVarInt(n8, byteBuf);
                for (int n9 : nArray) {
                    if (n9 == n2) {
                        n9 = n3;
                    } else if (n9 == n3) {
                        n9 = n2;
                    }
                    DefinedPacket.writeVarInt(n9, byteBuf);
                }
                break;
            }
            case 0: {
                DefinedPacket.readVarInt(byteBuf);
                DefinedPacket.readUUID(byteBuf);
                short s2 = byteBuf.readUnsignedByte();
                if (s2 != 60 && s2 != 90 && s2 != 91) break;
                if (s2 == 60 || s2 == 91) {
                    ++n2;
                    ++n3;
                }
                byteBuf.skipBytes(26);
                int n10 = byteBuf.readerIndex();
                int n11 = byteBuf.readInt();
                if (n11 == n2) {
                    byteBuf.setInt(n10, n3);
                    break;
                }
                if (n11 != n3) break;
                byteBuf.setInt(n10, n2);
                break;
            }
            case 5: {
                DefinedPacket.readVarInt(byteBuf);
                int n12 = byteBuf.readerIndex() - n4 - n6;
                UUID uUID = DefinedPacket.readUUID(byteBuf);
                UserConnection userConnection = BungeeCord.getInstance().getPlayerByOfflineUUID(uUID);
                if (userConnection == null) break;
                int n13 = byteBuf.writerIndex();
                byteBuf.readerIndex(n4);
                byteBuf.writerIndex(n4 + n6 + n12);
                DefinedPacket.writeUUID(userConnection.getUniqueId(), byteBuf);
                byteBuf.writerIndex(n13);
                break;
            }
            case 45: {
                short s3 = byteBuf.readUnsignedByte();
                if (s3 == 1) {
                    DefinedPacket.readVarInt(byteBuf);
                    EntityMap_1_12_1.rewriteInt(byteBuf, n2, n3, byteBuf.readerIndex());
                    break;
                }
                if (s3 != 2) break;
                int n14 = byteBuf.readerIndex();
                EntityMap_1_12_1.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
                byteBuf.readerIndex(n14);
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_12_1.rewriteInt(byteBuf, n2, n3, byteBuf.readerIndex());
                break;
            }
            case 60: {
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_12_1.rewriteMetaVarInt(byteBuf, n2 + 1, n3 + 1, 6);
                EntityMap_1_12_1.rewriteMetaVarInt(byteBuf, n2, n3, 7);
                EntityMap_1_12_1.rewriteMetaVarInt(byteBuf, n2, n3, 13);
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
        if (n5 == 30 && !BungeeCord.getInstance().getConfig().isIpForward()) {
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

