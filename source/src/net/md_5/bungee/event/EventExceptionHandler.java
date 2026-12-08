/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.event;

import net.md_5.bungee.event.EventHandlerMethod;

public interface EventExceptionHandler<T> {
    public void handleEventException(String var1, T var2, EventHandlerMethod var3, Throwable var4);
}

