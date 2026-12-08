/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.google.common.eventbus.Subscribe;
import com.google.common.graph.GraphBuilder;
import com.google.common.graph.Graphs;
import com.google.common.graph.MutableGraph;
import io.github.waterfallmc.waterfall.event.ProxyExceptionEvent;
import io.github.waterfallmc.waterfall.exception.ProxyCommandException;
import io.github.waterfallmc.waterfall.exception.ProxyEventException;
import io.github.waterfallmc.waterfall.exception.ProxyPluginEnableDisableException;
import io.github.waterfallmc.waterfall.exception.ProxyTabCompleteException;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.logging.Level;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.api.plugin.LibraryLoader;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.PluginClassloader;
import net.md_5.bungee.api.plugin.PluginDescription;
import net.md_5.bungee.api.plugin.TabExecutor;
import net.md_5.bungee.event.EventBus;
import net.md_5.bungee.event.EventHandlerMethod;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.introspector.PropertyUtils;

public final class PluginManager {
    private final ProxyServer proxy;
    private final Yaml yaml;
    private EventBus eventBus;
    private final Map<String, Plugin> plugins = new LinkedHashMap<String, Plugin>();
    private final MutableGraph<String> dependencyGraph = GraphBuilder.directed().build();
    private final LibraryLoader libraryLoader;
    private final Map<String, Command> commandMap = new HashMap<String, Command>();
    private Map<String, PluginDescription> toLoad = new HashMap<String, PluginDescription>();
    private final Multimap<Plugin, Command> commandsByPlugin = ArrayListMultimap.create();
    private final Multimap<Plugin, Listener> listenersByPlugin = ArrayListMultimap.create();

    public PluginManager(ProxyServer proxyServer) {
        this.proxy = proxyServer;
        Constructor constructor = new Constructor(new LoaderOptions());
        PropertyUtils propertyUtils = constructor.getPropertyUtils();
        propertyUtils.setSkipMissingProperties(true);
        constructor.setPropertyUtils(propertyUtils);
        this.yaml = new Yaml(constructor);
        this.eventBus = new EventBus(proxyServer.getLogger());
        LibraryLoader libraryLoader = null;
        try {
            libraryLoader = new LibraryLoader(proxyServer.getLogger());
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
            proxyServer.getLogger().warning("Could not initialize LibraryLoader (missing dependencies?)");
        }
        this.libraryLoader = libraryLoader;
    }

    public void registerCommand(Plugin plugin, Command command) {
        this.commandMap.put(command.getName().toLowerCase(Locale.ROOT), command);
        for (String string : command.getAliases()) {
            this.commandMap.put(string.toLowerCase(Locale.ROOT), command);
        }
        this.commandsByPlugin.put(plugin, command);
    }

    public void unregisterCommand(Command command) {
        while (this.commandMap.values().remove(command)) {
        }
        this.commandsByPlugin.values().remove(command);
    }

    public void unregisterCommands(Plugin plugin) {
        Iterator<Command> iterator = this.commandsByPlugin.get(plugin).iterator();
        while (iterator.hasNext()) {
            Command command = iterator.next();
            while (this.commandMap.values().remove(command)) {
            }
            iterator.remove();
        }
    }

    private Command getCommandIfEnabled(String string, CommandSender commandSender) {
        String string2 = string.toLowerCase(Locale.ROOT);
        if (commandSender instanceof ProxiedPlayer && this.proxy.getDisabledCommands().contains(string2)) {
            return null;
        }
        return this.commandMap.get(string2);
    }

    public boolean isExecutableCommand(String string, CommandSender commandSender) {
        return this.getCommandIfEnabled(string, commandSender) != null;
    }

    public boolean dispatchCommand(CommandSender commandSender, String string) {
        return this.dispatchCommand(commandSender, string, null);
    }

