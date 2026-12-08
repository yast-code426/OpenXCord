/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.function.Supplier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aH
extends Enum<aH> {
    public static final /* enum */ aH a = new aH("Connections: %s", Color.GREEN, () -> g.a().c());
    public static final /* enum */ aH b = new aH("Blacklists: %s", Color.RED, () -> g.a().a().getEstimatedSize());
    public static final /* enum */ aH c = new aH("Tracking IPs: %s", Color.CYAN, () -> g.a().a().size());
    public static final /* enum */ aH d = new aH("CPU: %s%%", Color.YELLOW.brighter(), new aF());
    private String a;
    private Color a;
    private transient Supplier<?> a;
    private static final /* synthetic */ aH[] a;

    public static aH[] values() {
        return (aH[])a.clone();
    }

    public static aH valueOf(String string) {
        return Enum.valueOf(aH.class, string);
    }

    private aH(String string2, Color color, Supplier<?> supplier) {
        this.a = string2;
        this.a = color;
        this.a = supplier;
    }

    public String a() {
        return this.a;
    }

    public Color a() {
        return this.a;
    }

    public aG<?> a() {
        return new aG(this, this.a.get());
    }

    public static aH a(String string) {
        for (aH aH2 : aH.values()) {
            if (!aH2.name().equalsIgnoreCase(string)) continue;
            return aH2;
        }
        return null;
    }

    private static /* synthetic */ aH[] a() {
        return new aH[]{a, b, c, d};
    }

    static {
        a = aH.a();
    }
}

