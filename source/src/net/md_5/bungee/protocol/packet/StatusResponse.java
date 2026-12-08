/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class StatusResponse
extends DefinedPacket {
    private String response;

    @Override
    public void read(ByteBuf byteBuf) {
        this.response = StatusResponse.readString(byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf) {
        StatusResponse.writeString(this.response, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String string) {
        this.response = string;
    }

    @Override
    public String toString() {
        return "StatusResponse(response=" + this.getResponse() + ")";
    }

    public StatusResponse() {
    }

    public StatusResponse(String string) {
        this.response = string;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof StatusResponse)) {
            return false;
        }
        StatusResponse statusResponse = (StatusResponse)object;
        if (!statusResponse.canEqual(this)) {
            return false;
        }
        String string = this.getResponse();
        String string2 = statusResponse.getResponse();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof StatusResponse;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getResponse();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

