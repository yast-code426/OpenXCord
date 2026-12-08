/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.netty;

import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.PacketWrapper;

public abstract class PacketHandler
extends AbstractPacketHandler {
    public abstract String toString();

    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        return true;
    }

    public void exception(Throwable throwable) throws Exception {
    }

    public void handle(PacketWrapper packetWrapper) throws Exception {
    }

    public void connected(ChannelWrapper channelWrapper) throws Exception {
    }

    public void disconnected(ChannelWrapper channelWrapper) throws Exception {
    }

    public void writabilityChanged(ChannelWrapper channelWrapper) throws Exception {
    }

    public void readCompleted() throws Exception {
    }
}

