/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.CodeSigner;
import java.security.CodeSource;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.PluginDescription;

final class PluginClassloader
extends URLClassLoader {
    private static final Set<PluginClassloader> allLoaders = new CopyOnWriteArraySet<PluginClassloader>();
    private final ProxyServer proxy;
    private final PluginDescription desc;
    private final JarFile jar;
    private final Manifest manifest;
    private final URL url;
    private final ClassLoader libraryLoader;
    private Plugin plugin;

    public PluginClassloader(ProxyServer proxyServer, PluginDescription pluginDescription, File file, ClassLoader classLoader) throws IOException {
        super(new URL[]{file.toURI().toURL()});
        this.proxy = proxyServer;
        this.desc = pluginDescription;
        this.jar = new JarFile(file);
        this.manifest = this.jar.getManifest();
        this.url = file.toURI().toURL();
        this.libraryLoader = classLoader;
        allLoaders.add(this);
    }

    @Override
    protected Class<?> loadClass(String string, boolean bl) throws ClassNotFoundException {
        return this.loadClass0(string, bl, true, true);
    }

    private Class<?> loadClass0(String string, boolean bl, boolean bl2, boolean bl3) throws ClassNotFoundException {
        try {
            Class<?> clazz = super.loadClass(string, bl);
            if (bl2 || clazz.getClassLoader() == this) {
                return clazz;
            }
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        if (bl3 && this.libraryLoader != null) {
            try {
                return this.libraryLoader.loadClass(string);
            }
            catch (ClassNotFoundException classNotFoundException) {
                // empty catch block
            }
        }
        if (bl2) {
            for (PluginClassloader pluginClassloader : allLoaders) {
                if (pluginClassloader == this) continue;
                try {
                    return pluginClassloader.loadClass0(string, bl, false, this.proxy.getPluginManager().isTransitiveDepend(this.desc, pluginClassloader.desc));
                }
                catch (ClassNotFoundException classNotFoundException) {
                }
            }
        }
        throw new ClassNotFoundException(string);
    }

    @Override
    protected Class<?> findClass(String string) throws ClassNotFoundException {
        String string2 = string.replace('.', '/').concat(".class");
        JarEntry jarEntry = this.jar.getJarEntry(string2);
        if (jarEntry != null) {
            CodeSigner[] codeSignerArray;
            byte[] byArray;
            block15: {
                try (InputStream inputStream = this.jar.getInputStream(jarEntry);){
                    byArray = ByteStreams.toByteArray(inputStream);
                }
                catch (IOException iOException) {
                    throw new ClassNotFoundException(string, iOException);
                }
                int n2 = string.lastIndexOf(46);
                if (n2 != -1 && this.getPackage((String)(codeSignerArray = string.substring(0, n2))) == null) {
                    try {
                        if (this.manifest != null) {
                            this.definePackage((String)codeSignerArray, this.manifest, this.url);
                        } else {
                            this.definePackage((String)codeSignerArray, null, null, null, null, null, null, null);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        if (this.getPackage((String)codeSignerArray) != null) break block15;
                        throw new IllegalStateException("Cannot find package " + (String)codeSignerArray);
                    }
                }
            }
            codeSignerArray = jarEntry.getCodeSigners();
            CodeSource codeSource = new CodeSource(this.url, codeSignerArray);
            return this.defineClass(string, byArray, 0, byArray.length, codeSource);
        }
        return super.findClass(string);
    }

    @Override
    public void close() throws IOException {
        try {
            super.close();
        }
        finally {
            this.jar.close();
        }
    }

    void init(Plugin plugin) {
        Preconditions.checkArgument(plugin != null, "plugin");
        Preconditions.checkArgument(plugin.getClass().getClassLoader() == this, "Plugin has incorrect ClassLoader");
        if (this.plugin != null) {
            throw new IllegalArgumentException("Plugin already initialized!");
        }
        this.plugin = plugin;
        plugin.init(this.proxy, this.desc);
    }

    public String toString() {
        return "PluginClassloader(desc=" + this.desc + ")";
    }

    static {
        ClassLoader.registerAsParallelCapable();
    }
}

