/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.SortedSet;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.Stopwatch;
import net.md_5.bungee.api.event.AsyncEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.PluginManager;
import net.md_5.bungee.event.EventBus;
import net.md_5.bungee.event.EventExceptionHandler;
import net.md_5.bungee.event.EventHandlerMethod;

public class af
extends Command {
    public af() {
        super("timedelayedevents", "bungeecord.command.reload", new String[0]);
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        PluginManager pluginManager = BungeeCord.getInstance().getPluginManager();
        if (pluginManager.getEventBus() instanceof a) {
            pluginManager.setEventBus(((a)pluginManager.getEventBus()).a);
            commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.GREEN.toString() + "XCord has disabled delayed-event timing. Check your logs for results.");
        } else {
            pluginManager.setEventBus(new a(pluginManager.getEventBus()));
            commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.GREEN.toString() + "XCord has injected into the event bus. You will see timings/output inside of your logs or console");
        }
    }

    public static class a
    extends EventBus {
        private final EventBus a;

        public a(EventBus eventBus) {
            this.a = eventBus;
        }

        @Override
        public <T> void post(T t2, EventExceptionHandler<T> eventExceptionHandler) {
            if (t2 instanceof AsyncEvent) {
                AsyncEvent asyncEvent = (AsyncEvent)t2;
                if (asyncEvent.getDoneCallback() != null) {
                    Stopwatch<Plugin> stopwatch = new Stopwatch<Plugin>();
                    asyncEvent.setStopwatch(stopwatch);
                    Callback callback = asyncEvent.getDoneCallback();
                    long l2 = System.nanoTime();
                    asyncEvent.setDoneCallback((object, throwable) -> {
                        SortedSet sortedSet = stopwatch.getDeltas();
                        if (!sortedSet.isEmpty()) {
                            double d2 = (double)(System.nanoTime() - l2) / 1000000.0;
                            BungeeCord.getInstance().getLogger().info("[Async-Timings] (" + asyncEvent.getClass().getSimpleName() + ") Total-Time=" + d2 + " MS");
                            if (!sortedSet.isEmpty()) {
                                BungeeCord.getInstance().getLogger().info("> Plugin timings:");
                                for (Map.Entry entry : sortedSet) {
                                    BungeeCord.getInstance().getLogger().info("  > " + ((Plugin)entry.getKey()).getDescription().getName() + ": " + entry.getValue() + " MS");
                                }
                            }
                        }
                        callback.done(object, throwable);
                    });
                }
                this.a.post(t2, eventExceptionHandler);
            } else {
                this.a(t2, eventExceptionHandler);
            }
        }

        private <T> void a(T t2, EventExceptionHandler<T> eventExceptionHandler) {
            EventHandlerMethod[] eventHandlerMethodArray = this.a.getByEventBaked().get(t2.getClass());
            if (eventHandlerMethodArray != null && eventHandlerMethodArray.length > 0) {
                Stopwatch<EventHandlerMethod> stopwatch = new Stopwatch<EventHandlerMethod>();
                long l2 = System.nanoTime();
                for (EventHandlerMethod eventHandlerMethod : eventHandlerMethodArray) {
                    try {
                        stopwatch.start(eventHandlerMethod);
                        eventHandlerMethod.invoke(t2);
                        stopwatch.stop(eventHandlerMethod);
                    }
                    catch (IllegalAccessException illegalAccessException) {
                        throw new Error("Method became inaccessible: " + t2, illegalAccessException);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw new Error("Method rejected target/argument: " + t2, illegalArgumentException);
                    }
                    catch (InvocationTargetException invocationTargetException) {
                        throw new Error("Error: " + t2, invocationTargetException);
                    }
                }
                double d2 = (double)(System.nanoTime() - l2) / 1000000.0;
                SortedSet sortedSet = stopwatch.getDeltas();
                if (!sortedSet.isEmpty()) {
                    BungeeCord.getInstance().getLogger().info("[Sync-Timings] (" + t2.getClass().getSimpleName() + ") Total-Time=" + d2 + " MS");
                    if (!sortedSet.isEmpty()) {
                        BungeeCord.getInstance().getLogger().info("> Plugin listener timings:");
                        for (Map.Entry entry : sortedSet) {
                            BungeeCord.getInstance().getLogger().info("  > " + ((EventHandlerMethod)entry.getKey()).getMethod().getDeclaringClass().getName() + ": " + entry.getValue() + " MS");
                        }
                    }
                }
            }
        }

        @Override
        public void register(Object object) {
            this.a.register(object);
        }

        @Override
        public void unregister(Object object) {
            this.a.unregister(object);
        }
    }
}

