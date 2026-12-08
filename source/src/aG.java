/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aG<T> {
    private transient aH a;
    private T a;

    public aG(aH aH2, T t2) {
        this.a = aH2;
        this.a = t2;
    }

    public aH a() {
        return this.a;
    }

    public T a() {
        return (T)((Object)this.a);
    }
}

