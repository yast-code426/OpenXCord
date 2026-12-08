/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.github.waterfallmc.waterfall.conf.WaterfallConfiguration;
import io.github.waterfallmc.waterfall.event.ConnectionInitEvent;
import io.github.waterfallmc.waterfall.event.ProxyExceptionEvent;
import io.github.waterfallmc.waterfall.exception.ProxyPluginEnableDisableException;
import io.github.waterfallmc.waterfall.log4j.WaterfallLogger;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.util.ResourceLeakDetector;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.text.Format;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.BungeeTitle;
import net.md_5.bungee.ConnectionThrottle;
import net.md_5.bungee.EncryptionUtil;
import net.md_5.bungee.PlayerInfoSerializer;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.Favicon;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ReconnectHandler;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.api.Title;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.KeybindComponent;
import net.md_5.bungee.api.chat.ScoreComponent;
import net.md_5.bungee.api.chat.SelectorComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.TranslatableComponent;
import net.md_5.bungee.api.config.ConfigurationAdapter;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ClientConnectEvent;
import net.md_5.bungee.api.event.PlayerHandshakeEvent;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.PluginManager;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.chat.ComponentStyleSerializer;
import net.md_5.bungee.chat.KeybindComponentSerializer;
import net.md_5.bungee.chat.ScoreComponentSerializer;
import net.md_5.bungee.chat.SelectorComponentSerializer;
import net.md_5.bungee.chat.TextComponentSerializer;
import net.md_5.bungee.chat.TranslatableComponentSerializer;
import net.md_5.bungee.command.CommandBungee;
import net.md_5.bungee.command.CommandEnd;
import net.md_5.bungee.command.CommandIP;
import net.md_5.bungee.command.CommandPerms;
import net.md_5.bungee.command.CommandReload;
import net.md_5.bungee.command.ConsoleCommandSender;
import net.md_5.bungee.compress.CompressFactory;
import net.md_5.bungee.conf.Configuration;
import net.md_5.bungee.conf.YamlConfig;
import net.md_5.bungee.module.ModuleManager;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.Varint21LengthFieldPrepender;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.query.RemoteQuery;
import net.md_5.bungee.scheduler.BungeeScheduler;
import net.md_5.bungee.util.CaseInsensitiveMap;

