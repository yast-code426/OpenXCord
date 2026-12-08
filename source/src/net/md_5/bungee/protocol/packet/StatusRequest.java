/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class StatusRequest
extends DefinedPacket {
    @Override
    public void read(ByteBuf byteBuf) {
    }

    @Override
    public void write(ByteBuf byteBuf) {
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public int expectedMaxLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return 0;
    }

    @Override
    public String toString() {
        return "StatusRequest()";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof StatusRequest)) {
            return false;
        }
        StatusRequest statusRequest = (StatusRequest)object;
        return statusRequest.canEqual(this);
    }

    protected boolean canEqual(Object object) {
        return object instanceof StatusRequest;
    }

    @Override
    public int hashCode() {
        boolean bl = true;
        return 1;
    }
}

