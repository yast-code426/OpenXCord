/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee;

import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Multimap;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.logging.Level;
import lombok.NonNull;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.PlayerSkinConfiguration;
import net.md_5.bungee.ServerConnection;
import net.md_5.bungee.ServerConnector;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ServerConnectRequest;
import net.md_5.bungee.api.SkinConfiguration;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PermissionCheckEvent;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.score.Scoreboard;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.entitymap.EntityMap;
import net.md_5.bungee.entitymap.EntityMap_Dummy;
import net.md_5.bungee.forge.ForgeClientHandler;
import net.md_5.bungee.forge.ForgeServerHandler;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.Chat;
import net.md_5.bungee.protocol.packet.ClientSettings;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.PlayerListHeaderFooter;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.SetCompression;
import net.md_5.bungee.protocol.packet.StoreCookie;
import net.md_5.bungee.protocol.packet.SystemChat;
import net.md_5.bungee.protocol.packet.Title;
import net.md_5.bungee.protocol.packet.Transfer;
import net.md_5.bungee.tab.LegacyServerUnique;
import net.md_5.bungee.tab.ServerUnique;
import net.md_5.bungee.tab.TabList;
import net.md_5.bungee.util.CaseInsensitiveSet;
import net.md_5.bungee.util.ChatComponentTransformer;

