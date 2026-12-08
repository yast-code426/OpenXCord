/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.proxyfork.antiproxy;

import java.io.Serializable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b
extends Enum<b>
implements Serializable {
    public static final /* enum */ b a = new b();
    public static final /* enum */ b b = new b();
    public static final /* enum */ b c = new b();
    public static final /* enum */ b d = new b();
    private static final /* synthetic */ b[] a;

    public static b[] values() {
        return (b[])a.clone();
    }

    public static b valueOf(String string) {
        return Enum.valueOf(b.class, string);
    }

    private static /* synthetic */ b[] a() {
        return new b[]{a, b, c, d};
    }

    static {
        a = me.minebuilders.proxyfork.antiproxy.b.a();
    }
}

