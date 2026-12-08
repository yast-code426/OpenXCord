/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.event;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.Stopwatch;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.api.plugin.Plugin;

public class AsyncEvent<T>
extends Event {
    private Callback<T> done;
    private final Map<Plugin, AtomicInteger> intents = new ConcurrentHashMap<Plugin, AtomicInteger>();
    private final AtomicBoolean fired = new AtomicBoolean();
    private final AtomicInteger latch = new AtomicInteger();
    private Stopwatch<Plugin> stopwatch = null;

    public AsyncEvent(Callback<T> callback) {
        this.done = callback;
    }

    @Override
    public void postCall() {
        if (this.latch.get() == 0) {
            this.done.done(this, null);
        }
        this.fired.set(true);
    }

    public void registerIntent(Plugin plugin) {
        Preconditions.checkState(!this.fired.get(), "Event %s has already been fired", (Object)this);
        AtomicInteger atomicInteger = this.intents.get(plugin);
        if (atomicInteger == null) {
            this.intents.put(plugin, new AtomicInteger(1));
            if (this.stopwatch != null) {
                this.stopwatch.start(plugin);
            }
        } else {
            atomicInteger.incrementAndGet();
        }
        this.latch.incrementAndGet();
    }

    public void completeIntent(Plugin plugin) {
        AtomicInteger atomicInteger = this.intents.get(plugin);
        Preconditions.checkState(atomicInteger != null && atomicInteger.get() > 0, "Plugin %s has not registered intents for event %s", (Object)plugin, (Object)this);
        if (this.stopwatch != null) {
            this.stopwatch.stop(plugin);
        }
        atomicInteger.decrementAndGet();
        if (this.fired.get()) {
            if (this.latch.decrementAndGet() == 0) {
                this.done.done(this, null);
            }
        } else {
            this.latch.decrementAndGet();
        }
    }

    public Stopwatch<Plugin> getStopwatch() {
        return this.stopwatch;
    }

    public void setStopwatch(Stopwatch<Plugin> stopwatch) {
        this.stopwatch = stopwatch;
    }

    public Callback<T> getDoneCallback() {
        return this.done;
    }

    public void setDoneCallback(Callback<T> callback) {
        this.done = callback;
    }

    public void setDone(Callback<T> callback) {
        this.done = callback;
    }

    public String toString() {
        return "AsyncEvent(super=" + super.toString() + ", done=" + this.done + ", intents=" + this.intents + ", fired=" + this.fired + ", latch=" + this.latch + ", stopwatch=" + this.getStopwatch() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AsyncEvent)) {
            return false;
        }
        AsyncEvent asyncEvent = (AsyncEvent)object;
        if (!asyncEvent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        Callback<T> callback = this.done;
        Callback<T> callback2 = asyncEvent.done;
        if (callback == null ? callback2 != null : !callback.equals(callback2)) {
            return false;
        }
        Map<Plugin, AtomicInteger> map = this.intents;
        Map<Plugin, AtomicInteger> map2 = asyncEvent.intents;
        if (map == null ? map2 != null : !((Object)map).equals(map2)) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.fired;
        AtomicBoolean atomicBoolean2 = asyncEvent.fired;
        if (atomicBoolean == null ? atomicBoolean2 != null : !atomicBoolean.equals(atomicBoolean2)) {
            return false;
        }
        AtomicInteger atomicInteger = this.latch;
        AtomicInteger atomicInteger2 = asyncEvent.latch;
        if (atomicInteger == null ? atomicInteger2 != null : !atomicInteger.equals(atomicInteger2)) {
            return false;
        }
        Stopwatch<Plugin> stopwatch = this.getStopwatch();
        Stopwatch<Plugin> stopwatch2 = asyncEvent.getStopwatch();
        return !(stopwatch == null ? stopwatch2 != null : !stopwatch.equals(stopwatch2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof AsyncEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        Callback<T> callback = this.done;
        n3 = n3 * 59 + (callback == null ? 43 : callback.hashCode());
        Map<Plugin, AtomicInteger> map = this.intents;
        n3 = n3 * 59 + (map == null ? 43 : ((Object)map).hashCode());
        AtomicBoolean atomicBoolean = this.fired;
        n3 = n3 * 59 + (atomicBoolean == null ? 43 : atomicBoolean.hashCode());
        AtomicInteger atomicInteger = this.latch;
        n3 = n3 * 59 + (atomicInteger == null ? 43 : atomicInteger.hashCode());
        Stopwatch<Plugin> stopwatch = this.getStopwatch();
        n3 = n3 * 59 + (stopwatch == null ? 43 : stopwatch.hashCode());
        return n3;
    }
}

