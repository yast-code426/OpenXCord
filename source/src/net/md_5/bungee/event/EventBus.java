/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.event;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.md_5.bungee.event.EventExceptionHandler;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.event.EventHandlerMethod;

public class EventBus {
    protected final Map<Class<?>, Map<Byte, Map<Object, Method[]>>> byListenerAndPriority = new HashMap();
    protected final Map<Class<?>, EventHandlerMethod[]> byEventBaked = new ConcurrentHashMap();
    private final Lock lock = new ReentrantLock();
    private final Logger logger;
    private boolean[] nonEmptyListeners = new boolean[0];
    private final Map<Class<?>, Integer> watchingEmptyListeners = new IdentityHashMap();

    public EventBus() {
        this(null);
    }

    public EventBus(Logger logger) {
        this.logger = logger == null ? Logger.getLogger("global") : logger;
    }

    public boolean isWatchedListenerActive(int n2) {
        if (n2 >= this.nonEmptyListeners.length) {
            return true;
        }
        return this.nonEmptyListeners[n2];
    }

    public int watchForEmpty(Class<?> clazz) {
        this.watchingEmptyListeners.put(clazz, this.nonEmptyListeners.length);
        if (this.nonEmptyListeners.length < this.watchingEmptyListeners.size()) {
            this.nonEmptyListeners = Arrays.copyOf(this.nonEmptyListeners, this.nonEmptyListeners.length + 1);
        }
        return this.nonEmptyListeners.length - 1;
    }

    public <T> void post(T t2, EventExceptionHandler<T> eventExceptionHandler) {
        EventHandlerMethod[] eventHandlerMethodArray = this.byEventBaked.get(t2.getClass());
        if (eventHandlerMethodArray != null) {
            for (EventHandlerMethod eventHandlerMethod : eventHandlerMethodArray) {
                try {
                    eventHandlerMethod.invoke(t2);
                }
                catch (IllegalAccessException illegalAccessException) {
                    throw new Error("Method became inaccessible: " + t2, illegalAccessException);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw new Error("Method rejected target/argument: " + t2, illegalArgumentException);
                }
                catch (InvocationTargetException invocationTargetException) {
                    String string = MessageFormat.format("Error dispatching event {0} to listener {1}", t2, eventHandlerMethod.getListener());
                    this.logger.log(Level.WARNING, string, invocationTargetException.getCause());
                    if (eventExceptionHandler == null) continue;
                    eventExceptionHandler.handleEventException(string, t2, eventHandlerMethod, invocationTargetException);
                }
            }
        }
    }

    private Map<Class<?>, Map<Byte, Set<Method>>> findHandlers(Object object) {
        HashMap hashMap = new HashMap();
        ImmutableCollection immutableCollection = ((ImmutableSet.Builder)((ImmutableSet.Builder)ImmutableSet.builder().add(object.getClass().getMethods())).add(object.getClass().getDeclaredMethods())).build();
        for (Method method : immutableCollection) {
            HashSet<Method> hashSet;
            EventHandler eventHandler = method.getAnnotation(EventHandler.class);
            if (eventHandler == null) continue;
            Class<?>[] classArray = method.getParameterTypes();
            if (classArray.length != 1) {
                this.logger.log(Level.INFO, "Method {0} in class {1} annotated with {2} does not have single argument", new Object[]{method, object.getClass(), eventHandler});
                continue;
            }
            HashMap<Byte, HashSet<Method>> hashMap2 = (HashMap<Byte, HashSet<Method>>)hashMap.get(classArray[0]);
            if (hashMap2 == null) {
                hashMap2 = new HashMap<Byte, HashSet<Method>>();
                hashMap.put(classArray[0], hashMap2);
            }
            if ((hashSet = (HashSet<Method>)hashMap2.get(eventHandler.priority())) == null) {
                hashSet = new HashSet<Method>();
                hashMap2.put(eventHandler.priority(), hashSet);
            }
            hashSet.add(method);
        }
        return hashMap;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void register(Object object) {
        Map<Class<?>, Map<Byte, Set<Method>>> map = this.findHandlers(object);
        this.lock.lock();
        try {
            for (Map.Entry<Class<?>, Map<Byte, Set<Method>>> entry : map.entrySet()) {
                Map<Byte, Map<Object, Method[]>> map2 = this.byListenerAndPriority.get(entry.getKey());
                if (map2 == null) {
                    map2 = new HashMap<Byte, Map<Object, Method[]>>();
                    this.byListenerAndPriority.put(entry.getKey(), map2);
                }
                for (Map.Entry<Byte, Set<Method>> entry2 : entry.getValue().entrySet()) {
                    Map<Object, Method[]> map3 = map2.get(entry2.getKey());
                    if (map3 == null) {
                        map3 = new HashMap<Object, Method[]>();
                        map2.put(entry2.getKey(), map3);
                    }
                    map3.put(object, entry2.getValue().toArray(new Method[0]));
                }
                this.bakeHandlers(entry.getKey());
            }
        }
        finally {
            this.lock.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unregister(Object object) {
        Map<Class<?>, Map<Byte, Set<Method>>> map = this.findHandlers(object);
        this.lock.lock();
        try {
            for (Map.Entry<Class<?>, Map<Byte, Set<Method>>> entry : map.entrySet()) {
                Map<Byte, Map<Object, Method[]>> map2 = this.byListenerAndPriority.get(entry.getKey());
                if (map2 != null) {
                    for (Byte by : entry.getValue().keySet()) {
                        Map<Object, Method[]> map3 = map2.get(by);
                        if (map3 == null) continue;
                        map3.remove(object);
                        if (!map3.isEmpty()) continue;
                        map2.remove(by);
                    }
                    if (map2.isEmpty()) {
                        this.byListenerAndPriority.remove(entry.getKey());
                    }
                }
                this.bakeHandlers(entry.getKey());
            }
        }
        finally {
            this.lock.unlock();
        }
    }

    private void bakeHandlers(Class<?> clazz) {
        Map<Byte, Map<Object, Method[]>> map;
        Integer n2 = this.watchingEmptyListeners.get(clazz);
        if (n2 != null) {
            this.nonEmptyListeners[n2.intValue()] = true;
        }
        if ((map = this.byListenerAndPriority.get(clazz)) != null) {
            byte by;
            ArrayList<EventHandlerMethod> arrayList = new ArrayList<EventHandlerMethod>(map.size() * 2);
            byte by2 = -128;
            do {
                Map<Object, Method[]> map2;
                if ((map2 = map.get(by2)) != null) {
                    for (Map.Entry<Object, Method[]> entry : map2.entrySet()) {
                        for (Method method : entry.getValue()) {
                            EventHandlerMethod eventHandlerMethod = new EventHandlerMethod(entry.getKey(), method);
                            arrayList.add(eventHandlerMethod);
                        }
                    }
                }
                by = by2;
                by2 = (byte)(by2 + 1);
            } while (by < 127);
            this.byEventBaked.put(clazz, arrayList.toArray(new EventHandlerMethod[0]));
        } else {
            this.byEventBaked.remove(clazz);
        }
    }

    public Map<Class<?>, Map<Byte, Map<Object, Method[]>>> getByListenerAndPriority() {
        return this.byListenerAndPriority;
    }

    public Map<Class<?>, EventHandlerMethod[]> getByEventBaked() {
        return this.byEventBaked;
    }
}

