/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api;

import io.github.waterfallmc.waterfall.utils.UUIDUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.Favicon;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;

public class ServerPing {
    private Protocol version;
    private Players players;
    private BaseComponent description;
    private Favicon favicon;
    private final ModInfo modinfo = new ModInfo();

    @Deprecated
    public ServerPing(Protocol protocol, Players players, String string, String string2) {
        this(protocol, players, TextComponent.fromLegacy(string), string2 == null ? null : Favicon.create(string2));
    }

    @Deprecated
    public ServerPing(Protocol protocol, Players players, String string, Favicon favicon) {
        this(protocol, players, TextComponent.fromLegacy(string), favicon);
    }

    @Deprecated
    public String getFavicon() {
        return this.getFaviconObject() == null ? null : this.getFaviconObject().getEncoded();
    }

    public Favicon getFaviconObject() {
        return this.favicon;
    }

    @Deprecated
    public void setFavicon(String string) {
        this.setFavicon(string == null ? null : Favicon.create(string));
    }

    public void setFavicon(Favicon favicon) {
        this.favicon = favicon;
    }

    @Deprecated
    public void setDescription(String string) {
        this.description = TextComponent.fromLegacy(string);
    }

    @Deprecated
    public String getDescription() {
        return BaseComponent.toLegacyText(this.description);
    }

    public void setDescriptionComponent(BaseComponent baseComponent) {
        this.description = baseComponent;
    }

    public BaseComponent getDescriptionComponent() {
        return this.description;
    }

    public Protocol getVersion() {
        return this.version;
    }

    public Players getPlayers() {
        return this.players;
    }

    public ModInfo getModinfo() {
        return this.modinfo;
    }

    public void setVersion(Protocol protocol) {
        this.version = protocol;
    }

