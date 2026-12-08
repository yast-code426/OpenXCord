/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.scheduler;

import java.util.concurrent.ThreadFactory;
import net.md_5.bungee.api.plugin.Plugin;

@Deprecated
public class GroupedThreadFactory
implements ThreadFactory {
    private final ThreadGroup group;

    public GroupedThreadFactory(Plugin plugin, String string) {
        this.group = new BungeeGroup(string);
    }

    @Override
    public Thread newThread(Runnable runnable) {
        return new Thread(this.group, runnable);
    }

    public ThreadGroup getGroup() {
        return this.group;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof GroupedThreadFactory)) {
            return false;
        }
        GroupedThreadFactory groupedThreadFactory = (GroupedThreadFactory)object;
        if (!groupedThreadFactory.canEqual(this)) {
            return false;
        }
        ThreadGroup threadGroup = this.getGroup();
        ThreadGroup threadGroup2 = groupedThreadFactory.getGroup();
        return !(threadGroup == null ? threadGroup2 != null : !threadGroup.equals(threadGroup2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof GroupedThreadFactory;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        ThreadGroup threadGroup = this.getGroup();
        n3 = n3 * 59 + (threadGroup == null ? 43 : threadGroup.hashCode());
        return n3;
    }

    public String toString() {
        return "GroupedThreadFactory(group=" + this.getGroup() + ")";
    }

    public static final class BungeeGroup
    extends ThreadGroup {
        private BungeeGroup(String string) {
            super(string);
        }
    }
}

