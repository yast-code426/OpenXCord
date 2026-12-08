/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Q
implements M {
    private final Object a;
    private final Map<String, Object> a = new ConcurrentHashMap(1000);

    @Override
    public boolean blacklist(String string) {
        return this.a.put(string, this.a) == null;
    }

    @Override
    public boolean isBlacklisted(String string) {
        return this.a.get(string) != null;
    }

    @Override
    public int clear() {
        int n2 = this.a.size();
        this.a.clear();
        return n2;
    }

    @Override
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override
    public int getEstimatedSize() {
        return this.a.size();
    }
}