public final class UserConnection
implements ProxiedPlayer {
    @NonNull
    private final ProxyServer bungee;
    @NonNull
    private final ChannelWrapper ch;
    @NonNull
    private final String name;
    private final InitialHandler pendingConnection;
    private ServerConnection server;
    private Object dimension;
    private boolean dimensionChange = true;
    private final Collection<ServerInfo> pendingConnects = new HashSet<ServerInfo>();
    private int ping = 100;
    private ServerInfo reconnectServer;
    private TabList tabListHandler;
    private int gamemode;
    private int compressionThreshold = -1;
    private Queue<String> serverJoinQueue;
    private final Collection<String> groups = new CaseInsensitiveSet();
    private final Collection<String> permissions = new CaseInsensitiveSet();
    private int clientEntityId;
    private int serverEntityId;
    private ClientSettings settings;
    private final Scoreboard serverSentScoreboard = new Scoreboard();
    private final Collection<UUID> sentBossBars = new HashSet<UUID>();
    private final Multimap<Integer, Integer> potions = HashMultimap.create();
    private String displayName;
    private EntityMap entityRewrite;
    private Locale locale;
    private ForgeClientHandler forgeClientHandler;
    private ForgeServerHandler forgeServerHandler;
    private volatile boolean joinRequiresRewrite = false;
    private boolean passedThroughSpoofedServer = false;
    private String lastCommandTabbed;
    private long initializeTime = System.currentTimeMillis();
    private int sentPackets = 0;
    private boolean passedBotChecks = false;
    private boolean whitelistedFromAntibot = false;
    private boolean usingForge = false;
    private final Queue<DefinedPacket> packetQueue = new ConcurrentLinkedQueue<DefinedPacket>();
    private final Connection.Unsafe unsafe = new Connection.Unsafe(){

        @Override
        public void sendPacket(DefinedPacket definedPacket) {
            UserConnection.this.ch.write(definedPacket);
        }

        @Override
        public void sendPacketQueued(DefinedPacket definedPacket) {
            UserConnection.this.sendPacketQueued(definedPacket);
        }
    };

    public boolean isPassedBotChecks() {
        return this.passedBotChecks;
    }

    public boolean isWhitelistedFromAntibot() {
        return this.whitelistedFromAntibot;
    }

    public void setWhitelistedFromAntibot(boolean bl) {
        this.whitelistedFromAntibot = bl;
    }

    public void setPassedBotChecks(boolean bl) {
        this.passedBotChecks = bl;
    }

    public long getInitializeTime() {
        return this.initializeTime;
    }

    public void sendPacketQueued(DefinedPacket definedPacket) {
        Protocol protocol = this.ch.getEncodeProtocol();
        if (!protocol.TO_CLIENT.hasPacket(definedPacket.getClass(), this.getPendingConnection().getVersion())) {
            this.packetQueue.add(definedPacket);
        } else {
            this.unsafe().sendPacket(definedPacket);
        }
    }

    public void sendQueuedPackets() {
        DefinedPacket definedPacket;
        while ((definedPacket = this.packetQueue.poll()) != null) {
            this.unsafe().sendPacket(definedPacket);
        }
    }

    public void setServer(ServerConnection serverConnection) {
        this.server = serverConnection;
        if (serverConnection != null && !(serverConnection instanceof v)) {
            this.setPassedThroughSpoofedServer(false);
        }
    }

    public void init() {
        this.initializeTime = System.currentTimeMillis();
        if (this.getPendingConnection().getVersion() < 751 || !this.bungee.getConfig().isIpForward()) {
            this.entityRewrite = EntityMap.getEntityMap(this.getPendingConnection().getVersion());
        }
        this.displayName = this.name;
        this.tabListHandler = this.getPendingConnection().getVersion() <= 5 ? new LegacyServerUnique(this) : new ServerUnique(this);
        Collection<String> collection = this.bungee.getConfigurationAdapter().getGroups(this.name);
        collection.addAll(this.bungee.getConfigurationAdapter().getGroups(this.getUniqueId().toString()));
        for (String string : collection) {
            this.addGroups(string);
        }
        this.forgeClientHandler = new ForgeClientHandler(this);
        if (this.getPendingConnection().getExtraDataInHandshake().contains("\u0000FML\u0000")) {
            this.forgeClientHandler.setFmlTokenInHandshake(true);
        }
    }

    public void sendPacket(PacketWrapper packetWrapper) {
        this.ch.write(packetWrapper);
    }

    public void appendBufferedPacket(PacketWrapper packetWrapper) {
        this.ch.writeBuffered(packetWrapper);
    }

    @Deprecated
    public boolean isActive() {
        return !this.ch.isClosed();
    }

    @Override
    public void setDisplayName(String string) {
        Preconditions.checkNotNull(string, "displayName");
        this.displayName = string;
    }

    @Override
    public void connect(ServerInfo serverInfo) {
        this.connect(serverInfo, null, ServerConnectEvent.Reason.PLUGIN);
    }

    @Override
    public void connect(ServerInfo serverInfo, ServerConnectEvent.Reason reason) {
        this.connect(serverInfo, null, false, reason);
    }

    @Override
    public void connect(ServerInfo serverInfo, Callback<Boolean> callback) {
        this.connect(serverInfo, callback, false, ServerConnectEvent.Reason.PLUGIN);
    }

    @Override
    public void connect(ServerInfo serverInfo, Callback<Boolean> callback, ServerConnectEvent.Reason reason) {
        this.connect(serverInfo, callback, false, reason);
    }

    @Deprecated
    public void connectNow(ServerInfo serverInfo) {
        this.connectNow(serverInfo, ServerConnectEvent.Reason.UNKNOWN);
    }

    public void connectNow(ServerInfo serverInfo, ServerConnectEvent.Reason reason) {
        this.dimensionChange = true;
        this.connect(serverInfo, reason);
    }

    public ServerInfo updateAndGetNextServer(ServerInfo serverInfo) {
        if (this.serverJoinQueue == null) {
            this.serverJoinQueue = new LinkedList<String>(this.getPendingConnection().getListener().getServerPriority());
        }
        ServerInfo serverInfo2 = null;
        while (!this.serverJoinQueue.isEmpty()) {
            ServerInfo serverInfo3 = ProxyServer.getInstance().getServerInfo(this.serverJoinQueue.remove());
            if (Objects.equals(serverInfo, serverInfo3)) continue;
            serverInfo2 = serverInfo3;
            break;
        }
        return serverInfo2;
    }

    @Override
    public void connect(ServerInfo serverInfo, Callback<Boolean> callback, boolean bl) {
        this.connect(serverInfo, callback, bl, ServerConnectEvent.Reason.PLUGIN);
    }

    public void connect(ServerInfo serverInfo, Callback<Boolean> callback, boolean bl, ServerConnectEvent.Reason reason) {
        this.connect(serverInfo, callback, bl, reason, this.bungee.getConfig().getServerConnectTimeout());
    }

    @Override
    public void connect(ServerInfo serverInfo, Callback<Boolean> callback, boolean bl, int n2) {
        this.connect(serverInfo, callback, bl, ServerConnectEvent.Reason.PLUGIN, n2);
    }

    @Override
    public void connect(ServerInfo serverInfo, final Callback<Boolean> callback, boolean bl, ServerConnectEvent.Reason reason, int n2) {
        Preconditions.checkNotNull(serverInfo, "info");
        ServerConnectRequest.Builder builder = ServerConnectRequest.builder().retry(bl).reason(reason).target(serverInfo);
        builder.connectTimeout(n2);
        if (callback != null) {
            builder.callback(new Callback<ServerConnectRequest.Result>(){

                @Override
                public void done(ServerConnectRequest.Result result, Throwable throwable) {
                    callback.done(result == ServerConnectRequest.Result.SUCCESS ? Boolean.TRUE : Boolean.FALSE, throwable);
                }
            });
        }
        this.connect(builder.build());
    }

    @Override
    public void connect(final ServerConnectRequest serverConnectRequest) {
        Preconditions.checkNotNull(serverConnectRequest, "request");
        final Callback<ServerConnectRequest.Result> callback = serverConnectRequest.getCallback();
        ServerConnectEvent serverConnectEvent = new ServerConnectEvent(this, serverConnectRequest.getTarget(), serverConnectRequest.getReason(), serverConnectRequest);
        if (this.bungee.getPluginManager().callEvent(serverConnectEvent).isCancelled()) {
            if (callback != null) {
                callback.done(ServerConnectRequest.Result.EVENT_CANCEL, null);
            }
            if (this.getServer() == null && !this.ch.isClosing()) {
                throw new IllegalStateException("Cancelled ServerConnectEvent with no server or disconnect.");
            }
            return;
        }
        final BungeeServerInfo bungeeServerInfo = (BungeeServerInfo)serverConnectEvent.getTarget();
        if (this.getServer() != null && Objects.equals(this.getServer().getInfo(), bungeeServerInfo)) {
            if (callback != null) {
                callback.done(ServerConnectRequest.Result.ALREADY_CONNECTED, null);
            }
            this.sendMessage(this.bungee.getTranslation("already_connected", new Object[0]));
            return;
        }
        if (this.pendingConnects.contains(bungeeServerInfo)) {
            if (callback != null) {
                callback.done(ServerConnectRequest.Result.ALREADY_CONNECTING, null);
            }
            this.sendMessage(this.bungee.getTranslation("already_connecting", new Object[0]));
            return;
        }
        this.pendingConnects.add(bungeeServerInfo);
        ChannelInitializer channelInitializer = new ChannelInitializer(){

            protected void initChannel(Channel channel) throws Exception {
                PipelineUtils.BASE.initChannel(channel);
                channel.pipeline().addAfter("frame-decoder", "packet-decoder", new MinecraftDecoder(Protocol.HANDSHAKE, false, UserConnection.this.getPendingConnection().getVersion(), g.a().F()));
                channel.pipeline().addAfter("frame-prepender", "packet-encoder", new MinecraftEncoder(Protocol.HANDSHAKE, false, UserConnection.this.getPendingConnection().getVersion()));
                channel.pipeline().get(HandlerBoss.class).setHandler(new ServerConnector(UserConnection.this.bungee, UserConnection.this, bungeeServerInfo));
            }
        };
        ChannelFutureListener channelFutureListener = new ChannelFutureListener(){

            @Override
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                if (callback != null) {
                    callback.done(channelFuture.isSuccess() ? ServerConnectRequest.Result.SUCCESS : ServerConnectRequest.Result.FAIL, channelFuture.cause());
                }
                if (!channelFuture.isSuccess()) {
                    channelFuture.channel().close();
                    UserConnection.this.pendingConnects.remove(bungeeServerInfo);
                    ServerInfo serverInfo = UserConnection.this.updateAndGetNextServer(bungeeServerInfo);
                    if (serverConnectRequest.isRetry() && serverInfo != null && (UserConnection.this.getServer() == null || serverInfo != UserConnection.this.getServer().getInfo())) {
                        UserConnection.this.sendMessage(UserConnection.this.bungee.getTranslation("fallback_lobby", new Object[0]));
                        UserConnection.this.connect(serverInfo, null, true, ServerConnectEvent.Reason.LOBBY_FALLBACK, serverConnectRequest.getConnectTimeout());
                    } else if (UserConnection.this.dimensionChange) {
                        UserConnection.this.disconnect(UserConnection.this.bungee.getTranslation("fallback_kick", channelFuture.cause().getClass().getName()));
                    } else if (UserConnection.this.getServer() == null || UserConnection.this.isPassedThroughSpoofedServer()) {
                        UserConnection.this.disconnect(UserConnection.this.bungee.getTranslation("fallback_kick", channelFuture.cause().getClass().getName()));
                    } else {
                        UserConnection.this.sendMessage(UserConnection.this.bungee.getTranslation("fallback_kick", channelFuture.cause().getClass().getName()));
                    }
                }
            }
        };
        Bootstrap bootstrap = ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().channel(PipelineUtils.getChannel(bungeeServerInfo.getAddress()))).group(this.ch.getHandle().eventLoop())).handler(channelInitializer)).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, serverConnectRequest.getConnectTimeout())).remoteAddress(bungeeServerInfo.getAddress());
        if (bungeeServerInfo.getAddress().isUnresolved()) {
            bootstrap.resolver(aT.a());
        }
        if (g.a().w() && PipelineUtils.usingEpoll()) {
            bootstrap.option(ChannelOption.TCP_FASTOPEN_CONNECT, true);
        }
        if (this.getPendingConnection().getListener().isSetLocalAddress() && !PlatformDependent.isWindows() && this.getPendingConnection().getListener().getSocketAddress() instanceof InetSocketAddress) {
            bootstrap.localAddress(this.getPendingConnection().getListener().getHost().getHostString(), 0);
        }
        bootstrap.connect().addListener(channelFutureListener);
    }

    @Override
    public void disconnect(String string) {
        this.disconnect(TextComponent.fromLegacyText(string));
    }

    @Override
    public void disconnect(BaseComponent ... baseComponentArray) {
        this.disconnect(TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public void disconnect(BaseComponent baseComponent) {
        this.disconnect0(baseComponent);
    }

    public void disconnect0(BaseComponent baseComponent) {
        if (!this.ch.isClosing()) {
            this.bungee.getLogger().log(Level.INFO, "[{0}] disconnected with: {1}", new Object[]{this.getName(), BaseComponent.toLegacyText(baseComponent)});
            this.ch.close(new Kick(baseComponent));
            if (this.server != null) {
                this.server.setObsolete(true);
                this.server.disconnect("Quitting");
            }
        }
    }

    public void disconnect(h h2) {
        if (!this.ch.isClosing()) {
            this.bungee.getLogger().log(Level.INFO, "[{0}] disconnected with: {1}", new Object[]{this.getName(), h2.a()});
            this.ch.close(new Kick(h2.a()[0]));
            if (this.server != null) {
                this.server.setObsolete(true);
                this.server.disconnect("Quitting");
            }
        }
    }

    public void forceClose() {
        if (!this.ch.isClosed()) {
            if (this.server != null) {
                this.server.setObsolete(true);
                this.server.forceDisconnect();
            }
            PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
        }
    }

    @Override
    public void chat(String string) {
        Preconditions.checkState(this.server != null, "Not connected to server");
        if (this.getPendingConnection().getVersion() >= 759) {
            throw new UnsupportedOperationException("Cannot spoof chat on this client version!");
        }
        this.server.getCh().write(new Chat(string));
    }

    @Override
    public void sendMessage(String string) {
        this.sendMessage(TextComponent.fromLegacy(string));
    }

    @Override
    public void sendMessages(String ... stringArray) {
        for (String string : stringArray) {
            this.sendMessage(string);
        }
    }

    @Override
    public void sendMessage(BaseComponent ... baseComponentArray) {
        this.sendMessage(ChatMessageType.SYSTEM, baseComponentArray);
    }

    @Override
    public void sendMessage(BaseComponent baseComponent) {
        this.sendMessage(ChatMessageType.SYSTEM, baseComponent);
    }

    @Override
    public void sendMessage(ChatMessageType chatMessageType, BaseComponent ... baseComponentArray) {
        this.sendMessage(chatMessageType, (UUID)null, TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public void sendMessage(ChatMessageType chatMessageType, BaseComponent baseComponent) {
        this.sendMessage(chatMessageType, (UUID)null, baseComponent);
    }

    @Override
    public void sendMessage(UUID uUID, BaseComponent ... baseComponentArray) {
        this.sendMessage(ChatMessageType.CHAT, uUID, TextComponent.fromArray(baseComponentArray));
    }

    @Override
    public void sendMessage(UUID uUID, BaseComponent baseComponent) {
        this.sendMessage(ChatMessageType.CHAT, uUID, baseComponent);
    }

    private void sendMessage(ChatMessageType chatMessageType, UUID uUID, BaseComponent baseComponent) {
        baseComponent = ChatComponentTransformer.getInstance().transform(this, true, baseComponent);
        if (chatMessageType == ChatMessageType.ACTION_BAR && this.getPendingConnection().getVersion() < 755 && this.getPendingConnection().getVersion() >= 47) {
            if (this.getPendingConnection().getVersion() <= 210) {
                baseComponent = new TextComponent(BaseComponent.toLegacyText(baseComponent));
            } else {
                Title title = new Title();
                title.setAction(Title.Action.ACTIONBAR);
                title.setText(baseComponent);
                this.sendPacketQueued(title);
                return;
            }
        }
        if (this.getPendingConnection().getVersion() >= 759) {
            if (chatMessageType == ChatMessageType.CHAT) {
                chatMessageType = ChatMessageType.SYSTEM;
            }
            this.sendPacketQueued(new SystemChat(baseComponent, chatMessageType.ordinal()));
        } else {
            this.sendPacketQueued(new Chat(ComponentSerializer.toString(baseComponent), (byte)chatMessageType.ordinal(), uUID));
        }
    }

    @Override
    public void sendData(String string, byte[] byArray) {
        this.sendPacketQueued(new PluginMessage(string, byArray, this.forgeClientHandler.isForgeUser()));
    }

    @Override
    public InetSocketAddress getAddress() {
        return (InetSocketAddress)this.getSocketAddress();
    }

    @Override
    public SocketAddress getSocketAddress() {
        return this.ch.getRemoteAddress();
    }

    @Override
    public Collection<String> getGroups() {
        return Collections.unmodifiableCollection(this.groups);
    }

    @Override
    public void addGroups(String ... stringArray) {
        for (String string : stringArray) {
            this.groups.add(string);
            for (String string2 : this.bungee.getConfigurationAdapter().getPermissions(string)) {
                this.setPermission(string2, true);
            }
        }
    }

    @Override
    public void removeGroups(String ... stringArray) {
        for (String string : stringArray) {
            this.groups.remove(string);
            for (String string2 : this.bungee.getConfigurationAdapter().getPermissions(string)) {
                this.setPermission(string2, false);
            }
        }
    }

    @Override
    public boolean hasPermission(String string) {
        return this.bungee.getPluginManager().callEvent(new PermissionCheckEvent(this, string, this.permissions.contains(string))).hasPermission();
    }

    @Override
    public void setPermission(String string, boolean bl) {
        if (bl) {
            this.permissions.add(string);
        } else {
            this.permissions.remove(string);
        }
    }

    @Override
    public Collection<String> getPermissions() {
        return Collections.unmodifiableCollection(this.permissions);
    }

    public String toString() {
        return this.name;
    }

    @Override
    public Connection.Unsafe unsafe() {
        return this.unsafe;
    }

    @Override
    public String getUUID() {
        return this.getPendingConnection().getUUID();
    }

    @Override
    public UUID getUniqueId() {
        return this.getPendingConnection().getUniqueId();
    }

    public void setSettings(ClientSettings clientSettings) {
        this.settings = clientSettings;
        this.locale = null;
    }

    @Override
    public Locale getLocale() {
        return this.locale == null && this.settings != null ? (this.locale = Locale.forLanguageTag(this.settings.getLocale().replace('_', '-'))) : this.locale;
    }

    @Override
    public byte getViewDistance() {
        return this.settings != null ? this.settings.getViewDistance() : (byte)10;
    }

    @Override
    public ProxiedPlayer.ChatMode getChatMode() {
        if (this.settings == null) {
            return ProxiedPlayer.ChatMode.SHOWN;
        }
        switch (this.settings.getChatFlags()) {
            default: {
                return ProxiedPlayer.ChatMode.SHOWN;
            }
            case 1: {
                return ProxiedPlayer.ChatMode.COMMANDS_ONLY;
            }
            case 2: 
        }
        return ProxiedPlayer.ChatMode.HIDDEN;
    }

    @Override
    public boolean hasChatColors() {
        return this.settings == null || this.settings.isChatColours();
    }

    @Override
    public SkinConfiguration getSkinParts() {
        return this.settings != null ? new PlayerSkinConfiguration(this.settings.getSkinParts()) : PlayerSkinConfiguration.SKIN_SHOW_ALL;
    }

    @Override
    public ProxiedPlayer.MainHand getMainHand() {
        return this.settings == null || this.settings.getMainHand() == 1 ? ProxiedPlayer.MainHand.RIGHT : ProxiedPlayer.MainHand.LEFT;
    }

    @Override
    public boolean isForgeUser() {
        return this.forgeClientHandler.isForgeUser();
    }

    @Override
    public Map<String, String> getModList() {
        if (this.forgeClientHandler.getClientModList() == null) {
            return ImmutableMap.of();
        }
        return ImmutableMap.copyOf(this.forgeClientHandler.getClientModList());
    }

    @Override
    public void setTabHeader(BaseComponent baseComponent, BaseComponent baseComponent2) {
        if (ProtocolConstants.isBeforeOrEq(this.pendingConnection.getVersion(), 5)) {
            return;
        }
        baseComponent = ChatComponentTransformer.getInstance().transform(this, true, baseComponent);
        baseComponent2 = ChatComponentTransformer.getInstance().transform(this, true, baseComponent2);
        this.sendPacketQueued(new PlayerListHeaderFooter(baseComponent, baseComponent2));
    }

    @Override
    public void setTabHeader(BaseComponent[] baseComponentArray, BaseComponent[] baseComponentArray2) {
        this.setTabHeader(TextComponent.fromArray(baseComponentArray), TextComponent.fromArray(baseComponentArray2));
    }

    @Override
    public void resetTabHeader() {
        this.setTabHeader((BaseComponent)null, null);
    }

    @Override
    public void sendTitle(net.md_5.bungee.api.Title title) {
        title.send(this);
    }

    public String getExtraDataInHandshake() {
        return this.getPendingConnection().getExtraDataInHandshake();
    }

    public void setCompressionThreshold(int n2) {
        if (ProtocolConstants.isBeforeOrEq(this.pendingConnection.getVersion(), 5)) {
            return;
        }
        if (!this.ch.isClosing() && this.compressionThreshold == -1 && n2 >= 0) {
            this.compressionThreshold = n2;
            this.unsafe.sendPacket(new SetCompression(n2));
            this.ch.setCompressionThreshold(n2);
        }
    }

    @Override
    public boolean isConnected() {
        return !this.ch.isClosed();
    }

    @Override
    public Scoreboard getScoreboard() {
        return this.serverSentScoreboard;
    }

    public boolean isDisableEntityMetadataRewrite() {
        return this.entityRewrite == EntityMap_Dummy.INSTANCE;
    }

    public boolean isUsingForge() {
        return this.usingForge;
    }

    public void setUsingForge(boolean bl) {
        this.usingForge = bl;
    }

    public void flush() {
        if (!this.ch.isClosed()) {
            this.ch.flush();
        }
    }

    @Override
    public CompletableFuture<byte[]> retrieveCookie(String string) {
        return this.pendingConnection.retrieveCookie(string);
    }

    @Override
    public void storeCookie(String string, byte[] byArray) {
        Preconditions.checkState(this.getPendingConnection().getVersion() >= 766, "Cookies are only supported in 1.20.5 and above");
        this.unsafe().sendPacket(new StoreCookie(string, byArray));
    }

    @Override
    public void transfer(String string, int n2) {
        Preconditions.checkState(this.getPendingConnection().getVersion() >= 766, "Transfers are only supported in 1.20.5 and above");
        this.unsafe().sendPacket(new Transfer(string, n2));
    }

    public UserConnection(@NonNull ProxyServer proxyServer, @NonNull ChannelWrapper channelWrapper, @NonNull String string, InitialHandler initialHandler) {
        if (proxyServer == null) {
            throw new NullPointerException("bungee is marked non-null but is null");
        }
        if (channelWrapper == null) {
            throw new NullPointerException("ch is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        this.bungee = proxyServer;
        this.ch = channelWrapper;
        this.name = string;
        this.pendingConnection = initialHandler;
    }

    @NonNull
    public ChannelWrapper getCh() {
        return this.ch;
    }

    @Override
    @NonNull
    public String getName() {
        return this.name;
    }

    @Override
    public InitialHandler getPendingConnection() {
        return this.pendingConnection;
    }

    @Override
    public ServerConnection getServer() {
        return this.server;
    }

    public Object getDimension() {
        return this.dimension;
    }

    public void setDimension(Object object) {
        this.dimension = object;
    }

    public boolean isDimensionChange() {
        return this.dimensionChange;
    }

    public void setDimensionChange(boolean bl) {
        this.dimensionChange = bl;
    }

    public Collection<ServerInfo> getPendingConnects() {
        return this.pendingConnects;
    }

    @Override
    public int getPing() {
        return this.ping;
    }

    public void setPing(int n2) {
        this.ping = n2;
    }

    @Override
    public ServerInfo getReconnectServer() {
        return this.reconnectServer;
    }

    @Override
    public void setReconnectServer(ServerInfo serverInfo) {
        this.reconnectServer = serverInfo;
    }

    public TabList getTabListHandler() {
        return this.tabListHandler;
    }

    public int getGamemode() {
        return this.gamemode;
    }

    public void setGamemode(int n2) {
        this.gamemode = n2;
    }

    public int getCompressionThreshold() {
        return this.compressionThreshold;
    }

    public void setServerJoinQueue(Queue<String> queue) {
        this.serverJoinQueue = queue;
    }

    public int getClientEntityId() {
        return this.clientEntityId;
    }

    public void setClientEntityId(int n2) {
        this.clientEntityId = n2;
    }

    public int getServerEntityId() {
        return this.serverEntityId;
    }

    public void setServerEntityId(int n2) {
        this.serverEntityId = n2;
    }

    public ClientSettings getSettings() {
        return this.settings;
    }

    public Scoreboard getServerSentScoreboard() {
        return this.serverSentScoreboard;
    }

    public Collection<UUID> getSentBossBars() {
        return this.sentBossBars;
    }

    public Multimap<Integer, Integer> getPotions() {
        return this.potions;
    }

    @Override
    public String getDisplayName() {
        return this.displayName;
    }

    public EntityMap getEntityRewrite() {
        return this.entityRewrite;
    }

    public void setEntityRewrite(EntityMap entityMap) {
        this.entityRewrite = entityMap;
    }

    public ForgeClientHandler getForgeClientHandler() {
        return this.forgeClientHandler;
    }

    public void setForgeClientHandler(ForgeClientHandler forgeClientHandler) {
        this.forgeClientHandler = forgeClientHandler;
    }

    public ForgeServerHandler getForgeServerHandler() {
        return this.forgeServerHandler;
    }

    public void setForgeServerHandler(ForgeServerHandler forgeServerHandler) {
        this.forgeServerHandler = forgeServerHandler;
    }

    public boolean isJoinRequiresRewrite() {
        return this.joinRequiresRewrite;
    }

    public void setJoinRequiresRewrite(boolean bl) {
        this.joinRequiresRewrite = bl;
    }

    public boolean isPassedThroughSpoofedServer() {
        return this.passedThroughSpoofedServer;
    }

    public void setPassedThroughSpoofedServer(boolean bl) {
        this.passedThroughSpoofedServer = bl;
    }

    public String getLastCommandTabbed() {
        return this.lastCommandTabbed;
    }

    public void setLastCommandTabbed(String string) {
        this.lastCommandTabbed = string;
    }
}

