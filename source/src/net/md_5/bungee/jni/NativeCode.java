/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni;

import com.google.common.io.ByteStreams;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.function.Supplier;
import net.md_5.bungee.jni.cipher.BungeeCipher;
import net.md_5.bungee.jni.zlib.XCordNativeZLib;

public final class NativeCode<T> {
    private final String name;
    private final Supplier<? extends T> javaImpl;
    private final Supplier<? extends T> nativeImpl;
    private boolean loaded;

    public NativeCode(String string, Supplier<? extends T> supplier, Supplier<? extends T> supplier2) {
        this(string, supplier, supplier2, null);
    }

    public NativeCode(String string, Supplier<? extends T> supplier, Supplier<? extends T> supplier2, Supplier<? extends T> supplier3) {
        if ("Mac OS X".equals(System.getProperty("os.name"))) {
            string = "osx-" + string;
            if (string.contains("compress")) {
                supplier2 = supplier3;
            }
        } else if (supplier2.get() instanceof XCordNativeZLib) {
            System.out.println("XCord is attempting to load the native compression library");
            string = string + "-xcord";
        }
        System.out.println("Attempting to load:: " + string);
        this.name = string;
        this.javaImpl = supplier;
        this.nativeImpl = supplier2;
    }

    public T newInstance() {
        return this.loaded ? this.nativeImpl.get() : this.javaImpl.get();
    }

    public boolean load() {
        if (!this.loaded && NativeCode.isSupported()) {
            String string = "bungeecord-" + this.name;
            try {
                System.loadLibrary(string);
                this.loaded = true;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (!this.loaded) {
                try (InputStream inputStream = BungeeCipher.class.getClassLoader().getResourceAsStream(this.name + ".so");){
                    File file = File.createTempFile(string, ".so");
                    file.deleteOnExit();
                    try (FileOutputStream fileOutputStream = new FileOutputStream(file);){
                        ByteStreams.copy(inputStream, fileOutputStream);
                    }
                    System.load(file.getPath());
                    this.loaded = true;
                    System.out.println("Loaded native library: " + this.name);
                }
                catch (IOException iOException) {
                }
                catch (Exception exception) {
                    System.out.println("Could not load native library: " + exception.getMessage());
                }
            }
        }
        return this.loaded;
    }

    public boolean supportsNative() {
        return this.loaded;
    }

    public static boolean isSupported() {
        return !(!"Linux".equals(System.getProperty("os.name")) && !"Mac OS X".equals(System.getProperty("os.name")) || !"amd64".equals(System.getProperty("os.arch")) && !"x86_64".equals(System.getProperty("os.arch")));
    }
}

