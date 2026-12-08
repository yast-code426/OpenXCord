/*
 * Decompiled with CFR 0.152.
 */
import me.minebuilders.proxyfork.antiproxy.b;
import net.md_5.bungee.api.Callback;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class au
implements aw {
    private final String a;
    private final String b;
    private Callback<b> a;

    public au(String string, String string2, Callback<b> callback) {
        this.a = string;
        this.b = string2;
        this.a = callback;
    }

    @Override
    public void run() {
        try {
            this.a.done(g.a().a(this.a, this.b, false), null);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

