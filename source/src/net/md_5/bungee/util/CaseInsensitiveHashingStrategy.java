/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.util;

import gnu.trove.strategy.HashingStrategy;
import java.util.Locale;

class CaseInsensitiveHashingStrategy
implements HashingStrategy {
    static final CaseInsensitiveHashingStrategy INSTANCE = new CaseInsensitiveHashingStrategy();

    CaseInsensitiveHashingStrategy() {
    }

    public int computeHashCode(Object object) {
        return ((String)object).toLowerCase(Locale.ROOT).hashCode();
    }

    public boolean equals(Object object, Object object2) {
        return object.equals(object2) || object instanceof String && object2 instanceof String && ((String)object).toLowerCase(Locale.ROOT).equals(((String)object2).toLowerCase(Locale.ROOT));
    }
}

