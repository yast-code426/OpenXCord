/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class av
implements aw {
    private long a;
    private Runnable a;

    public av(long l2, Runnable runnable) {
        this.a = l2;
        this.a = runnable;
    }

    @Override
    public void run() {
        try {
            this.a.run();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public boolean a() {
        return System.currentTimeMillis() > this.a;
    }
}

