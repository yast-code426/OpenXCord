/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import java.util.BitSet;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SeenMessages
extends DefinedPacket {
    private int offset;
    private BitSet acknowledged;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.offset = DefinedPacket.readVarInt(byteBuf);
        this.acknowledged = DefinedPacket.readFixedBitSet(20, byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        DefinedPacket.writeVarInt(this.offset, byteBuf);
        DefinedPacket.writeFixedBitSet(this.acknowledged, 20, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        throw new UnsupportedOperationException("Not supported.");
    }

    public int getOffset() {
        return this.offset;
    }

    public BitSet getAcknowledged() {
        return this.acknowledged;
    }

    public void setOffset(int n2) {
        this.offset = n2;
    }

    public void setAcknowledged(BitSet bitSet) {
        this.acknowledged = bitSet;
    }

    @Override
    public String toString() {
        return "SeenMessages(offset=" + this.getOffset() + ", acknowledged=" + this.getAcknowledged() + ")";
    }

    public SeenMessages() {
    }

    public SeenMessages(int n2, BitSet bitSet) {
        this.offset = n2;
        this.acknowledged = bitSet;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SeenMessages)) {
            return false;
        }
        SeenMessages seenMessages = (SeenMessages)object;
        if (!seenMessages.canEqual(this)) {
            return false;
        }
        if (this.getOffset() != seenMessages.getOffset()) {
            return false;
        }
        BitSet bitSet = this.getAcknowledged();
        BitSet bitSet2 = seenMessages.getAcknowledged();
        return !(bitSet == null ? bitSet2 != null : !((Object)bitSet).equals(bitSet2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof SeenMessages;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getOffset();
        BitSet bitSet = this.getAcknowledged();
        n3 = n3 * 59 + (bitSet == null ? 43 : ((Object)bitSet).hashCode());
        return n3;
    }
}

