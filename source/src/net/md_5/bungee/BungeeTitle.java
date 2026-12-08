/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.Title;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.packet.ClearTitles;
import net.md_5.bungee.protocol.packet.Subtitle;
import net.md_5.bungee.protocol.packet.Title;
import net.md_5.bungee.protocol.packet.TitleTimes;

public class BungeeTitle
implements Title {
    private TitlePacketHolder<net.md_5.bungee.protocol.packet.Title> title;
    private TitlePacketHolder<Subtitle> subtitle;
    private TitlePacketHolder<TitleTimes> times;
    private TitlePacketHolder<ClearTitles> clear;
    private TitlePacketHolder<ClearTitles> reset;

    private static TitlePacketHolder<TitleTimes> createAnimationPacket() {
        TitlePacketHolder<TitleTimes> titlePacketHolder = new TitlePacketHolder<TitleTimes>(new net.md_5.bungee.protocol.packet.Title(Title.Action.TIMES), new TitleTimes());
        ((TitlePacketHolder)titlePacketHolder).oldPacket.setFadeIn(20);
        ((TitlePacketHolder)titlePacketHolder).oldPacket.setStay(60);
        ((TitlePacketHolder)titlePacketHolder).oldPacket.setFadeOut(20);
        ((TitleTimes)((TitlePacketHolder)titlePacketHolder).newPacket).setFadeIn(20);
        ((TitleTimes)((TitlePacketHolder)titlePacketHolder).newPacket).setStay(60);
        ((TitleTimes)((TitlePacketHolder)titlePacketHolder).newPacket).setFadeOut(20);
        return titlePacketHolder;
    }

    @Override
    public Title title(BaseComponent baseComponent) {
        if (this.title == null) {
            net.md_5.bungee.protocol.packet.Title title = new net.md_5.bungee.protocol.packet.Title(Title.Action.TITLE);
            this.title = new TitlePacketHolder<net.md_5.bungee.protocol.packet.Title>(title, title);
        }
        ((TitlePacketHolder)this.title).oldPacket.setText(baseComponent);
        return this;
    }

    @Override
    public Title title(BaseComponent ... baseComponentArray) {
        return this.title(TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public Title subTitle(BaseComponent baseComponent) {
        if (this.subtitle == null) {
            this.subtitle = new TitlePacketHolder<Subtitle>(new net.md_5.bungee.protocol.packet.Title(Title.Action.SUBTITLE), new Subtitle());
        }
        ((TitlePacketHolder)this.subtitle).oldPacket.setText(baseComponent);
        ((Subtitle)((TitlePacketHolder)this.subtitle).newPacket).setText(baseComponent);
        return this;
    }

    @Override
    public Title subTitle(BaseComponent ... baseComponentArray) {
        return this.subTitle(TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public Title fadeIn(int n2) {
        if (this.times == null) {
            this.times = BungeeTitle.createAnimationPacket();
        }
        ((TitlePacketHolder)this.times).oldPacket.setFadeIn(n2);
        ((TitleTimes)((TitlePacketHolder)this.times).newPacket).setFadeIn(n2);
        return this;
    }

    @Override
    public Title stay(int n2) {
        if (this.times == null) {
            this.times = BungeeTitle.createAnimationPacket();
        }
        ((TitlePacketHolder)this.times).oldPacket.setStay(n2);
        ((TitleTimes)((TitlePacketHolder)this.times).newPacket).setStay(n2);
        return this;
    }

    @Override
    public Title fadeOut(int n2) {
        if (this.times == null) {
            this.times = BungeeTitle.createAnimationPacket();
        }
        ((TitlePacketHolder)this.times).oldPacket.setFadeOut(n2);
        ((TitleTimes)((TitlePacketHolder)this.times).newPacket).setFadeOut(n2);
        return this;
    }

    @Override
    public Title clear() {
        if (this.clear == null) {
            this.clear = new TitlePacketHolder<ClearTitles>(new net.md_5.bungee.protocol.packet.Title(Title.Action.CLEAR), new ClearTitles());
        }
        this.title = null;
        return this;
    }

    @Override
    public Title reset() {
        if (this.reset == null) {
            this.reset = new TitlePacketHolder<ClearTitles>(new net.md_5.bungee.protocol.packet.Title(Title.Action.RESET), new ClearTitles(true));
        }
        this.title = null;
        this.subtitle = null;
        this.times = null;
        return this;
    }

    private static void sendPacket(ProxiedPlayer proxiedPlayer, TitlePacketHolder titlePacketHolder) {
        if (titlePacketHolder != null) {
            if (proxiedPlayer.getPendingConnection().getVersion() >= 755) {
                ((UserConnection)proxiedPlayer).sendPacketQueued(titlePacketHolder.newPacket);
            } else {
                proxiedPlayer.unsafe().sendPacket(titlePacketHolder.oldPacket);
            }
        }
    }

    @Override
    public Title send(ProxiedPlayer proxiedPlayer) {
        BungeeTitle.sendPacket(proxiedPlayer, this.clear);
        BungeeTitle.sendPacket(proxiedPlayer, this.reset);
        BungeeTitle.sendPacket(proxiedPlayer, this.times);
        BungeeTitle.sendPacket(proxiedPlayer, this.subtitle);
        BungeeTitle.sendPacket(proxiedPlayer, this.title);
        return this;
    }

    private static class TitlePacketHolder<T extends DefinedPacket> {
        private final net.md_5.bungee.protocol.packet.Title oldPacket;
        private final T newPacket;

        public TitlePacketHolder(net.md_5.bungee.protocol.packet.Title title, T t2) {
            this.oldPacket = title;
            this.newPacket = t2;
        }

        public net.md_5.bungee.protocol.packet.Title getOldPacket() {
            return this.oldPacket;
        }

        public T getNewPacket() {
            return this.newPacket;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof TitlePacketHolder)) {
                return false;
            }
            TitlePacketHolder titlePacketHolder = (TitlePacketHolder)object;
            if (!titlePacketHolder.canEqual(this)) {
                return false;
            }
            net.md_5.bungee.protocol.packet.Title title = this.getOldPacket();
            net.md_5.bungee.protocol.packet.Title title2 = titlePacketHolder.getOldPacket();
            if (title == null ? title2 != null : !((Object)title).equals(title2)) {
                return false;
            }
            T t2 = this.getNewPacket();
            T t3 = titlePacketHolder.getNewPacket();
            return !(t2 == null ? t3 != null : !t2.equals(t3));
        }

        protected boolean canEqual(Object object) {
            return object instanceof TitlePacketHolder;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            net.md_5.bungee.protocol.packet.Title title = this.getOldPacket();
            n3 = n3 * 59 + (title == null ? 43 : ((Object)title).hashCode());
            T t2 = this.getNewPacket();
            n3 = n3 * 59 + (t2 == null ? 43 : t2.hashCode());
            return n3;
        }

        public String toString() {
            return "BungeeTitle.TitlePacketHolder(oldPacket=" + this.getOldPacket() + ", newPacket=" + this.getNewPacket() + ")";
        }
    }
}

