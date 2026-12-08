/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.connection;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.DefinedPacket;

public interface Connection {
    @Deprecated
    public InetSocketAddress getAddress();

    public SocketAddress getSocketAddress();

    @Deprecated
    public void disconnect(String var1);

    public void disconnect(BaseComponent ... var1);

    public void disconnect(BaseComponent var1);

    public boolean isConnected();

    public Unsafe unsafe();

    public static interface Unsafe {
        public void sendPacket(DefinedPacket var1);

        public void sendPacketQueued(DefinedPacket var1);
    }
}

