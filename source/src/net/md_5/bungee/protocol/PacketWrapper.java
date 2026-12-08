/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;

public class PacketWrapper {
    public final DefinedPacket packet;
    public final ByteBuf buf;
    public final Protocol protocol;
    private boolean released;

    public void trySingleRelease() {
        if (!this.released) {
            this.buf.release();
            this.released = true;
        }
    }

    public PacketWrapper(DefinedPacket definedPacket, ByteBuf byteBuf, Protocol protocol) {
        this.packet = definedPacket;
        this.buf = byteBuf;
        this.protocol = protocol;
    }

    public void setReleased(boolean bl) {
        this.released = bl;
    }
}

