/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.ServerConnection;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.event.ServerConnectedEvent;
import net.md_5.bungee.api.event.ServerKickEvent;
import net.md_5.bungee.api.event.ServerSwitchEvent;
import net.md_5.bungee.api.score.Objective;
import net.md_5.bungee.api.score.Score;
import net.md_5.bungee.api.score.Scoreboard;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.connection.DownstreamBridge;
import net.md_5.bungee.connection.LoginResult;
import net.md_5.bungee.entitymap.EntityMap;
import net.md_5.bungee.entitymap.EntityMap_Dummy;
import net.md_5.bungee.forge.ForgeServerHandler;
import net.md_5.bungee.forge.ForgeUtils;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Either;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Property;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.BossBar;
import net.md_5.bungee.protocol.packet.CookieRequest;
import net.md_5.bungee.protocol.packet.CookieResponse;
import net.md_5.bungee.protocol.packet.EncryptionRequest;
import net.md_5.bungee.protocol.packet.EntityStatus;
import net.md_5.bungee.protocol.packet.GameState;
import net.md_5.bungee.protocol.packet.Handshake;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.Login;
import net.md_5.bungee.protocol.packet.LoginPayloadRequest;
import net.md_5.bungee.protocol.packet.LoginPayloadResponse;
import net.md_5.bungee.protocol.packet.LoginRequest;
import net.md_5.bungee.protocol.packet.LoginSuccess;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.Respawn;
import net.md_5.bungee.protocol.packet.ScoreboardObjective;
import net.md_5.bungee.protocol.packet.ScoreboardScore;
import net.md_5.bungee.protocol.packet.ScoreboardScoreReset;
import net.md_5.bungee.protocol.packet.SetCompression;
import net.md_5.bungee.protocol.packet.StartConfiguration;
import net.md_5.bungee.protocol.packet.Team;
import net.md_5.bungee.protocol.packet.ViewDistance;
import net.md_5.bungee.util.AddressUtil;
import net.md_5.bungee.util.QuietException;