    public boolean dispatchCommand(CommandSender commandSender, String string, List<String> list) {
        String[] stringArray = string.split(" ", -1);
        if (stringArray.length == 0 || stringArray[0].isEmpty()) {
            return false;
        }
        Command command = this.getCommandIfEnabled(stringArray[0], commandSender);
        if (command == null) {
            return false;
        }
        if (!command.hasPermission(commandSender)) {
            if (list == null) {
                commandSender.sendMessage(command.getPermissionMessage() == null ? this.proxy.getTranslation("no_permission", new Object[0]) : command.getPermissionMessage());
            }
            return true;
        }
        String[] stringArray2 = Arrays.copyOfRange(stringArray, 1, stringArray.length);
        if (list == null) {
            try {
                if (this.proxy.getConfig().isLogCommands()) {
                    this.proxy.getLogger().log(Level.INFO, "{0} executed command: /{1}", new Object[]{commandSender.getName(), string});
                }
                command.execute(commandSender, stringArray2);
            }
            catch (Exception exception) {
                commandSender.sendMessage(ChatColor.RED + "An internal error occurred whilst executing this command, please check the console log for details.");
                ProxyServer.getInstance().getLogger().log(Level.WARNING, "Error in dispatching command", exception);
                this.callEvent(new ProxyExceptionEvent(new ProxyCommandException(exception, command, commandSender, stringArray2)));
            }
        } else if (string.contains(" ") && command instanceof TabExecutor) {
            try {
                for (String string2 : ((TabExecutor)((Object)command)).onTabComplete(commandSender, stringArray2)) {
                    list.add(string2);
                }
            }
            catch (Exception exception) {
                commandSender.sendMessage(ChatColor.RED + "An internal error occurred whilst executing this command, please check the console log for details.");
                ProxyServer.getInstance().getLogger().log(Level.WARNING, "Error in dispatching command", exception);
                this.callEvent(new ProxyExceptionEvent(new ProxyTabCompleteException(exception, command, commandSender, stringArray2)));
            }
        }
        return true;
    }

    public List<String> tabCompleteCommand(CommandSender commandSender, String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (string.indexOf(32) == -1) {
            for (Command command : this.commandMap.values()) {
                String string2;
                if (!command.getName().startsWith(string) || (string2 = command.getPermission()) != null && !string2.isEmpty() && !commandSender.hasPermission(string2)) continue;
                arrayList.add(command.getName());
            }
        } else {
            this.dispatchCommand(commandSender, string, arrayList);
        }
        return arrayList;
    }

    public Collection<Plugin> getPlugins() {
        return this.plugins.values();
    }

    public Plugin getPlugin(String string) {
        return this.plugins.get(string);
    }

    public void loadPlugins() {
        HashMap<PluginDescription, Boolean> hashMap = new HashMap<PluginDescription, Boolean>();
        for (Map.Entry<String, PluginDescription> entry : this.toLoad.entrySet()) {
            PluginDescription pluginDescription = entry.getValue();
            if (this.enablePlugin(hashMap, new Stack<PluginDescription>(), pluginDescription)) continue;
            ProxyServer.getInstance().getLogger().log(Level.WARNING, "Failed to enable {0}", entry.getKey());
        }
        this.toLoad.clear();
        this.toLoad = null;
    }

    public void enablePlugins() {
        for (Plugin plugin : this.plugins.values()) {
            try {
                plugin.onEnable();
                ProxyServer.getInstance().getLogger().log(Level.INFO, "Enabled plugin {0} version {1} by {2}", new Object[]{plugin.getDescription().getName(), plugin.getDescription().getVersion(), plugin.getDescription().getAuthor()});
            }
            catch (Throwable throwable) {
                String string = "Exception encountered when loading plugin: " + plugin.getDescription().getName();
                ProxyServer.getInstance().getLogger().log(Level.WARNING, string, throwable);
                this.callEvent(new ProxyExceptionEvent(new ProxyPluginEnableDisableException(string, throwable, plugin)));
            }
        }
    }

