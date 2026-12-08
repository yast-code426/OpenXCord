/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SystemChat
extends DefinedPacket {
    private BaseComponent message;
    private int position;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.message = SystemChat.readBaseComponent(byteBuf, direction == ProtocolConstants.Direction.TO_CLIENT ? 262144 : 90000, n2);
        this.position = n2 >= 760 ? (byteBuf.readBoolean() ? ChatMessageType.ACTION_BAR.ordinal() : 0) : SystemChat.readVarInt(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        SystemChat.writeBaseComponent(this.message, byteBuf, n2);
        if (n2 >= 760) {
            byteBuf.writeBoolean(this.position == ChatMessageType.ACTION_BAR.ordinal());
        } else {
            SystemChat.writeVarInt(this.position, byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public BaseComponent getMessage() {
        return this.message;
    }

    public int getPosition() {
        return this.position;
    }

    public void setMessage(BaseComponent baseComponent) {
        this.message = baseComponent;
    }

    public void setPosition(int n2) {
        this.position = n2;
    }

    @Override
    public String toString() {
        return "SystemChat(message=" + this.getMessage() + ", position=" + this.getPosition() + ")";
    }

    public SystemChat() {
    }

    public SystemChat(BaseComponent baseComponent, int n2) {
        this.message = baseComponent;
        this.position = n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SystemChat)) {
            return false;
        }
        SystemChat systemChat = (SystemChat)object;
        if (!systemChat.canEqual(this)) {
            return false;
        }
        if (this.getPosition() != systemChat.getPosition()) {
            return false;
        }
        BaseComponent baseComponent = this.getMessage();
        BaseComponent baseComponent2 = systemChat.getMessage();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof SystemChat;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getPosition();
        BaseComponent baseComponent = this.getMessage();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }
}

