/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api;

import java.util.Collection;
import java.util.Map;
import net.md_5.bungee.api.Favicon;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;

@Deprecated
public interface ProxyConfig {
    public int getTimeout();

    public String getUuid();

    public Collection<ListenerInfo> getListeners();

    @Deprecated
    public Map<String, ServerInfo> getServers();

    public Map<String, ServerInfo> getServersCopy();

    public ServerInfo getServerInfo(String var1);

    public ServerInfo addServer(ServerInfo var1);

    public boolean addServers(Collection<ServerInfo> var1);

    public ServerInfo removeServerNamed(String var1);

    public ServerInfo removeServer(ServerInfo var1);

    public boolean removeServersNamed(Collection<String> var1);

    public boolean removeServers(Collection<ServerInfo> var1);

    public boolean isOnlineMode();

    public boolean isLogCommands();

    public int getRemotePingCache();

    public int getPlayerLimit();

    public Collection<String> getDisabledCommands();

    public int getServerConnectTimeout();

    public int getRemotePingTimeout();

    @Deprecated
    public int getThrottle();

    @Deprecated
    public boolean isIpForward();

    @Deprecated
    public String getFavicon();

    public Favicon getFaviconObject();

    public boolean isLogInitialHandlerConnections();

    public String getGameVersion();

    public boolean isUseNettyDnsResolver();

    public int getTabThrottle();

    public boolean isDisableModernTabLimiter();

    public boolean isDisableEntityMetadataRewrite();

    public boolean isDisableTabListRewrite();
}

