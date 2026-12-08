/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.util;

import com.google.common.base.Preconditions;
import java.net.Inet6Address;
import java.net.InetSocketAddress;

public class AddressUtil {
    public static String sanitizeAddress(InetSocketAddress inetSocketAddress) {
        Preconditions.checkArgument(!inetSocketAddress.isUnresolved(), "Unresolved address");
        String string = inetSocketAddress.getAddress().getHostAddress();
        if (inetSocketAddress.getAddress() instanceof Inet6Address) {
            int n2 = string.indexOf(37);
            return n2 == -1 ? string : string.substring(0, n2);
        }
        return string;
    }

    private AddressUtil() {
    }
}

