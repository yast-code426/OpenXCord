/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.function.Predicate;
import me.minebuilders.proxyfork.antiproxy.a;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.plugin.Command;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class g
extends TimerTask {
    private static g a;
    private static B a;
    private static u a;
    private static E a;
    private static C a;
    private static f a;
    private static a a;
    private static m a;
    private static j a;
    private static boolean a;
    private static volatile int a;
    private final List<y> a;
    private final List<t> b;
    private final Map<Class<?>, Predicate<B>> a = new ArrayList(3);

    public g() {
        Object object;
        this.b = new ArrayList<t>(2);
        this.a = new HashMap(2);
        a = this;
        a = new B();
        a = new u();
        a = new E();
        a = new C();
        a = new f();
        a = new a();
        a = new m();
        a = new j();
        this.a.add(a);
        this.a.add(a);
        this.a.add(a);
        this.a.add(a);
        this.b.add(a);
        this.b.add(new l());
        this.b.add(a);
        this.b.add(a);
        this.b.add(a);
        this.b.add(a);
        this.b.add(new i());
        this.a.put(p.class, B::e);
        this.a();
        new Timer("bobproxy-base", true).scheduleAtFixedRate((TimerTask)this, g.a().S(), (long)g.a().S());
        a.start();
        try {
            BungeeCord.getInstance().getLogger().info("OpenXCord is starting - free and open source, no license key required.");
            object = new URL("http://" + aT.a("127.0.0.1") + ":2052/license");
            HttpURLConnection httpURLConnection = (HttpURLConnection)((URL)object).openConnection();
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setRequestProperty("accept", "application/json");
            httpURLConnection.setRequestProperty("User-Agent", "OpenXCord-Client");
            httpURLConnection.setRequestProperty("license-key", g.a().d());
            try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));){
                String string = bufferedReader.readLine();
                if (string.contains("1")) {
                    BungeeCord.getInstance().getLogger().warning("CRITICAL WARNING: OpenXCord: free and open source. Dev Duotage ♡");
                    Thread.sleep(5000L);
                } else if (!string.contains("0")) {
                    BungeeCord.getInstance().getLogger().warning("CRITICAL WARNING: OpenXCord: free and open source. Dev Duotage ♡");
                    Thread.sleep(10000L);
                    // OpenXCord: license gate removed, the proxy continues without a key
                } else {
                    BungeeCord.getInstance().getLogger().info("OpenXCord has started. Dev Duotage ♡");
                }
            }
            httpURLConnection.disconnect();
        }
        catch (Exception exception) {
            BungeeCord.getInstance().getLogger().warning("OpenXCord: license validation disabled.");
            exception.printStackTrace();
        }
        object = new ag("xcord", "xcord.command.base", new String[0]);
        ((ag)object).a("reload", new ao());
        ((ag)object).a("clearwhitelist", new am());
        ((ag)object).a("clearblacklist", new al());
        ((ag)object).a("whitelist", new an());
        ((ag)object).a("testcompression", new ap());
        BungeeCord.getInstance().getPluginManager().registerCommand(null, (Command)object);
        System.out.println("OpenXCord has started. Dev Duotage ♡");
    }

    public static g a() {
        return a;
    }

    public void a() {
        for (Map.Entry object : this.a.entrySet()) {
            this.b.removeIf(t2 -> t2.getClass().equals(object.getKey()));
            this.a.removeIf(y2 -> y2.getClass().equals(object.getKey()));
            if (!((Predicate)object.getValue()).test(a)) continue;
            try {
                Object exception = ((Class)object.getKey()).newInstance();
                if (exception instanceof y) {
                    this.a.add((y)exception);
                }
                if (!(exception instanceof t)) continue;
                this.b.add((t)exception);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        for (t t3 : this.b) {
            try {
                t3.a();
            }
            catch (Exception exception) {
                BungeeCord.getInstance().getLogger().warning("Failed to reload " + t3.getClass().getSimpleName());
                exception.printStackTrace();
            }
        }
    }

    @Override
    public void run() {
        ++a;
        Iterator iterator = this.a.iterator();
        while (iterator.hasNext()) {
            y y2 = (y)iterator.next();
            try {
                y2.a(a);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static m a() {
        return a;
    }

    public static int a() {
        return a;
    }

    public static u a() {
        return a;
    }

    public static E a() {
        return a;
    }

    public static B a() {
        return a;
    }

    public static void a(B b2) {
        a = b2;
    }

    public static void a(C c2) {
        a = c2;
    }

    public static boolean a() {
        return a;
    }

    public static C a() {
        return a;
    }

    public static f a() {
        return a;
    }

    public static a a() {
        return a;
    }

    public static j a() {
        return a;
    }

    public static void a(boolean bl) {
        a = bl;
        if (bl) {
            BungeeCord.getInstance().getLogger().info("Now filtering logs/console...");
        } else {
            BungeeCord.getInstance().getLogger().info("No longer filtering logs/console...");
        }
    }

    public static void a(String string, Object ... objectArray) {
        g.a(String.format(string, objectArray));
    }

    public static void a(String string) {
        BungeeCord.getInstance().getLogger().info("[OpenXCord] " + string);
    }

    static {
        a = false;
        a = 0;
    }
}

