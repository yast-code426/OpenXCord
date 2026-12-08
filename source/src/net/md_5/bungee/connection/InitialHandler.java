/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.connection;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.github.waterfallmc.waterfall.utils.UUIDUtils;
import io.netty.channel.ChannelHandler;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.epoll.EpollTcpInfo;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import me.minebuilders.proxyfork.antiproxy.b;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.EncryptionUtil;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.AbstractReconnectHandler;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.Favicon;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.LoginEvent;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.event.PlayerHandshakeEvent;
import net.md_5.bungee.api.event.PostLoginEvent;
import net.md_5.bungee.api.event.PreLoginEvent;
import net.md_5.bungee.api.event.ProxyPingEvent;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.cipher.CipherDecoder;
import net.md_5.bungee.cipher.CipherEncoder;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.connection.LoginResult;
import net.md_5.bungee.connection.UpstreamBridge;
import net.md_5.bungee.http.HttpClient;
import net.md_5.bungee.jni.cipher.BungeeCipher;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.PlayerPublicKey;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.Varint21LengthFieldExtraBufPrepender;
import net.md_5.bungee.protocol.Varint21LengthFieldPrepender;
import net.md_5.bungee.protocol.packet.CookieRequest;
import net.md_5.bungee.protocol.packet.CookieResponse;
import net.md_5.bungee.protocol.packet.EncryptionRequest;
import net.md_5.bungee.protocol.packet.EncryptionResponse;
import net.md_5.bungee.protocol.packet.Handshake;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.LegacyHandshake;
import net.md_5.bungee.protocol.packet.LegacyPing;
import net.md_5.bungee.protocol.packet.LoginAcknowledged;
import net.md_5.bungee.protocol.packet.LoginPayloadResponse;
import net.md_5.bungee.protocol.packet.LoginRequest;
import net.md_5.bungee.protocol.packet.LoginSuccess;
import net.md_5.bungee.protocol.packet.PingPacket;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.StatusRequest;
import net.md_5.bungee.protocol.packet.StatusResponse;
import net.md_5.bungee.util.BufUtil;
import net.md_5.bungee.util.QuietException;

