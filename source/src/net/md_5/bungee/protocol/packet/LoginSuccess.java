/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.UUID;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Property;
import net.md_5.bungee.protocol.ProtocolConstants;

public class LoginSuccess
extends DefinedPacket {
    private UUID uuid;
    private String username;
    private Property[] properties;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.uuid = n2 <= 4 ? LoginSuccess.readUndashedUUID(byteBuf) : (n2 >= 735 ? LoginSuccess.readUUID(byteBuf) : UUID.fromString(LoginSuccess.readString(byteBuf)));
        this.username = LoginSuccess.readString(byteBuf);
        if (n2 >= 759) {
            this.properties = LoginSuccess.readProperties(byteBuf);
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 <= 4) {
            LoginSuccess.writeUndashedUUID(this.uuid.toString(), byteBuf);
        } else if (n2 >= 735) {
            LoginSuccess.writeUUID(this.uuid, byteBuf);
        } else {
            LoginSuccess.writeString(this.uuid.toString(), byteBuf);
        }
        LoginSuccess.writeString(this.username, byteBuf);
        if (n2 >= 759) {
            LoginSuccess.writeProperties(this.properties, byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    private static UUID readUndashedUUID(ByteBuf byteBuf) {
        return UUID.fromString(new StringBuilder(LoginSuccess.readString(byteBuf)).insert(20, '-').insert(16, '-').insert(12, '-').insert(8, '-').toString());
    }

    private static void writeUndashedUUID(String string, ByteBuf byteBuf) {
        LoginSuccess.writeString(new StringBuilder(32).append(string, 0, 8).append(string, 9, 13).append(string, 14, 18).append(string, 19, 23).append(string, 24, 36).toString(), byteBuf);
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getUsername() {
        return this.username;
    }

    public Property[] getProperties() {
        return this.properties;
    }

    public void setUuid(UUID uUID) {
        this.uuid = uUID;
    }

    public void setUsername(String string) {
        this.username = string;
    }

    public void setProperties(Property[] propertyArray) {
        this.properties = propertyArray;
    }

    @Override
    public String toString() {
        return "LoginSuccess(uuid=" + this.getUuid() + ", username=" + this.getUsername() + ", properties=" + Arrays.deepToString(this.getProperties()) + ")";
    }

    public LoginSuccess() {
    }

    public LoginSuccess(UUID uUID, String string, Property[] propertyArray) {
        this.uuid = uUID;
        this.username = string;
        this.properties = propertyArray;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginSuccess)) {
            return false;
        }
        LoginSuccess loginSuccess = (LoginSuccess)object;
        if (!loginSuccess.canEqual(this)) {
            return false;
        }
        UUID uUID = this.getUuid();
        UUID uUID2 = loginSuccess.getUuid();
        if (uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2)) {
            return false;
        }
        String string = this.getUsername();
        String string2 = loginSuccess.getUsername();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        return Arrays.deepEquals(this.getProperties(), loginSuccess.getProperties());
    }

    protected boolean canEqual(Object object) {
        return object instanceof LoginSuccess;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        UUID uUID = this.getUuid();
        n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
        String string = this.getUsername();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.deepHashCode(this.getProperties());
        return n3;
    }
}

