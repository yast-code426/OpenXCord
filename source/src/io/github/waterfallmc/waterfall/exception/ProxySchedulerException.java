/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.exception;

import com.google.common.base.Preconditions;
import io.github.waterfallmc.waterfall.exception.ProxyPluginException;
import net.md_5.bungee.api.scheduler.ScheduledTask;

public class ProxySchedulerException
extends ProxyPluginException {
    private final ScheduledTask task;

    public ProxySchedulerException(String string, Throwable throwable, ScheduledTask scheduledTask) {
        super(string, throwable, scheduledTask.getOwner());
        this.task = Preconditions.checkNotNull(scheduledTask, "task");
    }

    public ProxySchedulerException(Throwable throwable, ScheduledTask scheduledTask) {
        super(throwable, scheduledTask.getOwner());
        this.task = Preconditions.checkNotNull(scheduledTask, "task");
    }

    protected ProxySchedulerException(String string, Throwable throwable, boolean bl, boolean bl2, ScheduledTask scheduledTask) {
        super(string, throwable, bl, bl2, scheduledTask.getOwner());
        this.task = Preconditions.checkNotNull(scheduledTask, "task");
    }

    public ScheduledTask getTask() {
        return this.task;
    }
}

