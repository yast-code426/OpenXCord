/*
 * Decompiled with CFR 0.152.
 */
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import me.minebuilders.xcordapi.DiscordWebhook;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.conf.YamlConfig;
import net.md_5.bungee.netty.PipelineUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class B {
    private final int a;
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final boolean g;
    private final aU<Double> a;
    private final int r;
    private final int s;
    private final int t;
    private final int u;
    private final int v;
    private final int w;
    private final boolean h;
    private final int x;
    private final boolean i;
    private final int y;
    private final int z;
    private final int A;
    private final boolean j;
    private final int B;
    private final boolean k;
    private final int C;
    private final boolean l;
    private final int D;
    private final boolean m;
    private final int E;
    private final int F;
    private final int G;
    private final Set<String> a;
    private boolean n;
    private final boolean o;
    private final int H;
    private final int I;
    private final boolean p;
    private final Set<String> b;
    private final Set<String> c;
    private final Set<String> d;
    private final boolean q;
    private final String a;
    private final String b;
    private final boolean r;
    private final String c;
    private final boolean s;
    private final int J;
    private final int K;
    private final long a;
    private final boolean t;
    private final boolean u;
    private final boolean v;
    private final boolean w;
    private final boolean x;
    private final boolean y;
    private final int L;
    private final int M;
    private final int N;
    private final boolean z;
    private final int O;
    private final int P;
    private final boolean A;
    private final int Q;
    private final boolean B;
    private final int R;
    private final int S;
    private final int T;
    private final boolean C;
    private final int U;
    private final List<String> a;
    private final boolean D;
    private final boolean E;
    private final boolean F;
    private final boolean G;
    private final boolean H;
    private final boolean I;
    private final boolean J;
    private final int V;
    private final long b;
    private final boolean K;
    private final double a;
    private final int W;
    private final int X;
    private final int Y;
    private final boolean L;
    private final int Z;
    private final boolean M;
    private final boolean N;
    private final boolean O;
    private final boolean P;
    private final aU<Double> b;
    private final int aa;
    private final int ab;
    private final int ac;
    private final int ad;
    private final int ae;
    private final boolean Q;
    private final int af;
    private final boolean R;
    private final boolean S;
    private final boolean T;
    private final int ag;
    private final boolean U;
    private final boolean V;
    private final Set<String> e;
    private final String d;
    private final boolean W;
    private final String e;
    private final boolean X;
    private final boolean Y;
    private final boolean Z;
    private final boolean aa;
    private final q a;
    private final q b;
    private final int ah;
    private final int ai;
    private final boolean ab;
    private final boolean ac;
    private final boolean ad;
    private final BaseComponent[] a;
    private final String f;
    private final boolean ae;
    private final boolean af;
    private final long c;
    private final boolean ag;
    private final boolean ah;
    private final boolean ai;
    private final boolean aj;
    private final boolean ak;
    private final boolean al;
    private final int aj;
    private final boolean am;
    private final boolean an;
    private final boolean ao;
    private final boolean ap;
    private final int ak;
    private final boolean aq;
    private final int al;
    private final String[] a;
    private final boolean ar;
    private final boolean as;
    private final boolean at;
    private final boolean au;
    private final boolean av;
    private final int am;
    private final boolean aw;
    private final boolean ax;
    private final boolean ay;
    private final boolean az;
    private final boolean aA;
    private final boolean aB;
    private final boolean aC;
    private final boolean aD;
    private final boolean aE;
    private final boolean aF;
    private final boolean aG;
    private final boolean aH;
    private final boolean aI;
    private final int an;
    private final String g;
    private final String h;
    private final long d;
    private final List<aH> b;
    private final File a;
    private final YamlConfig a = (int)new HashSet(50);

    public B() {
        Object object4;
        Object object22;
        Object object3;
        this.b = new HashSet();
        this.c = new HashSet();
        this.d = new HashSet();
        this.a = (int)new ArrayList();
        this.b = new aU<Double>(1.0);
        this.e = new HashSet();
        this.b = new ArrayList();
        this.a = new File("xcord.yml");
        this.a = new YamlConfig(this.a);
        boolean bl = this.a.isFile();
        D d2 = new D("# Learn about proper configuration setup through the official XCord discord", "# In the 'xcord-config-help' channel", "# Maximizing XCord's full potential will require some configuration since all servers are a bit different");
        this.a.load(false);
        String string = "general.";
        boolean bl2 = false;
        if (!bl) {
            try {
                object3 = aV.a(new ProcessBuilder("sudo", "ipset").redirectErrorStream(true), 3000);
                if (!((String)object3).toLowerCase().contains("pass")) {
                    bl2 = ((String)object3).contains("No command specified");
                    if (!bl2) {
                        BungeeCord.getInstance().getLogger().info("IPSet is not enabled on this system. Attempting to install...");
                        aV.a(new ProcessBuilder("sudo apt-get install ipset -y".split(" ")).redirectErrorStream(true), 5000);
                        aV.a(new ProcessBuilder("sudo yum install ipset -y".split(" ")).redirectErrorStream(true), 5000);
                    }
                    if (!(bl2 = aV.a(new ProcessBuilder("sudo", "ipset").redirectErrorStream(true), 2000).contains("No command specified"))) {
                        System.out.println("Warning: IPSet is either not installed, or XCord does not have ROOT access.");
                        System.out.println("Warning: For maximum protection, IPSet comes highly recommended.");
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        d2.a("license-key:", "# OpenXCord: free and open source; no license key required.");
        this.e = this.a.getString(string + "license-key", "");
        this.f = this.a.getString(string + "f3-display-name", "OpenXCord");
        this.an = this.a.getBoolean(string + "always-check-allowed-name-characters", true);
        this.ar = this.a.getBoolean(string + "dynamically-resolve-server-addresses", true);
        this.y = this.a.getInt(string + "initial-timeout", 12000);
        this.c = this.a.getInt(string + "base-tick", 1000);
        this.z = this.a.getInt(string + "kick-timeout", 6000);
        this.A = this.a.getInt(string + "compression-strength", -1);
        this.T = this.a.getInt(string + "new-connection-speed-threshold", 50000);
        this.U = this.a.getInt(string + "minimum-name-length", 2);
        this.S = this.a.getBoolean("only-blacklist-packet-errors-during-attack", true);
        string = "performance-optimizations.";
        d2.a("performance-optimizations:", "#Some of these options may be incompatible with plugins such as ViaVersion, Protocolize, etc");
        this.X = this.a.getBoolean(string + "use-merged-encoding-pipeline", false);
        this.Y = this.a.getBoolean(string + "ignore-scoreboards-and-disable-scoreboard-api", false);
        this.Z = this.a.getBoolean(string + "dont-copy-packets", false);
        this.ak = this.a.getBoolean(string + "use-tcp-fast-open-on-servers", true);
        this.al = this.a.getBoolean(string + "use-tcp-fast-connect-on-clients", true);
        this.as = this.a.getBoolean(string + "use-optimized-timeout-handler", true);
        string = "shared-global-blacklist.";
        this.T = this.a.getBoolean(string + "enabled", true);
        this.ag = this.a.getInt(string + "update-database-interval-seconds", 3600);
        this.U = this.a.getBoolean(string + "use-ipset", bl2);
        string = "anti-ddos.";
        this.Q = this.a.getBoolean(string + "blacklist", true);
        this.af = this.a.getInt(string + "improbable-buffer-max-violations", 10);
        string = "anti-ddos.during-login.";
        this.O = this.a.getBoolean(string + "enabled", true);
        this.ab = this.a.getInt(string + "initial-buffer-limit-bytes", 2000);
        this.aa = this.a.getInt(string + "max-bytes-per-second", 50000);
        this.ac = this.a.getInt(string + "max-packets-per-second", 500);
        string = "anti-ddos.during-gameplay.";
        d2.a("during-gameplay:", "#Very similar to the exploit-monitor. If you enable this and get false kicks, raise each field by 1.5x");
        this.P = this.a.getBoolean(string + "enabled", false);
        this.ad = this.a.getInt(string + "max-bytes-per-second", 250000);
        this.ae = this.a.getInt(string + "max-packets-per-second", 1250);
        for (Object object22 : this.a.getList(string + "version-allowed-threshold-multiplier", Lists.newArrayList("107: 1.25", "315: 1.75"))) {
            try {
                object4 = object22.toString().trim().replace(" ", "").split(":");
                this.b.a(Integer.parseInt(object4[0]), Double.parseDouble(object4[1]));
            }
            catch (Exception exception) {
                System.out.println("Failed to parse: 'version-allowed-threshold-multiplier' entry: " + object22.toString());
            }
        }
        string = "anti-ddos.dos-ip-filter.";
        this.ap = this.a.getBoolean(string + "enabled", true);
        this.ak = this.a.getInt(string + "update-database-interval-seconds", 3600);
        this.aq = this.a.getBoolean(string + "use-ipset", bl2);
        this.al = this.a.getInt(string + "enable-at-this-connections-per-second", 100);
        string = "anti-bot.";
        string = "anti-bot.alerting.";
        this.R = this.a.getBoolean(string + "print-stats-to-console", true);
        for (Object object22 : this.a.getList(string + "tracked-metrics", Arrays.asList("CONNECTION_RATE", "CPU", "BLACKLISTS", "TRACKING_IPS"))) {
            object4 = aH.a(object22.toString());
            if (object4 == null) continue;
            this.b.remove(object4);
            this.b.add(object4);
        }
        this.aG = this.a.getBoolean(string + "discord-webhook-alerts", false);
        this.aH = this.a.getBoolean(string + "publish-attack-stats-to-web", true);
        this.g = this.a.getString(string + "webhook-botattack-start-file", "xcord_webhook_attackstart.json");
        this.h = this.a.getString(string + "webhook-botattack-end-file", "xcord_webhook_attackend.json");
        this.a("xcord_webhook_attackstart.json", "XCord detected a bot attack!", "Your server is currently under attack. Check the logs for further info", false);
        this.a("xcord_webhook_attackend.json", "Bot attack subsided", "The attack appears to be over. Stats: {stat_url} Total connections: {total-connections}", false);
        this.a("xcord_webhook_example.json", "", "", true);
        d2.a("tracked-metrics:", "#What should be tracked? Valid types: " + Arrays.toString((Object[])aH.values()));
        string = "anti-bot.passthrough-verify-then-reconnect.";
        this.ad = this.a.getBoolean(string + "enabled", true);
        this.a = TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', this.a.getString(string + "successful-verify-kick-message", "&aYour connection has been verified! Please re-connect.")));
        string = "anti-bot.verifyV2.";
        d2.a("verifyV2:", "#Powerful, highly configurable, spoofed lobby check where", "#XCord performs various checks to validate whether the user is a bot or not");
        this.t = this.a.getBoolean(string + "enabled", true);
        this.w = this.a.getBoolean(string + "ignore-geyser", true);
        this.x = this.a.getBoolean(string + "verify-packets", true);
        this.y = this.a.getBoolean(string + "verify-brand", true);
        this.ai = this.a.getInt(string + "max-violations-for-blacklist", 3);
        this.R = this.a.getInt(string + "max-ping", 2000);
        this.S = this.a.getInt(string + "max-check-time", 30000);
        this.B = this.a.getBoolean(string + "ignore-1-16-plus-versions", false);
        string = "anti-bot.verifyV2.config-stage";
        this.an = this.a.getInt(string + "max-wait-time", 6000);
        string = "anti-bot.verifyV2.block-potential-proxies";
        d2.a("block-potential-proxies:", "#XCord will use special networking techniques to figure out whether a connection may be a proxy (No database)");
        d2.a("proxy-check-1:", "#Powerful check, but may false on phone connections");
        d2.a("proxy-check-2:", "#Picks up most proxies, but may false-kick super laggy players (Rare, but they can always re-join!)");
        this.u = this.a.getBoolean(string + "proxy-check-1.enabled", false);
        this.L = this.a.getInt(string + "proxy-check-1.leniency", 127);
        this.v = this.a.getBoolean(string + "proxy-check-2.enabled", true);
        this.A = this.a.getBoolean(string + "proxy-check-2.ignore-legacy", false);
        this.Q = this.a.getInt(string + "proxy-check-2.leniency", 20);
        this.M = this.a.getInt(string + "proxy-check-2.max-attempts", 40);
        this.N = this.a.getInt(string + "proxy-check-2.ignore-below-this-ping", 10);
        this.P = this.a.getInt(string + "proxy-check-2.interval", 50);
        d2.a("ignore-legacy:", "#Pre-1.8 builds are a bit more unstable, and may false more. Ignore?");
        string = "anti-bot.verifyV2.advanced-lobby-check.";
        d2.a("advanced-lobby-check:", "#Fall + Gravity + Collision check. Very good against almost all bots");
        this.aa = this.a.getBoolean(string + "enabled", true);
        this.aI = this.a.getBoolean(string + "aggressive", true);
        this.a = this.a(this.a.getList(string + "verifying-message", new ArrayList<String>(Collections.singletonList("&f&lXCORD&7\u00bb &6Verifying your Minecraft client..."))).toArray(new String[0]));
        this.b = this.a(this.a.getList(string + "verified-message", new ArrayList<String>(Collections.singletonList("&f&lXCORD&7\u00bb &aYou've been successfully verified!"))).toArray(new String[0]));
        this.ah = this.a.getInt(string + "max-attempts", 2);
        this.ab = this.a.getBoolean(string + "test-collision", true);
        string = "anti-bot.verifyV2.advanced-lobby-check.glitch-check.";
        this.z = this.a.getBoolean(string + "enabled", true);
        this.O = this.a.getInt(string + "aggressiveness", 40);
        string = "anti-bot.";
        this.B = this.a.getInt(string + "boot-delay-seconds", 0);
        this.a = this.a.getInt(string + "disable-checks-time", 60000);
        d2.a("linux-check:", "#Kicks users that are connecting quickly, and appear to be on Linux");
        this.b = this.a.getBoolean(string + "linux-check", true);
        d2.a("chat-check:", "#Kicks users who chat/command too quickly after logging in");
        this.c = this.a.getBoolean(string + "chat-check", true);
        d2.a("dns-check:", "#Only during bot-attack, blacklist people who connect directly to your IP (Not domain)");
        this.d = this.a.getBoolean(string + "dns-check", true);
        this.e = this.a.getBoolean(string + "dns-check-is-strict", true);
        this.f = false;
        this.j = this.a.getInt(string + "ip-tracking-timeout", 40000);
        this.b = this.a.getInt(string + "chat-force-delay", 800);
        d2.a("whitelist-survive-time:", "#Time in milliseconds to retain a player's whitelist status (Max is 2147483647)");
        this.d = this.a.getInt(string + "whitelist-survive-time", 172800000);
        this.e = this.a.getInt(string + "whitelist-purge-interval", 43200000);
        this.d = this.a.getInt(string + "whitelist-save-interval", 3600000);
        this.f = this.a.getInt(string + "time-to-whitelist", 300000);
        this.g = this.a.getInt(string + "time-grouping-tick", 5000);
        d2.a("anti-bot-deactivate-delay:", "#Time in seconds until the anti-bot deactivates after a bot attack seems over");
        this.h = this.a.getInt(string + "anti-bot-deactivate-delay", 60);
        d2.a("anti-bot-activate-connections:", "#How many connections in a second until the anti-bot kicks on");
        this.i = this.a.getInt(string + "anti-bot-activate-connections", 40);
        this.k = this.a.getInt(string + "speedy-login.max-logins-per-tick", 4);
        this.l = this.a.getInt(string + "speedy-login.blacklist-violations", 3);
        this.m = this.a.getInt(string + "speedy-connection.max-connections-per-tick", 10);
        this.n = this.a.getInt(string + "speedy-connection.blacklist-violations", 3);
        this.k = this.a.getBoolean(string + "unstable-check.enabled", false);
        this.C = this.a.getInt(string + "unstable-check.latency-threshold", 500);
        this.l = this.a.getBoolean(string + "unstable-check.delay-kick-for-reason", false);
        this.D = this.a.getInt(string + "unstable-check.blacklist-violations", 5);
        this.m = this.a.getBoolean(string + "strange-name.enabled", true);
        this.F = this.a.getInt(string + "strange-name.random-capital-count", 3);
        this.E = this.a.getInt(string + "strange-name.random-number-count", 3);
        this.G = this.a.getInt(string + "strange-name.blacklist-violations", 2);
        this.a = this.a.getBoolean(string + "pre-p.enabled", true);
        this.o = this.a.getInt(string + "pre-p.delay", 3);
        this.p = this.a.getInt(string + "pre-p.blacklist-violations", 2);
        this.J = this.a.getBoolean(string + "timeout-flood.enabled", false);
        this.b = this.a.getInt(string + "timeout-flood.time-between-timeouts", 10000);
        this.V = this.a.getInt(string + "timeout-flood.blacklist-violations", 3);
        string = "anti-bot.linux-only-socket-check.";
        this.au = this.a.getBoolean(string + "enabled", true);
        this.av = this.a.getBoolean(string + "enable-during-bot-attack-only", true);
        this.am = this.a.getInt(string + "required-connection-rate", 100);
        this.aw = this.a.getBoolean(string + "detect-suspicious-mss", true);
        this.az = this.a.getBoolean(string + "detect-non-windows", true);
        this.ay = this.a.getBoolean(string + "detect-suspicious", true);
        this.ax = this.a.getBoolean(string + "detect-proxies-and-vps", true);
        this.aA = this.a.getBoolean(string + "lower-thresholds-of-bot-checks-instead-of-blacklist", false);
        string = "anti-bot.name-pattern.";
        this.K = this.a.getBoolean(string + "enabled", true);
        this.W = this.a.getInt(string + "minimum-name-length", 5);
        this.X = this.a.getInt(string + "name-history-length", 2);
        this.L = this.a.getBoolean(string + "same-length-only", false);
        this.a = this.a.getDouble(string + "minimum-match-percent", 0.4);
        this.Y = this.a.getInt(string + "blacklist-violations", -1);
        string = "anti-bot.anti-hang.";
        this.M = this.a.getBoolean(string + "enabled", true);
        this.N = this.a.getBoolean(string + "only-during-bot-attack", true);
        this.Z = this.a.getInt(string + "force-timeout-time", 2000);
        string = "anti-bot.null-ping-and-ping-spam.";
        this.ae = this.a.getBoolean(string + "cache-ping-motd", true);
        this.af = this.a.getBoolean(string + "only-cache-during-bot-attack", true);
        this.c = this.a.getInt(string + "cache-milliseconds", 1000);
        this.ag = this.a.getBoolean(string + "disable-legacy-pings", false);
        string = "security-manager.";
        this.q = this.a.getInt(string + "blacklist-reset-time", 60);
        this.g = this.a.getBoolean(string + "log-blacklist", true);
        this.aB = this.a.getBoolean(string + "excessive-and-extra-logging", false);
        this.n = this.a.getBoolean(string + "ignore-addresses-enabled", false);
        this.D = this.a.getBoolean(string + "ipset-blacklisting", bl2);
        this.ai = this.a.getBoolean(string + "auto-whitelist-haproxy-addresses", true);
        this.aj = this.a.getBoolean(string + "auto-whitelist-swapped-ips", false);
        object3 = this.a.getList(string + "ignored-addresses", new ArrayList(1));
        object22 = object3.iterator();
        while (object22.hasNext()) {
            object4 = object22.next();
            if (!(object4 instanceof String)) continue;
            this.a.add((String)object4);
        }
        this.a.add(BungeeCord.serverAddress);
        string = "exploit-monitor.";
        d2.a("exploit-monitor:", "#Anti-exploit, increase each by 1.5x if they false (1.16.5+ known to false)");
        this.i = this.a.getBoolean(string + "enabled", true);
        this.r = this.a.getInt(string + "max-packet-bytes", 46000);
        this.s = this.a.getInt(string + "packet-bytes-per-tick-limit", 250000);
        this.t = this.a.getInt(string + "packets-per-tick-limit", 1250);
        this.v = this.a.getInt(string + "payload-bytes-per-tick-limit", 33000);
        this.u = this.a.getInt(string + "max-chat-or-commands-per-tick", 50);
        this.w = this.a.getInt(string + "exceptions-before-kick", 2);
        this.h = this.a.getBoolean(string + "filter-tab-expressions", true);
        this.x = this.a.getInt(string + "expression-filter-score", 10);
        for (Object object4 : this.a.getList(string + "version-allowed-threshold-multiplier", Lists.newArrayList("107: 1.25", "315: 1.75"))) {
            try {
                String[] stringArray = object4.toString().trim().replace(" ", "").split(":");
                this.a.a(Integer.parseInt(stringArray[0]), Double.parseDouble(stringArray[1]));
            }
            catch (Exception exception) {
                System.out.println("Failed to parse: 'version-allowed-threshold-multiplier' entry: " + object4.toString());
            }
        }
        string = "debug.";
        this.o = this.a.getBoolean(string + "output-downstream-errors", false);
        this.j = this.a.getBoolean(string + "debug-mode", false);
        this.aE = this.a.getBoolean(string + "memory-leak-monitor", false);
        this.aF = this.a.getBoolean(string + "passive-memory-leak-monitor", false);
        string = "login.";
        this.H = this.a.getInt(string + "tick-length-ms", 100);
        this.I = this.a.getInt(string + "thread-pool-size", 5);
        string = "login.anti-vpn.";
        this.p = this.a.getBoolean(string + "enabled", false);
        this.s = this.a.getBoolean(string + "log-non-cache-detection", false);
        for (Object object4 : this.a.getList(string + "blocked-asn", new ArrayList())) {
            this.b.add(object4.toString());
        }
        for (Object object4 : this.a.getList(string + "blocked-country", new ArrayList())) {
            this.c.add(object4.toString());
        }
        this.J = this.a.getInt(string + "save-interval", 3600);
        this.K = this.a.getInt(string + "purge-interval", 86400);
        this.a = this.a.getInt(string + "purge-age", 2592000);
        this.H = this.a.getBoolean(string + "blacklist-on-detection", false);
        this.I = this.a.getBoolean(string + "only-blacklist-on-detection-during-attack", true);
        string = "login.anti-vpn.initial-connection-check";
        this.E = this.a.getBoolean(string + "enabled", true);
        this.G = this.a.getBoolean(string + "only-during-bot-attack", true);
        this.F = this.a.getBoolean(string + "cache-only", true);
        string = "login.anti-vpn.proxycheckerio-api.";
        this.q = this.a.getBoolean(string + "enabled", false);
        this.b = this.a.getString(string + "arguments", "&risk=1&vpn=1&asn=1&tag={name}");
        this.a = this.a.getString(string + "key", "");
        string = "login.anti-vpn.iphub-api.";
        this.r = this.a.getBoolean(string + "enabled", false);
        this.c = this.a.getString(string + "key", "");
        string = "login.anti-vpn.blackbox-api.";
        this.ah = this.a.getBoolean(string + "enabled", true);
        string = "log-filter.";
        this.C = this.a.getBoolean(string + "enabled", false);
        for (Object object4 : this.a.getList(string + "filtered", Lists.newArrayList("BotHandler", "ping", "ServerConnector", "DownstreamBridge"))) {
            this.a.add(object4.toString());
        }
        string = "ip-spoofer.";
        this.V = this.a.getBoolean(string + "spoof-listed-user-ips", false);
        this.W = this.a.getBoolean(string + "log-on-spoof", true);
        this.d = this.a.getString(string + "change-ip-to-this", "72.229.28.185");
        for (Object object4 : this.a.getList(string + "spoofed-users-case-sensitive", Lists.newArrayList("bob7l", "Notch"))) {
            this.e.add(object4.toString());
        }
        string = "fixes.";
        this.ac = this.a.getBoolean(string + "fix-1_7-kick-when-1_8-joins", false);
        string = "compatibility.";
        d2.a("appear-as-waterfall:", "#Spoof the internal name to Waterfall instead of XCord. Might solve plugin compatibility issues");
        d2.a("skip-initial-connection-checks:", "#Use this if you have TCPShield/ComsicGuard/Similar that deliver a real player's IP layer on in the login process");
        this.aD = this.a.getBoolean(string + "skip-initial-connection-checks", false);
        this.aj = this.a.getInt(string + "payload-channel-limit", 128);
        this.am = this.a.getBoolean(string + "appear-as-waterfall", false);
        this.at = this.a.getBoolean(string + "always-fire-quit-event", true);
        this.aC = this.a.getBoolean(string + "support-ipv6", false);
        string = "kernel-level-ipset-country-blocker.";
        this.ao = this.a.getBoolean(string + "enabled", false);
        object22 = this.a.getList(string + "blocked-iso-codes", Lists.newArrayList("CN", "IN", "RU", "UA", "HK", "GE", "ID"));
        if (this.ao) {
            object4 = new String[object22.size()];
            int n2 = 0;
            for (Object e2 : object22) {
                object4[n2++] = e2.toString().toLowerCase(Locale.ROOT);
            }
            this.a = object4;
        } else {
            this.a = new String[0];
        }
        try {
            d2.a(new File("xcord.yml"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private q a(String ... stringArray) {
        ArrayList<BaseComponent> arrayList = new ArrayList<BaseComponent>();
        boolean bl = true;
        for (String string : stringArray) {
            arrayList.addAll(Arrays.asList(TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', (!bl ? "\n" : "") + string))));
            bl = false;
        }
        return new q(arrayList);
    }

    private void a(String string, String string2, String string3, boolean bl) {
        Object object;
        File file = new File(string);
        if (file.isFile()) {
            return;
        }
        DiscordWebhook discordWebhook = new DiscordWebhook("https://discord.com/api/webhooks/1230112560353219818/ergaergaergaerg-45h4w5hw45hrtsh-rhrthrthr");
        if (bl) {
            discordWebhook.setTts(false);
            discordWebhook.setAvatarUrl("https://i.imgur.com/dLL7a5m.png");
            discordWebhook.setUsername("Network Monitor");
            discordWebhook.setContent("A DoS attack was detected, types: %attack_types%");
            discordWebhook.addEmbed(new DiscordWebhook.EmbedObject().setAuthor("Embeded Author", "https://i.imgur.com/dLL7a5m.png", "https://i.imgur.com/dLL7a5m.png").setColor(new DiscordWebhook.Color(255, 0, 0)).setDescription("Embedded object").setFooter("Footer", "https://i.imgur.com/dLL7a5m.png").setThumbnail("https://i.imgur.com/dLL7a5m.png").setUrl("https://i.imgur.com/dLL7a5m.png").setImage("https://i.imgur.com/dLL7a5m.png").addField("Field", "Yup", true).addField("Field2", "Yup2", false));
        } else {
            discordWebhook.setAvatarUrl("https://i.imgur.com/90maqB0.png");
            discordWebhook.setUsername("XCord");
            object = new DiscordWebhook.EmbedObject().setColor(new DiscordWebhook.Color(255, 0, 0));
            ((DiscordWebhook.EmbedObject)object).setTitle(string2);
            ((DiscordWebhook.EmbedObject)object).addField("", string3, false);
            discordWebhook.addEmbed((DiscordWebhook.EmbedObject)object);
        }
        object = new Gson().newBuilder().setLenient().setPrettyPrinting().serializeNulls().create();
        try (FileWriter fileWriter = new FileWriter(file);){
            ((Gson)object).toJson((Object)discordWebhook, (Appendable)fileWriter);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public boolean a() {
        return this.A;
    }

    public boolean b() {
        return this.aG;
    }

    public boolean c() {
        return this.aH;
    }

    public String a() {
        return this.g;
    }

    public String b() {
        return this.h;
    }

    public boolean d() {
        return this.aE;
    }

    public boolean e() {
        return this.aF;
    }

    public List<aH> a() {
        return this.b;
    }

    public int a() {
        return this.N;
    }

    public int b() {
        return this.P;
    }

    public int c() {
        return this.u;
    }

    public int d() {
        return this.w;
    }

    public boolean f() {
        return this.aB;
    }

    public int e() {
        return this.L;
    }

    public int f() {
        return this.M;
    }

    public int g() {
        return this.Q;
    }

    public boolean g() {
        return this.u;
    }

    public boolean h() {
        return this.aA;
    }

    public boolean i() {
        return this.au;
    }

    public boolean j() {
        return this.av;
    }

    public int h() {
        return this.am;
    }

    public boolean k() {
        return this.aw;
    }

    public boolean l() {
        return this.ax;
    }

    public boolean m() {
        return this.ay;
    }

    public boolean n() {
        return this.az;
    }

    public int i() {
        return this.ab;
    }

    public boolean o() {
        return this.at;
    }

    public boolean p() {
        return this.as;
    }

    public boolean q() {
        return this.ar;
    }

    public boolean r() {
        return this.ap;
    }

    public int j() {
        return this.ak;
    }

    public boolean s() {
        return this.aq;
    }

    public boolean t() {
        return this.ao;
    }

    public String[] a() {
        return this.a;
    }

    public boolean u() {
        return this.w;
    }

    public int k() {
        return this.v;
    }

    public boolean v() {
        return this.am;
    }

    public int l() {
        return this.aj;
    }

    public boolean w() {
        return this.ak;
    }

    public boolean x() {
        return this.al;
    }

    public boolean y() {
        return this.ai;
    }

    public aU<Double> a() {
        return this.a;
    }

    public boolean z() {
        return this.ah;
    }

    public boolean A() {
        return this.ag;
    }

    public boolean B() {
        return this.ae;
    }

    public boolean C() {
        return this.af;
    }

    public long a() {
        return this.c;
    }

    public int m() {
        return this.af;
    }

    public String c() {
        return this.f;
    }

    public boolean D() {
        return this.ad;
    }

    public BaseComponent[] a() {
        return this.a;
    }

    public int n() {
        return this.an;
    }

    public boolean E() {
        return this.ac;
    }

    public boolean F() {
        return this.Z;
    }

    public boolean G() {
        return this.X;
    }

    public boolean H() {
        return this.Y;
    }

    public String d() {
        return this.e;
    }

    public boolean I() {
        return this.B;
    }

    public boolean J() {
        return this.W;
    }

    public boolean K() {
        return this.V;
    }

    public Set<String> a() {
        return this.e;
    }

    public String e() {
        return this.d;
    }

    public boolean L() {
        return this.aI;
    }

    public boolean M() {
        return this.T;
    }

    public boolean N() {
        return this.U;
    }

    public int o() {
        return this.ag;
    }

    public boolean O() {
        return this.S;
    }

    public boolean P() {
        return this.R;
    }

    public boolean Q() {
        return this.Q;
    }

    public boolean R() {
        return this.O;
    }

    public boolean S() {
        return this.P;
    }

    public int p() {
        return this.aa;
    }

    public int q() {
        return this.ac;
    }

    public int a(int n2) {
        return (int)((Double)this.b.a(n2) * (double)this.ad);
    }

    public int r() {
        return this.ae;
    }

    public int s() {
        return this.Z;
    }

    public boolean T() {
        return this.M;
    }

    public boolean U() {
        return this.N;
    }

    public boolean V() {
        return this.s;
    }

    public boolean W() {
        return this.K;
    }

    public double a() {
        return this.a;
    }

    public int t() {
        return this.W;
    }

    public int u() {
        return this.X;
    }

    public boolean X() {
        return this.v;
    }

    public int v() {
        return this.Y;
    }

    public boolean Y() {
        return this.L;
    }

    public boolean Z() {
        return this.J;
    }

    public long b() {
        return this.d;
    }

    public int w() {
        return this.V;
    }

    public long c() {
        return this.b;
    }

    public boolean aa() {
        return this.E;
    }

    public boolean ab() {
        return this.F;
    }

    public boolean ac() {
        return this.G;
    }

    public boolean ad() {
        return this.H;
    }

    public boolean ae() {
        return this.I;
    }

    public boolean af() {
        return this.D;
    }

    public int x() {
        return this.U;
    }

    public boolean ag() {
        return this.C;
    }

    public Collection<String> a() {
        return this.a;
    }

    public int y() {
        return this.S;
    }

    public int z() {
        return this.T;
    }

    public boolean ah() {
        return this.x;
    }

    public boolean ai() {
        return this.y;
    }

    public int A() {
        return this.R;
    }

    public int B() {
        return this.J;
    }

    public int C() {
        return this.K;
    }

    public long d() {
        return this.a;
    }

    public boolean aj() {
        return this.t;
    }

    public boolean ak() {
        return this.p;
    }

    public Set<String> b() {
        return this.b;
    }

    public Set<String> c() {
        return this.c;
    }

    public boolean al() {
        return this.q;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public boolean am() {
        return this.r;
    }

    public String h() {
        return this.c;
    }

    public int D() {
        return this.I;
    }

    public int E() {
        return this.H;
    }

    public boolean an() {
        return this.o;
    }

    public boolean a(String string) {
        return this.n && this.a.contains(string);
    }

    public boolean a(InetAddress inetAddress) {
        if (!PipelineUtils.isPublicIP(inetAddress)) {
            return true;
        }
        return this.n && this.a.contains(inetAddress.getHostAddress());
    }

    public boolean b(String string) {
        this.n = true;
        return this.a.add(string);
    }

    public boolean ao() {
        return this.aC;
    }

    public int F() {
        return this.D;
    }

    public int G() {
        return this.G;
    }

    public boolean ap() {
        return this.l;
    }

    public boolean aq() {
        return this.k;
    }

    public int H() {
        return this.C;
    }

    public boolean ar() {
        return this.m;
    }

    public int I() {
        return this.E;
    }

    public int J() {
        return this.F;
    }

    public boolean as() {
        return this.z;
    }

    public int K() {
        return this.O;
    }

    public boolean at() {
        return this.j;
    }

    public int L() {
        return this.A;
    }

    public int M() {
        return this.z;
    }

    public boolean au() {
        return this.aj;
    }

    public int N() {
        return this.y;
    }

    public boolean av() {
        return this.i;
    }

    public int O() {
        return this.r;
    }

    public int P() {
        return this.s;
    }

    public int Q() {
        return this.t;
    }

    public int R() {
        return this.j;
    }

    public boolean aw() {
        return this.b;
    }

    public boolean ax() {
        return this.d;
    }

    public boolean ay() {
        return this.e;
    }

    public int S() {
        return this.c;
    }

    public int T() {
        return this.d;
    }

    public int U() {
        return this.e;
    }

    public int V() {
        return this.g;
    }

    public int W() {
        return this.h;
    }

    public int X() {
        return this.i;
    }

    public int Y() {
        return this.k;
    }

    public int Z() {
        return this.l;
    }

    public int aa() {
        return this.m;
    }

    public int ab() {
        return this.n;
    }

    public int ac() {
        return this.q;
    }

    public boolean az() {
        return this.g;
    }

    public boolean aA() {
        return this.an;
    }

    public boolean aB() {
        return this.aa;
    }

    public q a() {
        return this.a;
    }

    public q b() {
        return this.b;
    }

    public int ad() {
        return this.ah;
    }

    public boolean aC() {
        return this.ab;
    }

    public int ae() {
        return this.al;
    }

    public boolean aD() {
        return this.aD;
    }

    public boolean aE() {
        return this.h;
    }

    public int af() {
        return this.x;
    }
}

