/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee.module;

import com.google.common.base.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.Writer;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.logging.Level;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.PluginDescription;
import net.md_5.bungee.module.JenkinsModuleSource;
import net.md_5.bungee.module.ModuleSource;
import net.md_5.bungee.module.ModuleSpec;
import net.md_5.bungee.module.ModuleVersion;
import net.md_5.bungee.util.CaseInsensitiveMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

public class ModuleManager {
    private final Map<String, ModuleSource> knownSources = new HashMap<String, ModuleSource>();

    public ModuleManager() {
        this.knownSources.put("jenkins", new JenkinsModuleSource());
    }

    @SuppressFBWarnings(value={"SF_SWITCH_FALLTHROUGH", "SF_SWITCH_NO_DEFAULT"})
    public void load(ProxyServer proxyServer, File file) throws Exception {
        Object object;
        CaseInsensitiveMap<Object> caseInsensitiveMap;
        file.mkdir();
        ModuleVersion moduleVersion = ModuleVersion.parse(proxyServer.getVersion());
        if (moduleVersion == null) {
            proxyServer.getLogger().warning("Couldn't detect bungee version. Custom build?");
            return;
        }
        ArrayList<ModuleSpec> arrayList = new ArrayList<ModuleSpec>();
        File file2 = new File("modules.yml");
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        Yaml yaml = new Yaml(dumperOptions);
        file2.createNewFile();
        try (Object object2 = new FileInputStream(file2);){
            caseInsensitiveMap = (CaseInsensitiveMap<Object>)yaml.load((InputStream)object2);
        }
        caseInsensitiveMap = caseInsensitiveMap == null ? new CaseInsensitiveMap<Object>() : new CaseInsensitiveMap(caseInsensitiveMap);
        object2 = new ArrayList();
        Object v2 = caseInsensitiveMap.get("modules");
        if (v2 != null) {
            object2.addAll((Collection)v2);
        }
        int n2 = caseInsensitiveMap.containsKey("version") ? (Integer)caseInsensitiveMap.get("version") : 0;
        switch (n2) {
            case 0: {
                object2.add("jenkins://cmd_alert");
                object2.add("jenkins://cmd_find");
                object2.add("jenkins://cmd_list");
                object2.add("jenkins://cmd_send");
                object2.add("jenkins://cmd_server");
            }
            case 1: {
                object2.add("jenkins://reconnect_yaml");
            }
        }
        caseInsensitiveMap.put("modules", object2);
        caseInsensitiveMap.put("version", 2);
        try (Iterator iterator = new FileWriter(file2);){
            yaml.dump(caseInsensitiveMap, (Writer)((Object)iterator));
        }
        for (String object3 : (List)caseInsensitiveMap.get("modules")) {
            object = new URI(object3);
            ModuleSource moduleSource = this.knownSources.get(((URI)object).getScheme());
            if (moduleSource == null) {
                System.out.println("Unknown module source: " + object3);
                continue;
            }
            String string = ((URI)object).getAuthority();
            if (string == null) {
                System.out.println("Unknown module host: " + object3);
                continue;
            }
            ModuleSpec moduleSpec = new ModuleSpec(string, new File(file, string + ".jar"), moduleSource);
            arrayList.add(moduleSpec);
            System.out.println("Discovered module: " + moduleSpec);
        }
        for (ModuleSpec moduleSpec : arrayList) {
            object = moduleSpec.getFile().exists() ? this.getVersion(moduleSpec.getFile()) : null;
            if (moduleVersion.equals(object)) continue;
            System.out.println("Attempting to update plugin from " + object + " to " + moduleVersion);
            moduleSpec.getProvider().retrieve(moduleSpec, moduleVersion);
        }
    }

    /*
     * Enabled aggressive exception aggregation
     */
    @SuppressFBWarnings(value={"REC_CATCH_EXCEPTION"})
    private ModuleVersion getVersion(File file) {
        try (JarFile jarFile = new JarFile(file);){
            ModuleVersion moduleVersion;
            block13: {
                JarEntry jarEntry = jarFile.getJarEntry("plugin.yml");
                Preconditions.checkNotNull(jarEntry, "Plugin must have a plugin.yml");
                InputStream inputStream = jarFile.getInputStream(jarEntry);
                try {
                    PluginDescription pluginDescription = new Yaml().loadAs(inputStream, PluginDescription.class);
                    moduleVersion = ModuleVersion.parse(pluginDescription.getVersion());
                    if (inputStream == null) break block13;
                }
                catch (Throwable throwable) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                inputStream.close();
            }
            return moduleVersion;
        }
        catch (Exception exception) {
            ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not check module from file " + file, exception);
            return null;
        }
    }
}

