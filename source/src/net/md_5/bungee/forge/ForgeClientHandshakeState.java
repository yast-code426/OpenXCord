/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.forge;

import java.util.Map;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.forge.ForgeLogger;
import net.md_5.bungee.forge.ForgeUtils;
import net.md_5.bungee.forge.IForgeClientPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.PluginMessage;

enum ForgeClientHandshakeState implements IForgeClientPacketHandler<ForgeClientHandshakeState>
{
    START{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            userConnection.unsafe().sendPacket(pluginMessage);
            userConnection.getForgeClientHandler().setState(HELLO);
            return HELLO;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return HELLO;
        }
    }
    ,
    HELLO{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            if (pluginMessage.getData()[0] == 0) {
                userConnection.unsafe().sendPacket(pluginMessage);
            }
            return this;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            if (pluginMessage.getData()[0] == 1) {
                return this;
            }
            if (pluginMessage.getData()[0] == 2) {
                if (userConnection.getForgeClientHandler().getClientModList() == null) {
                    int n2;
                    Map<String, String> map = ForgeUtils.readModList(pluginMessage);
                    userConnection.getForgeClientHandler().setClientModList(map);
                    if (ProtocolConstants.isBeforeOrEq(userConnection.getPendingConnection().getVersion(), 5) && (n2 = ForgeUtils.getFmlBuildNumber(map)) < 1209 && n2 != 0) {
                        userConnection.getForgeClientHandler().setForgeOutdated(true);
                    }
                }
                return WAITINGSERVERDATA;
            }
            return this;
        }
    }
    ,
    WAITINGSERVERDATA{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            if (pluginMessage.getData()[0] == 2) {
                userConnection.unsafe().sendPacket(pluginMessage);
            }
            return this;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return WAITINGSERVERCOMPLETE;
        }
    }
    ,
    WAITINGSERVERCOMPLETE{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            if (pluginMessage.getData()[0] == 3) {
                userConnection.unsafe().sendPacket(pluginMessage);
                return this;
            }
            userConnection.unsafe().sendPacket(pluginMessage);
            return this;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return PENDINGCOMPLETE;
        }
    }
    ,
    PENDINGCOMPLETE{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            if (pluginMessage.getData()[0] == -1) {
                ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
                userConnection.unsafe().sendPacket(pluginMessage);
            }
            return this;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return COMPLETE;
        }
    }
    ,
    COMPLETE{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            if (pluginMessage.getTag().equals("FML|HS") && pluginMessage.getData()[0] == -1 || pluginMessage.getTag().equals("FORGE")) {
                ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
                userConnection.unsafe().sendPacket(pluginMessage);
            }
            return this;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return DONE;
        }
    }
    ,
    DONE{

        @Override
        public ForgeClientHandshakeState handle(PluginMessage pluginMessage, UserConnection userConnection) {
            ForgeLogger.logClient(ForgeLogger.LogDirection.RECEIVED, this.name(), pluginMessage);
            if (pluginMessage.getTag().equals("FORGE")) {
                userConnection.unsafe().sendPacket(pluginMessage);
            }
            return this;
        }

        @Override
        public ForgeClientHandshakeState send(PluginMessage pluginMessage, UserConnection userConnection) {
            return this;
        }
    };

}

