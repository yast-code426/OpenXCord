/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.prepare;

import me.minebuilders.natives.compression.LibNativePrepare;
import net.md_5.bungee.jni.prepare.XCordPreparer;

public class LibDeflateCompressorPreparer
implements XCordPreparer {
    @Override
    public int prepareCompressorAndGetStatus(int n2, int n3) {
        LibNativePrepare libNativePrepare = new LibNativePrepare();
        int n4 = libNativePrepare.prepare(n3, n2);
        if (n4 == 5 && (n3 >= 6 || n3 == -1)) {
            System.out.println("Warning, your system is missing vital instructions for high quality compression. Preparer has included fallback trampolines for performance!");
            n4 = 0;
        }
        return n4;
    }
}

