/*
 * Decompiled with CFR 0.152.
 */
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.md_5.bungee.BungeeCord;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aC
extends TimerTask
implements aE {
    private final a[] a;
    private final Timer a = new a[F.values().length * 2];

    public aC() {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2] = new a(i2 >= F.values().length ? "Kicked for " + F.values()[i2 - F.values().length].name() : "Blacklisted for " + (Object)((Object)F.values()[i2]));
        }
        this.a = new Timer("bobproxy-blacklist-logger", true);
        this.a.scheduleAtFixedRate((TimerTask)this, 2000L, 2000L);
    }

    @Override
    public void run() {
        if (g.a().a() != this) {
            this.a.cancel();
            return;
        }
        for (a a2 : this.a) {
            if (a2.a <= 0) continue;
            Queue queue = a2.a;
            StringBuilder stringBuilder = new StringBuilder(30 + a2.a * 17);
            stringBuilder.append(a2.a).append("[x").append(a2.a).append("] (");
            String string = (String)queue.poll();
            while (string != null) {
                stringBuilder.append(string).append(" ");
                string = (String)queue.poll();
            }
            stringBuilder.append(")");
            a2.a = 0;
            BungeeCord.getInstance().getLogger().info(stringBuilder.toString());
        }
    }

    @Override
    public void a(String string, F f2, String string2) {
        this.a[f2.ordinal()].a(string);
    }

    @Override
    public void b(String string, F f2, String string2) {
        this.a[f2.ordinal() * 2].a(string);
    }

    /*
     * Duplicate member names - consider using --renamedupmembers true
     */
    private static class a {
        private final Queue<String> a;
        private volatile int a;
        private final String a = new ConcurrentLinkedQueue<String>();

        public a(String string) {
            this.a = 0;
            this.a = string;
        }

        public void a(String string) {
            this.a.add(string);
            ++this.a;
        }
    }
}

