/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import java.util.Map;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ChatChain;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.SeenMessages;

public class ClientCommand
extends DefinedPacket {
    private String command;
    private long timestamp;
    private long salt;
    private Map<String, byte[]> signatures;
    private boolean signedPreview;
    private ChatChain chain;
    private SeenMessages seenMessages;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.command = ClientCommand.readString(byteBuf, 256);
        this.timestamp = byteBuf.readLong();
        this.salt = byteBuf.readLong();
        int n3 = ClientCommand.readVarInt(byteBuf);
        Preconditions.checkArgument(n3 <= 8, "Too many signatures");
        this.signatures = new HashMap<String, byte[]>(n3);
        for (int i2 = 0; i2 < n3; ++i2) {
            byte[] byArray;
            String string = ClientCommand.readString(byteBuf, 16);
            if (n2 >= 761) {
                byArray = new byte[256];
                byteBuf.readBytes(byArray);
            } else {
                byArray = ClientCommand.readArray(byteBuf);
            }
            this.signatures.put(string, byArray);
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
        ClientCommand.writeString(this.command, byteBuf);
        byteBuf.writeLong(this.timestamp);
        byteBuf.writeLong(this.salt);
        ClientCommand.writeVarInt(this.signatures.size(), byteBuf);
        for (Map.Entry<String, byte[]> entry : this.signatures.entrySet()) {
            ClientCommand.writeString(entry.getKey(), byteBuf);
            if (n2 >= 761) {
                byteBuf.writeBytes(entry.getValue());
                continue;
            }
            ClientCommand.writeArray(entry.getValue(), byteBuf);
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

    public String getCommand() {
        return this.command;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getSalt() {
        return this.salt;
    }

    public Map<String, byte[]> getSignatures() {
        return this.signatures;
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

    public void setCommand(String string) {
        this.command = string;
    }

    public void setTimestamp(long l2) {
        this.timestamp = l2;
    }

    public void setSalt(long l2) {
        this.salt = l2;
    }

    public void setSignatures(Map<String, byte[]> map) {
        this.signatures = map;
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
        return "ClientCommand(command=" + this.getCommand() + ", timestamp=" + this.getTimestamp() + ", salt=" + this.getSalt() + ", signatures=" + this.getSignatures() + ", signedPreview=" + this.isSignedPreview() + ", chain=" + this.getChain() + ", seenMessages=" + this.getSeenMessages() + ")";
    }

    public ClientCommand() {
    }

    public ClientCommand(String string, long l2, long l3, Map<String, byte[]> map, boolean bl, ChatChain chatChain, SeenMessages seenMessages) {
        this.command = string;
        this.timestamp = l2;
        this.salt = l3;
        this.signatures = map;
        this.signedPreview = bl;
        this.chain = chatChain;
        this.seenMessages = seenMessages;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ClientCommand)) {
            return false;
        }
        ClientCommand clientCommand = (ClientCommand)object;
        if (!clientCommand.canEqual(this)) {
            return false;
        }
        if (this.getTimestamp() != clientCommand.getTimestamp()) {
            return false;
        }
        if (this.getSalt() != clientCommand.getSalt()) {
            return false;
        }
        if (this.isSignedPreview() != clientCommand.isSignedPreview()) {
            return false;
        }
        String string = this.getCommand();
        String string2 = clientCommand.getCommand();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Map<String, byte[]> map = this.getSignatures();
        Map<String, byte[]> map2 = clientCommand.getSignatures();
        if (map == null ? map2 != null : !((Object)map).equals(map2)) {
            return false;
        }
        ChatChain chatChain = this.getChain();
        ChatChain chatChain2 = clientCommand.getChain();
        if (chatChain == null ? chatChain2 != null : !((Object)chatChain).equals(chatChain2)) {
            return false;
        }
        SeenMessages seenMessages = this.getSeenMessages();
        SeenMessages seenMessages2 = clientCommand.getSeenMessages();
        return !(seenMessages == null ? seenMessages2 != null : !((Object)seenMessages).equals(seenMessages2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ClientCommand;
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
        String string = this.getCommand();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        Map<String, byte[]> map = this.getSignatures();
        n3 = n3 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        ChatChain chatChain = this.getChain();
        n3 = n3 * 59 + (chatChain == null ? 43 : ((Object)chatChain).hashCode());
        SeenMessages seenMessages = this.getSeenMessages();
        n3 = n3 * 59 + (seenMessages == null ? 43 : ((Object)seenMessages).hashCode());
        return n3;
    }
}

