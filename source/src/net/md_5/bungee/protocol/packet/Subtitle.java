/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Subtitle
extends DefinedPacket {
    private BaseComponent text;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.text = Subtitle.readBaseComponent(byteBuf, n2);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Subtitle.writeBaseComponent(this.text, byteBuf, n2);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public BaseComponent getText() {
        return this.text;
    }

    public void setText(BaseComponent baseComponent) {
        this.text = baseComponent;
    }

    @Override
    public String toString() {
        return "Subtitle(text=" + this.getText() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Subtitle)) {
            return false;
        }
        Subtitle subtitle = (Subtitle)object;
        if (!subtitle.canEqual(this)) {
            return false;
        }
        BaseComponent baseComponent = this.getText();
        BaseComponent baseComponent2 = subtitle.getText();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Subtitle;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        BaseComponent baseComponent = this.getText();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }
}

