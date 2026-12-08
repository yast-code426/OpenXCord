/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class LoginAcknowledged
extends DefinedPacket {
    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
    }

    @Override
    public Protocol nextProtocol() {
        return Protocol.CONFIGURATION;
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public String toString() {
        return "LoginAcknowledged()";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginAcknowledged)) {
            return false;
        }
        LoginAcknowledged loginAcknowledged = (LoginAcknowledged)object;
        return loginAcknowledged.canEqual(this);
    }

    protected boolean canEqual(Object object) {
        return object instanceof LoginAcknowledged;
    }

    @Override
    public int hashCode() {
        boolean bl = true;
        return 1;
    }
}

