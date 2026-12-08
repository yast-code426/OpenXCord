/*
 * Decompiled with CFR 0.152.
 */
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.Timer;
import java.util.TimerTask;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

public class ad
extends Command {
    private Timer a = null;

    public ad() {
        super("testmemory", "bungeecord.command.reload", new String[0]);
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        if (this.a == null) {
            this.a = new Timer("bobproxy-memory-timer", true);
            this.a.scheduleAtFixedRate((TimerTask)new a(), 2000L, 2000L);
            commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.GREEN.toString() + "XCord has started the memory profiler. Check your logs/console for results (Prints every 2 seconds)");
        } else {
            this.a.cancel();
            this.a = null;
            commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.GREEN.toString() + "Memory profiling has been disabled. Check your logs for results");
        }
    }

    private static class a
    extends TimerTask {
        private long a = this.c();
        private long b = this.d();

        private a() {
        }

        @Override
        public void run() {
            System.out.println("Memory Stats> Used=" + this.a() + " Free=" + Runtime.getRuntime().freeMemory() / 0x100000L + " Max=" + this.b());
            long l2 = this.c();
            if (l2 != this.a) {
                long l3 = this.d();
                long l4 = l3 - this.b;
                this.a = l2;
                this.b = l3;
                System.out.println("Memory Stats> Garbage collection event> Pause-Time=" + l4 + " ");
            }
        }

        private long a() {
            return (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 0x100000L;
        }

        private long b() {
            return Runtime.getRuntime().maxMemory() / 0x100000L;
        }

        private long c() {
            long l2 = 0L;
            for (GarbageCollectorMXBean garbageCollectorMXBean : ManagementFactory.getGarbageCollectorMXBeans()) {
                long l3 = garbageCollectorMXBean.getCollectionCount();
                if (l3 < 0L) continue;
                l2 += l3;
            }
            return l2;
        }

        private long d() {
            long l2 = 0L;
            for (GarbageCollectorMXBean garbageCollectorMXBean : ManagementFactory.getGarbageCollectorMXBeans()) {
                long l3 = garbageCollectorMXBean.getCollectionTime();
                if (l3 < 0L) continue;
                l2 += l3;
            }
            return l2;
        }
    }
}

