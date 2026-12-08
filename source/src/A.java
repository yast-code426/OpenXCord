/*
 * Decompiled with CFR 0.152.
 */
import io.netty.util.ByteProcessor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
class A
implements ByteProcessor {
    private int a;
    private int b;
    private a a = A$a.b;

    A() {
    }

    @Override
    public boolean process(byte by) {
        if (by == 0 && this.b == 0) {
            this.a = A$a.d;
            return true;
        }
        if (this.a == A$a.d) {
            return false;
        }
        this.a |= (by & 0x7F) << this.b++ * 7;
        if (this.b > 3) {
            this.a = A$a.c;
            return false;
        }
        if ((by & 0x80) != 128) {
            this.a = A$a.a;
            return false;
        }
        return true;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public a a() {
        return this.a;
    }

    /*
     * Duplicate member names - consider using --renamedupmembers true
     */
    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] a;

        public static a[] values() {
            return (a[])a.clone();
        }

        public static a valueOf(String string) {
            return Enum.valueOf(a.class, string);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            a = A$a.a();
        }
    }
}

