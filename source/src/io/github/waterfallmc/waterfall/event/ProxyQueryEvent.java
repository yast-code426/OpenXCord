/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package io.github.waterfallmc.waterfall.event;

import io.github.waterfallmc.waterfall.QueryResult;
import lombok.NonNull;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.plugin.Event;

public class ProxyQueryEvent
extends Event {
    @NonNull
    private final ListenerInfo listener;
    @NonNull
    private QueryResult result;

    public ProxyQueryEvent(@NonNull ListenerInfo listenerInfo, @NonNull QueryResult queryResult) {
        if (listenerInfo == null) {
            throw new NullPointerException("listener is marked non-null but is null");
        }
        if (queryResult == null) {
            throw new NullPointerException("result is marked non-null but is null");
        }
        this.listener = listenerInfo;
        this.result = queryResult;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ProxyQueryEvent)) {
            return false;
        }
        ProxyQueryEvent proxyQueryEvent = (ProxyQueryEvent)object;
        if (!proxyQueryEvent.canEqual(this)) {
            return false;
        }
        ListenerInfo listenerInfo = this.getListener();
        ListenerInfo listenerInfo2 = proxyQueryEvent.getListener();
        if (listenerInfo == null ? listenerInfo2 != null : !((Object)listenerInfo).equals(listenerInfo2)) {
            return false;
        }
        QueryResult queryResult = this.getResult();
        QueryResult queryResult2 = proxyQueryEvent.getResult();
        return !(queryResult == null ? queryResult2 != null : !((Object)queryResult).equals(queryResult2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ProxyQueryEvent;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ListenerInfo listenerInfo = this.getListener();
        n3 = n3 * 59 + (listenerInfo == null ? 43 : ((Object)listenerInfo).hashCode());
        QueryResult queryResult = this.getResult();
        n3 = n3 * 59 + (queryResult == null ? 43 : ((Object)queryResult).hashCode());
        return n3;
    }

    @NonNull
    public ListenerInfo getListener() {
        return this.listener;
    }

    @NonNull
    public QueryResult getResult() {
        return this.result;
    }

    public void setResult(@NonNull QueryResult queryResult) {
        if (queryResult == null) {
            throw new NullPointerException("result is marked non-null but is null");
        }
        this.result = queryResult;
    }

    public String toString() {
        return "ProxyQueryEvent(listener=" + this.getListener() + ", result=" + this.getResult() + ")";
    }
}

