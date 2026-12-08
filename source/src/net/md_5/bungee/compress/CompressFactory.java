/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.compress;

import net.md_5.bungee.jni.NativeCode;
import net.md_5.bungee.jni.prepare.DefaultJavaZlibPreparer;
import net.md_5.bungee.jni.prepare.LibDeflateCompressorPreparer;
import net.md_5.bungee.jni.prepare.XCordPreparer;
import net.md_5.bungee.jni.zlib.BungeeZlib;
import net.md_5.bungee.jni.zlib.JavaZlib;
import net.md_5.bungee.jni.zlib.NativeZlib;
import net.md_5.bungee.jni.zlib.XCordNativeZLib;

public class CompressFactory {
    public static final NativeCode<BungeeZlib> zlib = new NativeCode<BungeeZlib>("native-compress", JavaZlib::new, XCordNativeZLib::new, NativeZlib::new);
    public static final NativeCode<XCordPreparer> zlibInstaller = new NativeCode<XCordPreparer>("native-compressor-installer", DefaultJavaZlibPreparer::new, LibDeflateCompressorPreparer::new, null);
}

