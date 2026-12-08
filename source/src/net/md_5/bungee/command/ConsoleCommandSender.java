/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.command;

import java.util.Collection;
import java.util.Collections;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;

public final class ConsoleCommandSender
implements CommandSender {
    private static final ConsoleCommandSender instance = new ConsoleCommandSender();

    @Override
    public void sendMessage(String string) {
        ProxyServer.getInstance().getLogger().info(string);
    }

    @Override
    public void sendMessages(String ... stringArray) {
        for (String string : stringArray) {
            this.sendMessage(string);
        }
    }

    @Override
    public void sendMessage(BaseComponent ... baseComponentArray) {
        this.sendMessage(BaseComponent.toLegacyText(baseComponentArray));
    }

    @Override
    public void sendMessage(BaseComponent baseComponent) {
        this.sendMessage(baseComponent.toLegacyText());
    }

    @Override
    public String getName() {
        return "CONSOLE";
    }

    @Override
    public Collection<String> getGroups() {
        return Collections.emptySet();
    }

    @Override
    public void addGroups(String ... stringArray) {
        throw new UnsupportedOperationException("Console may not have groups");
    }

    @Override
    public void removeGroups(String ... stringArray) {
        throw new UnsupportedOperationException("Console may not have groups");
    }

    @Override
    public boolean hasPermission(String string) {
        return true;
    }

    @Override
    public void setPermission(String string, boolean bl) {
        throw new UnsupportedOperationException("Console has all permissions");
    }

    @Override
    public Collection<String> getPermissions() {
        return Collections.emptySet();
    }

    private ConsoleCommandSender() {
    }

    public static ConsoleCommandSender getInstance() {
        return instance;
    }
}

