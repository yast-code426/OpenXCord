/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Transfer
extends DefinedPacket {
    private String host;
    private int port;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.host = Transfer.readString(byteBuf);
        this.port = Transfer.readVarInt(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Transfer.writeString(this.host, byteBuf);
        Transfer.writeVarInt(this.port, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public void setHost(String string) {
        this.host = string;
    }

    public void setPort(int n2) {
        this.port = n2;
    }

    @Override
    public String toString() {
        return "Transfer(host=" + this.getHost() + ", port=" + this.getPort() + ")";
    }

    public Transfer() {
    }

    public Transfer(String string, int n2) {
        this.host = string;
        this.port = n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Transfer)) {
            return false;
        }
        Transfer transfer = (Transfer)object;
        if (!transfer.canEqual(this)) {
            return false;
        }
        if (this.getPort() != transfer.getPort()) {
            return false;
        }
        String string = this.getHost();
        String string2 = transfer.getHost();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Transfer;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getPort();
        String string = this.getHost();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

