/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class BossBar
extends DefinedPacket {
    private UUID uuid;
    private int action;
    private BaseComponent title;
    private float health;
    private int color;
    private int division;
    private byte flags;

    public BossBar(UUID uUID, int n2) {
        this.uuid = uUID;
        this.action = n2;
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.uuid = BossBar.readUUID(byteBuf);
        this.action = BossBar.readVarInt(byteBuf);
        switch (this.action) {
            case 0: {
                this.title = BossBar.readBaseComponent(byteBuf, n2);
                this.health = byteBuf.readFloat();
                this.color = BossBar.readVarInt(byteBuf);
                this.division = BossBar.readVarInt(byteBuf);
                this.flags = byteBuf.readByte();
                break;
            }
            case 2: {
                this.health = byteBuf.readFloat();
                break;
            }
            case 3: {
                this.title = BossBar.readBaseComponent(byteBuf, n2);
                break;
            }
            case 4: {
                this.color = BossBar.readVarInt(byteBuf);
                this.division = BossBar.readVarInt(byteBuf);
                break;
            }
            case 5: {
                this.flags = byteBuf.readByte();
            }
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        BossBar.writeUUID(this.uuid, byteBuf);
        BossBar.writeVarInt(this.action, byteBuf);
        switch (this.action) {
            case 0: {
                BossBar.writeBaseComponent(this.title, byteBuf, n2);
                byteBuf.writeFloat(this.health);
                BossBar.writeVarInt(this.color, byteBuf);
                BossBar.writeVarInt(this.division, byteBuf);
                byteBuf.writeByte(this.flags);
                break;
            }
            case 2: {
                byteBuf.writeFloat(this.health);
                break;
            }
            case 3: {
                BossBar.writeBaseComponent(this.title, byteBuf, n2);
                break;
            }
            case 4: {
                BossBar.writeVarInt(this.color, byteBuf);
                BossBar.writeVarInt(this.division, byteBuf);
                break;
            }
            case 5: {
                byteBuf.writeByte(this.flags);
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public int getAction() {
        return this.action;
    }

    public BaseComponent getTitle() {
        return this.title;
    }

    public float getHealth() {
        return this.health;
    }

    public int getColor() {
        return this.color;
    }

    public int getDivision() {
        return this.division;
    }

    public byte getFlags() {
        return this.flags;
    }

    public void setUuid(UUID uUID) {
        this.uuid = uUID;
    }

    public void setAction(int n2) {
        this.action = n2;
    }

    public void setTitle(BaseComponent baseComponent) {
        this.title = baseComponent;
    }

    public void setHealth(float f2) {
        this.health = f2;
    }

    public void setColor(int n2) {
        this.color = n2;
    }

    public void setDivision(int n2) {
        this.division = n2;
    }

    public void setFlags(byte by) {
        this.flags = by;
    }

    @Override
    public String toString() {
        return "BossBar(uuid=" + this.getUuid() + ", action=" + this.getAction() + ", title=" + this.getTitle() + ", health=" + this.getHealth() + ", color=" + this.getColor() + ", division=" + this.getDivision() + ", flags=" + this.getFlags() + ")";
    }

    public BossBar() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BossBar)) {
            return false;
        }
        BossBar bossBar = (BossBar)object;
        if (!bossBar.canEqual(this)) {
            return false;
        }
        if (this.getAction() != bossBar.getAction()) {
            return false;
        }
        if (Float.compare(this.getHealth(), bossBar.getHealth()) != 0) {
            return false;
        }
        if (this.getColor() != bossBar.getColor()) {
            return false;
        }
        if (this.getDivision() != bossBar.getDivision()) {
            return false;
        }
        if (this.getFlags() != bossBar.getFlags()) {
            return false;
        }
        UUID uUID = this.getUuid();
        UUID uUID2 = bossBar.getUuid();
        if (uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2)) {
            return false;
        }
        BaseComponent baseComponent = this.getTitle();
        BaseComponent baseComponent2 = bossBar.getTitle();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof BossBar;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getAction();
        n3 = n3 * 59 + Float.floatToIntBits(this.getHealth());
        n3 = n3 * 59 + this.getColor();
        n3 = n3 * 59 + this.getDivision();
        n3 = n3 * 59 + this.getFlags();
        UUID uUID = this.getUuid();
        n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
        BaseComponent baseComponent = this.getTitle();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }
}

