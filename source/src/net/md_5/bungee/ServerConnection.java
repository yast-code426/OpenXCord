/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.common.base.Preconditions;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.PluginMessage;

public class ServerConnection
implements Server {
    private final ChannelWrapper ch;
    private final BungeeServerInfo info;
    private boolean isObsolete;
    private final boolean forgeServer = false;
    private final Queue<KeepAliveData> keepAlives = new ArrayDeque<KeepAliveData>();
    private final Queue<DefinedPacket> packetQueue = new ConcurrentLinkedQueue<DefinedPacket>();
    private final Connection.Unsafe unsafe = new Connection.Unsafe(){

        @Override
        public void sendPacket(DefinedPacket definedPacket) {
            ServerConnection.this.ch.write(definedPacket);
        }

        @Override
        public void sendPacketQueued(DefinedPacket definedPacket) {
            ServerConnection.this.ch.write(definedPacket);
        }
    };

    public void sendPacketQueued(DefinedPacket definedPacket) {
        Protocol protocol = this.ch.getEncodeProtocol();
        if (!protocol.TO_SERVER.hasPacket(definedPacket.getClass(), this.ch.getEncodeVersion())) {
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

    @Override
    public void sendData(String string, byte[] byArray) {
        this.sendPacketQueued(new PluginMessage(string, byArray, false));
    }

    @Override
    public void disconnect(String string) {
        this.disconnect(new BaseComponent[0]);
    }

    @Override
    public void disconnect(BaseComponent ... baseComponentArray) {
        Preconditions.checkArgument(baseComponentArray.length == 0, "Server cannot have disconnect reason");
        this.ch.close();
    }

    public void forceDisconnect() {
        this.ch.forceClose();
    }

    @Override
    public void disconnect(BaseComponent baseComponent) {
        this.disconnect(new BaseComponent[0]);
    }

    @Override
    public InetSocketAddress getAddress() {
        return (InetSocketAddress)this.getSocketAddress();
    }

    @Override
    public SocketAddress getSocketAddress() {
        return this.getInfo().getAddress();
    }

    @Override
    public boolean isConnected() {
        return !this.ch.isClosed();
    }

    @Override
    public Connection.Unsafe unsafe() {
        return this.unsafe;
    }

    public ServerConnection(ChannelWrapper channelWrapper, BungeeServerInfo bungeeServerInfo) {
        this.ch = channelWrapper;
        this.info = bungeeServerInfo;
    }

    public ChannelWrapper getCh() {
        return this.ch;
    }

    @Override
    public BungeeServerInfo getInfo() {
        return this.info;
    }

    public boolean isObsolete() {
        return this.isObsolete;
    }

    public void setObsolete(boolean bl) {
        this.isObsolete = bl;
    }

    public boolean isForgeServer() {
        return this.forgeServer;
    }

    public Queue<KeepAliveData> getKeepAlives() {
        return this.keepAlives;
    }

    public static class KeepAliveData {
        private final long id;
        private final long time;

        public KeepAliveData(long l2, long l3) {
            this.id = l2;
            this.time = l3;
        }

        public long getId() {
            return this.id;
        }

        public long getTime() {
            return this.time;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof KeepAliveData)) {
                return false;
            }
            KeepAliveData keepAliveData = (KeepAliveData)object;
            if (!keepAliveData.canEqual(this)) {
                return false;
            }
            if (this.getId() != keepAliveData.getId()) {
                return false;
            }
            return this.getTime() == keepAliveData.getTime();
        }

        protected boolean canEqual(Object object) {
            return object instanceof KeepAliveData;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            long l2 = this.getId();
            n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
            long l3 = this.getTime();
            n3 = n3 * 59 + (int)(l3 >>> 32 ^ l3);
            return n3;
        }

        public String toString() {
            return "ServerConnection.KeepAliveData(id=" + this.getId() + ", time=" + this.getTime() + ")";
        }
    }
}

