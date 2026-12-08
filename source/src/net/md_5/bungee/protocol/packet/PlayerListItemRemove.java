/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.UUID;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerListItemRemove
extends DefinedPacket {
    private UUID[] uuids;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.uuids = new UUID[DefinedPacket.readVarInt(byteBuf)];
        for (int i2 = 0; i2 < this.uuids.length; ++i2) {
            this.uuids[i2] = DefinedPacket.readUUID(byteBuf);
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        DefinedPacket.writeVarInt(this.uuids.length, byteBuf);
        for (UUID uUID : this.uuids) {
            DefinedPacket.writeUUID(uUID, byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public UUID[] getUuids() {
        return this.uuids;
    }

    public void setUuids(UUID[] uUIDArray) {
        this.uuids = uUIDArray;
    }

    @Override
    public String toString() {
        return "PlayerListItemRemove(uuids=" + Arrays.deepToString(this.getUuids()) + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerListItemRemove)) {
            return false;
        }
        PlayerListItemRemove playerListItemRemove = (PlayerListItemRemove)object;
        if (!playerListItemRemove.canEqual(this)) {
            return false;
        }
        return Arrays.deepEquals(this.getUuids(), playerListItemRemove.getUuids());
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerListItemRemove;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + Arrays.deepHashCode(this.getUuids());
        return n3;
    }
}

