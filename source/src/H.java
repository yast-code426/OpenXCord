/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class H {
    private final boolean a;
    private final String[] a;
    private int a = 0;

    public H(boolean bl, int n2) {
        this.a = bl;
        this.a = new String[n2];
    }

    public a a(String string) {
        a a2 = null;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            String string2 = this.a[i2];
            if (string2 == null || this.a && string2.length() != string.length() || string.equals(string2)) continue;
            double d2 = this.a(string2, string);
            if (a2 != null && !(d2 > a2.a)) continue;
            a2 = new a(d2, string2);
        }
        this.a[this.a] = string;
        this.a = (this.a + 1) % this.a.length;
        return a2;
    }

    private double a(String string, String string2) {
        int n2;
        String string3 = string;
        String string4 = string2;
        if (string.length() < string2.length()) {
            string3 = string2;
            string4 = string;
        }
        if ((n2 = string3.length()) == 0) {
            return 1.0;
        }
        return (double)(n2 - this.a(string3, string4)) / (double)n2;
    }

    private int a(String string, String string2) {
        int[] nArray = new int[string2.length() + 1];
        for (int i2 = 0; i2 <= string.length(); ++i2) {
            int n2 = i2;
            for (int i3 = 0; i3 <= string2.length(); ++i3) {
                if (i2 == 0) {
                    nArray[i3] = i3;
                    continue;
                }
                if (i3 <= 0) continue;
                int n3 = nArray[i3 - 1];
                if (string.charAt(i2 - 1) != string2.charAt(i3 - 1)) {
                    n3 = Math.min(Math.min(n3, n2), nArray[i3]) + 1;
                }
                nArray[i3 - 1] = n2;
                n2 = n3;
            }
            if (i2 <= 0) continue;
            nArray[string2.length()] = n2;
        }
        return nArray[string2.length()];
    }

    /*
     * Duplicate member names - consider using --renamedupmembers true
     */
    public static class a {
        private double a;
        private String a;

        public a(double d2, String string) {
            this.a = d2;
            this.a = string;
        }

        public double a() {
            return this.a;
        }

        public String a() {
            return this.a;
        }
    }
}

