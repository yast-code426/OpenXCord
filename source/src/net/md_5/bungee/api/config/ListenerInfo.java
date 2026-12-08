/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.config;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.List;
import java.util.Map;

public class ListenerInfo {
    private final SocketAddress socketAddress;
    private final String motd;
    private final int maxPlayers;
    private final int tabListSize;
    private final List<String> serverPriority;
    private final boolean forceDefault;
    private final Map<String, String> forcedHosts;
    private final String tabListType;
    private final boolean setLocalAddress;
    private final boolean pingPassthrough;
    private final int queryPort;
    private final boolean queryEnabled;
    private final boolean proxyProtocol;

    @Deprecated
    public ListenerInfo(InetSocketAddress inetSocketAddress, String string, int n2, int n3, List<String> list, boolean bl, Map<String, String> map, String string2, boolean bl2, boolean bl3, int n4, boolean bl4) {
        this(inetSocketAddress, string, n2, n3, list, bl, map, string2, bl2, bl3, n4, bl4, false);
    }

    @Deprecated
    public String getDefaultServer() {
        return this.serverPriority.get(0);
    }

    @Deprecated
    public String getFallbackServer() {
        return this.serverPriority.size() > 1 ? this.serverPriority.get(1) : this.getDefaultServer();
    }

    @Deprecated
    public InetSocketAddress getHost() {
        return (InetSocketAddress)this.socketAddress;
    }

    public SocketAddress getSocketAddress() {
        return this.socketAddress;
    }

    public String getMotd() {
        return this.motd;
    }

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public int getTabListSize() {
        return this.tabListSize;
    }

    public List<String> getServerPriority() {
        return this.serverPriority;
    }

    public boolean isForceDefault() {
        return this.forceDefault;
    }

    public Map<String, String> getForcedHosts() {
        return this.forcedHosts;
    }

    public String getTabListType() {
        return this.tabListType;
    }

    public boolean isSetLocalAddress() {
        return this.setLocalAddress;
    }

    public boolean isPingPassthrough() {
        return this.pingPassthrough;
    }

    public int getQueryPort() {
        return this.queryPort;
    }

    public boolean isQueryEnabled() {
        return this.queryEnabled;
    }

    public boolean isProxyProtocol() {
        return this.proxyProtocol;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ListenerInfo)) {
            return false;
        }
        ListenerInfo listenerInfo = (ListenerInfo)object;
        if (!listenerInfo.canEqual(this)) {
            return false;
        }
        if (this.getMaxPlayers() != listenerInfo.getMaxPlayers()) {
            return false;
        }
        if (this.getTabListSize() != listenerInfo.getTabListSize()) {
            return false;
        }
        if (this.isForceDefault() != listenerInfo.isForceDefault()) {
            return false;
        }
        if (this.isSetLocalAddress() != listenerInfo.isSetLocalAddress()) {
            return false;
        }
        if (this.isPingPassthrough() != listenerInfo.isPingPassthrough()) {
            return false;
        }
        if (this.getQueryPort() != listenerInfo.getQueryPort()) {
            return false;
        }
        if (this.isQueryEnabled() != listenerInfo.isQueryEnabled()) {
            return false;
        }
        if (this.isProxyProtocol() != listenerInfo.isProxyProtocol()) {
            return false;
        }
        SocketAddress socketAddress = this.getSocketAddress();
        SocketAddress socketAddress2 = listenerInfo.getSocketAddress();
        if (socketAddress == null ? socketAddress2 != null : !socketAddress.equals(socketAddress2)) {
            return false;
        }
        String string = this.getMotd();
        String string2 = listenerInfo.getMotd();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        List<String> list = this.getServerPriority();
        List<String> list2 = listenerInfo.getServerPriority();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        Map<String, String> map = this.getForcedHosts();
        Map<String, String> map2 = listenerInfo.getForcedHosts();
        if (map == null ? map2 != null : !((Object)map).equals(map2)) {
            return false;
        }
        String string3 = this.getTabListType();
        String string4 = listenerInfo.getTabListType();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ListenerInfo;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getMaxPlayers();
        n3 = n3 * 59 + this.getTabListSize();
        n3 = n3 * 59 + (this.isForceDefault() ? 79 : 97);
        n3 = n3 * 59 + (this.isSetLocalAddress() ? 79 : 97);
        n3 = n3 * 59 + (this.isPingPassthrough() ? 79 : 97);
        n3 = n3 * 59 + this.getQueryPort();
        n3 = n3 * 59 + (this.isQueryEnabled() ? 79 : 97);
        n3 = n3 * 59 + (this.isProxyProtocol() ? 79 : 97);
        SocketAddress socketAddress = this.getSocketAddress();
        n3 = n3 * 59 + (socketAddress == null ? 43 : socketAddress.hashCode());
        String string = this.getMotd();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        List<String> list = this.getServerPriority();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        Map<String, String> map = this.getForcedHosts();
        n3 = n3 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        String string2 = this.getTabListType();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n3;
    }

    public String toString() {
        return "ListenerInfo(socketAddress=" + this.getSocketAddress() + ", motd=" + this.getMotd() + ", maxPlayers=" + this.getMaxPlayers() + ", tabListSize=" + this.getTabListSize() + ", serverPriority=" + this.getServerPriority() + ", forceDefault=" + this.isForceDefault() + ", forcedHosts=" + this.getForcedHosts() + ", tabListType=" + this.getTabListType() + ", setLocalAddress=" + this.isSetLocalAddress() + ", pingPassthrough=" + this.isPingPassthrough() + ", queryPort=" + this.getQueryPort() + ", queryEnabled=" + this.isQueryEnabled() + ", proxyProtocol=" + this.isProxyProtocol() + ")";
    }

    public ListenerInfo(SocketAddress socketAddress, String string, int n2, int n3, List<String> list, boolean bl, Map<String, String> map, String string2, boolean bl2, boolean bl3, int n4, boolean bl4, boolean bl5) {
        this.socketAddress = socketAddress;
        this.motd = string;
        this.maxPlayers = n2;
        this.tabListSize = n3;
        this.serverPriority = list;
        this.forceDefault = bl;
        this.forcedHosts = map;
        this.tabListType = string2;
        this.setLocalAddress = bl2;
        this.pingPassthrough = bl3;
        this.queryPort = n4;
        this.queryEnabled = bl4;
        this.proxyProtocol = bl5;
    }
}

