/*
 * Decompiled with CFR 0.152.
 */
import java.net.InetAddress;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class G {
    private final String a;
    private long a;
    private long b;
    private int a;
    private int b;
    private int c;
    private boolean a;
    private long c = -1L;
    private boolean b = false;
    private final int[] a = false;

    public int a(F f2, int n2) {
        int n3 = f2.ordinal();
        int n4 = this.a[n3] + n2;
        this.a[n3] = n4;
        return n4;
    }

    public long a() {
        return this.c;
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public int a() {
        return this.c;
    }

    public void a(int n2) {
        this.c = n2;
    }

    public G(String string) {
        this.b = System.currentTimeMillis();
        this.a = new int[F.values().length];
        this.a = string;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.b;
    }

    public boolean a(InetAddress inetAddress) {
        long l2 = System.currentTimeMillis();
        long l3 = l2 - this.b;
        if (l3 < (long)g.a().V()) {
            if (++this.a >= g.a().Y()) {
                if (g.a().a() && this.a(F.f, 1) >= (this.a ? g.a().Z() * 2 : g.a().Z())) {
                    g.a().a(inetAddress, F.f);
                }
                return true;
            }
        } else {
            this.a = 1;
            this.b = l2;
        }
        return false;
    }

    public boolean b(InetAddress inetAddress) {
        long l2 = System.currentTimeMillis();
        long l3 = l2 - this.a;
        if (l3 < (long)g.a().V()) {
            double d2 = ++this.b;
            double d3 = !this.b ? (double)g.a().aa() : Math.ceil((double)g.a().aa() * 0.5);
            if (d2 >= d3) {
                if (g.a().a()) {
                    double d4 = this.a(F.g, 1);
                    double d5 = this.a ? (double)(g.a().ab() * 2) : (!this.b ? (double)g.a().ab() : Math.ceil((double)g.a().ab() * 0.5));
                    if (d4 >= d5) {
                        g.a().a(inetAddress, F.g);
                    }
                }
                return true;
            }
        } else {
            this.b = 1;
            this.a = l2;
        }
        return false;
    }

    public void b(boolean bl) {
        this.b = bl;
    }
}

