/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Title
extends DefinedPacket {
    private Action action;
    private BaseComponent text;
    private int fadeIn;
    private int stay;
    private int fadeOut;

    public Title(Action action) {
        this.action = action;
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 755) {
            this.text = Title.readBaseComponent(byteBuf, n2);
            return;
        }
        int n3 = Title.readVarInt(byteBuf);
        if (n2 <= 210 && n3 >= 2) {
            ++n3;
        }
        this.action = Action.values()[n3];
        switch (this.action) {
            case TITLE: 
            case SUBTITLE: 
            case ACTIONBAR: {
                this.text = Title.readBaseComponent(byteBuf, n2);
                break;
            }
            case TIMES: {
                this.fadeIn = byteBuf.readInt();
                this.stay = byteBuf.readInt();
                this.fadeOut = byteBuf.readInt();
            }
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 755) {
            Title.writeBaseComponent(this.text, byteBuf, n2);
            return;
        }
        int n3 = this.action.ordinal();
        if (n2 <= 210 && n3 >= 2) {
            --n3;
        }
        Title.writeVarInt(n3, byteBuf);
        switch (this.action) {
            case TITLE: 
            case SUBTITLE: 
            case ACTIONBAR: {
                Title.writeBaseComponent(this.text, byteBuf, n2);
                break;
            }
            case TIMES: {
                byteBuf.writeInt(this.fadeIn);
                byteBuf.writeInt(this.stay);
                byteBuf.writeInt(this.fadeOut);
            }
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public Action getAction() {
        return this.action;
    }

    public BaseComponent getText() {
        return this.text;
    }

    public int getFadeIn() {
        return this.fadeIn;
    }

    public int getStay() {
        return this.stay;
    }

    public int getFadeOut() {
        return this.fadeOut;
    }

    public void setAction(Action action) {
        this.action = action;
    }

    public void setText(BaseComponent baseComponent) {
        this.text = baseComponent;
    }

    public void setFadeIn(int n2) {
        this.fadeIn = n2;
    }

    public void setStay(int n2) {
        this.stay = n2;
    }

    public void setFadeOut(int n2) {
        this.fadeOut = n2;
    }

    @Override
    public String toString() {
        return "Title(action=" + (Object)((Object)this.getAction()) + ", text=" + this.getText() + ", fadeIn=" + this.getFadeIn() + ", stay=" + this.getStay() + ", fadeOut=" + this.getFadeOut() + ")";
    }

    public Title() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Title)) {
            return false;
        }
        Title title = (Title)object;
        if (!title.canEqual(this)) {
            return false;
        }
        if (this.getFadeIn() != title.getFadeIn()) {
            return false;
        }
        if (this.getStay() != title.getStay()) {
            return false;
        }
        if (this.getFadeOut() != title.getFadeOut()) {
            return false;
        }
        Action action = this.getAction();
        Action action2 = title.getAction();
        if (action == null ? action2 != null : !((Object)((Object)action)).equals((Object)action2)) {
            return false;
        }
        BaseComponent baseComponent = this.getText();
        BaseComponent baseComponent2 = title.getText();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Title;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getFadeIn();
        n3 = n3 * 59 + this.getStay();
        n3 = n3 * 59 + this.getFadeOut();
        Action action = this.getAction();
        n3 = n3 * 59 + (action == null ? 43 : ((Object)((Object)action)).hashCode());
        BaseComponent baseComponent = this.getText();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }

    public static enum Action {
        TITLE,
        SUBTITLE,
        ACTIONBAR,
        TIMES,
        CLEAR,
        RESET;

    }
}