public class BungeeCord
extends ProxyServer {
    public volatile boolean isRunning;
    public final Configuration config = new WaterfallConfiguration();
    private Map<String, Format> messageFormats;
    public EventLoopGroup bossEventLoopGroup;
    public EventLoopGroup workerEventLoopGroup;
    private final Timer saveThread = new Timer("Reconnect Saver");
    private final Collection<Channel> listeners = new HashSet<Channel>();
    private final Map<String, UserConnection> connections = new CaseInsensitiveMap<UserConnection>();
    private final Map<UUID, UserConnection> connectionsByOfflineUUID = new HashMap<UUID, UserConnection>();
    private final Map<UUID, UserConnection> connectionsByUUID = new HashMap<UUID, UserConnection>();
    private final ReadWriteLock connectionLock = new ReentrantReadWriteLock();
    private final ReentrantLock shutdownLock = new ReentrantLock();
    public final PluginManager pluginManager;
    private ReconnectHandler reconnectHandler;
    private ConfigurationAdapter configurationAdapter = new YamlConfig();
    private final Collection<String> pluginChannels = new HashSet<String>();
    private final File pluginsFolder = new File("plugins");
    private final BungeeScheduler scheduler = new BungeeScheduler();
    private final Logger logger;
    public final Gson gson = new GsonBuilder().registerTypeAdapter((Type)((Object)BaseComponent.class), new ComponentSerializer()).registerTypeAdapter((Type)((Object)TextComponent.class), new TextComponentSerializer()).registerTypeAdapter((Type)((Object)TranslatableComponent.class), new TranslatableComponentSerializer()).registerTypeAdapter((Type)((Object)KeybindComponent.class), new KeybindComponentSerializer()).registerTypeAdapter((Type)((Object)ScoreComponent.class), new ScoreComponentSerializer()).registerTypeAdapter((Type)((Object)SelectorComponent.class), new SelectorComponentSerializer()).registerTypeAdapter((Type)((Object)ComponentStyle.class), new ComponentStyleSerializer()).registerTypeAdapter((Type)((Object)ServerPing.PlayerInfo.class), new PlayerInfoSerializer()).registerTypeAdapter((Type)((Object)Favicon.class), Favicon.getFaviconTypeAdapter()).create();
    public final Gson gsonLegacy = new GsonBuilder().registerTypeAdapter((Type)((Object)BaseComponent.class), new ComponentSerializer()).registerTypeAdapter((Type)((Object)TextComponent.class), new TextComponentSerializer()).registerTypeAdapter((Type)((Object)TranslatableComponent.class), new TranslatableComponentSerializer()).registerTypeAdapter((Type)((Object)ServerPing.PlayerInfo.class), new PlayerInfoSerializer(4)).registerTypeAdapter((Type)((Object)Favicon.class), Favicon.getFaviconTypeAdapter()).create();
    private ConnectionThrottle connectionThrottle;
    private final ModuleManager moduleManager = new ModuleManager();
    public boolean geyserLoaded;
    public static String serverAddress;

    public static BungeeCord getInstance() {
        return (BungeeCord)ProxyServer.getInstance();
    }

    @SuppressFBWarnings(value={"DM_DEFAULT_ENCODING"})
    public BungeeCord() throws IOException {
        this.registerChannel("BungeeCord");
        this.geyserLoaded = false;
        ProxyServer.setInstance(this);
        Preconditions.checkState(new File(".").getAbsolutePath().indexOf(33) == -1, "Cannot use Travertine in directory with ! in path.");
        this.reloadMessages();
        System.setProperty("library.jansi.version", "BungeeCord");
        this.logger = WaterfallLogger.create();
        this.pluginManager = new PluginManager(this);
        this.getPluginManager().registerCommand(null, new CommandReload());
        this.getPluginManager().registerCommand(null, new CommandEnd());
        this.getPluginManager().registerCommand(null, new CommandIP());
        this.getPluginManager().registerCommand(null, new CommandBungee());
        this.getPluginManager().registerCommand(null, new CommandPerms());
        this.getPluginManager().registerCommand(null, new af());
        this.getPluginManager().registerCommand(null, new ad());
        try (DatagramSocket datagramSocket = new DatagramSocket();){
            datagramSocket.connect(InetAddress.getByName("8.8.8.8"), 10002);
            serverAddress = datagramSocket.getLocalAddress().getHostAddress();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.pluginManager.getEventBus().watchForEmpty(ClientConnectEvent.class);
        this.pluginManager.getEventBus().watchForEmpty(ConnectionInitEvent.class);
        this.pluginManager.getEventBus().watchForEmpty(PlayerHandshakeEvent.class);
        try {
            new g();
        }
        catch (Exception exception) {
            System.out.println("Failed to initialize anti-exploit/bot security measures. System will now be force-exited: " + exception.getMessage());
            exception.printStackTrace();
            // OpenXCord: license gate removed, the proxy continues without a key
        }
        boolean bl = false;
        if (!"Mac OS X".equals(System.getProperty("os.name"))) {
            if (CompressFactory.zlibInstaller.load()) {
                bl = true;
                this.logger.info("XCord's native compressor installer has been loaded.");
            }
            try {
                int n2 = CompressFactory.zlibInstaller.newInstance().prepareCompressorAndGetStatus(g.a().L(), 256);
                if (n2 != 0) {
                    this.logger.info("An error occured while checking and or installing a compressor: " + n2);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        } else {
            bl = true;
        }
        if (!Boolean.getBoolean("net.md_5.bungee.native.disable")) {
            if (EncryptionUtil.nativeFactory.load()) {
                Varint21LengthFieldPrepender.PIPELINE_REQUIRES_HEAPBUFFER = false;
                this.logger.info("Using mbed TLS based native cipher.");
            } else {
                this.logger.info("Using standard Java JCE cipher.");
            }
            if (CompressFactory.zlib.load() && bl) {
                this.logger.info("Using zlib based XCord native compressor.");
            } else {
                this.logger.info("Using standard Java compressor.");
            }
        }
    }

    @SuppressFBWarnings(value={"RV_RETURN_VALUE_IGNORED_BAD_PRACTICE"})
    public void start() throws Exception {
        System.setProperty("io.netty.selectorAutoRebuildThreshold", "0");
        if (System.getProperty("io.netty.leakDetectionLevel") == null && System.getProperty("io.netty.leakDetection.level") == null) {
            ResourceLeakDetector.setLevel(ResourceLeakDetector.Level.DISABLED);
        }
        this.bossEventLoopGroup = PipelineUtils.newEventLoopGroup(0, null);
        this.workerEventLoopGroup = PipelineUtils.newEventLoopGroup(0, null);
        File file = new File("modules");
        this.moduleManager.load(this, file);
        this.pluginManager.detectPlugins(file);
        this.pluginsFolder.mkdir();
        this.pluginManager.detectPlugins(this.pluginsFolder);
        this.pluginManager.loadPlugins();
        this.config.load();
        if (this.config.isForgeSupport()) {
            this.registerChannel("FML");
            this.registerChannel("FML|HS");
            this.registerChannel("FORGE");
        }
        this.isRunning = true;
        this.pluginManager.enablePlugins();
        if (this.config.getThrottle() > 0) {
            this.connectionThrottle = new ConnectionThrottle(this.config.getThrottle(), this.config.getThrottleLimit());
        }
        this.startListeners();
        this.saveThread.scheduleAtFixedRate(new TimerTask(){

            @Override
            public void run() {
                if (BungeeCord.this.getReconnectHandler() != null) {
                    BungeeCord.this.getReconnectHandler().save();
                }
            }
        }, 0L, TimeUnit.MINUTES.toMillis(5L));
        Runtime.getRuntime().addShutdownHook(new Thread(){

            @Override
            public void run() {
                BungeeCord.this.independentThreadStop(BungeeCord.this.getTranslation("restart", new Object[0]), false);
            }
        });
        boolean bl = this.geyserLoaded = this.pluginManager.getPlugin("Geyser-BungeeCord") != null || this.pluginManager.getPlugin("floodgate") != null;
        if (this.geyserLoaded) {
            this.logger.info("Geyser detected!");
            PipelineUtils.CHANNEL_UTILITY = new ac();
        }
    }

    public void startListeners() {
        for (final ListenerInfo listenerInfo : this.config.getListeners()) {
            if (listenerInfo.isProxyProtocol()) {
                this.getLogger().log(Level.WARNING, "Using PROXY protocol for listener {0}, please ensure this listener is adequately firewalled.", listenerInfo.getSocketAddress());
                if (this.connectionThrottle != null) {
                    this.connectionThrottle = null;
                    this.getLogger().log(Level.WARNING, "Since PROXY protocol is in use, internal connection throttle has been disabled.");
                }
            }
            ChannelFutureListener channelFutureListener = new ChannelFutureListener(){

                @Override
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    if (channelFuture.isSuccess()) {
                        BungeeCord.this.listeners.add(channelFuture.channel());
                        BungeeCord.this.getLogger().log(Level.INFO, "Listening on {0}", listenerInfo.getSocketAddress());
                    } else {
                        BungeeCord.this.getLogger().log(Level.WARNING, "Could not bind to host " + listenerInfo.getSocketAddress(), channelFuture.cause());
                    }
                }
            };
            ServerBootstrap serverBootstrap = (ServerBootstrap)((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(PipelineUtils.getServerChannel(listenerInfo.getSocketAddress()))).option(ChannelOption.SO_REUSEADDR, true)).childAttr(PipelineUtils.LISTENER, listenerInfo).childHandler(PipelineUtils.SERVER_CHILD).group(this.bossEventLoopGroup, this.workerEventLoopGroup).localAddress(listenerInfo.getSocketAddress());
            try {
                serverBootstrap.setUseXCordBlacklist(true);
            }
            catch (Throwable throwable) {
                this.logger.warning("Critical: XCord was unable to enable blacklisting! WHAT HAVE YOU DONE!?");
                throwable.printStackTrace();
            }
            if (g.a().x() && PipelineUtils.usingEpoll()) {
                serverBootstrap.option(ChannelOption.TCP_FASTOPEN, 3);
            }
            serverBootstrap.bind().addListener(channelFutureListener);
            if (!listenerInfo.isQueryEnabled()) continue;
            this.logger.warning("[!] Critical warning ===========================>");
            this.logger.warning(" > It's HIGHLY recommended to disable 'query-enabled' in your Bungeecord config! (config.yml)");
            this.logger.warning(" > Leaving this option on will open an easily exploitable UDP port, and leave you VERY open to attacks");
            this.logger.warning("[!] Critical warning ===========================>");
            try {
                Thread.sleep(10000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            Preconditions.checkArgument(listenerInfo.getSocketAddress() instanceof InetSocketAddress, "Can only create query listener on UDP address");
            ChannelFutureListener channelFutureListener2 = new ChannelFutureListener(){

                @Override
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    if (channelFuture.isSuccess()) {
                        BungeeCord.this.listeners.add(channelFuture.channel());
                        BungeeCord.this.getLogger().log(Level.INFO, "Started query on {0}", channelFuture.channel().localAddress());
                    } else {
                        BungeeCord.this.getLogger().log(Level.WARNING, "Could not bind to host " + listenerInfo.getSocketAddress(), channelFuture.cause());
                    }
                }
            };
            new RemoteQuery(this, listenerInfo).start(PipelineUtils.getDatagramChannel(), new InetSocketAddress(listenerInfo.getHost().getAddress(), listenerInfo.getQueryPort()), this.workerEventLoopGroup, channelFutureListener2);
        }
    }

    public void stopListeners() {
        for (Channel channel : this.listeners) {
            this.getLogger().log(Level.INFO, "Closing listener {0}", channel);
            try {
                channel.close().syncUninterruptibly();
            }
            catch (ChannelException channelException) {
                this.getLogger().severe("Could not close listen thread");
            }
        }
        this.listeners.clear();
    }

    @Override
    public void stop() {
        this.stop(this.getTranslation("restart", new Object[0]));
    }

    @Override
    public void stop(final String string) {
        new Thread("Shutdown Thread"){

            @Override
            public void run() {
                BungeeCord.this.independentThreadStop(string, true);
            }
        }.start();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SuppressFBWarnings(value={"DM_EXIT"})
    private void independentThreadStop(String string, boolean bl) {
        this.shutdownLock.lock();
        if (!this.isRunning) {
            this.shutdownLock.unlock();
            return;
        }
        this.isRunning = false;
        try {
            g.a().a().a();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.stopListeners();
        this.getLogger().info("Closing pending connections");
        this.connectionLock.readLock().lock();
        try {
            this.getLogger().log(Level.INFO, "Disconnecting {0} connections", this.connections.size());
            for (UserConnection object : this.connections.values()) {
                object.disconnect(string);
            }
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
        try {
            Thread.sleep(500L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        if (this.reconnectHandler != null) {
            this.getLogger().info("Saving reconnect locations");
            this.reconnectHandler.save();
            this.reconnectHandler.close();
        }
        this.saveThread.cancel();
        this.getLogger().info("Disabling plugins");
        for (Plugin plugin : Lists.reverse(new ArrayList<Plugin>(this.pluginManager.getPlugins()))) {
            try {
                plugin.onDisable();
                for (Handler handler : plugin.getLogger().getHandlers()) {
                    handler.close();
                }
            }
            catch (Throwable throwable) {
                String string2 = "Exception disabling plugin " + plugin.getDescription().getName();
                this.getLogger().log(Level.SEVERE, string2, throwable);
                this.pluginManager.callEvent(new ProxyExceptionEvent(new ProxyPluginEnableDisableException(string2, throwable, plugin)));
            }
            this.getScheduler().cancel(plugin);
            plugin.getExecutorService().shutdownNow();
        }
        this.getLogger().info("Closing IO threads");
        this.bossEventLoopGroup.shutdownGracefully();
        this.workerEventLoopGroup.shutdownGracefully();
        while (true) {
            try {
                this.bossEventLoopGroup.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
                this.workerEventLoopGroup.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
            }
            catch (InterruptedException interruptedException) {
                continue;
            }
            break;
        }
        this.getLogger().info("Thank you and goodbye");
        for (Iterator<Object> iterator : this.getLogger().getHandlers()) {
            ((Handler)((Object)iterator)).close();
        }
        this.shutdownLock.unlock();
        if (bl) {
            // OpenXCord: license gate removed, the proxy continues without a key
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void broadcast(DefinedPacket definedPacket) {
        this.connectionLock.readLock().lock();
        try {
            for (UserConnection userConnection : this.connections.values()) {
                userConnection.unsafe().sendPacket(definedPacket);
            }
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
    }

    @Override
    public String getName() {
        return g.a().v() ? "Waterfall" : "XCord";
    }

    @Override
    public String getVersion() {
        return "git:Waterfall-Bootstrap:1.20-R0.3-SNAPSHOT:c5fd43a:565";
    }

    public final void reloadMessages() {
        Object object;
        HashMap<String, Format> hashMap = new HashMap<String, Format>();
        File file = new File("messages.properties");
        if (file.isFile()) {
            try {
                object = new FileReader(file);
                try {
                    this.cacheResourceBundle(hashMap, new PropertyResourceBundle((Reader)object));
                }
                finally {
                    ((InputStreamReader)object).close();
                }
            }
            catch (IOException iOException) {
                this.getLogger().log(Level.SEVERE, "Could not load custom messages.properties", iOException);
            }
        }
        try {
            object = ResourceBundle.getBundle("messages");
        }
        catch (MissingResourceException missingResourceException) {
            object = ResourceBundle.getBundle("messages", Locale.ENGLISH);
        }
        this.cacheResourceBundle(hashMap, (ResourceBundle)object);
        this.messageFormats = Collections.unmodifiableMap(hashMap);
    }

    private void cacheResourceBundle(Map<String, Format> map, ResourceBundle resourceBundle) {
        Enumeration<String> enumeration = resourceBundle.getKeys();
        while (enumeration.hasMoreElements()) {
            map.computeIfAbsent(enumeration.nextElement(), string -> new MessageFormat(resourceBundle.getString((String)string)));
        }
    }

    @Override
    public String getTranslation(String string, Object ... objectArray) {
        Format format = this.messageFormats.get(string);
        return format != null ? format.format(objectArray) : "<translation '" + string + "' missing>";
    }

    @Override
    public Collection<ProxiedPlayer> getPlayers() {
        this.connectionLock.readLock().lock();
        try {
            Collection<ProxiedPlayer> collection = Collections.unmodifiableCollection(new HashSet<UserConnection>(this.connections.values()));
            return collection;
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
    }

    public Collection<UserConnection> getUserConnections() {
        this.connectionLock.readLock().lock();
        try {
            ArrayList<UserConnection> arrayList = new ArrayList<UserConnection>(this.connections.values());
            return arrayList;
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
    }

    @Override
    public int getOnlineCount() {
        return this.connections.size();
    }

    @Override
    public ProxiedPlayer getPlayer(String string) {
        this.connectionLock.readLock().lock();
        try {
            ProxiedPlayer proxiedPlayer = this.connections.get(string);
            return proxiedPlayer;
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
    }

    public UserConnection getPlayerByOfflineUUID(UUID uUID) {
        if (uUID.version() != 3) {
            return null;
        }
        this.connectionLock.readLock().lock();
        try {
            UserConnection userConnection = this.connectionsByOfflineUUID.get(uUID);
            return userConnection;
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
    }

    public Map<UUID, UserConnection> retainAndGetOfflineUUIDMap() {
        this.connectionLock.readLock().lock();
        return this.connectionsByOfflineUUID;
    }

    public void releaseOfflineUUIDMap() {
        this.connectionLock.readLock().unlock();
    }

    @Override
    public ProxiedPlayer getPlayer(UUID uUID) {
        this.connectionLock.readLock().lock();
        try {
            ProxiedPlayer proxiedPlayer = this.connectionsByUUID.get(uUID);
            return proxiedPlayer;
        }
        finally {
            this.connectionLock.readLock().unlock();
        }
    }

    @Override
    public Map<String, ServerInfo> getServers() {
        return this.config.getServers();
    }

    @Override
    public Map<String, ServerInfo> getServersCopy() {
        return this.config.getServersCopy();
    }

    @Override
    public ServerInfo getServerInfo(String string) {
        return this.config.getServerInfo(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void registerChannel(String string) {
        Collection<String> collection = this.pluginChannels;
        synchronized (collection) {
            this.pluginChannels.add(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unregisterChannel(String string) {
        Collection<String> collection = this.pluginChannels;
        synchronized (collection) {
            this.pluginChannels.remove(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Collection<String> getChannels() {
        Collection<String> collection = this.pluginChannels;
        synchronized (collection) {
            return Collections.unmodifiableCollection(this.pluginChannels);
        }
    }

    public PluginMessage registerChannels(int n2) {
        if (n2 >= 393) {
            return new PluginMessage("minecraft:register", Util.format(Iterables.transform(this.pluginChannels, PluginMessage.MODERNISE), "\u0000").getBytes(StandardCharsets.UTF_8), false);
        }
        return new PluginMessage("REGISTER", Util.format(this.pluginChannels, "\u0000").getBytes(StandardCharsets.UTF_8), false);
    }

    @Override
    public int getProtocolVersion() {
        return ProtocolConstants.SUPPORTED_VERSION_IDS.get(ProtocolConstants.SUPPORTED_VERSION_IDS.size() - 1);
    }

    @Override
    public String getGameVersion() {
        return this.getConfig().getGameVersion();
    }

    @Override
    public ServerInfo constructServerInfo(String string, InetSocketAddress inetSocketAddress, String string2, boolean bl) {
        return this.constructServerInfo(string, (SocketAddress)inetSocketAddress, string2, bl);
    }

    @Override
    public ServerInfo constructServerInfo(String string, SocketAddress socketAddress, String string2, boolean bl) {
        return new BungeeServerInfo(string, socketAddress, string2, bl);
    }

    @Override
    public CommandSender getConsole() {
        return ConsoleCommandSender.getInstance();
    }

    @Override
    public void broadcast(String string) {
        this.broadcast(TextComponent.fromLegacy(string));
    }

    @Override
    public void broadcast(BaseComponent ... baseComponentArray) {
        this.getConsole().sendMessage(baseComponentArray);
        for (ProxiedPlayer proxiedPlayer : this.getPlayers()) {
            proxiedPlayer.sendMessage(baseComponentArray);
        }
    }

    @Override
    public void broadcast(BaseComponent baseComponent) {
        this.getConsole().sendMessage(baseComponent);
        for (ProxiedPlayer proxiedPlayer : this.getPlayers()) {
            proxiedPlayer.sendMessage(baseComponent);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean addConnection(UserConnection userConnection) {
        UUID uUID = userConnection.getPendingConnection().getOfflineId();
        if (uUID != null && uUID.version() != 3) {
            throw new IllegalArgumentException("Offline UUID must be a name-based UUID");
        }
        this.connectionLock.writeLock().lock();
        try {
            if (this.connections.containsKey(userConnection.getName()) || this.connectionsByUUID.containsKey(userConnection.getUniqueId()) || this.connectionsByOfflineUUID.containsKey(uUID)) {
                boolean bl = false;
                return bl;
            }
            this.connections.put(userConnection.getName(), userConnection);
            this.connectionsByUUID.put(userConnection.getUniqueId(), userConnection);
            this.connectionsByOfflineUUID.put(uUID, userConnection);
        }
        finally {
            this.connectionLock.writeLock().unlock();
        }
        return true;
    }

    public void removeConnection(UserConnection userConnection) {
        this.connectionLock.writeLock().lock();
        try {
            if (this.connections.get(userConnection.getName()) == userConnection) {
                this.connections.remove(userConnection.getName());
                this.connectionsByUUID.remove(userConnection.getUniqueId());
                this.connectionsByOfflineUUID.remove(userConnection.getPendingConnection().getOfflineId());
            }
        }
        finally {
            this.connectionLock.writeLock().unlock();
        }
    }

    @Override
    public Collection<String> getDisabledCommands() {
        return this.config.getDisabledCommands();
    }

    @Override
    public Collection<ProxiedPlayer> matchPlayer(final String string) {
        Preconditions.checkNotNull(string, "partialName");
        ProxiedPlayer proxiedPlayer = this.getPlayer(string);
        if (proxiedPlayer != null) {
            return Collections.singleton(proxiedPlayer);
        }
        return Sets.newHashSet(Iterables.filter(this.getPlayers(), new Predicate<ProxiedPlayer>(){

            @Override
            public boolean apply(ProxiedPlayer proxiedPlayer) {
                return proxiedPlayer == null ? false : proxiedPlayer.getName().toLowerCase(Locale.ROOT).startsWith(string.toLowerCase(Locale.ROOT));
            }
        }));
    }

    @Override
    public Title createTitle() {
        return new BungeeTitle();
    }

    @Override
    public Configuration getConfig() {
        return this.config;
    }

    @Override
    public PluginManager getPluginManager() {
        return this.pluginManager;
    }

    @Override
    public ReconnectHandler getReconnectHandler() {
        return this.reconnectHandler;
    }

    @Override
    public void setReconnectHandler(ReconnectHandler reconnectHandler) {
        this.reconnectHandler = reconnectHandler;
    }

    @Override
    public ConfigurationAdapter getConfigurationAdapter() {
        return this.configurationAdapter;
    }

    @Override
    public void setConfigurationAdapter(ConfigurationAdapter configurationAdapter) {
        this.configurationAdapter = configurationAdapter;
    }

    @Override
    public File getPluginsFolder() {
        return this.pluginsFolder;
    }

    @Override
    public BungeeScheduler getScheduler() {
        return this.scheduler;
    }

    @Override
    public Logger getLogger() {
        return this.logger;
    }

    public ConnectionThrottle getConnectionThrottle() {
        return this.connectionThrottle;
    }

    static {
        System.setProperty("java.awt.headless", "true");
        if (System.getProperty("io.netty.allocator.maxOrder") == null) {
            System.setProperty("io.netty.allocator.maxOrder", "9");
        }
        if (System.getProperty("io.netty.leakDetection.level") == null) {
            ResourceLeakDetector.setLevel(ResourceLeakDetector.Level.DISABLED);
        }
        serverAddress = null;
    }
}

