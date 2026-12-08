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

class EntityMap_1_14
extends EntityMap {
    static final EntityMap_1_14 INSTANCE = new EntityMap_1_14();

    EntityMap_1_14() {
        this.addRewrite(0, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(1, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(3, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(4, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(5, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(6, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(8, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(27, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(40, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(41, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(42, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(43, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(56, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(59, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(62, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(67, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(68, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(69, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(70, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(74, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(85, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(86, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(88, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(89, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(14, ProtocolConstants.Direction.TO_SERVER, true);
        this.addRewrite(27, ProtocolConstants.Direction.TO_SERVER, true);
    }

    @Override
    @SuppressFBWarnings(value={"DLS_DEAD_LOCAL_STORE"})
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3, int n4) {
        super.rewriteClientbound(byteBuf, n2, n3);
        int n5 = byteBuf.readerIndex();
        int n6 = DefinedPacket.readVarInt(byteBuf);
        int n7 = byteBuf.readerIndex() - n5;
        int n8 = byteBuf.readerIndex();
        switch (n6) {
            case 68: {
                EntityMap_1_14.rewriteInt(byteBuf, n2, n3, n5 + n7 + 4);
                break;
            }
            case 85: {
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_14.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
                break;
            }
            case 74: {
                DefinedPacket.readVarInt(byteBuf);
                n8 = byteBuf.readerIndex();
            }
            case 55: {
                int n9 = DefinedPacket.readVarInt(byteBuf);
                int[] nArray = new int[n9];
                for (int i2 = 0; i2 < n9; ++i2) {
                    nArray[i2] = DefinedPacket.readVarInt(byteBuf);
                }
                byteBuf.readerIndex(n8);
                byteBuf.writerIndex(n8);
                DefinedPacket.writeVarInt(n9, byteBuf);
                for (int n10 : nArray) {
                    if (n10 == n2) {
                        n10 = n3;
                    } else if (n10 == n3) {
                        n10 = n2;
                    }
                    DefinedPacket.writeVarInt(n10, byteBuf);
                }
                break;
            }
            case 0: {
                DefinedPacket.readVarInt(byteBuf);
                DefinedPacket.readUUID(byteBuf);
                int n11 = DefinedPacket.readVarInt(byteBuf);
                if (n11 != 2 && n11 != 101 && n11 != 71) break;
                if (n11 == 2 || n11 == 71) {
                    ++n2;
                    ++n3;
                }
                byteBuf.skipBytes(26);
                int n12 = byteBuf.readerIndex();
                int n13 = byteBuf.readInt();
                if (n13 == n2) {
                    byteBuf.setInt(n12, n3);
                    break;
                }
                if (n13 != n3) break;
                byteBuf.setInt(n12, n2);
                break;
            }
            case 5: {
                DefinedPacket.readVarInt(byteBuf);
                int n14 = byteBuf.readerIndex() - n5 - n7;
                UUID uUID = DefinedPacket.readUUID(byteBuf);
                UserConnection userConnection = BungeeCord.getInstance().getPlayerByOfflineUUID(uUID);
                if (userConnection == null) break;
                int n15 = byteBuf.writerIndex();
                byteBuf.readerIndex(n5);
                byteBuf.writerIndex(n5 + n7 + n14);
                DefinedPacket.writeUUID(userConnection.getUniqueId(), byteBuf);
                byteBuf.writerIndex(n15);
                break;
            }
            case 50: {
                short s2 = byteBuf.readUnsignedByte();
                if (s2 == 1) {
                    DefinedPacket.readVarInt(byteBuf);
                    EntityMap_1_14.rewriteInt(byteBuf, n2, n3, byteBuf.readerIndex());
                    break;
                }
                if (s2 != 2) break;
                int n16 = byteBuf.readerIndex();
                EntityMap_1_14.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
                byteBuf.readerIndex(n16);
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_14.rewriteInt(byteBuf, n2, n3, byteBuf.readerIndex());
                break;
            }
            case 67: {
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_14.rewriteMetaVarInt(byteBuf, n2 + 1, n3 + 1, 7, n4);
                EntityMap_1_14.rewriteMetaVarInt(byteBuf, n2, n3, 8, n4);
                EntityMap_1_14.rewriteMetaVarInt(byteBuf, n2, n3, 15, n4);
                break;
            }
            case 80: {
                DefinedPacket.readVarInt(byteBuf);
                DefinedPacket.readVarInt(byteBuf);
                EntityMap_1_14.rewriteVarInt(byteBuf, n2, n3, byteBuf.readerIndex());
            }
        }
        byteBuf.readerIndex(n5);
    }

    @Override
    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3) {
        super.rewriteServerbound(byteBuf, n2, n3);
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == 43 && !BungeeCord.getInstance().getConfig().isIpForward()) {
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

