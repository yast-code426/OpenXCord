/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerListHeaderFooter
extends DefinedPacket {
    private BaseComponent header;
    private BaseComponent footer;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.header = PlayerListHeaderFooter.readBaseComponent(byteBuf, n2);
        this.footer = PlayerListHeaderFooter.readBaseComponent(byteBuf, n2);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        PlayerListHeaderFooter.writeBaseComponent(this.header, byteBuf, n2);
        PlayerListHeaderFooter.writeBaseComponent(this.footer, byteBuf, n2);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public BaseComponent getHeader() {
        return this.header;
    }

    public BaseComponent getFooter() {
        return this.footer;
    }

    public void setHeader(BaseComponent baseComponent) {
        this.header = baseComponent;
    }

    public void setFooter(BaseComponent baseComponent) {
        this.footer = baseComponent;
    }

    @Override
    public String toString() {
        return "PlayerListHeaderFooter(header=" + this.getHeader() + ", footer=" + this.getFooter() + ")";
    }

    public PlayerListHeaderFooter() {
    }

    public PlayerListHeaderFooter(BaseComponent baseComponent, BaseComponent baseComponent2) {
        this.header = baseComponent;
        this.footer = baseComponent2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerListHeaderFooter)) {
            return false;
        }
        PlayerListHeaderFooter playerListHeaderFooter = (PlayerListHeaderFooter)object;
        if (!playerListHeaderFooter.canEqual(this)) {
            return false;
        }
        BaseComponent baseComponent = this.getHeader();
        BaseComponent baseComponent2 = playerListHeaderFooter.getHeader();
        if (baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2)) {
            return false;
        }
        BaseComponent baseComponent3 = this.getFooter();
        BaseComponent baseComponent4 = playerListHeaderFooter.getFooter();
        return !(baseComponent3 == null ? baseComponent4 != null : !((Object)baseComponent3).equals(baseComponent4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof PlayerListHeaderFooter;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        BaseComponent baseComponent = this.getHeader();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        BaseComponent baseComponent2 = this.getFooter();
        n3 = n3 * 59 + (baseComponent2 == null ? 43 : ((Object)baseComponent2).hashCode());
        return n3;
    }
}

