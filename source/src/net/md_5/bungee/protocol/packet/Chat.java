/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Chat
extends MultiVersionPacketV17 {
    private static final UUID EMPTY_UUID = new UUID(0L, 0L);
    private String message;
    private byte position;
    private UUID sender;

    public Chat(String string) {
        this(string, 0);
    }

    public Chat(String string, byte by) {
        this(string, by, EMPTY_UUID);
    }

    public Chat(String string, byte by, UUID uUID) {
        this.message = string;
        this.position = by;
        this.sender = uUID == null ? EMPTY_UUID : uUID;
    }

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.message = direction == ProtocolConstants.Direction.TO_CLIENT ? Chat.readString(byteBuf, 262144) : aA.a(direction, Chat.readString(byteBuf, 2000));
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.message = direction == ProtocolConstants.Direction.TO_CLIENT ? Chat.readString(byteBuf, 262144) : aA.a(direction, Chat.readString(byteBuf, 256));
        if (direction == ProtocolConstants.Direction.TO_CLIENT) {
            this.position = byteBuf.readByte();
            if (n2 >= 735) {
                this.sender = Chat.readUUID(byteBuf);
            }
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Chat.writeString(this.message, byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (direction == ProtocolConstants.Direction.TO_CLIENT) {
            Chat.writeString(this.message, 262144, byteBuf);
        } else {
            Chat.writeString(this.message, byteBuf);
        }
        if (direction == ProtocolConstants.Direction.TO_CLIENT) {
            byteBuf.writeByte(this.position);
            if (n2 >= 735) {
                Chat.writeUUID(this.sender, byteBuf);
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getMessage() {
        return this.message;
    }

    public byte getPosition() {
        return this.position;
    }

    public UUID getSender() {
        return this.sender;
    }

    public void setMessage(String string) {
        this.message = string;
    }

    public void setPosition(byte by) {
        this.position = by;
    }

    public void setSender(UUID uUID) {
        this.sender = uUID;
    }

    @Override
    public String toString() {
        return "Chat(message=" + this.getMessage() + ", position=" + this.getPosition() + ", sender=" + this.getSender() + ")";
    }

    public Chat() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Chat)) {
            return false;
        }
        Chat chat = (Chat)object;
        if (!chat.canEqual(this)) {
            return false;
        }
        if (this.getPosition() != chat.getPosition()) {
            return false;
        }
        String string = this.getMessage();
        String string2 = chat.getMessage();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        UUID uUID = this.getSender();
        UUID uUID2 = chat.getSender();
        return !(uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Chat;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getPosition();
        String string = this.getMessage();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        UUID uUID = this.getSender();
        n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
        return n3;
    }
}

