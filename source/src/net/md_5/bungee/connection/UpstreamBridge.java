/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.connection;

import com.google.common.base.Preconditions;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import io.netty.channel.Channel;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.ServerConnection;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.event.SettingsChangedEvent;
import net.md_5.bungee.api.event.TabCompleteEvent;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.entitymap.EntityMap;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.Chat;
import net.md_5.bungee.protocol.packet.ClientChat;
import net.md_5.bungee.protocol.packet.ClientCommand;
import net.md_5.bungee.protocol.packet.ClientSettings;
import net.md_5.bungee.protocol.packet.CookieResponse;
import net.md_5.bungee.protocol.packet.FinishConfiguration;
import net.md_5.bungee.protocol.packet.Handshake;
import net.md_5.bungee.protocol.packet.KeepAlive;
import net.md_5.bungee.protocol.packet.LoginAcknowledged;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.StartConfiguration;
import net.md_5.bungee.protocol.packet.TabCompleteRequest;
import net.md_5.bungee.protocol.packet.TabCompleteResponse;

public class UpstreamBridge
extends PacketHandler {
    private final ProxyServer bungee;
    private final UserConnection con;
    private long lastTabCompletion = -1L;
    private boolean handleDisconnects = true;

    public UpstreamBridge(ProxyServer proxyServer, UserConnection userConnection) {
        this.bungee = proxyServer;
        this.con = userConnection;
        BungeeCord.getInstance().addConnection(userConnection);
        userConnection.getTabListHandler().onConnect();
    }

    public UpstreamBridge(ProxyServer proxyServer, UserConnection userConnection, boolean bl) {
        this.bungee = proxyServer;
        this.con = userConnection;
    }

    public boolean isHandleDisconnects() {
        return this.handleDisconnects;
    }

    public void setHandleDisconnects(boolean bl) {
        this.handleDisconnects = bl;
    }

    @Override
    public void exception(Throwable throwable) throws Exception {
        this.con.disconnect(Util.exception(throwable));
    }

    @Override
    public void disconnected(ChannelWrapper channelWrapper) throws Exception {
        PlayerDisconnectEvent playerDisconnectEvent = new PlayerDisconnectEvent(this.con);
        this.bungee.getPluginManager().callEvent(playerDisconnectEvent);
        if (this.handleDisconnects) {
            this.con.getTabListHandler().onDisconnect();
            BungeeCord.getInstance().removeConnection(this.con);
            if (this.con.getServer() != null) {
                PlayerListItem playerListItem = new PlayerListItem();
                playerListItem.setAction(PlayerListItem.Action.REMOVE_PLAYER);
                PlayerListItem.Item item = new PlayerListItem.Item();
                item.setUuid(this.con.getUniqueId());
                playerListItem.setItems(new PlayerListItem.Item[]{item});
                PlayerListItemRemove playerListItemRemove = new PlayerListItemRemove();
                playerListItemRemove.setUuids(new UUID[]{this.con.getUniqueId()});
                for (ProxiedPlayer proxiedPlayer : this.con.getServer().getInfo().getPlayers()) {
                    if (!ProtocolConstants.isAfterOrEq(proxiedPlayer.getPendingConnection().getVersion(), 47)) continue;
                    if (proxiedPlayer.getPendingConnection().getVersion() >= 761) {
                        proxiedPlayer.unsafe().sendPacket(playerListItemRemove);
                        continue;
                    }
                    proxiedPlayer.unsafe().sendPacket(playerListItem);
                }
                this.con.getServer().disconnect("Quitting");
            }
        }
    }

    @Override
    public void writabilityChanged(ChannelWrapper channelWrapper) throws Exception {
        if (this.con.getServer() != null) {
            Channel channel = this.con.getServer().getCh().getHandle();
            if (channelWrapper.getHandle().isWritable()) {
                channel.config().setAutoRead(true);
            } else {
                channel.config().setAutoRead(false);
            }
        }
    }

    public void killConnection() {
        PipelineUtils.CHANNEL_UTILITY.a(this.con.getCh().getHandle());
    }

    @Override
    public void handle(Handshake handshake) throws Exception {
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        return this.con.getServer() != null || packetWrapper.packet instanceof PluginMessage || packetWrapper.packet instanceof CookieResponse;
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        ServerConnection serverConnection = this.con.getServer();
        if (serverConnection != null && serverConnection.isConnected()) {
            Protocol protocol = serverConnection.getCh().getEncodeProtocol();
            if (packetWrapper.protocol != protocol) {
                return;
            }
            EntityMap entityMap = this.con.getEntityRewrite();
            if (entityMap != null && protocol == Protocol.GAME) {
                entityMap.rewriteServerbound(packetWrapper.buf, this.con.getClientEntityId(), this.con.getServerEntityId(), this.con.getPendingConnection().getVersion());
            }
            serverConnection.getCh().write(packetWrapper);
        }
    }

    @Override
    public void handle(KeepAlive keepAlive) throws Exception {
        ServerConnection.KeepAliveData keepAliveData = this.con.getServer().getKeepAlives().peek();
        if (keepAliveData == null || keepAlive.getRandomId() != keepAliveData.getId()) {
            throw CancelSendSignal.INSTANCE;
        }
        Preconditions.checkState(keepAliveData == this.con.getServer().getKeepAlives().poll(), "keepalive queue mismatch");
        int n2 = (int)(System.currentTimeMillis() - keepAliveData.getTime());
        this.con.getTabListHandler().onPingChange(n2);
        this.con.setPing(n2);
    }

    @Override
    public void handle(ClientChat clientChat) throws Exception {
        this.handleChat(clientChat.getMessage());
    }

    @Override
    public void handle(ClientCommand clientCommand) throws Exception {
        this.handleChat("/" + clientCommand.getCommand());
    }

    @Override
    public void handle(Chat chat) throws Exception {
        String string = this.handleChat(chat.getMessage());
        if (string != null) {
            chat.setMessage(string);
            this.con.getServer().unsafe().sendPacket(chat);
        }
        throw CancelSendSignal.INSTANCE;
    }

    private String handleChat(String string) {
        if (!this.handleDisconnects || this.con.getServer() == null || this.con.getServer() instanceof v) {
            throw CancelSendSignal.INSTANCE;
        }
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = string.charAt(i2);
            if (aS.a(c2)) continue;
            this.con.disconnect(this.bungee.getTranslation("illegal_chat_characters", Util.unicode(c2)));
            throw CancelSendSignal.INSTANCE;
        }
        ChatEvent chatEvent = new ChatEvent(this.con, this.con.getServer(), string);
        if (!this.bungee.getPluginManager().callEvent(chatEvent).isCancelled()) {
            string = chatEvent.getMessage();
            if (!chatEvent.isCommand() || !this.bungee.getPluginManager().dispatchCommand(this.con, string.substring(1))) {
                return string;
            }
        }
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public void handle(TabCompleteRequest tabCompleteRequest) throws Exception {
        int n2;
        if (this.bungee.getConfig().getTabThrottle() > 0 && this.con.getPendingConnection().getVersion() >= 393 && !this.bungee.getConfig().isDisableModernTabLimiter()) {
            long l2 = System.currentTimeMillis();
            if (this.lastTabCompletion > 0L && l2 - this.lastTabCompletion <= (long)this.bungee.getConfig().getTabThrottle()) {
                throw CancelSendSignal.INSTANCE;
            }
            this.lastTabCompletion = l2;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl = false;
        boolean bl2 = tabCompleteRequest.getCursor().startsWith("/");
        if (bl2) {
            bl = this.bungee.getPluginManager().dispatchCommand(this.con, tabCompleteRequest.getCursor().substring(1), arrayList);
        }
        TabCompleteEvent tabCompleteEvent = new TabCompleteEvent(this.con, this.con.getServer(), tabCompleteRequest.getCursor(), arrayList);
        this.bungee.getPluginManager().callEvent(tabCompleteEvent);
        if (tabCompleteEvent.isCancelled()) {
            throw CancelSendSignal.INSTANCE;
        }
        List<String> list = tabCompleteEvent.getSuggestions();
        if (!list.isEmpty()) {
            if (this.con.getPendingConnection().getVersion() < 393) {
                this.con.unsafe().sendPacket(new TabCompleteResponse(list));
            } else {
                int n3 = tabCompleteRequest.getCursor().lastIndexOf(32) + 1;
                int n4 = tabCompleteRequest.getCursor().length();
                StringRange stringRange = StringRange.between(n3, n4);
                LinkedList<Suggestion> linkedList = new LinkedList<Suggestion>();
                for (String string : list) {
                    linkedList.add(new Suggestion(stringRange, string));
                }
                this.con.unsafe().sendPacket(new TabCompleteResponse(tabCompleteRequest.getTransactionId(), new Suggestions(stringRange, linkedList)));
            }
            throw CancelSendSignal.INSTANCE;
        }
        if (bl) {
            throw CancelSendSignal.INSTANCE;
        }
        if (bl2 && this.con.getPendingConnection().getVersion() < 393 && (n2 = tabCompleteRequest.getCursor().lastIndexOf(32)) == -1) {
            this.con.setLastCommandTabbed(tabCompleteRequest.getCursor().substring(1));
        }
    }

    @Override
    public void handle(ClientSettings clientSettings) throws Exception {
        this.con.setSettings(clientSettings);
        SettingsChangedEvent settingsChangedEvent = new SettingsChangedEvent(this.con);
        this.bungee.getPluginManager().callEvent(settingsChangedEvent);
    }

    @Override
    public void handle(PluginMessage pluginMessage) throws Exception {
        Object object;
        if (pluginMessage.getTag().equals("BungeeCord")) {
            throw CancelSendSignal.INSTANCE;
        }
        if (pluginMessage.getTag().equals("FML|HS") || pluginMessage.getTag().equals("FML") || pluginMessage.getTag().equals("LMC")) {
            object = g.a().a(this.con.getAddress().getAddress().getHostAddress());
            ((G)object).a(true);
        }
        if (BungeeCord.getInstance().config.isForgeSupport()) {
            if (pluginMessage.getTag().equals("FML") && pluginMessage.getStream().readUnsignedByte() == 1) {
                throw CancelSendSignal.INSTANCE;
            }
            if (pluginMessage.getTag().equals("FML|HS")) {
                this.con.getForgeClientHandler().handle(pluginMessage);
                throw CancelSendSignal.INSTANCE;
            }
            if (this.con.getServer() != null && !this.con.getServer().isForgeServer() && pluginMessage.getData().length > Short.MAX_VALUE) {
                throw CancelSendSignal.INSTANCE;
            }
        }
        object = new PluginMessageEvent(this.con, this.con.getServer(), pluginMessage.getTag(), (byte[])pluginMessage.getData().clone());
        if (((PluginMessageEvent)this.bungee.getPluginManager().callEvent(object)).isCancelled()) {
            throw CancelSendSignal.INSTANCE;
        }
        this.con.getPendingConnection().relayMessage(pluginMessage);
    }

    @Override
    public void handle(LoginAcknowledged loginAcknowledged) throws Exception {
        this.configureServer();
    }

    @Override
    public void handle(StartConfiguration startConfiguration) throws Exception {
        this.configureServer();
    }

    private void configureServer() {
        ChannelWrapper channelWrapper = this.con.getServer().getCh();
        if (channelWrapper.getDecodeProtocol() == Protocol.LOGIN) {
            channelWrapper.setDecodeProtocol(Protocol.CONFIGURATION);
            channelWrapper.write(new LoginAcknowledged());
            channelWrapper.setEncodeProtocol(Protocol.CONFIGURATION);
            this.con.getServer().sendQueuedPackets();
            throw CancelSendSignal.INSTANCE;
        }
    }

    @Override
    public void handle(FinishConfiguration finishConfiguration) throws Exception {
        this.con.sendQueuedPackets();
    }

    @Override
    public void handle(CookieResponse cookieResponse) throws Exception {
        this.con.getPendingConnection().handle(cookieResponse);
    }

    @Override
    public String toString() {
        return "[" + this.con.getAddress() + "|" + this.con.getName() + "] -> UpstreamBridge";
    }
}

