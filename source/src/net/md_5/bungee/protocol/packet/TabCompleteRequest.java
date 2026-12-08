/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TabCompleteRequest
extends MultiVersionPacketV17 {
    private int transactionId;
    private String cursor;
    private boolean assumeCommand;
    private boolean hasPositon;
    private long position;

    public TabCompleteRequest(int n2, String string) {
        this.transactionId = n2;
        this.cursor = string;
    }

    public TabCompleteRequest(String string, boolean bl, boolean bl2, long l2) {
        this.cursor = string;
        this.assumeCommand = bl;
        this.hasPositon = bl2;
        this.position = l2;
    }

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.cursor = TabCompleteRequest.readString(byteBuf);
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 393) {
            this.transactionId = TabCompleteRequest.readVarInt(byteBuf);
        }
        this.cursor = TabCompleteRequest.readString(byteBuf, 32500);
        if (n2 < 393) {
            if (n2 >= 107) {
                this.assumeCommand = byteBuf.readBoolean();
            }
            if (this.hasPositon = byteBuf.readBoolean()) {
                this.position = byteBuf.readLong();
            }
        }
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        TabCompleteRequest.writeString(this.cursor, byteBuf);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 393) {
            TabCompleteRequest.writeVarInt(this.transactionId, byteBuf);
        }
        TabCompleteRequest.writeString(this.cursor, byteBuf);
        if (n2 < 393) {
            if (n2 >= 107) {
                byteBuf.writeBoolean(this.assumeCommand);
            }
            byteBuf.writeBoolean(this.hasPositon);
            if (this.hasPositon) {
                byteBuf.writeLong(this.position);
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getTransactionId() {
        return this.transactionId;
    }

    public String getCursor() {
        return this.cursor;
    }

    public boolean isAssumeCommand() {
        return this.assumeCommand;
    }

    public boolean isHasPositon() {
        return this.hasPositon;
    }

    public long getPosition() {
        return this.position;
    }

    public void setTransactionId(int n2) {
        this.transactionId = n2;
    }

    public void setCursor(String string) {
        this.cursor = string;
    }

    public void setAssumeCommand(boolean bl) {
        this.assumeCommand = bl;
    }

    public void setHasPositon(boolean bl) {
        this.hasPositon = bl;
    }

    public void setPosition(long l2) {
        this.position = l2;
    }

    @Override
    public String toString() {
        return "TabCompleteRequest(transactionId=" + this.getTransactionId() + ", cursor=" + this.getCursor() + ", assumeCommand=" + this.isAssumeCommand() + ", hasPositon=" + this.isHasPositon() + ", position=" + this.getPosition() + ")";
    }

    public TabCompleteRequest() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TabCompleteRequest)) {
            return false;
        }
        TabCompleteRequest tabCompleteRequest = (TabCompleteRequest)object;
        if (!tabCompleteRequest.canEqual(this)) {
            return false;
        }
        if (this.getTransactionId() != tabCompleteRequest.getTransactionId()) {
            return false;
        }
        if (this.isAssumeCommand() != tabCompleteRequest.isAssumeCommand()) {
            return false;
        }
        if (this.isHasPositon() != tabCompleteRequest.isHasPositon()) {
            return false;
        }
        if (this.getPosition() != tabCompleteRequest.getPosition()) {
            return false;
        }
        String string = this.getCursor();
        String string2 = tabCompleteRequest.getCursor();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof TabCompleteRequest;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getTransactionId();
        n3 = n3 * 59 + (this.isAssumeCommand() ? 79 : 97);
        n3 = n3 * 59 + (this.isHasPositon() ? 79 : 97);
        long l2 = this.getPosition();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        String string = this.getCursor();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }
}

