/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ChatChain
extends DefinedPacket {
    private List<ChainLink> seen;
    private List<ChainLink> received;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.seen = ChatChain.readLinks(byteBuf);
        if (byteBuf.readBoolean()) {
            this.received = ChatChain.readLinks(byteBuf);
        }
    }

    private static List<ChainLink> readLinks(ByteBuf byteBuf) {
        int n2 = ChatChain.readVarInt(byteBuf);
        Preconditions.checkArgument(n2 <= 5, "Too many entries");
        LinkedList<ChainLink> linkedList = new LinkedList<ChainLink>();
        for (int i2 = 0; i2 < n2; ++i2) {
            linkedList.add(new ChainLink(ChatChain.readUUID(byteBuf), ChatChain.readArray(byteBuf)));
        }
        return linkedList;
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ChatChain.writeLinks(this.seen, byteBuf);
        if (this.received != null) {
            byteBuf.writeBoolean(true);
            ChatChain.writeLinks(this.received, byteBuf);
        } else {
            byteBuf.writeBoolean(false);
        }
    }

    private static void writeLinks(List<ChainLink> list, ByteBuf byteBuf) {
        ChatChain.writeVarInt(list.size(), byteBuf);
        for (ChainLink chainLink : list) {
            ChatChain.writeUUID(chainLink.sender, byteBuf);
            ChatChain.writeArray(chainLink.signature, byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        throw new UnsupportedOperationException("Not supported.");
    }

    public List<ChainLink> getSeen() {
        return this.seen;
    }

    public List<ChainLink> getReceived() {
        return this.received;
    }

    public void setSeen(List<ChainLink> list) {
        this.seen = list;
    }

    public void setReceived(List<ChainLink> list) {
        this.received = list;
    }

    @Override
    public String toString() {
        return "ChatChain(seen=" + this.getSeen() + ", received=" + this.getReceived() + ")";
    }

    public ChatChain() {
    }

    public ChatChain(List<ChainLink> list, List<ChainLink> list2) {
        this.seen = list;
        this.received = list2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ChatChain)) {
            return false;
        }
        ChatChain chatChain = (ChatChain)object;
        if (!chatChain.canEqual(this)) {
            return false;
        }
        List<ChainLink> list = this.getSeen();
        List<ChainLink> list2 = chatChain.getSeen();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        List<ChainLink> list3 = this.getReceived();
        List<ChainLink> list4 = chatChain.getReceived();
        return !(list3 == null ? list4 != null : !((Object)list3).equals(list4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ChatChain;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        List<ChainLink> list = this.getSeen();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        List<ChainLink> list2 = this.getReceived();
        n3 = n3 * 59 + (list2 == null ? 43 : ((Object)list2).hashCode());
        return n3;
    }

    public static class ChainLink {
        private final UUID sender;
        private final byte[] signature;

        public ChainLink(UUID uUID, byte[] byArray) {
            this.sender = uUID;
            this.signature = byArray;
        }

        public UUID getSender() {
            return this.sender;
        }

        public byte[] getSignature() {
            return this.signature;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ChainLink)) {
                return false;
            }
            ChainLink chainLink = (ChainLink)object;
            if (!chainLink.canEqual(this)) {
                return false;
            }
            UUID uUID = this.getSender();
            UUID uUID2 = chainLink.getSender();
            if (uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2)) {
                return false;
            }
            return Arrays.equals(this.getSignature(), chainLink.getSignature());
        }

        protected boolean canEqual(Object object) {
            return object instanceof ChainLink;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            UUID uUID = this.getSender();
            n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
            n3 = n3 * 59 + Arrays.hashCode(this.getSignature());
            return n3;
        }

        public String toString() {
            return "ChatChain.ChainLink(sender=" + this.getSender() + ", signature=" + Arrays.toString(this.getSignature()) + ")";
        }
    }
}

