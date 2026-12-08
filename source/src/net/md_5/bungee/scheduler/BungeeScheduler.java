/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.scheduler;

import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import gnu.trove.TCollections;
import gnu.trove.map.TIntObjectMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.scheduler.ScheduledTask;
import net.md_5.bungee.api.scheduler.TaskScheduler;
import net.md_5.bungee.scheduler.BungeeTask;

public class BungeeScheduler
implements TaskScheduler {
    private final Object lock = new Object();
    private final AtomicInteger taskCounter = new AtomicInteger();
    private final TIntObjectMap<BungeeTask> tasks = TCollections.synchronizedMap(new TIntObjectHashMap());
    private final Multimap<Plugin, BungeeTask> tasksByPlugin = Multimaps.synchronizedMultimap(HashMultimap.create());
    private final TaskScheduler.Unsafe unsafe = new TaskScheduler.Unsafe(){

        @Override
        public ExecutorService getExecutorService(Plugin plugin) {
            return plugin.getExecutorService();
        }
    };

    @Override
    public void cancel(int n2) {
        BungeeTask bungeeTask = this.tasks.get(n2);
        Preconditions.checkArgument(bungeeTask != null, "No task with id %s", n2);
        bungeeTask.cancel();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void cancel0(BungeeTask bungeeTask) {
        Object object = this.lock;
        synchronized (object) {
            this.tasks.remove(bungeeTask.getId());
            this.tasksByPlugin.values().remove(bungeeTask);
        }
    }

    @Override
    public void cancel(ScheduledTask scheduledTask) {
        scheduledTask.cancel();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int cancel(Plugin plugin) {
        HashSet<ScheduledTask> hashSet = new HashSet<ScheduledTask>();
        Iterator iterator = this.lock;
        synchronized (iterator) {
            for (ScheduledTask scheduledTask : this.tasksByPlugin.get(plugin)) {
                hashSet.add(scheduledTask);
            }
        }
        for (ScheduledTask scheduledTask : hashSet) {
            this.cancel(scheduledTask);
        }
        return hashSet.size();
    }

    @Override
    public ScheduledTask runAsync(Plugin plugin, Runnable runnable) {
        return this.schedule(plugin, runnable, 0L, TimeUnit.MILLISECONDS);
    }

    @Override
    public ScheduledTask schedule(Plugin plugin, Runnable runnable, long l2, TimeUnit timeUnit) {
        return this.schedule(plugin, runnable, l2, 0L, timeUnit);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ScheduledTask schedule(Plugin plugin, Runnable runnable, long l2, long l3, TimeUnit timeUnit) {
        Preconditions.checkNotNull(plugin, "owner");
        Preconditions.checkNotNull(runnable, "task");
        BungeeTask bungeeTask = new BungeeTask(this, this.taskCounter.getAndIncrement(), plugin, runnable, l2, l3, timeUnit);
        Object object = this.lock;
        synchronized (object) {
            this.tasks.put(bungeeTask.getId(), bungeeTask);
            this.tasksByPlugin.put(plugin, bungeeTask);
        }
        plugin.getExecutorService().execute(bungeeTask);
        return bungeeTask;
    }

    @Override
    public TaskScheduler.Unsafe unsafe() {
        return this.unsafe;
    }
}

