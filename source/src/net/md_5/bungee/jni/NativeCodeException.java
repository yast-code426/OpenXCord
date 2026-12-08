/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.jni;

public class NativeCodeException
extends Exception {
    public NativeCodeException(String string) {
        super(string);
    }

    public NativeCodeException(String string, int n2) {
        super(string + " : " + n2);
    }
}

