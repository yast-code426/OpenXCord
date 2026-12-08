/*
 * Decompiled with CFR 0.152.
 */
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u
implements t,
y {
    private volatile int a;
    private M a;
    private aE a = null;

    @Override
    public void a() throws Exception {
        if (this.a instanceof P) {
            if (!g.a().af()) {
                this.a.clear();
                this.a = new Q();
            }
        } else if (g.a().af()) {
            this.a = new P("xcord", "ip", "", true);
        } else if (this.a == null) {
            this.a = new Q();
        }
        this.a = g.a().f() ? new aD() : new aC();
    }

    public aE a() {
        return this.a;
    }

    @Override
    public void a(int n2) {
        if (this.a < n2 && this.a != null && !this.a.isEmpty()) {
            BungeeCord.getInstance().getLogger().info("Reset exploit/bot blacklist. (" + this.a.clear() + " IPs)");
        }
    }

    public void b() {
        this.a = g.a() + g.a().ac();
    }

    public boolean a(String string) {
        return this.a.isBlacklisted(string);
    }

    public boolean a(SocketAddress socketAddress, F f2, String string) {
        return this.a(((InetSocketAddress)socketAddress).getAddress(), f2, string);
    }

    public boolean a(InetAddress inetAddress, F f2, String string) {
        if (this.a(inetAddress)) {
            if (g.a().az()) {
                this.a.a(inetAddress.getHostAddress(), f2, string);
            }
            return true;
        }
        return false;
    }

    public boolean a(InetAddress inetAddress, F f2) {
        return this.a(inetAddress, f2, null);
    }

    public boolean a(SocketAddress socketAddress, F f2) {
        return this.a(((InetSocketAddress)socketAddress).getAddress(), f2);
    }

    public boolean a(InetAddress inetAddress) {
        if (g.a().a(inetAddress)) {
            return false;
        }
        this.b();
        String string = inetAddress.getHostAddress();
        return this.a.blacklist(string);
    }

    public void a(InetAddress inetAddress, h h2) {
        if (g.a().a(inetAddress)) {
            return;
        }
        String string = inetAddress.getHostAddress();
        for (UserConnection userConnection : BungeeCord.getInstance().getUserConnections()) {
            if (userConnection.isPassedBotChecks() || !userConnection.getAddress().getAddress().getHostAddress().equals(string)) continue;
            try {
                userConnection.disconnect(h2);
            }
            catch (Exception exception) {}
        }
    }

    public void a(InetAddress inetAddress) {
        if (g.a().a(inetAddress)) {
            return;
        }
        String string = inetAddress.getHostAddress();
        for (UserConnection userConnection : BungeeCord.getInstance().getUserConnections()) {
            if (userConnection.isPassedBotChecks() || !userConnection.getCh().getHandle().isActive() || !userConnection.getAddress().getAddress().getHostAddress().equals(string)) continue;
            try {
                userConnection.forceClose();
            }
            catch (Exception exception) {}
        }
    }

    public void c() {
        this.a.clear();
    }

    public M a() {
        return this.a;
    }

    public void a(M m2) {
        this.a = m2;
    }
}

