/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.PluginClassloader;
import net.md_5.bungee.api.plugin.PluginDescription;
import net.md_5.bungee.api.scheduler.GroupedThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Plugin {
    private PluginDescription description;
    private ProxyServer proxy;
    private File file;
    private java.util.logging.Logger logger;
    private ExecutorService service;

    public Plugin() {
        ClassLoader classLoader = this.getClass().getClassLoader();
        Preconditions.checkState(classLoader instanceof PluginClassloader, "Plugin requires " + PluginClassloader.class.getName());
        ((PluginClassloader)classLoader).init(this);
    }

    protected Plugin(ProxyServer proxyServer, PluginDescription pluginDescription) {
        ClassLoader classLoader = this.getClass().getClassLoader();
        Preconditions.checkState(!(classLoader instanceof PluginClassloader), "Cannot use initialization constructor at runtime");
    }

    public Logger getSLF4JLogger() {
        return LoggerFactory.getLogger(this.logger.getName());
    }

    public void onLoad() {
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public final File getDataFolder() {
        return new File(this.getProxy().getPluginsFolder(), this.getDescription().getName());
    }

    public final InputStream getResourceAsStream(String string) {
        return this.getClass().getClassLoader().getResourceAsStream(string);
    }

    final void init(ProxyServer proxyServer, PluginDescription pluginDescription) {
        this.proxy = proxyServer;
        this.description = pluginDescription;
        this.file = pluginDescription.getFile();
        this.logger = java.util.logging.Logger.getLogger(pluginDescription.getName());
    }

    @Deprecated
    public ExecutorService getExecutorService() {
        if (this.service == null) {
            String string = this.getDescription() == null ? "unknown" : this.getDescription().getName();
            this.service = Executors.newCachedThreadPool(new ThreadFactoryBuilder().setNameFormat(string + " Pool Thread #%1$d").setThreadFactory(new GroupedThreadFactory(this, string)).build());
        }
        return this.service;
    }

    public PluginDescription getDescription() {
        return this.description;
    }

    public ProxyServer getProxy() {
        return this.proxy;
    }

    public File getFile() {
        return this.file;
    }

    public java.util.logging.Logger getLogger() {
        return this.logger;
    }
}

