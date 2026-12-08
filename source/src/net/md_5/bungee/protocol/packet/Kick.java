/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Kick
extends DefinedPacket {
    private BaseComponent message;

    @Override
    public void read(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        this.message = protocol == Protocol.LOGIN ? ComponentSerializer.deserialize(Kick.readString(byteBuf)) : Kick.readBaseComponent(byteBuf, n2);
    }

    @Override
    public void write(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        if (protocol == Protocol.LOGIN) {
            Kick.writeString(ComponentSerializer.toString(this.message), byteBuf);
        } else {
            Kick.writeBaseComponent(this.message, byteBuf, n2);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public BaseComponent getMessage() {
        return this.message;
    }

    public void setMessage(BaseComponent baseComponent) {
        this.message = baseComponent;
    }

    @Override
    public String toString() {
        return "Kick(message=" + this.getMessage() + ")";
    }

    public Kick() {
    }

    public Kick(BaseComponent baseComponent) {
        this.message = baseComponent;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Kick)) {
            return false;
        }
        Kick kick = (Kick)object;
        if (!kick.canEqual(this)) {
            return false;
        }
        BaseComponent baseComponent = this.getMessage();
        BaseComponent baseComponent2 = kick.getMessage();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Kick;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        BaseComponent baseComponent = this.getMessage();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }
}

