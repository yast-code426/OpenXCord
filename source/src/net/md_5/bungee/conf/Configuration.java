/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.conf;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import gnu.trove.map.TMap;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import javax.imageio.ImageIO;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.Favicon;
import net.md_5.bungee.api.ProxyConfig;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ConfigurationAdapter;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.util.CaseInsensitiveMap;
import net.md_5.bungee.util.CaseInsensitiveSet;

public abstract class Configuration
implements ProxyConfig {
    private int timeout = 30000;
    private String uuid = UUID.randomUUID().toString();
    private Collection<ListenerInfo> listeners;
    private final Object serversLock = new Object();
    private TMap<String, ServerInfo> servers;
    private boolean onlineMode = true;
    private boolean enforceSecureProfile;
    private boolean logCommands;
    private boolean logPings = true;
    private int remotePingCache = -1;
    private int playerLimit = -1;
    private Collection<String> disabledCommands;
    private int serverConnectTimeout = 5000;
    private int remotePingTimeout = 5000;
    private int throttle = 4000;
    private int throttleLimit = 3;
    private boolean ipForward;
    private Favicon favicon;
    private Favicon compressedFavicon;
    private int compressionThreshold = 256;
    private boolean preventProxyConnections;
    private boolean forgeSupport = false;
    private boolean rejectTransfers;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void load() {
        Object object = this.serversLock;
        synchronized (object) {
            Iterator<ListenerInfo> iterator;
            Object object2;
            ConfigurationAdapter configurationAdapter = ProxyServer.getInstance().getConfigurationAdapter();
            configurationAdapter.load();
            File file = new File("server-icon.png");
            if (file.exists()) {
                try {
                    object2 = ImageIO.read(file);
                    this.favicon = Favicon.create((BufferedImage)object2);
                    try {
                        iterator = new s().a((BufferedImage)object2);
                        this.compressedFavicon = Favicon.create((BufferedImage)((Object)iterator));
                        long l2 = this.compressedFavicon.getEncoded().length();
                        long l3 = this.favicon.getEncoded().length();
                        double d2 = 100.0 - (double)l2 / (double)l3 * 100.0;
                        ProxyServer.getInstance().getLogger().info(String.format("[XCord] Compressed server-icon.png by %.02f%%", d2));
                    }
                    catch (Exception exception) {
                        ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not compress server icon :(", exception);
                        this.compressedFavicon = this.favicon;
                    }
                }
                catch (IOException | IllegalArgumentException exception) {
                    ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not load server icon", exception);
                }
            }
            this.listeners = configurationAdapter.getListeners();
            this.timeout = configurationAdapter.getInt("timeout", this.timeout);
            this.uuid = configurationAdapter.getString("stats", this.uuid);
            this.onlineMode = configurationAdapter.getBoolean("online_mode", this.onlineMode);
            this.enforceSecureProfile = configurationAdapter.getBoolean("enforce_secure_profile", this.enforceSecureProfile);
            this.logCommands = configurationAdapter.getBoolean("log_commands", this.logCommands);
            this.logPings = configurationAdapter.getBoolean("log_pings", this.logPings);
            this.remotePingCache = configurationAdapter.getInt("remote_ping_cache", this.remotePingCache);
            this.playerLimit = configurationAdapter.getInt("player_limit", this.playerLimit);
            this.serverConnectTimeout = configurationAdapter.getInt("server_connect_timeout", this.serverConnectTimeout);
            this.remotePingTimeout = configurationAdapter.getInt("remote_ping_timeout", this.remotePingTimeout);
            this.throttle = configurationAdapter.getInt("connection_throttle", this.throttle);
            this.throttleLimit = configurationAdapter.getInt("connection_throttle_limit", this.throttleLimit);
            this.ipForward = configurationAdapter.getBoolean("ip_forward", this.ipForward);
            this.compressionThreshold = configurationAdapter.getInt("network_compression_threshold", this.compressionThreshold);
            this.preventProxyConnections = configurationAdapter.getBoolean("prevent_proxy_connections", this.preventProxyConnections);
            this.forgeSupport = configurationAdapter.getBoolean("forge_support", this.forgeSupport);
            this.rejectTransfers = configurationAdapter.getBoolean("reject_transfers", this.rejectTransfers);
            this.disabledCommands = new CaseInsensitiveSet(configurationAdapter.getList("disabled_commands", Arrays.asList("disabledcommandhere")));
            Preconditions.checkArgument(this.listeners != null && !this.listeners.isEmpty(), "No listeners defined.");
            object2 = configurationAdapter.getServers();
            Preconditions.checkArgument(object2 != null && !object2.isEmpty(), "No servers defined");
            if (this.servers == null) {
                this.servers = new CaseInsensitiveMap<ServerInfo>((Map<String, ServerInfo>)object2);
            } else {
                iterator = this.getServersCopy();
                for (Object object3 : iterator.values()) {
                    ServerInfo serverInfo = (ServerInfo)object2.get(object3.getName());
                    if (!(serverInfo != null && object3.getAddress().equals(serverInfo.getAddress()) || object3.getPlayers().isEmpty())) {
                        BungeeCord.getInstance().getLogger().info("Moving players off of server: " + object3.getName());
                        for (ProxiedPlayer proxiedPlayer : object3.getPlayers()) {
                            ListenerInfo listenerInfo = proxiedPlayer.getPendingConnection().getListener();
                            String string = object2.get(listenerInfo.getDefaultServer()) == null ? listenerInfo.getDefaultServer() : listenerInfo.getFallbackServer();
                            ServerInfo serverInfo2 = (ServerInfo)object2.get(string);
                            if (serverInfo2 == null) {
                                BungeeCord.getInstance().getLogger().severe("Couldn't find server " + listenerInfo.getDefaultServer() + " or " + listenerInfo.getFallbackServer() + " to put player " + proxiedPlayer.getName() + " on");
                                proxiedPlayer.disconnect(BungeeCord.getInstance().getTranslation("fallback_kick", "Not found on reload"));
                                continue;
                            }
                            proxiedPlayer.connect(serverInfo2, (bl, throwable) -> {
                                if (!bl.booleanValue()) {
                                    BungeeCord.getInstance().getLogger().log(Level.WARNING, "Failed to connect " + proxiedPlayer.getName() + " to " + serverInfo2.getName(), throwable);
                                    proxiedPlayer.disconnect(BungeeCord.getInstance().getTranslation("fallback_kick", throwable.getCause().getClass().getName()));
                                }
                            });
                        }
                        continue;
                    }
                    object2.put(object3.getName(), object3);
                }
                this.servers = new CaseInsensitiveMap<ServerInfo>((Map<String, ServerInfo>)object2);
            }
            for (ListenerInfo listenerInfo : this.listeners) {
                for (int i2 = 0; i2 < listenerInfo.getServerPriority().size(); ++i2) {
                    String string = listenerInfo.getServerPriority().get(i2);
                    Preconditions.checkArgument(this.servers.containsKey(string), "Server %s (priority %s) is not defined", (Object)string, i2);
                }
                for (String string : listenerInfo.getForcedHosts().values()) {
                    if (this.servers.containsKey(string)) continue;
                    ProxyServer.getInstance().getLogger().log(Level.WARNING, "Forced host server {0} is not defined", string);
                }
            }
        }
    }

    @Override
    @Deprecated
    public String getFavicon() {
        return this.getFaviconObject().getEncoded();
    }

    @Override
    public Favicon getFaviconObject() {
        return this.favicon;
    }

    public Favicon getCompressedFavicon() {
        return this.compressedFavicon;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Map<String, ServerInfo> getServersCopy() {
        Object object = this.serversLock;
        synchronized (object) {
            return ImmutableMap.copyOf(this.servers);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ServerInfo getServerInfo(String string) {
        Object object = this.serversLock;
        synchronized (object) {
            return (ServerInfo)this.servers.get(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ServerInfo addServer(ServerInfo serverInfo) {
        Object object = this.serversLock;
        synchronized (object) {
            return this.servers.put(serverInfo.getName(), serverInfo);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean addServers(Collection<ServerInfo> collection) {
        Object object = this.serversLock;
        synchronized (object) {
            boolean bl = false;
            for (ServerInfo serverInfo : collection) {
                if (serverInfo == this.servers.put(serverInfo.getName(), serverInfo)) continue;
                bl = true;
            }
            return bl;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ServerInfo removeServerNamed(String string) {
        Object object = this.serversLock;
        synchronized (object) {
            return (ServerInfo)this.servers.remove(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ServerInfo removeServer(ServerInfo serverInfo) {
        Object object = this.serversLock;
        synchronized (object) {
            return (ServerInfo)this.servers.remove(serverInfo.getName());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean removeServersNamed(Collection<String> collection) {
        Object object = this.serversLock;
        synchronized (object) {
            return this.servers.keySet().removeAll(collection);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean removeServers(Collection<ServerInfo> collection) {
        Object object = this.serversLock;
        synchronized (object) {
            boolean bl = false;
            for (ServerInfo serverInfo : collection) {
                if (null == this.servers.remove(serverInfo.getName())) continue;
                bl = true;
            }
            return bl;
        }
    }

    @Override
    public int getTimeout() {
        return this.timeout;
    }

    @Override
    public String getUuid() {
        return this.uuid;
    }

    @Override
    public Collection<ListenerInfo> getListeners() {
        return this.listeners;
    }

    public Object getServersLock() {
        return this.serversLock;
    }

    public TMap<String, ServerInfo> getServers() {
        return this.servers;
    }

    @Override
    public boolean isOnlineMode() {
        return this.onlineMode;
    }

    public boolean isEnforceSecureProfile() {
        return this.enforceSecureProfile;
    }

    @Override
    public boolean isLogCommands() {
        return this.logCommands;
    }

    public boolean isLogPings() {
        return this.logPings;
    }

    @Override
    public int getRemotePingCache() {
        return this.remotePingCache;
    }

    @Override
    public int getPlayerLimit() {
        return this.playerLimit;
    }

    @Override
    public Collection<String> getDisabledCommands() {
        return this.disabledCommands;
    }

    @Override
    public int getServerConnectTimeout() {
        return this.serverConnectTimeout;
    }

    @Override
    public int getRemotePingTimeout() {
        return this.remotePingTimeout;
    }

    @Override
    public int getThrottle() {
        return this.throttle;
    }

    public int getThrottleLimit() {
        return this.throttleLimit;
    }

    @Override
    public boolean isIpForward() {
        return this.ipForward;
    }

    public int getCompressionThreshold() {
        return this.compressionThreshold;
    }

    public boolean isPreventProxyConnections() {
        return this.preventProxyConnections;
    }

    public boolean isForgeSupport() {
        return this.forgeSupport;
    }

    public boolean isRejectTransfers() {
        return this.rejectTransfers;
    }
}

