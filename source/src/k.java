/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.util.QuietException;

public class k {
    private static final a a = new a("Failed Condition");

    public static void a(boolean bl, Object object) {
        if (!bl) {
            if (g.a().a() && !g.a().at()) {
                throw a;
            }
            throw new a(String.valueOf(object));
        }
    }

    public static void b(boolean bl, Object object) {
        if (!bl) {
            if (g.a().a() && !g.a().at()) {
                throw a;
            }
            throw new a(String.valueOf(object));
        }
    }

    public static class a
    extends QuietException {
        public a(String string) {
            super(string);
        }

        @Override
        public Throwable initCause(Throwable throwable) {
            return this;
        }

        @Override
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}

