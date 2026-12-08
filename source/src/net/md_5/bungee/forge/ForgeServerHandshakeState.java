/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.forge;

import net.md_5.bungee.UserConnection;
import net.md_5.bungee.forge.ForgeLogger;
import net.md_5.bungee.forge.IForgeServerPacketHandler;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.protocol.packet.PluginMessage;

public enum ForgeServerHandshakeState implements IForgeServerPacketHandler<ForgeServerHandshakeState>
{
    START{

        @Override
        public ForgeServerHandshakeState handle(PluginMessage pluginMessage, ChannelWrapper channelWrapper) {
            ForgeLogger.logServer(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            channelWrapper.write(pluginMessage);
            return this;
        }

        @Override
        public ForgeServerHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return HELLO;
        }
    }
    ,
    HELLO{

        @Override
        public ForgeServerHandshakeState handle(PluginMessage pluginMessage, ChannelWrapper channelWrapper) {
            ForgeLogger.logServer(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            if (pluginMessage.getData()[0] == 1) {
                channelWrapper.write(pluginMessage);
            }
            if (pluginMessage.getData()[0] == 2) {
                channelWrapper.write(pluginMessage);
            }
            return this;
        }

        @Override
        public ForgeServerHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return WAITINGCACK;
        }
    }
    ,
    WAITINGCACK{

        @Override
        public ForgeServerHandshakeState handle(PluginMessage pluginMessage, ChannelWrapper channelWrapper) {
            ForgeLogger.logServer(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            channelWrapper.write(pluginMessage);
            return this;
        }

        @Override
        public ForgeServerHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            if (pluginMessage.getData()[0] == 3 && pluginMessage.getTag().equals("FML|HS")) {
                userConnection.getForgeClientHandler().setServerIdList(pluginMessage);
                return this;
            }
            if (pluginMessage.getData()[0] == -1 && pluginMessage.getTag().equals("FML|HS")) {
                return this;
            }
            if (pluginMessage.getTag().equals("FORGE")) {
                return COMPLETE;
            }
            return this;
        }
    }
    ,
    COMPLETE{

        @Override
        public ForgeServerHandshakeState handle(PluginMessage pluginMessage, ChannelWrapper channelWrapper) {
            ForgeLogger.logServer(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            channelWrapper.write(pluginMessage);
            return this;
        }

        @Override
        public ForgeServerHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return DONE;
        }
    }
    ,
    DONE{

        @Override
        public ForgeServerHandshakeState handle(PluginMessage pluginMessage, ChannelWrapper channelWrapper) {
            ForgeLogger.logServer(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            channelWrapper.write(pluginMessage);
            return this;
        }

        @Override
        public ForgeServerHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return this;
        }
    };

}

