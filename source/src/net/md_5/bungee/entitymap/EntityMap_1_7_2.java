/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.entitymap;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.entitymap.EntityMap;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

class EntityMap_1_7_2
extends EntityMap {
    static final EntityMap INSTANCE = new EntityMap_1_7_2();

    EntityMap_1_7_2() {
        this.addRewrite(4, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(10, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(11, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(12, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(13, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(14, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(15, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(16, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(17, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(18, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(20, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(21, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(22, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(23, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(24, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(25, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(26, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(27, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(28, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(29, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(30, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(32, ProtocolConstants.Direction.TO_CLIENT, false);
        this.addRewrite(37, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(44, ProtocolConstants.Direction.TO_CLIENT, true);
        this.addRewrite(2, ProtocolConstants.Direction.TO_SERVER, false);
        this.addRewrite(10, ProtocolConstants.Direction.TO_SERVER, false);
        this.addRewrite(11, ProtocolConstants.Direction.TO_SERVER, false);
    }

    @Override
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3) {
        super.rewriteClientbound(byteBuf, n2, n3);
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == 13 || n5 == 27) {
            EntityMap_1_7_2.rewriteInt(byteBuf, n2, n3, n4 + n6 + 4);
        } else if (n5 == 19) {
            int n7 = byteBuf.getByte(n6);
            for (int i2 = 0; i2 < n7; ++i2) {
                EntityMap_1_7_2.rewriteInt(byteBuf, n2, n3, n6 + 1 + i2 * 4);
            }
        } else if (n5 == 14) {
            DefinedPacket.readVarInt(byteBuf);
            short s2 = byteBuf.readUnsignedByte();
            if (s2 == 60 || s2 == 90) {
                byteBuf.skipBytes(14);
                int n8 = byteBuf.readerIndex();
                int n9 = byteBuf.readInt();
                int n10 = -1;
                if (n9 == n2) {
                    byteBuf.setInt(n8, n3);
                    n10 = n3;
                } else if (n9 == n3) {
                    byteBuf.setInt(n8, n2);
                    n10 = n2;
                }
                if (n10 != -1) {
                    if (n10 == 0 && n9 != 0) {
                        byteBuf.readerIndex(n4);
                        byteBuf.writerIndex(byteBuf.readableBytes() - 6);
                    } else if (n10 != 0 && n9 == 0) {
                        byteBuf.readerIndex(n4);
                        byteBuf.capacity(byteBuf.readableBytes() + 6);
                        byteBuf.writerIndex(byteBuf.readableBytes() + 6);
                    }
                }
            }
        }
        byteBuf.readerIndex(n4);
    }
}

