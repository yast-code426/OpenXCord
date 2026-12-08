/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.OverflowPacketException;

public class LoginPayloadRequest
extends DefinedPacket {
    private int id;
    private String channel;
    private byte[] data;

    @Override
    public void read(ByteBuf byteBuf) {
        this.id = LoginPayloadRequest.readVarInt(byteBuf);
        this.channel = LoginPayloadRequest.readString(byteBuf);
        int n2 = byteBuf.readableBytes();
        if (n2 > 0x100000) {
            throw new OverflowPacketException("Payload may not be larger than 1048576 bytes");
        }
        this.data = new byte[n2];
        byteBuf.readBytes(this.data);
    }

    @Override
    public void write(ByteBuf byteBuf) {
        LoginPayloadRequest.writeVarInt(this.id, byteBuf);
        LoginPayloadRequest.writeString(this.channel, byteBuf);
        byteBuf.writeBytes(this.data);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getId() {
        return this.id;
    }

    public String getChannel() {
        return this.channel;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setId(int n2) {
        this.id = n2;
    }

    public void setChannel(String string) {
        this.channel = string;
    }

    public void setData(byte[] byArray) {
        this.data = byArray;
    }

    @Override
    public String toString() {
        return "LoginPayloadRequest(id=" + this.getId() + ", channel=" + this.getChannel() + ", data=" + Arrays.toString(this.getData()) + ")";
    }

    public LoginPayloadRequest() {
    }

    public LoginPayloadRequest(int n2, String string, byte[] byArray) {
        this.id = n2;
        this.channel = string;
        this.data = byArray;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginPayloadRequest)) {
            return false;
        }
        LoginPayloadRequest loginPayloadRequest = (LoginPayloadRequest)object;
        if (!loginPayloadRequest.canEqual(this)) {
            return false;
        }
        if (this.getId() != loginPayloadRequest.getId()) {
            return false;
        }
        String string = this.getChannel();
        String string2 = loginPayloadRequest.getChannel();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        return Arrays.equals(this.getData(), loginPayloadRequest.getData());
    }

    protected boolean canEqual(Object object) {
        return object instanceof LoginPayloadRequest;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getId();
        String string = this.getChannel();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getData());
        return n3;
    }
}

