/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Handshake
extends DefinedPacket {
    private int protocolVersion;
    private String host;
    private int port;
    private int requestedProtocol;
    public static final int EXPECTED_MAX_LENGTH = 1036;

    @Override
    public void read(ByteBuf byteBuf) {
        this.protocolVersion = Handshake.readVarInt(byteBuf);
        this.host = Handshake.readString(byteBuf, 1036);
        this.port = byteBuf.readUnsignedShort();
        this.requestedProtocol = Handshake.readVarInt(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf) {
        Handshake.writeVarInt(this.protocolVersion, byteBuf);
        Handshake.writeString(this.host, byteBuf);
        byteBuf.writeShort(this.port);
        Handshake.writeVarInt(this.requestedProtocol, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public int expectedMaxLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return 1036;
    }

    @Override
    public int expectedMinLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return -1;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public int getRequestedProtocol() {
        return this.requestedProtocol;
    }

    public void setProtocolVersion(int n2) {
        this.protocolVersion = n2;
    }

    public void setHost(String string) {
        this.host = string;
    }

    public void setPort(int n2) {
        this.port = n2;
    }

    public void setRequestedProtocol(int n2) {
        this.requestedProtocol = n2;
    }

    @Override
    public String toString() {
        return "Handshake(protocolVersion=" + this.getProtocolVersion() + ", host=" + this.getHost() + ", port=" + this.getPort() + ", requestedProtocol=" + this.getRequestedProtocol() + ")";
    }

    public Handshake() {
    }

    public Handshake(int n2, String string, int n3, int n4) {
        this.protocolVersion = n2;
        this.host = string;
        this.port = n3;
        this.requestedProtocol = n4;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake)object;
        if (!handshake.canEqual(this)) {
            return false;
        }
        if (this.getProtocolVersion() != handshake.getProtocolVersion()) {
            return false;
        }
        if (this.getPort() != handshake.getPort()) {
            return false;
        }
        if (this.getRequestedProtocol() != handshake.getRequestedProtocol()) {
            return false;
        }
        String string = this.getHost();
        String string2 = handshake.getHost();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Handshake;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getProtocolVersion();
        n3 = n3 * 59 + this.getPort();
        n3 = n3 * 59 + this.getRequestedProtocol();
        String string = this.getHost();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

