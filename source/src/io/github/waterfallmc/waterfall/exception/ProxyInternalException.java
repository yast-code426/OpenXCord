/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import io.github.waterfallmc.waterfall.event.ProxyExceptionEvent;
import io.github.waterfallmc.waterfall.exception.ProxyException;
import net.md_5.bungee.api.ProxyServer;

public class ProxyInternalException
extends ProxyException {
    public ProxyInternalException(String string) {
        super(string);
    }

    public ProxyInternalException(String string, Throwable throwable) {
        super(string, throwable);
    }

    public ProxyInternalException(Throwable throwable) {
        super(throwable);
    }

    protected ProxyInternalException(String string, Throwable throwable, boolean bl, boolean bl2) {
        super(string, throwable, bl, bl2);
    }

    public static void reportInternalException(Throwable throwable) {
        try {
            ProxyServer.getInstance().getPluginManager().callEvent(new ProxyExceptionEvent(new ProxyInternalException(throwable)));
        }
        catch (Throwable throwable2) {
            throwable2.printStackTrace();
        }
    }
}

