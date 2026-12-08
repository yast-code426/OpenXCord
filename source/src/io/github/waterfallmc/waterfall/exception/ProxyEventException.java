/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import com.google.common.base.Preconditions;
import io.github.waterfallmc.waterfall.exception.ProxyException;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.api.plugin.Listener;

public class ProxyEventException
extends ProxyException {
    private final Listener listener;
    private final Event event;

    public ProxyEventException(String string, Throwable throwable, Listener listener, Event event) {
        super(string, throwable);
        this.listener = Preconditions.checkNotNull(listener, "listener");
        this.event = Preconditions.checkNotNull(event, "event");
    }

    public ProxyEventException(Throwable throwable, Listener listener, Event event) {
        super(throwable);
        this.listener = Preconditions.checkNotNull(listener, "listener");
        this.event = Preconditions.checkNotNull(event, "event");
    }

    protected ProxyEventException(String string, Throwable throwable, boolean bl, boolean bl2, Listener listener, Event event) {
        super(string, throwable, bl, bl2);
        this.listener = Preconditions.checkNotNull(listener, "listener");
        this.event = Preconditions.checkNotNull(event, "event");
    }

    public Listener getListener() {
        return this.listener;
    }

    public Event getEvent() {
        return this.event;
    }
}

