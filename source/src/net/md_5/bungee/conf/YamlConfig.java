/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee.conf;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ConfigurationAdapter;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.util.CaseInsensitiveMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.error.YAMLException;

public class YamlConfig
implements ConfigurationAdapter {
    private final Yaml yaml;
    private Map<String, Object> config;
    private final File file;

    public YamlConfig() {
        this(new File("config.yml"));
    }

    public YamlConfig(File file) {
        this.file = file;
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        this.yaml = new Yaml(dumperOptions);
    }

    @Override
    public void load() {
        this.load(true);
    }

    public void load(boolean bl) {
        Map map;
        Object object;
        try {
            this.file.createNewFile();
            object = new FileInputStream(this.file);
            try {
                try {
                    this.config = (Map)this.yaml.load((InputStream)object);
                }
                catch (YAMLException yAMLException) {
                    throw new RuntimeException("Invalid configuration encountered - this is a configuration error and NOT a bug! Please attempt to fix the error or see https://www.spigotmc.org/ for help.", yAMLException);
                }
            }
            finally {
                ((InputStream)object).close();
            }
            this.config = this.config == null ? new CaseInsensitiveMap<Object>() : new CaseInsensitiveMap<Object>(this.config);
        }
        catch (IOException iOException) {
            throw new RuntimeException("Could not load configuration!", iOException);
        }
        if (!bl) {
            return;
        }
        object = this.get("permissions", null);
        if (object == null) {
            this.set("permissions.default", Arrays.asList("bungeecord.command.server", "bungeecord.command.list"));
            this.set("permissions.admin", Arrays.asList("bungeecord.command.alert", "bungeecord.command.end", "bungeecord.command.ip", "bungeecord.command.reload"));
        }
        if ((map = (Map)this.get("groups", null)) == null) {
            this.set("groups.md_5", Collections.singletonList("admin"));
        }
    }

    private <T> T get(String string, T t2) {
        return this.get(string, t2, this.config);
    }

    private <T> T get(String string, T t2, Map map) {
        int n2 = string.indexOf(46);
        if (n2 == -1) {
            Object object = map.get(string);
            if (object == null && t2 != null) {
                object = t2;
                map.put(string, t2);
                this.save();
            }
            return (T)object;
        }
        String string2 = string.substring(0, n2);
        String string3 = string.substring(n2 + 1, string.length());
        LinkedHashMap linkedHashMap = (LinkedHashMap)map.get(string2);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(string2, linkedHashMap);
        }
        return this.get(string3, t2, linkedHashMap);
    }

    private void set(String string, Object object) {
        this.set(string, object, this.config);
    }

    private void set(String string, Object object, Map map) {
        int n2 = string.indexOf(46);
        if (n2 == -1) {
            if (object == null) {
                map.remove(string);
            } else {
                map.put(string, object);
            }
            this.save();
        } else {
            String string2 = string.substring(0, n2);
            String string3 = string.substring(n2 + 1, string.length());
            LinkedHashMap linkedHashMap = (LinkedHashMap)map.get(string2);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(string2, linkedHashMap);
            }
            this.set(string3, object, linkedHashMap);
        }
    }

    private void save() {
        try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)new FileOutputStream(this.file), StandardCharsets.UTF_8);){
            this.yaml.dump(this.config, outputStreamWriter);
        }
        catch (IOException iOException) {
            ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not save config", iOException);
        }
    }

    @Override
    public int getInt(String string, int n2) {
        return this.get(string, n2);
    }

    public double getDouble(String string, double d2) {
        return this.get(string, d2);
    }

    @Override
    public String getString(String string, String string2) {
        return this.get(string, string2);
    }

    @Override
    public boolean getBoolean(String string, boolean bl) {
        return this.get(string, bl);
    }

    @Override
    public Map<String, ServerInfo> getServers() {
        Map map = this.get("servers", Collections.singletonMap("lobby", new HashMap()));
        HashMap<String, ServerInfo> hashMap = new HashMap<String, ServerInfo>();
        for (Map.Entry entry : map.entrySet()) {
            Map map2 = entry.getValue();
            String string = entry.getKey();
            String string2 = this.get("address", "localhost:25565", map2);
            String string3 = ChatColor.translateAlternateColorCodes('&', this.get("motd", "&1Just another XCord - Forced Host", map2));
            boolean bl = this.get("restricted", false, map2);
            SocketAddress socketAddress = Util.getAddr(string2, g.a().q() && !string2.contains("localhost") && !aV.a(string2.split(":")[0]));
            ServerInfo serverInfo = ProxyServer.getInstance().constructServerInfo(string, socketAddress, string3, bl);
            hashMap.put(string, serverInfo);
        }
        return hashMap;
    }

    @Override
    @SuppressFBWarnings(value={"RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE"})
    public Collection<ListenerInfo> getListeners() {
        Collection collection = this.get("listeners", Arrays.asList(new HashMap()));
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("pvp.md-5.net", "pvp");
        HashSet<ListenerInfo> hashSet = new HashSet<ListenerInfo>();
        for (Map map : collection) {
            String string = this.get("motd", "&1Another XCord server", map);
            string = ChatColor.translateAlternateColorCodes('&', string);
            int n2 = this.get("max_players", 1, map);
            boolean bl = this.get("force_default_server", false, map);
            String string2 = this.get("host", "0.0.0.0:25577", map);
            int n3 = this.get("tab_size", 60, map);
            SocketAddress socketAddress = Util.getAddr(string2);
            CaseInsensitiveMap<String> caseInsensitiveMap = new CaseInsensitiveMap<String>(this.get("forced_hosts", hashMap, map));
            String string3 = this.get("tab_list", "GLOBAL_PING", map);
            DefaultTabList defaultTabList = DefaultTabList.valueOf(string3.toUpperCase(Locale.ROOT));
            if (defaultTabList == null) {
                defaultTabList = DefaultTabList.GLOBAL_PING;
            }
            boolean bl2 = this.get("bind_local_address", true, map);
            boolean bl3 = this.get("ping_passthrough", false, map);
            boolean bl4 = this.get("query_enabled", false, map);
            int n4 = this.get("query_port", 25577, map);
            boolean bl5 = this.get("proxy_protocol", false, map);
            ArrayList<String> arrayList = new ArrayList<String>(this.get("priorities", Collections.EMPTY_LIST, map));
            String string4 = this.get("default_server", null, map);
            String string5 = this.get("fallback_server", null, map);
            if (string4 != null) {
                arrayList.add(string4);
                this.set("default_server", null, map);
            }
            if (string5 != null) {
                arrayList.add(string5);
                this.set("fallback_server", null, map);
            }
            if (arrayList.isEmpty()) {
                arrayList.add("lobby");
            }
            this.set("priorities", arrayList, map);
            ListenerInfo listenerInfo = new ListenerInfo(socketAddress, string, n2, n3, arrayList, bl, caseInsensitiveMap, defaultTabList.toString(), bl2, bl3, n4, bl4, bl5);
            hashSet.add(listenerInfo);
        }
        return hashSet;
    }

    @Override
    public Collection<String> getGroups(String string) {
        Map map = this.get("groups", Collections.emptyMap());
        Collection collection = (Collection)map.get(string);
        HashSet<String> hashSet = collection == null ? new HashSet<String>() : new HashSet(collection);
        hashSet.add("default");
        return hashSet;
    }

    @Override
    public Collection<?> getList(String string, Collection<?> collection) {
        return this.get(string, collection);
    }

    @Override
    public Collection<String> getPermissions(String string) {
        Collection collection = this.get("permissions." + string, null);
        return collection == null ? Collections.EMPTY_SET : collection;
    }

    private static enum DefaultTabList {
        GLOBAL,
        GLOBAL_PING,
        SERVER;

    }
}