public class InitialHandler
extends PacketHandler
implements PendingConnection {
    private static final Random RANDOM = new Random();
    private final BungeeCord bungee;
    private ChannelWrapper ch;
    private final ListenerInfo listener;
    private Handshake handshake;
    private LoginRequest loginRequest;
    private EncryptionRequest request;
    private final Set<String> registeredChannels = new HashSet<String>();
    private PluginMessage brandMessage;
    private State thisState = State.HANDSHAKE;
    private final Queue<CookieFuture> requestedCookies = new LinkedList<CookieFuture>();
    private final Connection.Unsafe unsafe = new Connection.Unsafe(){

        @Override
        public void sendPacket(DefinedPacket definedPacket) {
            InitialHandler.this.ch.write(definedPacket);
        }

        @Override
        public void sendPacketQueued(DefinedPacket definedPacket) {
            InitialHandler.this.ch.write(definedPacket);
        }
    };
    private boolean onlineMode;
    private InetSocketAddress virtualHost;
    private String name;
    private UUID uniqueId;
    private UUID offlineId;
    private LoginResult loginProfile;
    private boolean legacy;
    private String extraDataInHandshake;
    private boolean transferred;
    private UserConnection userCon;
    private BaseComponent[] delayedKickReason;
    private final long connectionTimestamp;
    private int latency;
    private boolean forge;
    private boolean passthroughThenKick;
    private transient long lastPreLegacyPingTime;
    private transient String preLegacyPingCachedMessage;
    private transient String prePreLegacyPingCachedMessage;
    private static volatile long cachedPingAge = -1L;
    private static volatile long cachedLegacyPingAge = -1L;
    private static volatile StatusResponse cachedStatusResponse = null;
    private static volatile StatusResponse cachedLegacyStatusResponse = null;
    private static final boolean ACCEPT_INVALID_PACKETS = Boolean.parseBoolean(System.getProperty("waterfall.acceptInvalidPackets", "false"));
    private static final String MOJANG_AUTH_URL = System.getProperty("waterfall.auth.url", "https://sessionserver.mojang.com/session/minecraft/hasJoined?username=%s&serverId=%s%s");

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        return !this.ch.isClosing();
    }

    public boolean isPassthroughThenKick() {
        return this.passthroughThenKick;
    }

    private boolean canSendKickMessage() {
        return this.thisState == State.USERNAME || this.thisState == State.ENCRYPT || this.thisState == State.FINISHING || this.thisState == State.CONFIGURING;
    }

    @Override
    public void connected(ChannelWrapper channelWrapper) throws Exception {
        this.ch = channelWrapper;
    }

    public void relayMessage(PluginMessage pluginMessage) throws Exception {
        if (pluginMessage.getTag().equals("REGISTER") || pluginMessage.getTag().equals("minecraft:register")) {
            String string = new String(pluginMessage.getData(), StandardCharsets.UTF_8);
            for (String string2 : string.split("\u0000")) {
                k.a(this.registeredChannels.size() < g.a().l(), "Too many registered channels");
                k.b(string2.length() < 128, "Channel name too long");
                this.registeredChannels.add(string2);
            }
        } else if (pluginMessage.getTag().equals("UNREGISTER") || pluginMessage.getTag().equals("minecraft:unregister")) {
            String string = new String(pluginMessage.getData(), StandardCharsets.UTF_8);
            for (String string3 : string.split("\u0000")) {
                this.registeredChannels.remove(string3);
            }
        } else if (pluginMessage.getTag().equals("MC|Brand") || pluginMessage.getTag().equals("minecraft:brand")) {
            this.brandMessage = pluginMessage;
        }
    }

    @Override
    public void exception(Throwable throwable) throws Exception {
        if (this.canSendKickMessage()) {
            this.disconnect(ChatColor.RED + Util.exception(throwable));
        } else {
            this.ch.close();
        }
    }

    @Override
    public void handle(LoginAcknowledged loginAcknowledged) throws Exception {
        k.a(this.thisState == State.CONFIGURING, "Not expecting CONFIGURING");
        boolean bl = aV.a(this.ch.getHandle());
        if (!(!g.a().aj() || this.userCon.isWhitelistedFromAntibot() || g.a().a(this.userCon) || g.a().I() && this.getVersion() >= 735 || g.a().u() && bl)) {
            this.ch.setEncodeProtocol(Protocol.CONFIGURATION);
            this.ch.getHandle().pipeline().get(HandlerBoss.class).setHandler(new U(this.userCon, this::finish2, this.getVersion()));
        } else {
            this.finish2();
        }
    }

    private void finish2() {
        this.userCon.init();
        this.runPregameChecks();
    }

    private void runPregameChecks() {
        UpstreamBridge upstreamBridge = g.a().av() ? new T(this.bungee, this.userCon) : new UpstreamBridge(this.bungee, this.userCon, true);
        upstreamBridge.setHandleDisconnects(false);
        this.ch.getHandle().pipeline().get(HandlerBoss.class).setHandler(upstreamBridge);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Runnable runnable = () -> {
            if (this.ch.isClosed() || atomicBoolean.getAndSet(true)) {
                return;
            }
            g.a().a(this.getName(), this.getAddress().getAddress().getHostAddress());
            if (this.passthroughThenKick) {
                this.disconnect(g.a().a());
                return;
            }
            if (!this.isOnlineMode() && this.bungee.getPlayer(this.getUniqueId()) != null) {
                this.disconnect(this.bungee.getTranslation("already_connected_proxy", new Object[0]));
                return;
            }
            this.userCon.setPassedBotChecks(true);
            if (this.userCon.getServer() instanceof v) {
                this.userCon.setPassedThroughSpoofedServer(true);
                this.userCon.setServer(null);
            }
            if (g.a().aj() && this.userCon.isDisableEntityMetadataRewrite()) {
                this.userCon.setJoinRequiresRewrite(true);
            }
            upstreamBridge.setHandleDisconnects(true);
            if (g.a().R()) {
                if (g.a().S()) {
                    this.ch.getHandle().pipeline().replace("frame-decoder", "frame-decoder", (ChannelHandler)new o(g.a().a(this.getVersion()), g.a().r()).a(false));
                } else {
                    this.ch.getHandle().pipeline().replace("frame-decoder", "frame-decoder", (ChannelHandler)new z());
                }
            } else if (g.a().S()) {
                this.ch.getHandle().pipeline().replace("frame-decoder", "frame-decoder", (ChannelHandler)new o(g.a().a(this.getVersion()), g.a().r()).a(false));
            }
            if (!BungeeCord.getInstance().addConnection(this.userCon)) {
                this.disconnect(this.bungee.getTranslation("already_connected_proxy", new Object[0]));
                return;
            }
            this.userCon.getTabListHandler().onConnect();
            if (this.getVersion() < 764) {
                this.userCon.unsafe().sendPacket(BungeeCord.getInstance().registerChannels(this.getVersion()));
            }
            this.ch.getHandle().pipeline().get(HandlerBoss.class).setHandler(upstreamBridge);
            this.bungee.getPluginManager().callEvent(new PostLoginEvent(this.userCon));
            if (this.ch.isClosed()) {
                return;
            }
            ServerInfo serverInfo = this.bungee.getReconnectHandler() != null ? this.bungee.getReconnectHandler().getServer(this.userCon) : AbstractReconnectHandler.getForcedHost(this);
            if (serverInfo == null) {
                serverInfo = this.bungee.getServerInfo(this.listener.getDefaultServer());
            }
            ServerInfo serverInfo2 = serverInfo;
            this.userCon.connect(serverInfo2, null, true, ServerConnectEvent.Reason.JOIN_PROXY);
            this.thisState = State.FINISHING;
        };
        Runnable runnable2 = !g.a().ak() ? null : () -> {
            InetAddress inetAddress = ((InetSocketAddress)this.ch.getRemoteAddress()).getAddress();
            Callback<b> callback = (b2, throwable) -> {
                if (!this.ch.isClosed() && b2 == b.c) {
                    this.fireQuitEvent(this.userCon);
                    this.ch.getHandle().eventLoop().execute(() -> this.userCon.disconnect(g.a().c()));
                    if (g.a().ad() || g.a().ae() && g.a().a()) {
                        g.a().a(inetAddress, F.w);
                    }
                } else {
                    this.ch.getHandle().eventLoop().execute(runnable);
                }
            };
            b b3 = g.a().a(this.getName(), inetAddress.getHostAddress(), true);
            if (b3 == null) {
                g.a().a(new au(this.getName(), inetAddress.getHostAddress(), callback));
            } else {
                callback.done(b3, null);
            }
        };
        boolean bl = aV.a(this.ch.getHandle());
        if (!(!g.a().aj() || this.userCon.isWhitelistedFromAntibot() || g.a().a(this.userCon) || g.a().I() && this.getVersion() >= 735 || g.a().u() && bl)) {
            Y y2;
            boolean bl2;
            int n2 = RANDOM.nextInt(5000) + 1;
            Runnable runnable3 = runnable2 != null ? runnable2 : runnable;
            boolean bl3 = bl2 = this.ch.getHandle() instanceof EpollSocketChannel && !this.ch.isBeingForward() && !bl && !this.hasModifiedFramer() && ((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress().contains(((InetSocketAddress)this.ch.getHandle().remoteAddress()).getAddress().getHostAddress()) && !g.a().a().isUsernameWhitelisted(this.getName()) && !g.a().a().isEntryWhitelisted(((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress());
            if (bl2 && g.a().g() && this.ch.getHandle().isActive() && PipelineUtils.CHANNEL_UTILITY.b(this.ch.getHandle())) {
                EpollTcpInfo epollTcpInfo = ((EpollSocketChannel)this.ch.getHandle()).tcpInfo();
                G g2 = g.a().a(((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress());
                this.fireQuitEvent(this.userCon);
                if (g2.a(F.d, 1) > g.a().ad()) {
                    g.a().a(this.userCon.getAddress(), F.p);
                    g.a().a(this.userCon.getAddress().getAddress());
                } else {
                    this.disconnect(g.a().c(), g.a().M());
                    System.out.println("Disconnected " + this.getName() + ", failed verification (VerifyV2): 'block-potential-proxies-1' [Disable in XCord.yml if incorrect] -> " + (epollTcpInfo.advmss() - epollTcpInfo.sndMss()));
                }
                return;
            }
            Y y3 = y2 = this.getVersion() > 5 ? new W(this, runnable3, this.userCon, n2, this.getVersion()) : new X(this, runnable3, this.userCon, n2, this.getVersion());
            if (this.getVersion() < 47 && g.a().a()) {
                bl2 = false;
            }
            y2.a(bl2 && g.a().X());
            av av2 = new av(System.currentTimeMillis() + (long)g.a().y(), () -> {
                if (!this.ch.isClosed() && !this.ch.isClosing() && y2.a() != null) {
                    G g2 = g.a().a(this.userCon.getAddress().getHostString());
                    if (g2.a(F.d, 1) > g.a().ad()) {
                        g.a().a(this.userCon.getAddress(), F.e, "Timeout");
                        g.a().a(this.userCon.getAddress().getAddress());
                    } else {
                        this.ch.getHandle().eventLoop().execute(() -> {
                            this.fireQuitEvent(this.userCon);
                            this.userCon.disconnect(g.a().d());
                        });
                        if (g.a().a()) {
                            g.a().a().b(this.getName(), F.e, y2.a());
                        } else {
                            System.out.println("Disconnected " + this.getName() + ", failed verification: " + y2.a());
                        }
                    }
                }
            });
            this.ch.getHandle().pipeline().get(HandlerBoss.class).setHandler(y2);
            g.a().a(av2);
        } else if (runnable2 != null) {
            runnable2.run();
        } else {
            runnable.run();
        }
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        if (packetWrapper.packet == null) {
            throw new QuietException("Unexpected packet received during login process! " + BufUtil.dump(packetWrapper.buf, 16));
        }
    }

    @Override
    public void handle(PluginMessage pluginMessage) throws Exception {
        this.relayMessage(pluginMessage);
    }

    @Override
    public void handle(LegacyHandshake legacyHandshake) throws Exception {
        this.legacy = true;
        this.ch.close(this.bungee.getTranslation("outdated_client", this.bungee.getGameVersion()));
    }

    @Override
    public void handle(LegacyPing legacyPing) throws Exception {
        this.legacy = true;
        final boolean bl = legacyPing.isV1_5();
        if (this.lastPreLegacyPingTime + g.a().a() > System.currentTimeMillis()) {
            this.ch.close(bl ? this.preLegacyPingCachedMessage : this.prePreLegacyPingCachedMessage);
            return;
        }
        ServerPing serverPing = new ServerPing(new ServerPing.Protocol(this.bungee.getName() + " " + this.bungee.getGameVersion(), this.bungee.getProtocolVersion()), new ServerPing.Players(this.listener.getMaxPlayers(), this.bungee.getOnlineCount(), null), new TextComponent(TextComponent.fromLegacyText(this.listener.getMotd())), (Favicon)null);
        if (g.a().T()) {
            PipelineUtils.setTimeoutHandler(this.ch.getHandle(), g.a().N());
        }
        Callback<ProxyPingEvent> callback = new Callback<ProxyPingEvent>(){

            @Override
            public void done(ProxyPingEvent proxyPingEvent, Throwable throwable) {
                if (InitialHandler.this.ch.isClosed() || InitialHandler.this.ch.isClosing()) {
                    return;
                }
                ServerPing serverPing = proxyPingEvent.getResponse();
                InitialHandler.this.preLegacyPingCachedMessage = ChatColor.DARK_BLUE + "\u0000" + 127 + '\u0000' + serverPing.getVersion().getName() + '\u0000' + InitialHandler.getFirstLine(serverPing.getDescription()) + '\u0000' + (serverPing.getPlayers() != null ? Integer.valueOf(serverPing.getPlayers().getOnline()) : "-1") + '\u0000' + (serverPing.getPlayers() != null ? Integer.valueOf(serverPing.getPlayers().getMax()) : "-1");
                InitialHandler.this.prePreLegacyPingCachedMessage = ChatColor.stripColor(InitialHandler.getFirstLine(serverPing.getDescription())) + '\u00a7' + (serverPing.getPlayers() != null ? Integer.valueOf(serverPing.getPlayers().getOnline()) : "-1") + '\u00a7' + (serverPing.getPlayers() != null ? Integer.valueOf(serverPing.getPlayers().getMax()) : "-1");
                InitialHandler.this.lastPreLegacyPingTime = System.currentTimeMillis();
                InitialHandler.this.ch.close(bl ? InitialHandler.this.preLegacyPingCachedMessage : InitialHandler.this.prePreLegacyPingCachedMessage);
            }
        };
        this.bungee.getPluginManager().callEvent(new ProxyPingEvent(this, serverPing, callback));
    }

    private static String getFirstLine(String string) {
        int n2 = string.indexOf(10);
        return n2 == -1 ? string : string.substring(0, n2);
    }

    private ServerPing getPingInfo(String string, int n2) {
        return new ServerPing(new ServerPing.Protocol(this.bungee.getName() + " " + this.bungee.getGameVersion(), n2), new ServerPing.Players(this.listener.getMaxPlayers(), this.bungee.getOnlineCount(), null), string, g.a().a() ? BungeeCord.getInstance().config.getCompressedFavicon() : BungeeCord.getInstance().config.getFaviconObject());
    }

    @Override
    public void handle(StatusRequest statusRequest) throws Exception {
        boolean bl;
        boolean bl2;
        boolean bl3;
        ServerInfo serverInfo;
        k.a(this.thisState == State.STATUS, "Not expecting STATUS");
        if (g.a().T()) {
            PipelineUtils.setTimeoutHandler(this.ch.getHandle(), g.a().N());
        }
        String string = (serverInfo = AbstractReconnectHandler.getForcedHost(this)) != null ? serverInfo.getMotd() : this.listener.getMotd();
        final int n2 = ProtocolConstants.SUPPORTED_VERSION_IDS.contains(this.handshake.getProtocolVersion()) ? this.handshake.getProtocolVersion() : this.bungee.getProtocolVersion();
        boolean bl4 = ProtocolConstants.isBeforeOrEq(this.handshake.getProtocolVersion(), 47);
        boolean bl5 = bl3 = g.a().B() && (!g.a().C() || g.a().a());
        if (bl3 && (bl4 ? cachedLegacyPingAge : cachedPingAge) + g.a().a() < System.currentTimeMillis()) {
            bl2 = true;
            bl = false;
        } else {
            bl2 = false;
            bl = bl3;
        }
        Callback<ServerPing> callback = new Callback<ServerPing>(){

            @Override
            public void done(ServerPing serverPing, Throwable throwable) {
                if (throwable != null) {
                    serverPing = InitialHandler.this.getPingInfo(InitialHandler.this.bungee.getTranslation("ping_cannot_connect", new Object[0]), n2);
                    InitialHandler.this.bungee.getLogger().log(Level.WARNING, "Error pinging remote server", throwable);
                }
                Callback<ProxyPingEvent> callback = new Callback<ProxyPingEvent>(){

                    @Override
                    public void done(ProxyPingEvent proxyPingEvent, Throwable throwable) {
                        StatusResponse statusResponse;
                        Gson gson;
                        Gson gson2 = gson = InitialHandler.this.handshake.getProtocolVersion() == 4 ? BungeeCord.getInstance().gsonLegacy : BungeeCord.getInstance().gson;
                        if (InitialHandler.this.bungee.getConnectionThrottle() != null) {
                            InitialHandler.this.bungee.getConnectionThrottle().unthrottle(InitialHandler.this.getSocketAddress());
                        }
                        if (g.a().a() && proxyPingEvent.getResponse().getFaviconObject() != null) {
                            proxyPingEvent.getResponse().setFavicon(BungeeCord.getInstance().config.getCompressedFavicon());
                        }
                        if (ProtocolConstants.isBeforeOrEq(InitialHandler.this.handshake.getProtocolVersion(), 47)) {
                            if (bl) {
                                statusResponse = new StatusResponse(InitialHandler.this.swapJSONProtocol(cachedLegacyStatusResponse.getResponse(), n2));
                            } else {
                                JsonElement jsonElement = gson.toJsonTree(proxyPingEvent.getResponse());
                                k.b(jsonElement.isJsonObject(), "Response is not a JSON object");
                                JsonObject jsonObject = jsonElement.getAsJsonObject();
                                jsonObject.addProperty("description", proxyPingEvent.getResponse().getDescription());
                                statusResponse = new StatusResponse(gson.toJson(jsonElement));
                                if (bl2) {
                                    cachedLegacyPingAge = System.currentTimeMillis();
                                    cachedLegacyStatusResponse = statusResponse;
                                }
                            }
                        } else if (bl) {
                            statusResponse = new StatusResponse(InitialHandler.this.swapJSONProtocol(cachedStatusResponse.getResponse(), n2));
                        } else {
                            statusResponse = new StatusResponse(gson.toJson(proxyPingEvent.getResponse()));
                            if (bl2) {
                                cachedPingAge = System.currentTimeMillis();
                                cachedStatusResponse = statusResponse;
                            }
                        }
                        InitialHandler.this.unsafe.sendPacket(statusResponse);
                    }
                };
                if (!bl) {
                    InitialHandler.this.bungee.getPluginManager().callEvent(new ProxyPingEvent(InitialHandler.this, serverPing, callback));
                } else {
                    callback.done(new ProxyPingEvent(InitialHandler.this, serverPing, callback), null);
                }
            }
        };
        if (serverInfo != null && this.listener.isPingPassthrough() && !bl) {
            ((BungeeServerInfo)serverInfo).ping(callback, this.handshake.getProtocolVersion());
        } else {
            callback.done(this.getPingInfo(string, n2), null);
        }
        this.thisState = State.PING;
    }

    private String swapJSONProtocol(String string, int n2) {
        String string2 = "\"protocol\":";
        int n3 = string.indexOf("\"protocol\":");
        if (n3 > 0) {
            String string3 = string.substring(0, n3 += "\"protocol\":".length());
            int n4 = string3.length() + 1;
            while (Character.isDigit(string.charAt(n4))) {
                ++n4;
            }
            return string3 + n2 + string.substring(n4);
        }
        return "none";
    }

    @Override
    public void handle(PingPacket pingPacket) throws Exception {
        if (!ACCEPT_INVALID_PACKETS) {
            k.a(this.thisState == State.PING, "Not expecting PING");
        }
        this.unsafe.sendPacket(pingPacket);
        this.disconnect("");
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void handle(Handshake handshake) throws Exception {
        Object object;
        k.a(this.thisState == State.HANDSHAKE, "Not expecting HANDSHAKE");
        String string = ((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress();
        if (g.a().T()) {
            PipelineUtils.setTimeoutHandler(this.ch.getHandle(), g.a().N());
        }
        this.latency = (int)(System.currentTimeMillis() - this.connectionTimestamp);
        this.handshake = handshake;
        this.ch.setVersion(handshake.getProtocolVersion());
        this.ch.getHandle().pipeline().remove("legacy-kick");
        B b2 = g.a();
        if (b2.ax() && (handshake.getHost().contains(BungeeCord.serverAddress) || g.a().ay() && (handshake.getHost().contains("localhost") || handshake.getHost().contains("127.0.0.1")))) {
            if (g.a().a()) {
                if (this.ch.getRemoteAddress() != null) {
                    g.a().a(this.ch.getRemoteAddress(), F.c, "(Strict: " + (handshake.getHost().contains("localhost") || handshake.getHost().contains("127.0.0.1")) + ")");
                    PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
                    return;
                }
            } else if (!g.a().a(((InetSocketAddress)this.ch.getRemoteAddress()).getAddress())) {
                BungeeCord.getInstance().getLogger().info(this.ch.getRemoteAddress().toString() + " connected through your IP (Not domain, Abnormal behavior)");
            }
        }
        if (b2.aq() && this.latency >= b2.H()) {
            if (g.a().a()) {
                if (g.a().a(F.h, this.ch, 1, g.a().F(), "Latency: " + this.latency)) {
                    if (b2.ap() && !this.canSendKickMessage()) {
                        this.delayedKickReason = g.a().d().a();
                    } else {
                        this.ch.close();
                        return;
                    }
                }
            } else if (!g.a()) {
                BungeeCord.getInstance().getLogger().info(string + " connected abnormally> block-latency: " + this.latency);
            }
        }
        if (handshake.getHost().contains("\u0000")) {
            if (handshake.getHost().contains("FML")) {
                this.forge = true;
            }
            object = handshake.getHost().split("\u0000", 2);
            handshake.setHost(object[0]);
            this.extraDataInHandshake = "\u0000" + object[1];
        }
        if (handshake.getHost().endsWith(".")) {
            handshake.setHost(handshake.getHost().substring(0, handshake.getHost().length() - 1));
        }
        this.virtualHost = InetSocketAddress.createUnresolved(handshake.getHost(), handshake.getPort());
        if (this.bungee.getPluginManager().getEventBus().isWatchedListenerActive(2)) {
            this.bungee.getPluginManager().callEvent(new PlayerHandshakeEvent(this, handshake));
            if (!string.equals(((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress())) {
                this.ch.setBeingForward(true);
                if (g.a().au()) {
                    g.a().b(((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress());
                }
            }
        }
        if (!this.ch.isBeingForward() && PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle()) && !g.a().h()) {
            PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
            return;
        }
        switch (handshake.getRequestedProtocol()) {
            case 1: {
                if (this.bungee.getConfig().isLogPings() && !g.a()) {
                    this.bungee.getLogger().log(Level.INFO, "{0} has pinged", this);
                }
                this.thisState = State.STATUS;
                this.ch.setProtocol(Protocol.STATUS);
                return;
            }
            case 2: 
            case 3: {
                boolean bl = this.transferred = handshake.getRequestedProtocol() == 3;
                if (BungeeCord.getInstance().getConfig().isLogInitialHandlerConnections() && !g.a()) {
                    this.bungee.getLogger().log(Level.INFO, "{0} has connected", this);
                }
                this.thisState = State.USERNAME;
                this.ch.setProtocol(Protocol.LOGIN);
                if (this.delayedKickReason != null) {
                    this.disconnect(this.delayedKickReason);
                    return;
                }
                object = this.ch.getRemoteAddress();
                if (object != null && !this.ch.isBeingForward()) {
                    int n2;
                    InetSocketAddress inetSocketAddress = (InetSocketAddress)object;
                    InetAddress inetAddress = ((InetSocketAddress)object).getAddress();
                    G g2 = g.a().a(inetAddress.getHostAddress());
                    if (g2.a() > 0 && g.a().a() && (n2 = Math.abs(inetSocketAddress.getPort() - g2.a())) > 4000 && n2 < 10000 && System.currentTimeMillis() - g2.c() < 10000L && g.a().aw()) {
                        InetAddress inetAddress2 = inetSocketAddress.getAddress();
                        this.disconnect(g.a().e(), g.a().M());
                        g.a().a(inetAddress2, g.a().e());
                        g.a().a().b(inetSocketAddress.getAddress().getHostAddress(), F.b, null);
                        return;
                    }
                    if (g2.a(inetAddress)) {
                        this.disconnect(g.a().f(), g.a().M());
                        return;
                    }
                    g2.a(inetSocketAddress.getPort());
                }
                if (ProtocolConstants.SUPPORTED_VERSION_IDS.contains(handshake.getProtocolVersion())) {
                    if (!this.transferred) return;
                    if (!this.bungee.config.isRejectTransfers()) return;
                    this.disconnect(this.bungee.getTranslation("reject_transfer", new Object[0]));
                    return;
                }
                if (handshake.getProtocolVersion() > this.bungee.getProtocolVersion()) {
                    this.disconnect(this.bungee.getTranslation("outdated_server", this.bungee.getGameVersion()));
                    return;
                }
                this.disconnect(this.bungee.getTranslation("outdated_client", this.bungee.getGameVersion()));
                return;
            }
        }
        throw new QuietException("Cannot request protocol " + handshake.getRequestedProtocol());
    }

    @Override
    public void handle(LoginRequest loginRequest) throws Exception {
        int n2;
        Object object;
        k.a(this.thisState == State.USERNAME, "Not expecting USERNAME");
        this.loginRequest = loginRequest;
        if (!this.ch.isBeingForward() && PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle()) && !g.a().h()) {
            PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
            return;
        }
        if (this.getName().length() > 16) {
            this.disconnect(this.bungee.getTranslation("name_too_long", new Object[0]), g.a().M());
            return;
        }
        if (!aS.a(loginRequest.getData(), g.a().aA() || this.onlineMode)) {
            this.disconnect(this.bungee.getTranslation("name_invalid", new Object[0]), g.a().M());
            return;
        }
        if (this.getName().length() < g.a().x()) {
            this.disconnect(g.a().g(), g.a().M());
            return;
        }
        if (g.a().W() && g.a().a() && g.a().t() <= loginRequest.getData().length() && (object = g.a().a().a(loginRequest.getData())) != null) {
            if (g.a().at()) {
                System.out.println("-> NamePatternCheck result: Tested=" + loginRequest.getData() + " Matched=" + ((H.a)object).a() + " %" + ((H.a)object).a());
            }
            if (((H.a)object).a() >= g.a().a() && !g.a().a(this.getName(), ((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress())) {
                String string = ((H.a)object).a() + ":%" + ((H.a)object).a();
                if (g.a().a(F.n, this.ch, 1, g.a().v(), string)) {
                    if (g.a().a()) {
                        PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
                    } else {
                        this.disconnect(g.a().d(), g.a().M());
                        g.a().a().b(this.getName(), F.n, string);
                    }
                }
                return;
            }
        }
        if (g.a().ar() && g.a().a()) {
            int n3 = 0;
            int n4 = 0;
            char[] cArray = loginRequest.getData().toCharArray();
            for (int i2 = 1; i2 < cArray.length; ++i2) {
                char c2 = cArray[i2 - 1];
                char c3 = cArray[i2];
                boolean bl = Character.isDigit(c2);
                boolean bl2 = Character.isDigit(c3);
                if (bl && !bl2) {
                    ++n3;
                }
                if (bl || bl2 || Character.isLowerCase(c2) == Character.isLowerCase(c3)) continue;
                ++n4;
            }
            if (g.a().at()) {
                BungeeCord.getInstance().getLogger().info("Strange-Name Data> randomCases: " + n4 + " randomNumbers: " + n3);
            }
            if (n4 >= g.a().J() && n3 >= g.a().I()) {
                if (g.a().a(F.j, this.ch, 1, g.a().G(), n4 + "/" + n3)) {
                    if (g.a().a()) {
                        PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
                    } else {
                        this.disconnect(g.a().d(), g.a().M());
                    }
                }
                return;
            }
        }
        if (g.a().K() && g.a().a().contains(this.getName())) {
            try {
                object = (InetSocketAddress)this.ch.getRemoteAddress();
                String string = g.a().e();
                this.ch.getHandle().pipeline().get(HandlerBoss.class).replaceIPAddress(string);
                if (g.a().J()) {
                    BungeeCord.getInstance().getLogger().info("XCord spoofed " + ((InetSocketAddress)object).getHostName() + " with " + string + " for " + this.getName());
                }
            }
            catch (Exception exception) {
                System.out.println("Failed to replace IP for " + this.getName());
                exception.printStackTrace();
            }
        }
        if (BungeeCord.getInstance().config.isEnforceSecureProfile() && this.getVersion() < 761) {
            object = loginRequest.getPublicKey();
            if (object == null) {
                this.disconnect(this.bungee.getTranslation("secure_profile_required", new Object[0]));
                return;
            }
            if (Instant.ofEpochMilli(((PlayerPublicKey)object).getExpiry()).isBefore(Instant.now())) {
                this.disconnect(this.bungee.getTranslation("secure_profile_expired", new Object[0]));
                return;
            }
            if (this.getVersion() < 760 && !EncryptionUtil.check((PlayerPublicKey)object, null)) {
                this.disconnect(this.bungee.getTranslation("secure_profile_invalid", new Object[0]));
                return;
            }
        }
        if ((n2 = BungeeCord.getInstance().config.getPlayerLimit()) > 0 && this.bungee.getOnlineCount() > n2) {
            this.disconnect(this.bungee.getTranslation("proxy_full", new Object[0]));
            return;
        }
        if (!this.isOnlineMode() && this.bungee.getPlayer(this.getUniqueId()) != null) {
            this.disconnect(this.bungee.getTranslation("already_connected_proxy", new Object[0]));
            return;
        }
        Callback<PreLoginEvent> callback = new Callback<PreLoginEvent>(){

            @Override
            public void done(PreLoginEvent preLoginEvent, Throwable throwable) {
                if (preLoginEvent.isCancelled()) {
                    BaseComponent baseComponent = preLoginEvent.getReason();
                    InitialHandler.this.disconnect(baseComponent != null ? baseComponent : TextComponent.fromLegacy(InitialHandler.this.bungee.getTranslation("kick_message", new Object[0])));
                    return;
                }
                if (InitialHandler.this.ch.isClosed()) {
                    return;
                }
                if (InitialHandler.this.onlineMode) {
                    InitialHandler.this.thisState = State.ENCRYPT;
                    InitialHandler.this.unsafe().sendPacket(InitialHandler.this.request = EncryptionUtil.encryptRequest());
                } else {
                    InitialHandler.this.thisState = State.FINISHING;
                    InitialHandler.this.finish();
                }
            }
        };
        if (g.a().D() && g.a().a() && !g.a().a(this.getName(), this.getAddress().getAddress().getHostAddress())) {
            this.passthroughThenKick = true;
        }
        if (!this.passthroughThenKick) {
            this.bungee.getPluginManager().callEvent(new PreLoginEvent(this, callback));
        } else {
            this.onlineMode = false;
            this.thisState = State.FINISHING;
            this.finish();
        }
    }

    @Override
    public void handle(EncryptionResponse encryptionResponse) throws Exception {
        Object object2;
        k.a(this.thisState == State.ENCRYPT, "Not expecting ENCRYPT");
        k.a(EncryptionUtil.check(this.loginRequest.getPublicKey(), encryptionResponse, this.request), "Invalid verification");
        this.thisState = State.FINISHING;
        SecretKey secretKey = EncryptionUtil.getSecret(encryptionResponse, this.request);
        if (secretKey instanceof SecretKeySpec && secretKey.getEncoded().length != 16) {
            this.ch.close();
            return;
        }
        BungeeCipher bungeeCipher = EncryptionUtil.getCipher(false, secretKey);
        this.ch.addBefore("frame-decoder", "decrypt", new CipherDecoder(bungeeCipher));
        BungeeCipher bungeeCipher2 = EncryptionUtil.getCipher(true, secretKey);
        this.ch.addBefore("frame-prepender", "encrypt", new CipherEncoder(bungeeCipher2));
        String string = URLEncoder.encode(this.getName(), "UTF-8");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        for (Object object2 : new byte[][]{this.request.getServerId().getBytes("ISO_8859_1"), secretKey.getEncoded(), EncryptionUtil.keys.getPublic().getEncoded()}) {
            messageDigest.update((byte[])object2);
        }
        String string2 = URLEncoder.encode(new BigInteger(messageDigest.digest()).toString(16), "UTF-8");
        String string3 = BungeeCord.getInstance().config.isPreventProxyConnections() && this.getSocketAddress() instanceof InetSocketAddress ? "&ip=" + URLEncoder.encode(this.getAddress().getAddress().getHostAddress(), "UTF-8") : "";
        String string4 = String.format(MOJANG_AUTH_URL, string, string2, string3);
        object2 = new Callback<String>(){

            @Override
            public void done(String string, Throwable throwable) {
                if (throwable == null) {
                    LoginResult loginResult = BungeeCord.getInstance().gson.fromJson(string, LoginResult.class);
                    if (loginResult != null && loginResult.getId() != null) {
                        InitialHandler.this.loginProfile = loginResult;
                        InitialHandler.this.name = loginResult.getName();
                        InitialHandler.this.uniqueId = Util.getUUID(loginResult.getId());
                        InitialHandler.this.finish();
                        return;
                    }
                    InitialHandler.this.disconnect(InitialHandler.this.bungee.getTranslation("offline_mode_player", new Object[0]));
                    if (g.a().at()) {
                        BungeeCord.getInstance().getLogger().info("Failed online-mode validation on " + InitialHandler.this.getName() + ", response: " + string);
                    }
                } else {
                    InitialHandler.this.disconnect(InitialHandler.this.bungee.getTranslation("mojang_fail", new Object[0]));
                    InitialHandler.this.bungee.getLogger().log(Level.SEVERE, "Error authenticating " + InitialHandler.this.getName() + " with minecraft.net", throwable);
                }
            }
        };
        HttpClient.get(string4, this.ch.getHandle().eventLoop(), (Callback<String>)object2);
    }

    private void finish() {
        ProxiedPlayer proxiedPlayer;
        if (this.isOnlineMode()) {
            ProxiedPlayer proxiedPlayer2;
            proxiedPlayer = this.bungee.getPlayer(this.getName());
            if (proxiedPlayer != null) {
                this.disconnect(this.bungee.getTranslation("already_connected_proxy", new Object[0]));
            }
            if ((proxiedPlayer2 = this.bungee.getPlayer(this.getUniqueId())) != null) {
                this.disconnect(this.bungee.getTranslation("already_connected_proxy", new Object[0]));
            }
        } else {
            proxiedPlayer = this.bungee.getPlayer(this.getName());
            if (proxiedPlayer != null) {
                this.disconnect(this.bungee.getTranslation("already_connected_proxy", new Object[0]));
                return;
            }
        }
        this.offlineId = UUID.nameUUIDFromBytes(("OfflinePlayer:" + this.getName()).getBytes(StandardCharsets.UTF_8));
        if (this.uniqueId == null) {
            this.uniqueId = this.offlineId;
        }
        if (BungeeCord.getInstance().config.isEnforceSecureProfile() && this.getVersion() >= 760 && this.getVersion() < 761) {
            boolean bl = false;
            try {
                bl = EncryptionUtil.check(this.loginRequest.getPublicKey(), this.uniqueId);
            }
            catch (GeneralSecurityException generalSecurityException) {
                // empty catch block
            }
            if (!bl) {
                if (g.a().a()) {
                    g.a().a(this.getAddress(), F.r);
                } else {
                    this.disconnect(this.bungee.getTranslation("secure_profile_invalid", new Object[0]));
                }
                return;
            }
        }
        PipelineUtils.setTimeoutHandler(this.ch.getHandle(), BungeeCord.getInstance().config.getTimeout());
        String string = ((InetSocketAddress)this.ch.getRemoteAddress()).getAddress().getHostAddress();
        final boolean bl = g.a().a(this.getName(), string);
        Callback<LoginEvent> callback = new Callback<LoginEvent>(){

            @Override
            public void done(LoginEvent loginEvent, Throwable throwable) {
                if (loginEvent.isCancelled()) {
                    BaseComponent baseComponent = loginEvent.getReason();
                    InitialHandler.this.disconnect(baseComponent != null ? baseComponent : TextComponent.fromLegacy(InitialHandler.this.bungee.getTranslation("kick_message", new Object[0])));
                    return;
                }
                if (InitialHandler.this.ch.isClosed() || InitialHandler.this.ch.isClosing()) {
                    return;
                }
                InitialHandler.this.ch.getHandle().eventLoop().execute(new Runnable(){

                    @Override
                    public void run() {
                        if (!InitialHandler.this.ch.isClosing()) {
                            InitialHandler.this.userCon = new UserConnection(InitialHandler.this.bungee, InitialHandler.this.ch, InitialHandler.this.getName(), InitialHandler.this);
                            InitialHandler.this.userCon.setCompressionThreshold(BungeeCord.getInstance().config.getCompressionThreshold());
                            InitialHandler.this.userCon.setWhitelistedFromAntibot(bl);
                            InitialHandler.this.userCon.setUsingForge(InitialHandler.this.forge);
                            if (InitialHandler.this.getVersion() >= 764) {
                                if (!(!g.a().aj() || InitialHandler.this.userCon.isWhitelistedFromAntibot() || g.a().a(InitialHandler.this.userCon) || g.a().I() && InitialHandler.this.getVersion() >= 735 || g.a().u() && aV.a(InitialHandler.this.ch.getHandle()))) {
                                    InitialHandler.this.thisState = State.CONFIGURING;
                                    InitialHandler.this.unsafe.sendPacket(new LoginSuccess(InitialHandler.this.getUniqueId(), InitialHandler.this.getName(), InitialHandler.this.loginProfile == null ? null : InitialHandler.this.loginProfile.getProperties()));
                                    InitialHandler.this.userCon.setPassedThroughSpoofedServer(true);
                                    return;
                                }
                            } else {
                                InitialHandler.this.unsafe.sendPacket(new LoginSuccess(InitialHandler.this.getUniqueId(), InitialHandler.this.getName(), InitialHandler.this.loginProfile == null ? null : InitialHandler.this.loginProfile.getProperties()));
                                InitialHandler.this.ch.setProtocol(Protocol.GAME);
                            }
                            InitialHandler.this.finish2();
                        }
                    }
                });
            }
        };
        LoginEvent loginEvent = new LoginEvent(this, callback, this.getLoginProfile());
        if (!this.passthroughThenKick) {
            this.bungee.getPluginManager().callEvent(loginEvent);
        } else {
            callback.done(loginEvent, null);
        }
    }

    private boolean hasModifiedFramer() {
        ChannelHandler channelHandler = this.ch.getHandle().pipeline().get("frame-prepender");
        if (channelHandler == null) {
            return false;
        }
        return channelHandler.getClass() != Varint21LengthFieldPrepender.class && channelHandler.getClass() != o.class && channelHandler.getClass() != Varint21LengthFieldExtraBufPrepender.class;
    }

    public void fireQuitEvent(UserConnection userConnection) {
        block3: {
            if (!this.passthroughThenKick && g.a().o()) {
                try {
                    PlayerDisconnectEvent playerDisconnectEvent = new PlayerDisconnectEvent(userConnection);
                    BungeeCord.getInstance().getPluginManager().callEvent(playerDisconnectEvent);
                }
                catch (Exception exception) {
                    if (!g.a().at()) break block3;
                    exception.printStackTrace();
                }
            }
        }
    }

    @Override
    public void handle(LoginPayloadResponse loginPayloadResponse) throws Exception {
        if (g.a().a()) {
            PipelineUtils.CHANNEL_UTILITY.a(this.ch.getChannel());
        } else {
            this.disconnect("Unexpected custom LoginPayloadResponse");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void handle(CookieResponse cookieResponse) {
        CookieFuture cookieFuture;
        Queue<CookieFuture> queue = this.requestedCookies;
        synchronized (queue) {
            cookieFuture = this.requestedCookies.peek();
            if (cookieFuture != null) {
                if (cookieFuture.cookie.equals(cookieResponse.getCookie())) {
                    k.a(cookieFuture == this.requestedCookies.poll(), "requestedCookies queue mismatch");
                } else {
                    cookieFuture = null;
                }
            }
        }
        if (cookieFuture != null) {
            cookieFuture.getFuture().complete(cookieResponse.getData());
            throw CancelSendSignal.INSTANCE;
        }
    }

    @Override
    public void disconnect(String string) {
        if (this.canSendKickMessage()) {
            this.disconnect(TextComponent.fromLegacy(string));
        } else {
            this.ch.close();
        }
    }

    @Override
    public void disconnect(BaseComponent ... baseComponentArray) {
        this.disconnect(TextComponent.fromArray(baseComponentArray));
    }

    public void disconnect(String string, int n2) {
        if (g.a().a()) {
            PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
        } else {
            this.disconnect(string);
        }
    }

    public void disconnect(h h2, int n2) {
        if (g.a().a() && g.a().c() > 150) {
            PipelineUtils.CHANNEL_UTILITY.a(this.ch.getHandle());
        } else if (this.canSendKickMessage()) {
            this.ch.delayedClose(new Kick(h2.a()[0]));
        } else {
            this.ch.close();
        }
    }

    @Override
    public void disconnect(BaseComponent baseComponent) {
        if (this.canSendKickMessage()) {
            this.ch.delayedClose(new Kick(baseComponent));
        } else {
            this.ch.close();
        }
    }

    @Override
    public String getName() {
        return this.name != null ? this.name : (this.loginRequest == null ? null : this.loginRequest.getData());
    }

    @Override
    public int getVersion() {
        return this.handshake == null ? -1 : this.handshake.getProtocolVersion();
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
    public Connection.Unsafe unsafe() {
        return this.unsafe;
    }

    @Override
    public void setOnlineMode(boolean bl) {
        k.a(this.thisState == State.USERNAME, "Can only set online mode status whilst state is username");
        this.onlineMode = bl;
    }

    @Override
    public void setUniqueId(UUID uUID) {
        this.uniqueId = uUID;
    }

    @Override
    public String getUUID() {
        return UUIDUtils.undash(this.uniqueId.toString());
    }

    @Override
    public String toString() {
        return "[" + this.getSocketAddress() + (this.getName() != null ? "|" + this.getName() : "") + "] <-> InitialHandler";
    }

    @Override
    public boolean isConnected() {
        return !this.ch.isClosed();
    }

    public ChannelWrapper getChannel() {
        return this.ch;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CompletableFuture<byte[]> retrieveCookie(String string) {
        k.a(this.getVersion() >= 766, "Cookies are only supported in 1.20.5 and above");
        k.a(this.loginRequest != null, "Cannot retrieve cookies for status or legacy connections");
        if (string.indexOf(58) == -1) {
            string = "minecraft:" + string;
        }
        CompletableFuture<byte[]> completableFuture = new CompletableFuture<byte[]>();
        Queue<CookieFuture> queue = this.requestedCookies;
        synchronized (queue) {
            this.requestedCookies.add(new CookieFuture(string, completableFuture));
        }
        this.unsafe.sendPacket(new CookieRequest(string));
        return completableFuture;
    }

    public InitialHandler(BungeeCord bungeeCord, ListenerInfo listenerInfo) {
        this.onlineMode = BungeeCord.getInstance().config.isOnlineMode();
        this.extraDataInHandshake = "";
        this.delayedKickReason = null;
        this.connectionTimestamp = System.currentTimeMillis();
        this.latency = -1;
        this.forge = false;
        this.passthroughThenKick = false;
        this.lastPreLegacyPingTime = -1L;
        this.preLegacyPingCachedMessage = null;
        this.prePreLegacyPingCachedMessage = null;
        this.bungee = bungeeCord;
        this.listener = listenerInfo;
    }

    @Override
    public ListenerInfo getListener() {
        return this.listener;
    }

    public Handshake getHandshake() {
        return this.handshake;
    }

    public LoginRequest getLoginRequest() {
        return this.loginRequest;
    }

    public Set<String> getRegisteredChannels() {
        return this.registeredChannels;
    }

    public PluginMessage getBrandMessage() {
        return this.brandMessage;
    }

    @Override
    public boolean isOnlineMode() {
        return this.onlineMode;
    }

    @Override
    public InetSocketAddress getVirtualHost() {
        return this.virtualHost;
    }

    @Override
    public UUID getUniqueId() {
        return this.uniqueId;
    }

    public UUID getOfflineId() {
        return this.offlineId;
    }

    public LoginResult getLoginProfile() {
        return this.loginProfile;
    }

    @Override
    public boolean isLegacy() {
        return this.legacy;
    }

    public String getExtraDataInHandshake() {
        return this.extraDataInHandshake;
    }

    @Override
    public boolean isTransferred() {
        return this.transferred;
    }

    private static enum State {
        HANDSHAKE,
        STATUS,
        PING,
        USERNAME,
        ENCRYPT,
        FINISHING,
        CONFIGURING;

    }

    public static class CookieFuture {
        private String cookie;
        private CompletableFuture<byte[]> future;

        public String getCookie() {
            return this.cookie;
        }

        public CompletableFuture<byte[]> getFuture() {
            return this.future;
        }

        public void setCookie(String string) {
            this.cookie = string;
        }

        public void setFuture(CompletableFuture<byte[]> completableFuture) {
            this.future = completableFuture;
        }

        public String toString() {
            return "InitialHandler.CookieFuture(cookie=" + this.getCookie() + ", future=" + this.getFuture() + ")";
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof CookieFuture)) {
                return false;
            }
            CookieFuture cookieFuture = (CookieFuture)object;
            if (!cookieFuture.canEqual(this)) {
                return false;
            }
            String string = this.getCookie();
            String string2 = cookieFuture.getCookie();
            if (string == null ? string2 != null : !string.equals(string2)) {
                return false;
            }
            CompletableFuture<byte[]> completableFuture = this.getFuture();
            CompletableFuture<byte[]> completableFuture2 = cookieFuture.getFuture();
            return !(completableFuture == null ? completableFuture2 != null : !completableFuture.equals(completableFuture2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof CookieFuture;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            String string = this.getCookie();
            n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
            CompletableFuture<byte[]> completableFuture = this.getFuture();
            n3 = n3 * 59 + (completableFuture == null ? 43 : completableFuture.hashCode());
            return n3;
        }

        public CookieFuture(String string, CompletableFuture<byte[]> completableFuture) {
            this.cookie = string;
            this.future = completableFuture;
        }
    }
}