public class ServerConnector
extends PacketHandler {
    private final ProxyServer bungee;
    private ChannelWrapper ch;
    private final UserConnection user;
    private final BungeeServerInfo target;
    private State thisState = State.LOGIN_SUCCESS;
    private ForgeServerHandler handshakeHandler;
    private boolean obsolete;

    @Override
    public void exception(Throwable throwable) throws Exception {
        if (this.obsolete) {
            return;
        }
        String string = "Exception Connecting:" + Util.exception(throwable);
        if (this.user.getServer() == null) {
            this.user.disconnect(string);
        } else {
            this.user.sendMessage(ChatColor.RED + string);
        }
    }

    @Override
    public void connected(ChannelWrapper channelWrapper) throws Exception {
        this.ch = channelWrapper;
        this.handshakeHandler = new ForgeServerHandler(this.user, this.ch, this.target);
        Handshake handshake = this.user.getPendingConnection().getHandshake();
        Handshake handshake2 = new Handshake(handshake.getProtocolVersion(), handshake.getHost(), handshake.getPort(), 2);
        if (BungeeCord.getInstance().config.isIpForward() && this.user.getSocketAddress() instanceof InetSocketAddress) {
            String string = handshake2.getHost() + "\u0000" + AddressUtil.sanitizeAddress(this.user.getAddress()) + "\u0000" + this.user.getUUID();
            LoginResult loginResult = this.user.getPendingConnection().getLoginProfile();
            Property[] propertyArray = new Property[]{};
            if (loginResult != null && loginResult.getProperties() != null && loginResult.getProperties().length > 0) {
                propertyArray = loginResult.getProperties();
            }
            if ((!g.a().E() || this.user.getPendingConnection().getVersion() > 47) && this.user.getForgeClientHandler().isFmlTokenInHandshake()) {
                Property[] propertyArray2 = Arrays.copyOf(propertyArray, propertyArray.length + 2);
                propertyArray2[propertyArray2.length - 2] = new Property("forgeClient", "true", null);
                propertyArray2[propertyArray2.length - 1] = new Property("extraData", this.user.getExtraDataInHandshake().replaceAll("\u0000", "\u0001"), "");
                propertyArray = propertyArray2;
            }
            if (propertyArray.length > 0) {
                string = string + "\u0000" + BungeeCord.getInstance().gson.toJson(propertyArray);
            }
            aA.a(string);
            handshake2.setHost(string);
        } else if (!this.user.getExtraDataInHandshake().isEmpty()) {
            handshake2.setHost(handshake2.getHost() + this.user.getExtraDataInHandshake());
        }
        channelWrapper.write(handshake2);
        channelWrapper.setProtocol(Protocol.LOGIN);
        channelWrapper.write(new LoginRequest(this.user.getName(), null, this.user.getUniqueId()));
    }

    @Override
    public void disconnected(ChannelWrapper channelWrapper) throws Exception {
        this.user.getPendingConnects().remove(this.target);
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        if (packetWrapper.packet == null) {
            // empty if block
        }
    }

    @Override
    public void handle(LoginSuccess loginSuccess) throws Exception {
        Preconditions.checkState(this.thisState == State.LOGIN_SUCCESS, "Not expecting LOGIN_SUCCESS");
        if (this.user.getPendingConnection().getVersion() >= 764) {
            ServerConnection serverConnection = new ServerConnection(this.ch, this.target);
            this.cutThrough(serverConnection);
        } else {
            this.ch.setProtocol(Protocol.GAME);
            this.thisState = State.LOGIN;
        }
        if ((this.user.getServer() != null || this.user.isPassedThroughSpoofedServer()) && this.user.getForgeClientHandler().isHandshakeComplete() && this.user.getServer().isForgeServer()) {
            this.user.getForgeClientHandler().resetHandshake();
        }
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(SetCompression setCompression) throws Exception {
        this.ch.setCompressionThreshold(setCompression.getThreshold());
    }

    @Override
    public void handle(CookieRequest cookieRequest) throws Exception {
        this.user.retrieveCookie(cookieRequest.getCookie()).thenAccept(byArray -> this.ch.write(new CookieResponse(cookieRequest.getCookie(), (byte[])byArray)));
    }

    @Override
    public void handle(Login login) throws Exception {
        Preconditions.checkState(this.thisState == State.LOGIN, "Not expecting LOGIN");
        ServerConnection serverConnection = new ServerConnection(this.ch, this.target);
        ServerConnector.handleLogin(this.bungee, this.ch, this.user, this.target, this.handshakeHandler, serverConnection, login);
        this.cutThrough(serverConnection);
    }

    private void cutThrough(ServerConnection serverConnection) {
        LoginResult loginResult;
        if (!this.user.isActive()) {
            serverConnection.disconnect("Quitting");
            if (!g.a()) {
                this.bungee.getLogger().log(Level.WARNING, "[{0}] No client connected for pending server!", this.user);
            }
            return;
        }
        if (this.user.getPendingConnection().getVersion() >= 764) {
            if (this.user.getServer() != null || this.user.isPassedThroughSpoofedServer()) {
                this.user.unsafe().sendPacket(new StartConfiguration());
            } else {
                loginResult = this.user.getPendingConnection().getLoginProfile();
                this.user.unsafe().sendPacket(new LoginSuccess(this.user.getUniqueId(), this.user.getName(), loginResult == null ? null : loginResult.getProperties()));
                this.user.getCh().setEncodeProtocol(Protocol.CONFIGURATION);
            }
        }
        if (this.user.getServer() != null) {
            this.user.getServer().setObsolete(true);
            this.user.getServer().disconnect("Quitting");
        }
        if (this.user.isJoinRequiresRewrite()) {
            this.user.setJoinRequiresRewrite(false);
            this.user.setEntityRewrite(EntityMap_Dummy.INSTANCE);
        }
        this.target.addPlayer(this.user);
        this.user.getPendingConnects().remove(this.target);
        this.user.setServerJoinQueue(null);
        this.user.setDimensionChange(false);
        loginResult = this.user.getServer() == null ? null : this.user.getServer().getInfo();
        this.user.setServer(serverConnection);
        this.ch.getHandle().pipeline().get(HandlerBoss.class).setHandler(new DownstreamBridge(this.bungee, this.user, serverConnection));
        this.bungee.getPluginManager().callEvent(new ServerSwitchEvent(this.user, (ServerInfo)((Object)loginResult)));
        this.thisState = State.FINISHED;
        throw CancelSendSignal.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void handleLogin(ProxyServer proxyServer, ChannelWrapper channelWrapper, UserConnection userConnection, BungeeServerInfo bungeeServerInfo, ForgeServerHandler forgeServerHandler, ServerConnection serverConnection, Login login) throws Exception {
        Set<String> set;
        if (userConnection.isJoinRequiresRewrite()) {
            userConnection.setEntityRewrite(EntityMap.getEntityMap(userConnection.getPendingConnection().getVersion(), true));
        }
        ServerConnectedEvent serverConnectedEvent = new ServerConnectedEvent(userConnection, serverConnection);
        if (serverConnection.isForgeServer() && userConnection.isForgeUser()) {
            ((MinecraftDecoder)serverConnection.getCh().getHandle().pipeline().get("packet-decoder")).setSupportsForge(true);
            ((MinecraftDecoder)userConnection.getCh().getHandle().pipeline().get("packet-decoder")).setSupportsForge(true);
        }
        proxyServer.getPluginManager().callEvent(serverConnectedEvent);
        channelWrapper.write(BungeeCord.getInstance().registerChannels(userConnection.getPendingConnection().getVersion()));
        Queue<DefinedPacket> queue = bungeeServerInfo.getPacketQueue();
        Object object = queue;
        synchronized (object) {
            while (!queue.isEmpty()) {
                channelWrapper.write(queue.poll());
            }
        }
        object = userConnection.getPendingConnection().getBrandMessage();
        if (object != null) {
            channelWrapper.write(object);
        }
        if (!(set = userConnection.getPendingConnection().getRegisteredChannels()).isEmpty()) {
            channelWrapper.write(new PluginMessage(userConnection.getPendingConnection().getVersion() >= 393 ? "minecraft:register" : "REGISTER", Joiner.on("\u0000").join(set).getBytes(StandardCharsets.UTF_8), false));
        }
        if (!userConnection.isDisableEntityMetadataRewrite() && userConnection.getSettings() != null) {
            channelWrapper.write(userConnection.getSettings());
        }
        if (userConnection.getForgeClientHandler().getClientModList() == null && !userConnection.getForgeClientHandler().isHandshakeComplete()) {
            userConnection.getForgeClientHandler().setHandshakeComplete();
        }
        if (userConnection.getServer() == null && !userConnection.isPassedThroughSpoofedServer() || !(login.getDimension() instanceof Integer)) {
            userConnection.setClientEntityId(login.getEntityId());
            userConnection.setServerEntityId(login.getEntityId());
            Login login2 = new Login(login.getEntityId(), login.isHardcore(), login.getGameMode(), login.getPreviousGameMode(), login.getWorldNames(), login.getDimensions(), login.getDimension(), login.getWorldName(), login.getSeed(), login.getDifficulty(), (byte)userConnection.getPendingConnection().getListener().getTabListSize(), login.getLevelType(), login.getViewDistance(), login.getSimulationDistance(), login.isReducedDebugInfo(), login.isNormalRespawn(), login.isLimitedCrafting(), login.isDebug(), login.isFlat(), login.getDeathLocation(), login.getPortalCooldown(), login.isSecureProfile());
            userConnection.unsafe().sendPacket(login2);
            if (userConnection.getDimension() != null || userConnection.isPassedThroughSpoofedServer()) {
                if (userConnection.getDimension() != null) {
                    userConnection.getTabListHandler().onServerChange();
                    userConnection.getServerSentScoreboard().clear();
                    for (UUID uUID : userConnection.getSentBossBars()) {
                        userConnection.unsafe().sendPacketQueued(new BossBar(uUID, 1));
                    }
                    userConnection.getSentBossBars().clear();
                }
                userConnection.unsafe().sendPacket(new Respawn(login.getDimension(), login.getWorldName(), login.getSeed(), login.getDifficulty(), login.getGameMode(), login.getPreviousGameMode(), login.getLevelType(), login.isDebug(), login.isFlat(), 0, login.getDeathLocation(), login.getPortalCooldown()));
            } else {
                String string = proxyServer.getName() + " (" + proxyServer.getVersion() + ")";
                if (ProtocolConstants.isBeforeOrEq(userConnection.getPendingConnection().getVersion(), 5)) {
                    userConnection.unsafe().sendPacket(new PluginMessage("MC|Brand", string.getBytes(StandardCharsets.UTF_8), forgeServerHandler.isServerForge()));
                } else {
                    userConnection.unsafe().sendPacket(BungeeCord.getInstance().registerChannels(userConnection.getPendingConnection().getVersion()));
                    ByteBuf byteBuf = ByteBufAllocator.DEFAULT.heapBuffer();
                    DefinedPacket.writeString(string, byteBuf);
                    userConnection.unsafe().sendPacket(new PluginMessage(userConnection.getPendingConnection().getVersion() >= 393 ? "minecraft:brand" : "MC|Brand", byteBuf, forgeServerHandler != null && forgeServerHandler.isServerForge()));
                    byteBuf.release();
                }
            }
            userConnection.setDimension(login.getDimension());
        } else {
            if (userConnection.getServer() != null) {
                userConnection.getServer().setObsolete(true);
            }
            userConnection.getTabListHandler().onServerChange();
            Scoreboard scoreboard = userConnection.getServerSentScoreboard();
            if (!userConnection.isDisableEntityMetadataRewrite()) {
                for (Objective object2 : scoreboard.getObjectives()) {
                    userConnection.unsafe().sendPacket(new ScoreboardObjective(object2.getName(), userConnection.getPendingConnection().getVersion() >= 393 ? Either.right(ComponentSerializer.deserialize(object2.getValue())) : Either.left(object2.getValue()), ScoreboardObjective.HealthDisplay.fromString(object2.getType()), 1, null));
                }
                for (Score score : scoreboard.getScores()) {
                    if (userConnection.getPendingConnection().getVersion() >= 765) {
                        userConnection.unsafe().sendPacket(new ScoreboardScoreReset(score.getItemName(), null));
                        continue;
                    }
                    userConnection.unsafe().sendPacket(new ScoreboardScore(score.getItemName(), 1, score.getScoreName(), score.getValue(), null, null));
                }
                for (net.md_5.bungee.api.score.Team team : scoreboard.getTeams()) {
                    userConnection.unsafe().sendPacket(new Team(team.getName()));
                }
            }
            scoreboard.clear();
            for (UUID uUID : userConnection.getSentBossBars()) {
                userConnection.unsafe().sendPacketQueued(new BossBar(uUID, 1));
            }
            userConnection.getSentBossBars().clear();
            userConnection.unsafe().sendPacket(new EntityStatus(userConnection.getClientEntityId(), login.isReducedDebugInfo() ? (byte)22 : 23));
            if (userConnection.getPendingConnection().getVersion() >= 573) {
                userConnection.unsafe().sendPacket(new GameState(11, login.isNormalRespawn() ? 0.0f : 1.0f));
            }
            userConnection.setDimensionChange(true);
            if (!userConnection.isDisableEntityMetadataRewrite() && login.getDimension() == userConnection.getDimension()) {
                userConnection.unsafe().sendPacket(new Respawn((Integer)login.getDimension() >= 0 ? -1 : 0, login.getWorldName(), login.getSeed(), login.getDifficulty(), login.getGameMode(), login.getPreviousGameMode(), login.getLevelType(), login.isDebug(), login.isFlat(), 0, login.getDeathLocation(), login.getPortalCooldown()));
            }
            userConnection.setServerEntityId(login.getEntityId());
            if (userConnection.isDisableEntityMetadataRewrite() || userConnection.isPassedThroughSpoofedServer()) {
                userConnection.setClientEntityId(login.getEntityId());
                if (login.getDimension() != userConnection.getDimension()) {
                    userConnection.unsafe().sendPacket(new Respawn((Integer)login.getDimension() >= 0 ? -1 : 0, login.getWorldName(), login.getSeed(), login.getDifficulty(), login.getGameMode(), login.getPreviousGameMode(), login.getLevelType(), login.isDebug(), login.isFlat(), 0, login.getDeathLocation(), login.getPortalCooldown()));
                }
                Login login3 = new Login(login.getEntityId(), login.isHardcore(), login.getGameMode(), login.getPreviousGameMode(), login.getWorldNames(), login.getDimensions(), login.getDimension(), login.getWorldName(), login.getSeed(), login.getDifficulty(), (byte)userConnection.getPendingConnection().getListener().getTabListSize(), login.getLevelType(), login.getViewDistance(), login.getSimulationDistance(), login.isReducedDebugInfo(), login.isNormalRespawn(), login.isLimitedCrafting(), login.isDebug(), login.isFlat(), login.getDeathLocation(), login.getPortalCooldown(), login.isSecureProfile());
                userConnection.unsafe().sendPacket(login3);
                if (login.getDimension() == userConnection.getDimension()) {
                    userConnection.unsafe().sendPacket(new Respawn((Integer)login.getDimension() >= 0 ? -1 : 0, login.getWorldName(), login.getSeed(), login.getDifficulty(), login.getGameMode(), login.getPreviousGameMode(), login.getLevelType(), login.isDebug(), login.isFlat(), 0, login.getDeathLocation(), login.getPortalCooldown()));
                }
            }
            userConnection.unsafe().sendPacket(new Respawn(login.getDimension(), login.getWorldName(), login.getSeed(), login.getDifficulty(), login.getGameMode(), login.getPreviousGameMode(), login.getLevelType(), login.isDebug(), login.isFlat(), 0, login.getDeathLocation(), login.getPortalCooldown()));
            if (userConnection.getPendingConnection().getVersion() >= 477) {
                userConnection.unsafe().sendPacket(new ViewDistance(login.getViewDistance()));
            }
            userConnection.setDimension(login.getDimension());
            if (userConnection.getServer() != null) {
                userConnection.getServer().disconnect("Quitting");
            }
        }
    }

    @Override
    public void handle(EncryptionRequest encryptionRequest) throws Exception {
        throw new QuietException("Server is online mode!");
    }

    @Override
    public void handle(Kick kick) throws Exception {
        ServerInfo serverInfo = this.user.updateAndGetNextServer(this.target);
        ServerKickEvent serverKickEvent = new ServerKickEvent((ProxiedPlayer)this.user, (ServerInfo)this.target, new BaseComponent[]{kick.getMessage()}, serverInfo, ServerKickEvent.State.CONNECTING, ServerKickEvent.Cause.SERVER);
        if (serverKickEvent.getKickReason().toLowerCase(Locale.ROOT).contains("outdated") && serverInfo != null) {
            serverKickEvent.setCancelled(true);
        }
        if (!this.user.isPassedThroughSpoofedServer()) {
            this.bungee.getPluginManager().callEvent(serverKickEvent);
        }
        if (serverKickEvent.isCancelled() && serverKickEvent.getCancelServer() != null) {
            this.obsolete = true;
            this.user.connect(serverKickEvent.getCancelServer(), ServerConnectEvent.Reason.KICK_REDIRECT);
            throw CancelSendSignal.INSTANCE;
        }
        String string = this.bungee.getTranslation("connect_kick", this.target.getName(), serverKickEvent.getKickReason());
        if (this.user.isDimensionChange()) {
            this.user.disconnect(string);
        } else if (this.user.isPassedThroughSpoofedServer() || this.user.getServer() == null || this.user.getServer() instanceof v) {
            this.user.disconnect(string);
        } else {
            this.user.sendMessage(string);
        }
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(PluginMessage pluginMessage) throws Exception {
        if (BungeeCord.getInstance().config.isForgeSupport()) {
            if (pluginMessage.getTag().equals("REGISTER")) {
                Set<String> set = ForgeUtils.readRegisteredChannels(pluginMessage);
                boolean bl = false;
                for (String string : set) {
                    if (!string.equals("FML|HS")) continue;
                    if ((this.user.getServer() != null || this.user.isPassedThroughSpoofedServer()) && this.user.getForgeClientHandler().isHandshakeComplete()) {
                        this.user.getForgeClientHandler().resetHandshake();
                    }
                    bl = true;
                    break;
                }
                if (bl && !this.handshakeHandler.isServerForge()) {
                    this.handshakeHandler.setServerAsForgeServer();
                    this.user.setForgeServerHandler(this.handshakeHandler);
                }
            }
            if (pluginMessage.getTag().equals("FML|HS") || pluginMessage.getTag().equals("FORGE")) {
                this.handshakeHandler.handle(pluginMessage);
                if (this.user.getForgeClientHandler().checkUserOutdated()) {
                    this.ch.close();
                    this.user.getPendingConnects().remove(this.target);
                }
                throw CancelSendSignal.INSTANCE;
            }
        }
        this.user.unsafe().sendPacket(pluginMessage);
    }

    @Override
    public String toString() {
        return "[" + this.user.getName() + "|" + this.user.getAddress() + "] <-> ServerConnector [" + this.target.getName() + "]";
    }

    @Override
    public void handle(LoginPayloadRequest loginPayloadRequest) {
        this.ch.write(new LoginPayloadResponse(loginPayloadRequest.getId(), null));
    }

    public ServerConnector(ProxyServer proxyServer, UserConnection userConnection, BungeeServerInfo bungeeServerInfo) {
        this.bungee = proxyServer;
        this.user = userConnection;
        this.target = bungeeServerInfo;
    }

    public ForgeServerHandler getHandshakeHandler() {
        return this.handshakeHandler;
    }

    private static enum State {
        LOGIN_SUCCESS,
        ENCRYPT_RESPONSE,
        LOGIN,
        FINISHED;

    }
}

