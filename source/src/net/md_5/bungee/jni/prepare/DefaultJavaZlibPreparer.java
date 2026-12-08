/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni.prepare;

import net.md_5.bungee.jni.prepare.XCordPreparer;

public class DefaultJavaZlibPreparer
implements XCordPreparer {
    @Override
    public int prepareCompressorAndGetStatus(int n2, int n3) {
        try {
            Class.forName("java.util.zip.Deflater");
            Class.forName("java.util.zip.Inflater");
        }
        catch (ClassNotFoundException classNotFoundException) {
            System.out.println("Warning: Your Java version is missing vital compression classes! Please downgrade");
            return 1;
        }
        if (n2 < 0 || n2 > 9) {
            System.out.println("Warning: JavaZLib compression levels can only be between 0-9!");
        }
        if (n3 > 0 && n3 < 50 && n2 < 5 && n2 > 0) {
            System.out.println("Warning: Your compression level is too low for this threshold to have a purpose!");
        }
        return 0;
    }
}

