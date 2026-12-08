/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.common.base.Joiner;
import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedLongs;
import io.github.waterfallmc.waterfall.utils.Hex;
import io.netty.channel.unix.DomainSocketAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import java.util.UUID;

public class Util {
    public static final int DEFAULT_PORT = 25565;

    public static String unicode(char c2) {
        return "\\u" + String.format("%04x", c2).toUpperCase(Locale.ROOT);
    }

    public static SocketAddress getAddr(String string) {
        return Util.getAddr(string, false);
    }

    public static SocketAddress getAddr(String string, boolean bl) {
        URI uRI = null;
        try {
            uRI = new URI(string);
        }
        catch (URISyntaxException uRISyntaxException) {
            // empty catch block
        }
        if (uRI != null && "unix".equals(uRI.getScheme())) {
            return new DomainSocketAddress(uRI.getPath());
        }
        if (uRI == null || uRI.getHost() == null) {
            try {
                uRI = new URI("tcp://" + string);
            }
            catch (URISyntaxException uRISyntaxException) {
                throw new IllegalArgumentException("Bad hostline: " + string, uRISyntaxException);
            }
        }
        if (uRI.getHost() == null) {
            throw new IllegalArgumentException("Invalid host/address: " + string);
        }
        if (bl) {
            return InetSocketAddress.createUnresolved(uRI.getHost(), uRI.getPort() == -1 ? 25565 : uRI.getPort());
        }
        return new InetSocketAddress(uRI.getHost(), uRI.getPort() == -1 ? 25565 : uRI.getPort());
    }

    public static String hex(int n2) {
        return Hex.encodeString(Ints.toByteArray(n2));
    }

    public static String exception(Throwable throwable) {
        StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
        return throwable.getClass().getSimpleName() + " : " + throwable.getMessage() + (stackTraceElementArray.length > 0 ? " @ " + throwable.getStackTrace()[0].getClassName() + ":" + throwable.getStackTrace()[0].getLineNumber() : "");
    }

    public static String csv(Iterable<?> iterable) {
        return Util.format(iterable, ", ");
    }

    public static String format(Iterable<?> iterable, String string) {
        return Joiner.on(string).join(iterable);
    }

    public static UUID getUUID(String string) {
        return new UUID(UnsignedLongs.parseUnsignedLong(string.substring(0, 16), 16), UnsignedLongs.parseUnsignedLong(string.substring(16), 16));
    }
}

