/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.BungeeCord;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class j
extends m {
    private boolean a = false;

    public j() {
        this.b = "xdosfilter";
    }

    @Override
    public void a(int n2) {
        if (g.a().r() && this.a != null) {
            if (n2 > this.a) {
                this.a = n2 + g.a().j();
                new Thread(new m.a(this, "http://" + aT.a("127.0.0.1") + ":2052/dosblacklist.txt", "DOS-Filter-Blacklist")).start();
            }
            if (g.a().a() && !this.a && g.a().b() >= g.a().ae()) {
                this.a = true;
                g.a("DoS-Filter has been activated!");
                if (this.a instanceof S) {
                    ((S)this.a).c();
                }
            } else if (!g.a().a() && this.a) {
                this.a = false;
                g.a("DoS-Filter has been deactivated.");
                if (this.a instanceof S) {
                    ((S)this.a).d();
                }
            }
        }
    }

    public boolean a() {
        return this.a;
    }

    @Override
    public void a() throws Exception {
        if (g.a().r()) {
            if (g.a().s()) {
                boolean bl = this.a != null;
                this.a = new S(this.b);
                if (!bl) {
                    this.a = g.a() + 20;
                }
            } else {
                BungeeCord.getInstance().getLogger().warning("You're not using IPSet with the DoS filter. It's highly recommended to use the IPSet option as this will result in FAR superior protection (If you're able to..)");
                this.a = new R();
                this.a = g.a() + 1;
            }
        } else {
            this.a = "NA";
            if (this.a instanceof P) {
                ((P)this.a).a();
            }
            this.a = null;
        }
    }
}