    private boolean enablePlugin(Map<PluginDescription, Boolean> map, Stack<PluginDescription> stack, PluginDescription pluginDescription) {
        Object object;
        if (map.containsKey(pluginDescription)) {
            return map.get(pluginDescription);
        }
        HashSet<String> hashSet = new HashSet<String>();
        hashSet.addAll(pluginDescription.getDepends());
        hashSet.addAll(pluginDescription.getSoftDepends());
        boolean bl = true;
        for (String object2 : hashSet) {
            Boolean bl2;
            object = this.toLoad.get(object2);
            Boolean bl3 = bl2 = object != null ? map.get(object) : Boolean.FALSE;
            if (bl2 == null) {
                if (stack.contains(object)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    for (PluginDescription pluginDescription2 : stack) {
                        stringBuilder.append(pluginDescription2.getName()).append(" -> ");
                    }
                    stringBuilder.append(pluginDescription.getName()).append(" -> ").append(object2);
                    ProxyServer.getInstance().getLogger().log(Level.WARNING, "Circular dependency detected: {0}", stringBuilder);
                    bl = false;
                } else {
                    stack.push(pluginDescription);
                    bl2 = this.enablePlugin(map, stack, (PluginDescription)object);
                    stack.pop();
                }
            }
            if (bl2 == Boolean.FALSE && pluginDescription.getDepends().contains(object2)) {
                ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} (required by {1}) is unavailable", new Object[]{String.valueOf(object2), pluginDescription.getName()});
                bl = false;
            }
            this.dependencyGraph.putEdge(pluginDescription.getName(), object2);
            if (bl) continue;
            break;
        }
        if (bl) {
            try {
                PluginClassloader pluginClassloader = new PluginClassloader(this.proxy, pluginDescription, pluginDescription.getFile(), this.libraryLoader != null ? this.libraryLoader.createLoader(pluginDescription) : null);
                Class<?> clazz = pluginClassloader.loadClass(pluginDescription.getMain());
                object = (Plugin)clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                this.plugins.put(pluginDescription.getName(), (Plugin)object);
                ((Plugin)object).onLoad();
                ProxyServer.getInstance().getLogger().log(Level.INFO, "Loaded plugin {0} version {1} by {2}", new Object[]{pluginDescription.getName(), pluginDescription.getVersion(), pluginDescription.getAuthor()});
            }
            catch (Throwable throwable) {
                this.proxy.getLogger().log(Level.WARNING, "Error loading plugin " + pluginDescription.getName(), throwable);
            }
        }
        map.put(pluginDescription, bl);
        return bl;
    }

    public void detectPlugins(File file) {
        Preconditions.checkNotNull(file, "folder");
        Preconditions.checkArgument(file.isDirectory(), "Must load from a directory");
        for (File file2 : file.listFiles()) {
            if (!file2.isFile() || !file2.getName().endsWith(".jar")) continue;
            try (JarFile jarFile = new JarFile(file2);){
                JarEntry jarEntry = jarFile.getJarEntry("bungee.yml");
                if (jarEntry == null) {
                    jarEntry = jarFile.getJarEntry("plugin.yml");
                }
                Preconditions.checkNotNull(jarEntry, "Plugin must have a plugin.yml or bungee.yml");
                try (InputStream inputStream = jarFile.getInputStream(jarEntry);){
                    PluginDescription pluginDescription = this.yaml.loadAs(inputStream, PluginDescription.class);
                    Preconditions.checkNotNull(pluginDescription.getName(), "Plugin from %s has no name", (Object)file2);
                    Preconditions.checkNotNull(pluginDescription.getMain(), "Plugin from %s has no main", (Object)file2);
                    pluginDescription.setFile(file2);
                    this.toLoad.put(pluginDescription.getName(), pluginDescription);
                }
            }
            catch (Exception exception) {
                ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not load plugin from file " + file2, exception);
            }
        }
    }

    public <T extends Event> T callEvent(T t2) {
        Preconditions.checkNotNull(t2, "event");
        long l2 = System.nanoTime();
        this.eventBus.post(t2, this::handleEventException);
        t2.postCall();
        long l3 = System.nanoTime() - l2;
        if (l3 > 250000000L) {
            ProxyServer.getInstance().getLogger().log(Level.WARNING, "Event {0} took {1}ms to process!", new Object[]{t2, l3 / 1000000L});
        }
        return t2;
    }

    public EventBus getEventBus() {
        return this.eventBus;
    }

    public void setEventBus(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    private <T extends Event> void handleEventException(String string, T t2, EventHandlerMethod eventHandlerMethod, Throwable throwable) {
        if (!(t2 instanceof ProxyExceptionEvent)) {
            this.callEvent(new ProxyExceptionEvent(new ProxyEventException(string, throwable, (Listener)eventHandlerMethod.getListener(), t2)));
        }
    }

    public void registerListener(Plugin plugin, Listener listener) {
        for (Method method : listener.getClass().getDeclaredMethods()) {
            Preconditions.checkArgument(!method.isAnnotationPresent(Subscribe.class), "Listener %s has registered using deprecated subscribe annotation! Please update to @EventHandler.", (Object)listener);
        }
        this.eventBus.register(listener);
        this.listenersByPlugin.put(plugin, listener);
    }

    public void unregisterListener(Listener listener) {
        this.eventBus.unregister(listener);
        this.listenersByPlugin.values().remove(listener);
    }

    public void unregisterListeners(Plugin plugin) {
        Iterator<Listener> iterator = this.listenersByPlugin.get(plugin).iterator();
        while (iterator.hasNext()) {
            this.eventBus.unregister(iterator.next());
            iterator.remove();
        }
    }

    public Collection<Map.Entry<String, Command>> getCommands() {
        return Collections.unmodifiableCollection(this.commandMap.entrySet());
    }

    boolean isTransitiveDepend(PluginDescription pluginDescription, PluginDescription pluginDescription2) {
        Preconditions.checkArgument(pluginDescription != null, "plugin");
        Preconditions.checkArgument(pluginDescription2 != null, "depend");
        return this.dependencyGraph.nodes().contains(pluginDescription.getName()) && Graphs.reachableNodes(this.dependencyGraph, pluginDescription.getName()).contains(pluginDescription2.getName());
    }

    public PluginManager(ProxyServer proxyServer, Yaml yaml, LibraryLoader libraryLoader) {
        this.proxy = proxyServer;
        this.yaml = yaml;
        this.libraryLoader = libraryLoader;
    }
}

