/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.concurrent.ExecutorService;
import net.md_5.bungee.BungeeCord;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class P
extends Q
implements O {
    protected final ExecutorService a;
    protected final String a;
    protected final String b;
    protected boolean a;
    private final String c;
    private n a = false;

    public P(String string) {
        this(string, "ip", "", false);
    }

    public P(String string, String string2) {
        this(string, "ip", string2, false);
    }

    public P(String string, String string2, String string3, boolean bl) {
        this.a = string;
        this.b = string2;
        this.c = string3.length() > 0 ? string3.trim() + " " : string3;
        this.b();
        this.a = bl ? new n(200, string, "create " + string + " hash:" + string2 + " hashsize 4096") : null;
    }

    @Override
    public boolean blacklist(String string) {
        if (super.blacklist(string)) {
            this.a.submitIP(string);
            return true;
        }
        return false;
    }

    @Override
    public int clear() {
        this.a("sudo ipset flush " + this.a);
        return super.clear();
    }

    public void a() {
        this.a("sudo iptables -D INPUT " + this.c + "-m set --match-set " + this.a + " src -j DROP", 10000);
        this.a("sudo iptables -D INPUT -m set --match-set " + this.a + " src -j DROP", 10000);
        this.a("sudo ipset destroy " + this.a);
    }

    public void a(File file) {
        this.a("sudo ipset flush " + this.a);
        ProcessBuilder processBuilder = new ProcessBuilder("sudo", "ipset", "restore", "-!").redirectErrorStream(true);
        processBuilder.redirectInput(file);
        this.a(processBuilder, 30000);
    }

    @Override
    public void a(File file, String string) {
        this.a("sudo ipset destroy " + string);
        this.a(file);
        if (this.a("sudo ipset flush " + this.a).contains("not exist")) {
            this.a("sudo ipset rename " + string + " " + this.a);
        } else {
            this.a("sudo ipset swap " + this.a + " " + string);
            this.a("sudo ipset destroy " + string);
        }
    }

    protected void b() {
        try {
            BungeeCord.getInstance().getLogger().info("XCord is preparing IPSet blacklisting for table: " + this.a + "...");
            if (!this.a("sudo ipset version", 10000).contains("ipset")) {
                BungeeCord.getInstance().getLogger().info("IPSet is not enabled on this system or XCord does not have sufficient permission. Either install IPSet or disable all IPSet options.");
            }
            this.a("sudo ipset create " + this.a + " hash:" + this.b + " hashsize 4096", 10000);
            if (!this.a("sudo iptables --list INPUT -n", 10000).contains(" " + this.a + " ")) {
                this.a("sudo iptables -I INPUT 1 " + this.c + "-m set --match-set " + this.a + " src -j DROP", 10000);
                BungeeCord.getInstance().getLogger().info("IPSet iptables rules have been created.");
            } else {
                BungeeCord.getInstance().getLogger().info("IPSet iptables check already set.");
            }
            if (!this.a("sudo iptables --list INPUT -n", 10000).contains(" " + this.a + " ")) {
                BungeeCord.getInstance().getLogger().info("XCord FAILED to register IPTables with IPSet. This feature REQUIRES you to run the server on ROOT. IPSet filtering may not be enabled.. Make sure you have IPSet installed on your system!");
                this.a = true;
            } else {
                BungeeCord.getInstance().getLogger().info("IPSet blacklisting is now enabled (Insure the server is running on ROOT!)");
            }
        }
        catch (Exception exception) {
            BungeeCord.getInstance().getLogger().info("An error occured while attempting to register IPTables/IPSet");
            exception.printStackTrace();
            this.a = true;
        }
    }

    private String a(String string) {
        return this.a(string, -1);
    }

    protected String a(String string, int n2) {
        return this.a(string.split(" "), n2);
    }

    private String a(String[] stringArray, int n2) {
        return this.a(new ProcessBuilder(stringArray).redirectErrorStream(true), n2);
    }

    private String a(ProcessBuilder processBuilder, int n2) {
        return aV.a(processBuilder, n2);
    }
}