    public void setPlayers(Players players) {
        this.players = players;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerPing)) {
            return false;
        }
        ServerPing serverPing = (ServerPing)object;
        if (!serverPing.canEqual(this)) {
            return false;
        }
        Protocol protocol = this.getVersion();
        Protocol protocol2 = serverPing.getVersion();
        if (protocol == null ? protocol2 != null : !((Object)protocol).equals(protocol2)) {
            return false;
        }
        Players players = this.getPlayers();
        Players players2 = serverPing.getPlayers();
        if (players == null ? players2 != null : !((Object)players).equals(players2)) {
            return false;
        }
        String string = this.getDescription();
        String string2 = serverPing.getDescription();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getFavicon();
        String string4 = serverPing.getFavicon();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        ModInfo modInfo = this.getModinfo();
        ModInfo modInfo2 = serverPing.getModinfo();
        return !(modInfo == null ? modInfo2 != null : !((Object)modInfo).equals(modInfo2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ServerPing;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        Protocol protocol = this.getVersion();
        n3 = n3 * 59 + (protocol == null ? 43 : ((Object)protocol).hashCode());
        Players players = this.getPlayers();
        n3 = n3 * 59 + (players == null ? 43 : ((Object)players).hashCode());
        String string = this.getDescription();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getFavicon();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        ModInfo modInfo = this.getModinfo();
        n3 = n3 * 59 + (modInfo == null ? 43 : ((Object)modInfo).hashCode());
        return n3;
    }

    public String toString() {
        return "ServerPing(version=" + this.getVersion() + ", players=" + this.getPlayers() + ", description=" + this.getDescription() + ", modinfo=" + this.getModinfo() + ")";
    }

    public ServerPing() {
    }

    public ServerPing(Protocol protocol, Players players, BaseComponent baseComponent, Favicon favicon) {
        this.version = protocol;
        this.players = players;
        this.description = baseComponent;
        this.favicon = favicon;
    }

    public static class Protocol {
        private String name;
        private int protocol;

        public String getName() {
            return this.name;
        }

        public int getProtocol() {
            return this.protocol;
        }

        public void setName(String string) {
            this.name = string;
        }

        public void setProtocol(int n2) {
            this.protocol = n2;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof Protocol)) {
                return false;
            }
            Protocol protocol = (Protocol)object;
            if (!protocol.canEqual(this)) {
                return false;
            }
            if (this.getProtocol() != protocol.getProtocol()) {
                return false;
            }
            String string = this.getName();
            String string2 = protocol.getName();
            return !(string == null ? string2 != null : !string.equals(string2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof Protocol;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            n3 = n3 * 59 + this.getProtocol();
            String string = this.getName();
            n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
            return n3;
        }

        public String toString() {
            return "ServerPing.Protocol(name=" + this.getName() + ", protocol=" + this.getProtocol() + ")";
        }

        public Protocol(String string, int n2) {
            this.name = string;
            this.protocol = n2;
        }
    }

    public static class Players {
        private int max;
        private int online;
        private PlayerInfo[] sample;

        public int getMax() {
            return this.max;
        }

        public int getOnline() {
            return this.online;
        }

        public PlayerInfo[] getSample() {
            return this.sample;
        }

        public void setMax(int n2) {
            this.max = n2;
        }

        public void setOnline(int n2) {
            this.online = n2;
        }

        public void setSample(PlayerInfo[] playerInfoArray) {
            this.sample = playerInfoArray;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof Players)) {
                return false;
            }
            Players players = (Players)object;
            if (!players.canEqual(this)) {
                return false;
            }
            if (this.getMax() != players.getMax()) {
                return false;
            }
            if (this.getOnline() != players.getOnline()) {
                return false;
            }
            return Arrays.deepEquals(this.getSample(), players.getSample());
        }

        protected boolean canEqual(Object object) {
            return object instanceof Players;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            n3 = n3 * 59 + this.getMax();
            n3 = n3 * 59 + this.getOnline();
            n3 = n3 * 59 + Arrays.deepHashCode(this.getSample());
            return n3;
        }

        public String toString() {
            return "ServerPing.Players(max=" + this.getMax() + ", online=" + this.getOnline() + ", sample=" + Arrays.deepToString(this.getSample()) + ")";
        }

        public Players(int n2, int n3, PlayerInfo[] playerInfoArray) {
            this.max = n2;
            this.online = n3;
            this.sample = playerInfoArray;
        }
    }

    public static class ModInfo {
        private String type = "FML";
        private List<ModItem> modList = new ArrayList<ModItem>();

        public String getType() {
            return this.type;
        }

        public List<ModItem> getModList() {
            return this.modList;
        }

        public void setType(String string) {
            this.type = string;
        }

        public void setModList(List<ModItem> list) {
            this.modList = list;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ModInfo)) {
                return false;
            }
            ModInfo modInfo = (ModInfo)object;
            if (!modInfo.canEqual(this)) {
                return false;
            }
            String string = this.getType();
            String string2 = modInfo.getType();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            List<ModItem> list = this.getModList();
            List<ModItem> list2 = modInfo.getModList();
            return !(list == null ? list2 != null : !((Object)list).equals(list2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof ModInfo;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            String string = this.getType();
            n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
            List<ModItem> list = this.getModList();
            n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
            return n3;
        }

        public String toString() {
            return "ServerPing.ModInfo(type=" + this.getType() + ", modList=" + this.getModList() + ")";
        }
    }

    public static class ModItem {
        private String modid;
        private String version;

        public String getModid() {
            return this.modid;
        }

        public String getVersion() {
            return this.version;
        }

        public void setModid(String string) {
            this.modid = string;
        }

        public void setVersion(String string) {
            this.version = string;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ModItem)) {
                return false;
            }
            ModItem modItem = (ModItem)object;
            if (!modItem.canEqual(this)) {
                return false;
            }
            String string = this.getModid();
            String string2 = modItem.getModid();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            String string3 = this.getVersion();
            String string4 = modItem.getVersion();
            return !(string3 == null ? string4 != null : !string3.equals(string4));
        }

        protected boolean canEqual(Object object) {
            return object instanceof ModItem;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            String string = this.getModid();
            n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
            String string2 = this.getVersion();
            n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
            return n3;
        }

        public String toString() {
            return "ServerPing.ModItem(modid=" + this.getModid() + ", version=" + this.getVersion() + ")";
        }

        public ModItem(String string, String string2) {
            this.modid = string;
            this.version = string2;
        }
    }

    public static class PlayerInfo {
        private String name;
        private UUID uniqueId;
        private static final UUID md5UUID = Util.getUUID("af74a02d19cb445bb07f6866a861f783");

        public PlayerInfo(String string, String string2) {
            this.setName(string);
            this.setId(string2);
        }

        public void setId(String string) {
            try {
                this.uniqueId = Util.getUUID(string);
            }
            catch (Exception exception) {
                this.uniqueId = md5UUID;
            }
        }

        public String getId() {
            return UUIDUtils.undash(this.uniqueId.toString());
        }

        public String getName() {
            return this.name;
        }

        public UUID getUniqueId() {
            return this.uniqueId;
        }

        public void setName(String string) {
            this.name = string;
        }

        public void setUniqueId(UUID uUID) {
            this.uniqueId = uUID;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof PlayerInfo)) {
                return false;
            }
            PlayerInfo playerInfo = (PlayerInfo)object;
            if (!playerInfo.canEqual(this)) {
                return false;
            }
            String string = this.getName();
            String string2 = playerInfo.getName();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            UUID uUID = this.getUniqueId();
            UUID uUID2 = playerInfo.getUniqueId();
            return !(uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof PlayerInfo;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            String string = this.getName();
            n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
            UUID uUID = this.getUniqueId();
            n3 = n3 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
            return n3;
        }

        public String toString() {
            return "ServerPing.PlayerInfo(name=" + this.getName() + ", uniqueId=" + this.getUniqueId() + ")";
        }

        public PlayerInfo(String string, UUID uUID) {
            this.name = string;
            this.uniqueId = uUID;
        }
    }
}

