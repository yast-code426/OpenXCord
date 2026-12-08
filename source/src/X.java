/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.packet.KeepAlive;

public class X
extends Y {
    private boolean g = false;
    private long a;

    public X(InitialHandler initialHandler, Runnable runnable, UserConnection userConnection, int n2, int n3) {
        super(initialHandler, userConnection, n2, n3, runnable);
        this.a(userConnection.getCh().getHandle(), ay.b);
        userConnection.setClientEntityId(-100);
        userConnection.setServerEntityId(-100);
        userConnection.setDimension(new Object());
        userConnection.setDimensionChange(true);
    }

    @Override
    public void a() {
        this.a.setServer(new v(null));
        this.c();
    }

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        if (!this.g) {
            this.g = true;
            this.a.getCh().write(new KeepAlive(this.b));
            this.a = System.currentTimeMillis();
        }
        return super.shouldHandle(packetWrapper);
    }

    @Override
    public void handle(KeepAlive keepAlive) throws Exception {
        if (keepAlive.getRandomId() == (long)this.b && !this.b && this.g && this.a() <= 0) {
            this.a((int)Math.max(1L, System.currentTimeMillis() - this.a));
            this.b = true;
        } else {
            super.handle(keepAlive);
        }
    }

    @Override
    public String toString() {
        return "[" + this.a.getAddress() + "|" + this.a.getName() + "] -> LegacyBotHandler";
    }
}

