/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import net.md_5.bungee.api.CommandSender;

public interface TabExecutor {
    public Iterable<String> onTabComplete(CommandSender var1, String[] var2);
}

