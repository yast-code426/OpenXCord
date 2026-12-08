/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class StartConfiguration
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
        return "StartConfiguration()";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof StartConfiguration)) {
            return false;
        }
        StartConfiguration startConfiguration = (StartConfiguration)object;
        return startConfiguration.canEqual(this);
    }

    protected boolean canEqual(Object object) {
        return object instanceof StartConfiguration;
    }

    @Override
    public int hashCode() {
        boolean bl = true;
        return 1;
    }
}

