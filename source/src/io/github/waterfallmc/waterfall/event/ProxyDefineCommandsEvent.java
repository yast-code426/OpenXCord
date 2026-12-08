/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.event;

import java.util.Map;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.event.TargetedEvent;
import net.md_5.bungee.api.plugin.Command;

public class ProxyDefineCommandsEvent
extends TargetedEvent {
    private final Map<String, Command> commands;

    public ProxyDefineCommandsEvent(Connection connection, Connection connection2, Map<String, Command> map) {
        super(connection, connection2);
        this.commands = map;
    }

    public Map<String, Command> getCommands() {
        return this.commands;
    }

    @Override
    public String toString() {
        return "ProxyDefineCommandsEvent(super=" + super.toString() + ", commands=" + this.getCommands() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ProxyDefineCommandsEvent)) {
            return false;
        }
        ProxyDefineCommandsEvent proxyDefineCommandsEvent = (ProxyDefineCommandsEvent)object;
        if (!proxyDefineCommandsEvent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        Map<String, Command> map = this.getCommands();
        Map<String, Command> map2 = proxyDefineCommandsEvent.getCommands();
        return !(map == null ? map2 != null : !((Object)map).equals(map2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof ProxyDefineCommandsEvent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        Map<String, Command> map = this.getCommands();
        n3 = n3 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        return n3;
    }
}

