/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import me.minebuilders.xcordapi.BypassFilter;
import me.minebuilders.xcordapi.DiscordWebhook;
import me.minebuilders.xcordapi.XCordToggleAntibotEvent;
import me.minebuilders.xcordapi.XCordWhitelistEvent;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PipelineUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class E
implements t,
y {
    private final Map<String, G> a;
    private final AtomicInteger a;
    private final AtomicBoolean a;
    private final List<aK> a;
    private bb a;
    private int a;
    private int b;
    private int c = 0;
    private volatile int d = 0;
    private H a;
    private final List<BypassFilter> b = 0;
    private long a = 0;

    public E() {
        this.b = (int)new ArrayList();
        this.a = Long.MAX_VALUE;
        try {
            File file = new File("whitelist.db");
            bb bb2 = this.a = g.a().ao() ? new aZ(file) : new ba(file);
            if (file.isFile()) {
                try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file));){
                    this.a = (bb)objectInputStream.readObject();
                    if (this.a instanceof at) {
                        ((at)((Object)this.a)).a(file);
                    }
                }
                catch (Exception exception) {
                    file.delete();
                }
            }
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                try {
                    this.a.a();
                }
                catch (IOException iOException) {
                    throw new RuntimeException(iOException);
                }
            }));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void a() throws Exception {
        this.a = new H(g.a().Y(), g.a().u());
        this.a.clear();
        if (g.a().P()) {
            this.a.add(new aJ());
        }
        if (g.a().c()) {
            this.a.add(new aL());
        }
        this.a = System.currentTimeMillis() + g.a().b();
    }

    @Override
    public void a(int n2) {
        int n3;
        long l2 = System.currentTimeMillis();
        B b2 = g.a();
        if (++this.b % b2.U() == 0) {
            BungeeCord.getInstance().getLogger().info("Purging old anti-bot whitelist records (Total: " + this.a.a() + ")");
            n3 = this.a.a(l2 - (long)b2.T());
            BungeeCord.getInstance().getLogger().info("Purged " + n3 + "  old anti-bot whitelist records!");
        }
        n3 = this.a.getAndSet(0);
        if (this.a.get()) {
            Object object2;
            Object object3;
            g.a().b();
            this.d = n3;
            this.c += n3;
            if (n3 < b2.X()) {
                if (--this.a <= 0) {
                    object3 = new XCordToggleAntibotEvent(false, n3, g.a().a().getEstimatedSize(), this.c);
                    BungeeCord.getInstance().getPluginManager().callEvent(object3);
                    if (!((XCordToggleAntibotEvent)object3).isCancelled()) {
                        this.a.set(false);
                        g.a(false);
                        object2 = new aI((aI2, throwable) -> {
                            if (g.a().b()) {
                                DiscordWebhook discordWebhook = new DiscordWebhook();
                                for (Map.Entry<String, String> entry : aI2.a().entrySet()) {
                                    discordWebhook.setReplacer(entry.getKey(), entry.getValue());
                                }
                                new Thread(() -> {
                                    try {
                                        discordWebhook.loadAndExecute(new File(g.a().b()));
                                    }
                                    catch (Exception exception) {
                                        exception.printStackTrace();
                                    }
                                }).start();
                            }
                        });
                        ((aI)object2).a();
                        ((aI)object2).a("{total-connections}", String.valueOf(this.c));
                        Iterator object4 = this.a.iterator();
                        while (object4.hasNext()) {
                            aK aK2 = (aK)object4.next();
                            aK2.a((aI)object2);
                        }
                        ((aI)object2).b();
                        this.c = 0;
                    }
                }
            } else {
                this.a = b2.W();
            }
            if (!this.a.isEmpty()) {
                object3 = new ArrayList(g.a().a().size());
                for (aH aH2 : g.a().a()) {
                    object3.add(aH2.a());
                }
                object2 = this.a.iterator();
                while (object2.hasNext()) {
                    aK aK3 = (aK)((Object)object2.next());
                    aK3.a((List<aG<?>>)object3);
                }
            }
        }
        this.a.entrySet().removeIf(entry -> l2 - ((G)entry.getValue()).b() > (long)b2.R());
        if (this.a < l2) {
            this.a = l2 + b2.b();
            new Thread(() -> {
                try {
                    this.a.a();
                }
                catch (IOException iOException) {
                    throw new RuntimeException(iOException);
                }
            }).start();
        }
    }

    public Map<String, G> a() {
        return this.a;
    }

    public bb a() {
        return this.a;
    }

    public void a(String string, String string2) {
        long l2 = System.currentTimeMillis();
        XCordWhitelistEvent xCordWhitelistEvent = new XCordWhitelistEvent(string, string2, l2);
        BungeeCord.getInstance().getPluginManager().callEvent(xCordWhitelistEvent);
        if (!xCordWhitelistEvent.isCancelled()) {
            this.a.a(string, string2, System.currentTimeMillis());
        }
    }

    public H a() {
        return this.a;
    }

    public void a(BypassFilter bypassFilter) {
        this.b.add(bypassFilter);
    }

    public boolean a(UserConnection userConnection) {
        for (BypassFilter bypassFilter : this.b) {
            if (!bypassFilter.canBypass(userConnection)) continue;
            return true;
        }
        return false;
    }

    public boolean a(F f2, ChannelWrapper channelWrapper, int n2, int n3, String string) {
        InetAddress inetAddress = ((InetSocketAddress)channelWrapper.getRemoteAddress()).getAddress();
        String string2 = inetAddress.getHostAddress();
        G g2 = this.a(string2);
        int n4 = g2.a(f2, n2);
        if (n4 >= n3) {
            g.a().a(inetAddress, f2, string);
            PipelineUtils.CHANNEL_UTILITY.a(channelWrapper.getHandle());
            return false;
        }
        g.a().a().b(string2, f2, string);
        return true;
    }

    public boolean a(String string, String string2) {
        return this.a.a(string, string2) || g.a().a(string2);
    }

    public G a(String string) {
        return this.a.computeIfAbsent(string, G::new);
    }

    public int a() {
        int n2 = this.a.incrementAndGet();
        if (n2 > g.a().X() && !this.a.getAndSet(true)) {
            XCordToggleAntibotEvent xCordToggleAntibotEvent = new XCordToggleAntibotEvent(true, n2, g.a().a().getEstimatedSize(), this.c);
            BungeeCord.getInstance().getPluginManager().callEvent(xCordToggleAntibotEvent);
            if (xCordToggleAntibotEvent.isCancelled() || !xCordToggleAntibotEvent.isAntiBotToggledOn()) {
                this.a.set(false);
            } else {
                BungeeCord.getInstance().getLogger().warning("Detected a potential bot attack, enabled extra defensive modules!");
                g.a(true);
                this.a = g.a().W();
                if (g.a().b()) {
                    new Thread(() -> {
                        try {
                            new DiscordWebhook().loadAndExecute(new File(g.a().a()));
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                    }).start();
                }
            }
        }
        return n2;
    }

    public boolean a() {
        return this.a.get();
    }

    public int b() {
        return this.a.get();
    }

    public int c() {
        return this.d;
    }
}

