/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.event;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class EventHandlerMethod {
    private final Object listener;
    private final Method method;

    public void invoke(Object object) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.method.invoke(this.listener, object);
    }

    public EventHandlerMethod(Object object, Method method) {
        this.listener = object;
        this.method = method;
    }

    public Object getListener() {
        return this.listener;
    }

    public Method getMethod() {
        return this.method;
    }
}

