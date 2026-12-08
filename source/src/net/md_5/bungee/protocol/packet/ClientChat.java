/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ChatChain;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.SeenMessages;

public class ClientChat
extends DefinedPacket {
    private String message;
    private long timestamp;
    private long salt;
    private byte[] signature;
    private boolean signedPreview;
    private ChatChain chain;
    private SeenMessages seenMessages;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.message = ClientChat.readString(byteBuf, 256);
        this.timestamp = byteBuf.readLong();
        this.salt = byteBuf.readLong();
        if (n2 >= 761) {
            if (byteBuf.readBoolean()) {
                this.signature = new byte[256];
                byteBuf.readBytes(this.signature);
            }
        } else {
            this.signature = ClientChat.readArray(byteBuf);
        }
        if (n2 < 761) {
            this.signedPreview = byteBuf.readBoolean();
        }
        if (n2 >= 761) {
            this.seenMessages = new SeenMessages();
            this.seenMessages.read(byteBuf, direction, n2);
        } else if (n2 >= 760) {
            this.chain = new ChatChain();
            this.chain.read(byteBuf, direction, n2);
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        ClientChat.writeString(this.message, byteBuf);
        byteBuf.writeLong(this.timestamp);
        byteBuf.writeLong(this.salt);
        if (n2 >= 761) {
            byteBuf.writeBoolean(this.signature != null);
            if (this.signature != null) {
                byteBuf.writeBytes(this.signature);
            }
        } else {
            ClientChat.writeArray(this.signature, byteBuf);
        }
        if (n2 < 761) {
            byteBuf.writeBoolean(this.signedPreview);
        }
        if (n2 >= 761) {
            this.seenMessages.write(byteBuf, direction, n2);
        } else if (n2 >= 760) {
            this.chain.write(byteBuf, direction, n2);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getMessage() {
        return this.message;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getSalt() {
        return this.salt;
    }

    public byte[] getSignature() {
        return this.signature;
    }

    public boolean isSignedPreview() {
        return this.signedPreview;
    }

    public ChatChain getChain() {
        return this.chain;
    }

    public SeenMessages getSeenMessages() {
        return this.seenMessages;
    }

    public void setMessage(String string) {
        this.message = string;
    }

    public void setTimestamp(long l2) {
        this.timestamp = l2;
    }

    public void setSalt(long l2) {
        this.salt = l2;
    }

    public void setSignature(byte[] byArray) {
        this.signature = byArray;
    }

    public void setSignedPreview(boolean bl) {
        this.signedPreview = bl;
    }

    public void setChain(ChatChain chatChain) {
        this.chain = chatChain;
    }

    public void setSeenMessages(SeenMessages seenMessages) {
        this.seenMessages = seenMessages;
    }

    @Override
    public String toString() {
        return "ClientChat(message=" + this.getMessage() + ", timestamp=" + this.getTimestamp() + ", salt=" + this.getSalt() + ", signature=" + Arrays.toString(this.getSignature()) + ", signedPreview=" + this.isSignedPreview() + ", chain=" + this.getChain() + ", seenMessages=" + this.getSeenMessages() + ")";
    }

    public ClientChat() {
    }

    public ClientChat(String string, long l2, long l3, byte[] byArray, boolean bl, ChatChain chatChain, SeenMessages seenMessages) {
        this.message = string;
        this.timestamp = l2;
        this.salt = l3;
        this.signature = byArray;
        this.signedPreview = bl;
        this.chain = chatChain;
        this.seenMessages = seenMessages;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClientChat)) {
            return false;
        }
        ClientChat clientChat = (ClientChat)object;
        if (!clientChat.canEqual(this)) {
            return false;
        }
        if (this.getTimestamp() != clientChat.getTimestamp()) {
            return false;
        }
        if (this.getSalt() != clientChat.getSalt()) {
            return false;
        }
        if (this.isSignedPreview() != clientChat.isSignedPreview()) {
            return false;
        }
        String string = this.getMessage();
        String string2 = clientChat.getMessage();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        if (!Arrays.equals(this.getSignature(), clientChat.getSignature())) {
            return false;
        }
        ChatChain chatChain = this.getChain();
        ChatChain chatChain2 = clientChat.getChain();
        if (chatChain == null ? chatChain2 != null : !((Object)chatChain).equals(chatChain2)) {
            return false;
        }
        SeenMessages seenMessages = this.getSeenMessages();
        SeenMessages seenMessages2 = clientChat.getSeenMessages();
        return !(seenMessages == null ? seenMessages2 != null : !((Object)seenMessages).equals(seenMessages2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ClientChat;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getTimestamp();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        long l3 = this.getSalt();
        n3 = n3 * 59 + (int)(l3 >>> 32 ^ l3);
        n3 = n3 * 59 + (this.isSignedPreview() ? 79 : 97);
        String string = this.getMessage();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getSignature());
        ChatChain chatChain = this.getChain();
        n3 = n3 * 59 + (chatChain == null ? 43 : ((Object)chatChain).hashCode());
        SeenMessages seenMessages = this.getSeenMessages();
        n3 = n3 * 59 + (seenMessages == null ? 43 : ((Object)seenMessages).hashCode());
        return n3;
    }
}

