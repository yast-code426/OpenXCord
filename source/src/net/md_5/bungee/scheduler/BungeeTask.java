/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.scheduler;

import io.github.waterfallmc.waterfall.event.ProxyExceptionEvent;
import io.github.waterfallmc.waterfall.exception.ProxySchedulerException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.scheduler.ScheduledTask;
import net.md_5.bungee.scheduler.BungeeScheduler;

public class BungeeTask
implements Runnable,
ScheduledTask {
    private final BungeeScheduler sched;
    private final int id;
    private final Plugin owner;
    private final Runnable task;
    private final long delay;
    private final long period;
    private final AtomicBoolean running = new AtomicBoolean(true);

    public BungeeTask(BungeeScheduler bungeeScheduler, int n2, Plugin plugin, Runnable runnable, long l2, long l3, TimeUnit timeUnit) {
        this.sched = bungeeScheduler;
        this.id = n2;
        this.owner = plugin;
        this.task = runnable;
        this.delay = timeUnit.toMillis(l2);
        this.period = timeUnit.toMillis(l3);
    }

    @Override
    public void cancel() {
        boolean bl = this.running.getAndSet(false);
        if (bl) {
            this.sched.cancel0(this);
        }
    }

    @Override
    public void run() {
        if (this.delay > 0L) {
            try {
                Thread.sleep(this.delay);
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
            }
        }
        while (this.running.get()) {
            try {
                this.task.run();
            }
            catch (Throwable throwable) {
                String string = "Task " + this + " encountered an exception";
                ProxyServer.getInstance().getLogger().log(Level.SEVERE, string, throwable);
                ProxyServer.getInstance().getPluginManager().callEvent(new ProxyExceptionEvent(new ProxySchedulerException(string, throwable, this)));
            }
            if (this.period <= 0L) break;
            try {
                Thread.sleep(this.period);
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
            }
        }
        this.cancel();
    }

    public BungeeScheduler getSched() {
        return this.sched;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public Plugin getOwner() {
        return this.owner;
    }

    @Override
    public Runnable getTask() {
        return this.task;
    }

    public long getDelay() {
        return this.delay;
    }

    public long getPeriod() {
        return this.period;
    }

    public AtomicBoolean getRunning() {
        return this.running;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BungeeTask)) {
            return false;
        }
        BungeeTask bungeeTask = (BungeeTask)object;
        if (!bungeeTask.canEqual(this)) {
            return false;
        }
        if (this.getId() != bungeeTask.getId()) {
            return false;
        }
        if (this.getDelay() != bungeeTask.getDelay()) {
            return false;
        }
        if (this.getPeriod() != bungeeTask.getPeriod()) {
            return false;
        }
        BungeeScheduler bungeeScheduler = this.getSched();
        BungeeScheduler bungeeScheduler2 = bungeeTask.getSched();
        if (bungeeScheduler == null ? bungeeScheduler2 != null : !bungeeScheduler.equals(bungeeScheduler2)) {
            return false;
        }
        Plugin plugin = this.getOwner();
        Plugin plugin2 = bungeeTask.getOwner();
        if (plugin == null ? plugin2 != null : !plugin.equals(plugin2)) {
            return false;
        }
        Runnable runnable = this.getTask();
        Runnable runnable2 = bungeeTask.getTask();
        if (runnable == null ? runnable2 != null : !runnable.equals(runnable2)) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.getRunning();
        AtomicBoolean atomicBoolean2 = bungeeTask.getRunning();
        return !(atomicBoolean == null ? atomicBoolean2 != null : !atomicBoolean.equals(atomicBoolean2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof BungeeTask;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getId();
        long l2 = this.getDelay();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        long l3 = this.getPeriod();
        n3 = n3 * 59 + (int)(l3 >>> 32 ^ l3);
        BungeeScheduler bungeeScheduler = this.getSched();
        n3 = n3 * 59 + (bungeeScheduler == null ? 43 : bungeeScheduler.hashCode());
        Plugin plugin = this.getOwner();
        n3 = n3 * 59 + (plugin == null ? 43 : plugin.hashCode());
        Runnable runnable = this.getTask();
        n3 = n3 * 59 + (runnable == null ? 43 : runnable.hashCode());
        AtomicBoolean atomicBoolean = this.getRunning();
        n3 = n3 * 59 + (atomicBoolean == null ? 43 : atomicBoolean.hashCode());
        return n3;
    }

    public String toString() {
        return "BungeeTask(sched=" + this.getSched() + ", id=" + this.getId() + ", owner=" + this.getOwner() + ", task=" + this.getTask() + ", delay=" + this.getDelay() + ", period=" + this.getPeriod() + ", running=" + this.getRunning() + ")";
    }
}

