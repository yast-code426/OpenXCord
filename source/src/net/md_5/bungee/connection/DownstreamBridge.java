/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.connection;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.tree.CommandNode;
import io.github.waterfallmc.waterfall.event.ProxyDefineCommandsEvent;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.unix.DomainSocketAddress;
import java.io.DataInput;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.md_5.bungee.ServerConnection;
import net.md_5.bungee.ServerConnector;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.event.ServerDisconnectEvent;
import net.md_5.bungee.api.event.ServerKickEvent;
import net.md_5.bungee.api.event.TabCompleteResponseEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.score.Objective;
import net.md_5.bungee.api.score.Position;
import net.md_5.bungee.api.score.Score;
import net.md_5.bungee.api.score.Scoreboard;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.entitymap.EntityMap;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.BossBar;
import net.md_5.bungee.protocol.packet.Commands;
import net.md_5.bungee.protocol.packet.EntityEffect;
import net.md_5.bungee.protocol.packet.EntityRemoveEffect;
import net.md_5.bungee.protocol.packet.KeepAlive;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.Login;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.Respawn;
import net.md_5.bungee.protocol.packet.ScoreboardDisplay;
import net.md_5.bungee.protocol.packet.ScoreboardObjective;
import net.md_5.bungee.protocol.packet.ScoreboardScore;
import net.md_5.bungee.protocol.packet.ScoreboardScoreReset;
import net.md_5.bungee.protocol.packet.ServerData;
import net.md_5.bungee.protocol.packet.SetCompression;
import net.md_5.bungee.protocol.packet.TabCompleteResponse;
import net.md_5.bungee.protocol.packet.Team;
import net.md_5.bungee.tab.TabList;

