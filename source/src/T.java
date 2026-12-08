/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.connection.UpstreamBridge;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.packet.Chat;
import net.md_5.bungee.protocol.packet.ClientChat;
import net.md_5.bungee.protocol.packet.ClientCommand;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.TabCompleteRequest;
import org.apache.commons.lang3.StringUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class T
extends UpstreamBridge {
    private static final String[] a = new String[]{"while", "for", "{", "}", "ln("};
    private static final int[] a = new int[]{4, 4, 1, 1, 10};
    private static int a = 1000;
    private static int b = 40;
    private final String a;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private int f = -1;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private final int j;
    private final int k;

    public T(ProxyServer proxyServer, UserConnection userConnection) {
        super(proxyServer, userConnection, true);
        this.a = userConnection.getName();
        this.j = (int)((double)g.a().P() * g.a().a().a(userConnection.getPendingConnection().getVersion()));
        this.k = (int)((double)g.a().O() * g.a().a().a(userConnection.getPendingConnection().getVersion()));
    }

    private boolean a(String string) {
        if (++this.h >= g.a().d()) {
            BungeeCord.getInstance().getLogger().info(string);
            this.killConnection();
            return true;
        }
        this.i = g.a() + 5;
        return false;
    }

    private int a(String string) {
        if (string.length() <= 3) {
            return 0;
        }
        string = string.replaceAll("\\s", "").toLowerCase(Locale.ROOT);
        int n2 = 0;
        for (int i2 = 0; i2 < a.length; ++i2) {
            n2 += a[i2] * StringUtils.countMatches((CharSequence)string, a[i2]);
        }
        return n2;
    }

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        int n2;
        int n3 = g.a();
        B b2 = g.a();
        if (n3 != this.f) {
            if (this.i < n3) {
                this.h = 0;
            }
            this.f = n3;
            if (b < this.d) {
                b = this.d;
                BungeeCord.getInstance().getLogger().info("[Debug (Ignore)] ExploitMonitor> Largest received packet amount/T is now " + b + "/t from " + this.a);
            }
            if (a < this.c) {
                a = this.c;
                BungeeCord.getInstance().getLogger().info("[Debug (Ignore)] ExploitMonitor> Largest received packet length/T is now " + a + "/t from " + this.a);
            }
            this.d = 0;
            this.c = 0;
            this.e = 0;
            this.g = 0;
        }
        if ((n2 = packetWrapper.buf.readableBytes()) > this.k && this.a(this.a + " just sent a packet " + n2 + " bytes long. Terminated the connection!")) {
            return false;
        }
        if (++this.d > b2.Q()) {
            if (this.a(this.a + " sent " + this.d + " packets in a tick. Terminated the connection!")) {
                return false;
            }
            this.d = 0;
        }
        if ((this.c += n2) > this.j) {
            if (this.a(this.a + " sent " + this.c + " bytes in a tick. Terminated the connection!")) {
                return false;
            }
            this.c = 0;
        }
        if (packetWrapper.packet instanceof PluginMessage && (this.e += n2) > b2.k()) {
            if (this.a(this.a + " sent " + this.e + " PAYLOAD bytes in a tick. Terminated the connection!")) {
                return false;
            }
            this.e = 0;
        }
        if ((packetWrapper.packet instanceof Chat || packetWrapper.packet instanceof ClientCommand || packetWrapper.packet instanceof ClientChat) && ++this.g > b2.c()) {
            if (this.a(this.a + " sent " + this.g + " chat/command packets in a tick. Terminated the connection!")) {
                return false;
            }
            this.g = 0;
        }
        if (b2.aE() && packetWrapper.packet instanceof TabCompleteRequest && this.a(((TabCompleteRequest)packetWrapper.packet).getCursor()) >= b2.af()) {
            return false;
        }
        return super.shouldHandle(packetWrapper);
    }
}

