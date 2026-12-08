/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee.entitymap;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.connection.LoginResult;
import net.md_5.bungee.entitymap.EntityMap_1_7_2;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Property;

class EntityMap_1_7_6
extends EntityMap_1_7_2 {
    static final EntityMap_1_7_6 INSTANCE = new EntityMap_1_7_6();

    EntityMap_1_7_6() {
    }

    @Override
    @SuppressFBWarnings(value={"DLS_DEAD_LOCAL_STORE"})
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3) {
        super.rewriteClientbound(byteBuf, n2, n3);
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == 12) {
            LoginResult loginResult;
            UserConnection userConnection;
            DefinedPacket.readVarInt(byteBuf);
            int n7 = byteBuf.readerIndex() - n4 - n6;
            String string = DefinedPacket.readString(byteBuf);
            String string2 = DefinedPacket.readString(byteBuf);
            int n8 = DefinedPacket.readVarInt(byteBuf);
            if (n8 == 0 && (userConnection = (UserConnection)BungeeCord.getInstance().getPlayer(string2)) != null && (loginResult = userConnection.getPendingConnection().getLoginProfile()) != null && loginResult.getProperties() != null && loginResult.getProperties().length >= 1) {
                ByteBuf byteBuf2 = byteBuf.copy();
                byteBuf.readerIndex(n4);
                byteBuf.writerIndex(n4 + n6 + n7);
                DefinedPacket.writeString(userConnection.getUniqueId().toString(), byteBuf);
                DefinedPacket.writeString(string2, byteBuf);
                DefinedPacket.writeVarInt(loginResult.getProperties().length, byteBuf);
                for (Property property : loginResult.getProperties()) {
                    DefinedPacket.writeString(property.getName(), byteBuf);
                    DefinedPacket.writeString(property.getValue(), byteBuf);
                    DefinedPacket.writeString(property.getSignature(), byteBuf);
                }
                byteBuf.writeBytes(byteBuf2);
                byteBuf2.release();
            }
        }
        byteBuf.readerIndex(n4);
    }
}

