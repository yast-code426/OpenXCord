/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.md_5.bungee.BungeeCord;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class f
extends Thread {
    private final Queue<aw> a;
    private final ExecutorService a = Executors.newFixedThreadPool(g.a().D());

    public f() {
        super("async-consumer-service");
        this.setDaemon(true);
    }

    @Override
    public void run() {
        while (true) {
            long l2 = System.currentTimeMillis();
            try {
                Iterator iterator = this.a.iterator();
                while (iterator.hasNext()) {
                    aw aw2 = (aw)iterator.next();
                    if (aw2 == null || !aw2.a()) continue;
                    iterator.remove();
                    this.a.submit(aw2);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            long l3 = System.currentTimeMillis() - l2;
            int n2 = g.a().E();
            if (l3 < (long)n2) {
                try {
                    Thread.sleep((long)n2 - l3);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
                continue;
            }
            if (l3 <= (long)(n2 * 6)) continue;
            BungeeCord.getInstance().getLogger().warning("[!] AsyncJobConsumerService is currently overloaded: " + this.a.size() + " Time (MS): " + l3);
        }
    }

    public void a(aw aw2) {
        this.a.add(aw2);
    }
}

