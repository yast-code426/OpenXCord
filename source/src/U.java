/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.FinishConfiguration;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class U
extends V {
    private UserConnection a;
    private Runnable a;
    private long a = System.currentTimeMillis();

    public U(UserConnection userConnection, Runnable runnable, int n2) {
        this.a = userConnection;
        this.a = runnable;
        this.a = (UserConnection)n2;
        this.a(userConnection.getCh().getHandle(), ay.e);
    }

    @Override
    public void handle(FinishConfiguration finishConfiguration) throws Exception {
        this.a.getCh().setProtocol(Protocol.GAME);
        this.a.getCh().getHandle().eventLoop().schedule(() -> this.a.run(), 1L, TimeUnit.SECONDS);
        throw CancelSendSignal.INSTANCE;
    }

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        return super.shouldHandle(packetWrapper);
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        super.handle(packetWrapper);
        if (System.currentTimeMillis() - this.a > (long)g.a().n()) {
            this.a.getCh().close();
        }
    }

    @Override
    public String toString() {
        return "Config-Bridge";
    }
}

