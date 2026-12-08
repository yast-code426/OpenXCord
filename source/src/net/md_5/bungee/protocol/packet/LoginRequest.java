/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.PlayerPublicKey;
import net.md_5.bungee.protocol.ProtocolConstants;

public class LoginRequest
extends DefinedPacket {
    private String data;
    private PlayerPublicKey publicKey;
    private UUID uuid;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.data = aA.a(LoginRequest.readString(byteBuf, 16));
        if (n2 >= 759 && n2 < 761) {
            this.publicKey = LoginRequest.readPublicKey(byteBuf);
        }
        if (n2 >= 760 && (n2 >= 764 || byteBuf.readBoolean())) {
            this.uuid = LoginRequest.readUUID(byteBuf);
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        LoginRequest.writeString(this.data, byteBuf);
        if (n2 >= 759 && n2 < 761) {
            LoginRequest.writePublicKey(this.publicKey, byteBuf);
        }
        if (n2 >= 760) {
            if (n2 >= 764) {
                LoginRequest.writeUUID(this.uuid, byteBuf);
            } else if (this.uuid != null) {
                byteBuf.writeBoolean(true);
                LoginRequest.writeUUID(this.uuid, byteBuf);
            } else {
                byteBuf.writeBoolean(false);
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    @Override
    public int expectedMaxLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 759) {
            return 15000;
        }
        return 49;
    }

    public String getData() {
        return this.data;
    }

    public PlayerPublicKey getPublicKey() {
        return this.publicKey;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public void setData(String string) {
        this.data = string;
    }

    public void setPublicKey(PlayerPublicKey playerPublicKey) {
        this.publicKey = playerPublicKey;
    }

    public void setUuid(UUID uUID) {
        this.uuid = uUID;
    }

    @Override
    public String toString() {
        return "LoginRequest(data=" + this.getData() + ", publicKey=" + this.getPublicKey() + ", uuid=" + this.getUuid() + ")";
    }

    public LoginRequest() {
    }

    public LoginRequest(String string, PlayerPublicKey playerPublicKey, UUID uUID) {
        this.data = string;
        this.publicKey = playerPublicKey;
        this.uuid = uUID;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginRequest)) {
            return false;
        }
        LoginRequest loginRequest = (LoginRequest)object;
        if (!loginRequest.canEqual(this)) {
            return false;
        }
        String string = this.getData();
        String string2 = loginRequest.getData();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        PlayerPublicKey playerPublicKey = this.getPublicKey();
        PlayerPublicKey playerPublicKey2 = loginRequest.getPublicKey();
        if (playerPublicKey == null ? playerPublicKey2 != null : !((Object)playerPublicKey).equals(playerPublicKey2)) {
            return false;
        }
        UUID uUID = this.getUuid();
        UUID uUID2 = loginRequest.getUuid();
        return !(uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof LoginRequest;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getData();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        PlayerPublicKey playerPublicKey = this.getPublicKey();
        n3 = n3 * 59 + (playerPublicKey == null ? 43 : ((Object)playerPublicKey).hashCode());
        UUID uUID = this.getUuid();
        n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
        return n3;
    }
}

