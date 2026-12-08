/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.OverflowPacketException;

public class LoginPayloadResponse
extends DefinedPacket {
    private int id;
    private byte[] data;

    @Override
    public void read(ByteBuf byteBuf) {
        this.id = LoginPayloadResponse.readVarInt(byteBuf);
        if (byteBuf.readBoolean()) {
            int n2 = byteBuf.readableBytes();
            if (n2 > 0x100000) {
                throw new OverflowPacketException("Payload may not be larger than 1048576 bytes");
            }
            this.data = new byte[n2];
            byteBuf.readBytes(this.data);
        }
    }

    @Override
    public void write(ByteBuf byteBuf) {
        LoginPayloadResponse.writeVarInt(this.id, byteBuf);
        if (this.data != null) {
            byteBuf.writeBoolean(true);
            byteBuf.writeBytes(this.data);
        } else {
            byteBuf.writeBoolean(false);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getId() {
        return this.id;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setId(int n2) {
        this.id = n2;
    }

    public void setData(byte[] byArray) {
        this.data = byArray;
    }

    @Override
    public String toString() {
        return "LoginPayloadResponse(id=" + this.getId() + ", data=" + Arrays.toString(this.getData()) + ")";
    }

    public LoginPayloadResponse() {
    }

    public LoginPayloadResponse(int n2, byte[] byArray) {
        this.id = n2;
        this.data = byArray;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginPayloadResponse)) {
            return false;
        }
        LoginPayloadResponse loginPayloadResponse = (LoginPayloadResponse)object;
        if (!loginPayloadResponse.canEqual(this)) {
            return false;
        }
        if (this.getId() != loginPayloadResponse.getId()) {
            return false;
        }
        return Arrays.equals(this.getData(), loginPayloadResponse.getData());
    }

    protected boolean canEqual(Object object) {
        return object instanceof LoginPayloadResponse;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getId();
        n3 = n3 * 59 + Arrays.hashCode(this.getData());
        return n3;
    }
}

