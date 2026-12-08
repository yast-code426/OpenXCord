/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.md_5.bungee.api.Callback;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aI {
    private final Map<String, String> a;
    private final List<String> a;
    private final AtomicInteger a;
    private final Callback<aI> a = new AtomicInteger();

    public aI(Callback<aI> callback) {
        this.a = callback;
    }

    public void a() {
        this.a.incrementAndGet();
    }

    public void b() {
        if (this.a.decrementAndGet() <= 0) {
            this.a.done((String)((Object)this), null);
        }
    }

    public void a(String string, String string2) {
        this.a.put(string, string2);
    }

    public Map<String, String> a() {
        return this.a;
    }
}

