/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.protocol.packet.KeepAlive;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class W
extends Y {
    private UserConnection b;
    private boolean g = false;
    private long a;

    public W(InitialHandler initialHandler, Runnable runnable, UserConnection userConnection, int n2, int n3) {
        super(initialHandler, userConnection, n2, n3, runnable);
        this.b = userConnection;
        if (n3 >= 764) {
            this.d = true;
            this.c = true;
        }
        this.a(userConnection.getCh().getHandle(), ay.b);
        userConnection.setClientEntityId(-100);
        userConnection.setServerEntityId(-100);
        userConnection.setDimension(new Object());
        userConnection.setDimensionChange(true);
        this.g = true;
        this.b.getCh().getHandle().writeAndFlush(new KeepAlive(n2));
        this.a = System.currentTimeMillis();
    }

    @Override
    public void handle(KeepAlive keepAlive) throws Exception {
        if (keepAlive.getRandomId() == (long)this.b && this.b == false) {
            this.a((int)Math.max(1L, System.currentTimeMillis() - this.a));
            this.b = (UserConnection)true;
        } else {
            super.handle(keepAlive);
        }
    }

    @Override
    public void a() {
        if (this.g) {
            this.b.setServer(new v(null));
        }
        this.b.setDimensionChange(true);
        this.c();
    }

    @Override
    public boolean a() {
        return super.a() || !this.g && this.b != false;
    }

    @Override
    public String toString() {
        return "[" + this.b.getAddress() + "|" + this.b.getName() + "] -> BotHandler";
    }
}