public class DownstreamBridge
extends PacketHandler {
    private static final com.mojang.brigadier.Command DUMMY_COMMAND = commandContext -> 0;
    private final ProxyServer bungee;
    private final UserConnection con;
    private final ServerConnection server;
    private boolean receivedLogin;

    @Override
    public void exception(Throwable throwable) throws Exception {
        if (this.server.isObsolete()) {
            return;
        }
        if (g.a().an()) {
            throwable.printStackTrace();
        }
        ServerInfo serverInfo = this.con.updateAndGetNextServer(this.server.getInfo());
        ServerKickEvent serverKickEvent = this.bungee.getPluginManager().callEvent(new ServerKickEvent((ProxiedPlayer)this.con, (ServerInfo)this.server.getInfo(), TextComponent.fromLegacy(this.bungee.getTranslation("server_went_down", new Object[0])), serverInfo, ServerKickEvent.State.CONNECTED, ServerKickEvent.Cause.EXCEPTION));
        if (serverKickEvent.isCancelled() && serverKickEvent.getCancelServer() != null) {
            this.server.setObsolete(true);
            this.con.connectNow(serverKickEvent.getCancelServer(), ServerConnectEvent.Reason.SERVER_DOWN_REDIRECT);
        } else {
            this.con.disconnect0(serverKickEvent.getReason());
        }
    }

    @Override
    public void disconnected(ChannelWrapper channelWrapper) throws Exception {
        Object object;
        this.server.getInfo().removePlayer(this.con);
        if (this.bungee.getReconnectHandler() != null) {
            this.bungee.getReconnectHandler().setServer(this.con);
        }
        if (!this.server.isObsolete()) {
            object = this.con.updateAndGetNextServer(this.server.getInfo());
            ServerKickEvent serverKickEvent = this.bungee.getPluginManager().callEvent(new ServerKickEvent((ProxiedPlayer)this.con, (ServerInfo)this.server.getInfo(), TextComponent.fromLegacy(this.bungee.getTranslation("lost_connection", new Object[0])), (ServerInfo)object, ServerKickEvent.State.CONNECTED, ServerKickEvent.Cause.LOST_CONNECTION));
            if (serverKickEvent.isCancelled() && serverKickEvent.getCancelServer() != null) {
                this.server.setObsolete(true);
                this.con.connectNow(serverKickEvent.getCancelServer());
            } else {
                this.con.disconnect0(serverKickEvent.getReason());
            }
        }
        object = new ServerDisconnectEvent(this.con, this.server.getInfo());
        this.bungee.getPluginManager().callEvent(object);
    }

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        return !this.server.isObsolete();
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        EntityMap entityMap = this.con.getEntityRewrite();
        if (entityMap != null && this.con.getCh().getEncodeProtocol() == Protocol.GAME) {
            entityMap.rewriteClientbound(packetWrapper.buf, this.con.getServerEntityId(), this.con.getClientEntityId(), this.con.getPendingConnection().getVersion());
        }
        this.con.appendBufferedPacket(packetWrapper);
    }

    @Override
    public void handle(Login login) throws Exception {
        Preconditions.checkState(!this.receivedLogin, "Not expecting login");
        this.receivedLogin = true;
        ServerConnector.handleLogin(this.bungee, this.server.getCh(), this.con, this.server.getInfo(), null, this.server, login);
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void readCompleted() throws Exception {
        this.con.flush();
    }

    @Override
    public void handle(KeepAlive keepAlive) throws Exception {
        int n2 = this.bungee.getConfig().getTimeout();
        if (n2 <= 0 || this.server.getKeepAlives().size() < n2 / 50) {
            this.server.getKeepAlives().add(new ServerConnection.KeepAliveData(keepAlive.getRandomId(), System.currentTimeMillis()));
        }
    }

    @Override
    public void handle(PlayerListItem playerListItem) throws Exception {
        boolean bl = this.bungee.getConfig().isDisableTabListRewrite() && this.con.getPendingConnection().getVersion() > 5;
        this.con.getTabListHandler().onUpdate(bl ? playerListItem : TabList.rewrite(playerListItem));
        if (!bl) {
            throw CancelSendSignal.INSTANCE;
        }
    }

    @Override
    public void handle(PlayerListItemRemove playerListItemRemove) throws Exception {
        this.con.getTabListHandler().onUpdate(TabList.rewrite(playerListItemRemove));
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(PlayerListItemUpdate playerListItemUpdate) throws Exception {
        this.con.getTabListHandler().onUpdate(TabList.rewrite(playerListItemUpdate));
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(ScoreboardObjective scoreboardObjective) throws Exception {
        if (g.a().H()) {
            return;
        }
        Scoreboard scoreboard = this.con.getServerSentScoreboard();
        switch (scoreboardObjective.getAction()) {
            case 0: {
                scoreboard.addObjective(new Objective(scoreboardObjective.getName(), scoreboardObjective.getValue().isLeft() ? scoreboardObjective.getValue().getLeft() : ComponentSerializer.toString(scoreboardObjective.getValue().getRight()), scoreboardObjective.getType().toString()));
                break;
            }
            case 1: {
                scoreboard.removeObjective(scoreboardObjective.getName());
                break;
            }
            case 2: {
                Objective objective = scoreboard.getObjective(scoreboardObjective.getName());
                if (objective == null) break;
                objective.setValue(scoreboardObjective.getValue().isLeft() ? scoreboardObjective.getValue().getLeft() : ComponentSerializer.toString(scoreboardObjective.getValue().getRight()));
                objective.setType(scoreboardObjective.getType() != null ? scoreboardObjective.getType().toString() : null);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown objective action: " + scoreboardObjective.getAction());
            }
        }
    }

    @Override
    public void handle(ScoreboardScore scoreboardScore) throws Exception {
        if (g.a().H()) {
            return;
        }
        Scoreboard scoreboard = this.con.getServerSentScoreboard();
        switch (scoreboardScore.getAction()) {
            case 0: {
                Score score = new Score(scoreboardScore.getItemName(), scoreboardScore.getScoreName(), scoreboardScore.getValue());
                scoreboard.removeScore(scoreboardScore.getItemName());
                scoreboard.addScore(score);
                break;
            }
            case 1: {
                scoreboard.removeScore(scoreboardScore.getItemName());
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown scoreboard action: " + scoreboardScore.getAction());
            }
        }
    }

    @Override
    public void handle(ScoreboardScoreReset scoreboardScoreReset) throws Exception {
        if (g.a().H()) {
            return;
        }
        Scoreboard scoreboard = this.con.getServerSentScoreboard();
        if (scoreboardScoreReset.getScoreName() == null) {
            scoreboard.removeScore(scoreboardScoreReset.getItemName());
        }
    }

    @Override
    public void handle(ScoreboardDisplay scoreboardDisplay) throws Exception {
        if (g.a().H()) {
            return;
        }
        Scoreboard scoreboard = this.con.getServerSentScoreboard();
        scoreboard.setName(scoreboardDisplay.getName());
        scoreboard.setPosition(Position.values()[scoreboardDisplay.getPosition()]);
    }

    @Override
    public void handle(Team team) throws Exception {
        net.md_5.bungee.api.score.Team team2;
        if (g.a().H()) {
            return;
        }
        Scoreboard scoreboard = this.con.getServerSentScoreboard();
        if (team.getMode() == 1) {
            scoreboard.removeTeam(team.getName());
            return;
        }
        if (team.getMode() == 0) {
            team2 = new net.md_5.bungee.api.score.Team(team.getName());
            scoreboard.addTeam(team2);
        } else {
            team2 = scoreboard.getTeam(team.getName());
        }
        if (team2 != null) {
            if (team.getMode() == 0 || team.getMode() == 2) {
                team2.setDisplayName(team.getDisplayName().getLeftOrCompute(ComponentSerializer::toString));
                team2.setPrefix(team.getPrefix().getLeftOrCompute(ComponentSerializer::toString));
                team2.setSuffix(team.getSuffix().getLeftOrCompute(ComponentSerializer::toString));
                team2.setFriendlyFire(team.getFriendlyFire());
                team2.setNameTagVisibility(team.getNameTagVisibility());
                team2.setCollisionRule(team.getCollisionRule());
                team2.setColor(team.getColor());
            }
            if (team.getPlayers() != null) {
                for (String string : team.getPlayers()) {
                    if (team.getMode() == 0 || team.getMode() == 3) {
                        team2.addPlayer(string);
                        continue;
                    }
                    if (team.getMode() != 4) continue;
                    team2.removePlayer(string);
                }
            }
        }
    }

    @Override
    public void handle(PluginMessage pluginMessage) throws Exception {
        PluginMessageEvent pluginMessageEvent = new PluginMessageEvent(this.server, this.con, pluginMessage.getTag(), (byte[])pluginMessage.getData().clone());
        if (this.bungee.getPluginManager().callEvent(pluginMessageEvent).isCancelled()) {
            throw CancelSendSignal.INSTANCE;
        }
        if (pluginMessage.getTag().equals(this.con.getPendingConnection().getVersion() >= 393 ? "minecraft:brand" : "MC|Brand")) {
            if (ProtocolConstants.isAfterOrEq(this.con.getPendingConnection().getVersion(), 47)) {
                try {
                    ByteBuf byteBuf = Unpooled.wrappedBuffer(pluginMessage.getData());
                    String string = DefinedPacket.readString(byteBuf);
                    byteBuf.release();
                    byteBuf = ByteBufAllocator.DEFAULT.heapBuffer();
                    DefinedPacket.writeString(g.a().c(), byteBuf);
                    pluginMessage.setData(byteBuf);
                    byteBuf.release();
                }
                catch (Exception exception) {
                    return;
                }
            } else {
                pluginMessage.setData(g.a().c().getBytes(StandardCharsets.UTF_8));
            }
            this.con.unsafe().sendPacket(pluginMessage);
            throw CancelSendSignal.INSTANCE;
        }
        if (pluginMessage.getTag().equals("BungeeCord")) {
            Object object;
            DataInput dataInput = pluginMessage.getStream();
            ByteArrayDataOutput byteArrayDataOutput = ByteStreams.newDataOutput();
            String string = dataInput.readUTF();
            block21 : switch (string) {
                case "ForwardToPlayer": {
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(dataInput.readUTF());
                    if (proxiedPlayer != null) {
                        String string2 = dataInput.readUTF();
                        short s2 = dataInput.readShort();
                        byte[] byArray = new byte[s2];
                        dataInput.readFully(byArray);
                        byteArrayDataOutput.writeUTF(string2);
                        byteArrayDataOutput.writeShort(byArray.length);
                        byteArrayDataOutput.write(byArray);
                        byte[] byArray2 = byteArrayDataOutput.toByteArray();
                        proxiedPlayer.getServer().sendData("BungeeCord", byArray2);
                    }
                    byteArrayDataOutput = null;
                    break;
                }
                case "Forward": {
                    String string3 = dataInput.readUTF();
                    String string4 = dataInput.readUTF();
                    short s3 = dataInput.readShort();
                    byte[] byArray = new byte[s3];
                    dataInput.readFully(byArray);
                    byteArrayDataOutput.writeUTF(string4);
                    byteArrayDataOutput.writeShort(byArray.length);
                    byteArrayDataOutput.write(byArray);
                    byte[] byArray3 = byteArrayDataOutput.toByteArray();
                    byteArrayDataOutput = null;
                    switch (string3) {
                        case "ALL": {
                            for (ServerInfo serverInfo : this.bungee.getServers().values()) {
                                if (serverInfo == this.server.getInfo()) continue;
                                serverInfo.sendData("BungeeCord", byArray3);
                            }
                            break block21;
                        }
                        case "ONLINE": {
                            for (ServerInfo serverInfo : this.bungee.getServers().values()) {
                                if (serverInfo == this.server.getInfo()) continue;
                                serverInfo.sendData("BungeeCord", byArray3, false);
                            }
                            break block21;
                        }
                        default: {
                            ServerInfo serverInfo = this.bungee.getServerInfo(string3);
                            if (serverInfo == null) break block21;
                            serverInfo.sendData("BungeeCord", byArray3);
                            break;
                        }
                    }
                    break;
                }
                case "Connect": {
                    ServerInfo serverInfo = this.bungee.getServerInfo(dataInput.readUTF());
                    if (serverInfo == null) break;
                    this.con.connect(serverInfo, ServerConnectEvent.Reason.PLUGIN_MESSAGE);
                    break;
                }
                case "ConnectOther": {
                    ServerInfo serverInfo;
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(dataInput.readUTF());
                    if (proxiedPlayer == null || (serverInfo = this.bungee.getServerInfo(dataInput.readUTF())) == null) break;
                    proxiedPlayer.connect(serverInfo);
                    break;
                }
                case "GetPlayerServer": {
                    String string5 = dataInput.readUTF();
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(string5);
                    byteArrayDataOutput.writeUTF("GetPlayerServer");
                    byteArrayDataOutput.writeUTF(string5);
                    if (proxiedPlayer == null) {
                        byteArrayDataOutput.writeUTF("");
                        break;
                    }
                    Server server = proxiedPlayer.getServer();
                    if (server == null) {
                        byteArrayDataOutput.writeUTF("");
                        break;
                    }
                    byteArrayDataOutput.writeUTF(server.getInfo().getName());
                    break;
                }
                case "IP": {
                    byteArrayDataOutput.writeUTF("IP");
                    if (this.con.getSocketAddress() instanceof InetSocketAddress) {
                        byteArrayDataOutput.writeUTF(this.con.getAddress().getHostString());
                        byteArrayDataOutput.writeInt(this.con.getAddress().getPort());
                        break;
                    }
                    byteArrayDataOutput.writeUTF("unix://" + ((DomainSocketAddress)this.con.getSocketAddress()).path());
                    byteArrayDataOutput.writeInt(0);
                    break;
                }
                case "IPOther": {
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(dataInput.readUTF());
                    if (proxiedPlayer == null) break;
                    byteArrayDataOutput.writeUTF("IPOther");
                    byteArrayDataOutput.writeUTF(proxiedPlayer.getName());
                    if (proxiedPlayer.getSocketAddress() instanceof InetSocketAddress) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress)proxiedPlayer.getSocketAddress();
                        byteArrayDataOutput.writeUTF(inetSocketAddress.getHostString());
                        byteArrayDataOutput.writeInt(inetSocketAddress.getPort());
                        break;
                    }
                    byteArrayDataOutput.writeUTF("unix://" + ((DomainSocketAddress)proxiedPlayer.getSocketAddress()).path());
                    byteArrayDataOutput.writeInt(0);
                    break;
                }
                case "PlayerCount": {
                    String string6 = dataInput.readUTF();
                    byteArrayDataOutput.writeUTF("PlayerCount");
                    if (string6.equals("ALL")) {
                        byteArrayDataOutput.writeUTF("ALL");
                        byteArrayDataOutput.writeInt(this.bungee.getOnlineCount());
                        break;
                    }
                    ServerInfo serverInfo = this.bungee.getServerInfo(string6);
                    if (serverInfo == null) break;
                    byteArrayDataOutput.writeUTF(serverInfo.getName());
                    byteArrayDataOutput.writeInt(serverInfo.getPlayers().size());
                    break;
                }
                case "PlayerList": {
                    String string7 = dataInput.readUTF();
                    byteArrayDataOutput.writeUTF("PlayerList");
                    if (string7.equals("ALL")) {
                        byteArrayDataOutput.writeUTF("ALL");
                        byteArrayDataOutput.writeUTF(Util.csv(this.bungee.getPlayers()));
                        break;
                    }
                    ServerInfo serverInfo = this.bungee.getServerInfo(string7);
                    if (serverInfo == null) break;
                    byteArrayDataOutput.writeUTF(serverInfo.getName());
                    byteArrayDataOutput.writeUTF(Util.csv(serverInfo.getPlayers()));
                    break;
                }
                case "GetServers": {
                    byteArrayDataOutput.writeUTF("GetServers");
                    byteArrayDataOutput.writeUTF(Util.csv(this.bungee.getServers().keySet()));
                    break;
                }
                case "Message": {
                    String string8 = dataInput.readUTF();
                    String string9 = dataInput.readUTF();
                    if (string8.equals("ALL")) {
                        for (ProxiedPlayer proxiedPlayer : this.bungee.getPlayers()) {
                            proxiedPlayer.sendMessage(string9);
                        }
                        break;
                    }
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(string8);
                    if (proxiedPlayer == null) break;
                    proxiedPlayer.sendMessage(string9);
                    break;
                }
                case "MessageRaw": {
                    String string10 = dataInput.readUTF();
                    BaseComponent[] baseComponentArray = ComponentSerializer.parse(dataInput.readUTF());
                    if (string10.equals("ALL")) {
                        for (ProxiedPlayer proxiedPlayer : this.bungee.getPlayers()) {
                            proxiedPlayer.sendMessage(baseComponentArray);
                        }
                        break;
                    }
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(string10);
                    if (proxiedPlayer == null) break;
                    proxiedPlayer.sendMessage(baseComponentArray);
                    break;
                }
                case "GetServer": {
                    byteArrayDataOutput.writeUTF("GetServer");
                    byteArrayDataOutput.writeUTF(this.server.getInfo().getName());
                    break;
                }
                case "UUID": {
                    byteArrayDataOutput.writeUTF("UUID");
                    byteArrayDataOutput.writeUTF(this.con.getUUID());
                    break;
                }
                case "UUIDOther": {
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(dataInput.readUTF());
                    if (proxiedPlayer == null) break;
                    byteArrayDataOutput.writeUTF("UUIDOther");
                    byteArrayDataOutput.writeUTF(proxiedPlayer.getName());
                    byteArrayDataOutput.writeUTF(proxiedPlayer.getUUID());
                    break;
                }
                case "ServerIP": {
                    ServerInfo serverInfo = this.bungee.getServerInfo(dataInput.readUTF());
                    if (serverInfo == null || serverInfo.getAddress().isUnresolved()) break;
                    byteArrayDataOutput.writeUTF("ServerIP");
                    byteArrayDataOutput.writeUTF(serverInfo.getName());
                    byteArrayDataOutput.writeUTF(serverInfo.getAddress().getAddress().getHostAddress());
                    byteArrayDataOutput.writeShort(serverInfo.getAddress().getPort());
                    break;
                }
                case "KickPlayer": {
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(dataInput.readUTF());
                    if (proxiedPlayer == null) break;
                    String string11 = dataInput.readUTF();
                    proxiedPlayer.disconnect((BaseComponent)new TextComponent(string11));
                    break;
                }
                case "KickPlayerRaw": {
                    ProxiedPlayer proxiedPlayer = this.bungee.getPlayer(dataInput.readUTF());
                    if (proxiedPlayer == null) break;
                    BaseComponent[] baseComponentArray = ComponentSerializer.parse(dataInput.readUTF());
                    proxiedPlayer.disconnect(baseComponentArray);
                    break;
                }
            }
            if (byteArrayDataOutput != null && ((Object)(object = (Object)byteArrayDataOutput.toByteArray())).length != 0) {
                this.server.sendData("BungeeCord", (byte[])object);
            }
            throw CancelSendSignal.INSTANCE;
        }
    }

    @Override
    public void handle(Kick kick) throws Exception {
        ServerInfo serverInfo = this.con.updateAndGetNextServer(this.server.getInfo());
        ServerKickEvent serverKickEvent = this.bungee.getPluginManager().callEvent(new ServerKickEvent((ProxiedPlayer)this.con, (ServerInfo)this.server.getInfo(), new BaseComponent[]{kick.getMessage()}, serverInfo, ServerKickEvent.State.CONNECTED, ServerKickEvent.Cause.SERVER));
        if (serverKickEvent.isCancelled() && serverKickEvent.getCancelServer() != null) {
            this.con.connectNow(serverKickEvent.getCancelServer(), ServerConnectEvent.Reason.KICK_REDIRECT);
        } else {
            this.con.disconnect(serverKickEvent.getKickReasonComponent());
        }
        this.server.setObsolete(true);
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(SetCompression setCompression) throws Exception {
        this.server.getCh().setCompressionThreshold(setCompression.getThreshold());
    }

    @Override
    public void handle(TabCompleteResponse tabCompleteResponse) throws Exception {
        List<String> list = tabCompleteResponse.getCommands();
        if (list == null) {
            list = Lists.transform(tabCompleteResponse.getSuggestions().getList(), new Function<Suggestion, String>(){

                @Override
                public String apply(Suggestion suggestion) {
                    return suggestion.getText();
                }
            });
        }
        TabCompleteResponseEvent tabCompleteResponseEvent = new TabCompleteResponseEvent(this.server, this.con, new ArrayList<String>(list));
        if (!this.bungee.getPluginManager().callEvent(tabCompleteResponseEvent).isCancelled()) {
            if (!list.equals(tabCompleteResponseEvent.getSuggestions())) {
                if (tabCompleteResponse.getCommands() != null) {
                    tabCompleteResponse.setCommands(tabCompleteResponseEvent.getSuggestions());
                } else {
                    final StringRange stringRange = tabCompleteResponse.getSuggestions().getRange();
                    tabCompleteResponse.setSuggestions(new Suggestions(stringRange, Lists.transform(tabCompleteResponseEvent.getSuggestions(), new Function<String, Suggestion>(){

                        @Override
                        public Suggestion apply(String string) {
                            return new Suggestion(stringRange, string);
                        }
                    })));
                }
            }
            this.con.unsafe().sendPacket(tabCompleteResponse);
        }
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(BossBar bossBar) {
        switch (bossBar.getAction()) {
            case 0: {
                this.con.getSentBossBars().add(bossBar.getUuid());
                break;
            }
            case 1: {
                this.con.getSentBossBars().remove(bossBar.getUuid());
            }
        }
    }

    @Override
    public void handle(EntityEffect entityEffect) throws Exception {
        if (this.con.isDisableEntityMetadataRewrite()) {
            return;
        }
        if (this.con.getForgeClientHandler().isForgeUser() && !this.con.getForgeClientHandler().isHandshakeComplete()) {
            throw CancelSendSignal.INSTANCE;
        }
        this.con.getPotions().put(this.rewriteEntityId(entityEffect.getEntityId()), entityEffect.getEffectId());
    }

    @Override
    public void handle(EntityRemoveEffect entityRemoveEffect) throws Exception {
        if (this.con.isDisableEntityMetadataRewrite()) {
            return;
        }
        this.con.getPotions().remove(this.rewriteEntityId(entityRemoveEffect.getEntityId()), entityRemoveEffect.getEffectId());
    }

    private int rewriteEntityId(int n2) {
        if (n2 == this.con.getServerEntityId()) {
            return this.con.getClientEntityId();
        }
        return n2;
    }

    @Override
    public void handle(Respawn respawn) {
        this.con.setDimension(respawn.getDimension());
    }

    @Override
    public void handle(Commands commands) throws Exception {
        boolean bl = false;
        HashMap<String, Command> hashMap = new HashMap<String, Command>();
        for (Map.Entry<String, Command> object : this.bungee.getPluginManager().getCommands()) {
            if (this.bungee.getDisabledCommands().contains(object.getKey()) || commands.getRoot().getChild(object.getKey()) != null || !object.getValue().hasPermission(this.con)) continue;
            hashMap.put(object.getKey(), object.getValue());
        }
        ProxyDefineCommandsEvent proxyDefineCommandsEvent = new ProxyDefineCommandsEvent(this.server, this.con, hashMap);
        this.bungee.getPluginManager().callEvent(proxyDefineCommandsEvent);
        for (Map.Entry<String, Command> entry : proxyDefineCommandsEvent.getCommands().entrySet()) {
            CommandNode commandNode = ((ArgumentBuilder)((LiteralArgumentBuilder)LiteralArgumentBuilder.literal(entry.getKey()).executes(DUMMY_COMMAND)).then(RequiredArgumentBuilder.argument("args", StringArgumentType.greedyString()).suggests(Commands.SuggestionRegistry.ASK_SERVER).executes(DUMMY_COMMAND))).build();
            commands.getRoot().addChild(commandNode);
            bl = true;
        }
        if (bl) {
            this.con.unsafe().sendPacket(commands);
            throw CancelSendSignal.INSTANCE;
        }
    }

    @Override
    public void handle(ServerData serverData) throws Exception {
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public String toString() {
        return "[" + this.con.getAddress() + "|" + this.con.getName() + "] <-> DownstreamBridge <-> [" + this.server.getInfo().getName() + "]";
    }

    public DownstreamBridge(ProxyServer proxyServer, UserConnection userConnection, ServerConnection serverConnection) {
        this.bungee = proxyServer;
        this.con = userConnection;
        this.server = serverConnection;
    }
}

