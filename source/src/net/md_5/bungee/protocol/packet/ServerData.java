/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ServerData
extends DefinedPacket {
    private BaseComponent motd;
    private Object icon;
    private boolean preview;
    private boolean enforceSecure;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 762 || byteBuf.readBoolean()) {
            this.motd = ServerData.readBaseComponent(byteBuf, n2);
        }
        if (byteBuf.readBoolean()) {
            this.icon = n2 >= 762 ? (Object)ServerData.readArray(byteBuf) : ServerData.readString(byteBuf);
        }
        if (n2 < 761) {
            this.preview = byteBuf.readBoolean();
        }
        if (n2 >= 760 && n2 < 766) {
            this.enforceSecure = byteBuf.readBoolean();
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (this.motd != null) {
            if (n2 >= 762) {
                byteBuf.writeBoolean(true);
            }
            ServerData.writeBaseComponent(this.motd, byteBuf, n2);
        } else {
            if (n2 >= 762) {
                throw new IllegalArgumentException("MOTD required for this version");
            }
            byteBuf.writeBoolean(false);
        }
        if (this.icon != null) {
            byteBuf.writeBoolean(true);
            if (n2 >= 762) {
                ServerData.writeArray((byte[])this.icon, byteBuf);
            } else {
                ServerData.writeString((String)this.icon, byteBuf);
            }
        } else {
            byteBuf.writeBoolean(false);
        }
        if (n2 < 761) {
            byteBuf.writeBoolean(this.preview);
        }
        if (n2 >= 760 && n2 < 766) {
            byteBuf.writeBoolean(this.enforceSecure);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public BaseComponent getMotd() {
        return this.motd;
    }

    public Object getIcon() {
        return this.icon;
    }

    public boolean isPreview() {
        return this.preview;
    }

    public boolean isEnforceSecure() {
        return this.enforceSecure;
    }

    public void setMotd(BaseComponent baseComponent) {
        this.motd = baseComponent;
    }

    public void setIcon(Object object) {
        this.icon = object;
    }

    public void setPreview(boolean bl) {
        this.preview = bl;
    }

    public void setEnforceSecure(boolean bl) {
        this.enforceSecure = bl;
    }

    @Override
    public String toString() {
        return "ServerData(motd=" + this.getMotd() + ", icon=" + this.getIcon() + ", preview=" + this.isPreview() + ", enforceSecure=" + this.isEnforceSecure() + ")";
    }

    public ServerData() {
    }

    public ServerData(BaseComponent baseComponent, Object object, boolean bl, boolean bl2) {
        this.motd = baseComponent;
        this.icon = object;
        this.preview = bl;
        this.enforceSecure = bl2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerData)) {
            return false;
        }
        ServerData serverData = (ServerData)object;
        if (!serverData.canEqual(this)) {
            return false;
        }
        if (this.isPreview() != serverData.isPreview()) {
            return false;
        }
        if (this.isEnforceSecure() != serverData.isEnforceSecure()) {
            return false;
        }
        BaseComponent baseComponent = this.getMotd();
        BaseComponent baseComponent2 = serverData.getMotd();
        if (baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2)) {
            return false;
        }
        Object object2 = this.getIcon();
        Object object3 = serverData.getIcon();
        return !(object2 == null ? object3 != null : !object2.equals(object3));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerData;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isPreview() ? 79 : 97);
        n3 = n3 * 59 + (this.isEnforceSecure() ? 79 : 97);
        BaseComponent baseComponent = this.getMotd();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        Object object = this.getIcon();
        n3 = n3 * 59 + (object == null ? 43 : object.hashCode());
        return n3;
    }
}

