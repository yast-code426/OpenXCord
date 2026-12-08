/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.BungeeCord;

public class S
extends P {
    public S(String string) {
        super(string);
    }

    public void c() {
        this.a.execute(() -> this.a("sudo iptables -I INPUT 1 -m state --state NEW -m set --match-set " + this.a + " src -j DROP", 10000));
    }

    public void d() {
        this.a.execute(() -> this.a("sudo iptables -D INPUT -m state --state NEW -m set --match-set " + this.a + " src -j DROP", 10000));
    }

    @Override
    protected void b() {
        try {
            BungeeCord.getInstance().getLogger().info("XCord is preparing IPSet blacklisting for table: " + this.a + "...");
            if (!this.a("sudo ipset version", 10000).contains("ipset")) {
                BungeeCord.getInstance().getLogger().info("IPSet is not enabled on this system. Attempting to install...");
                this.a("sudo apt-get install ipset | yum install ipset", 10000);
                if (!this.a("sudo ipset", 10000).contains("No command")) {
                    BungeeCord.getInstance().getLogger().info("IPSet appears to have failed instillation :(, consider disabling IPSet blacklisting as it may not be functional. Or try to manually install IPSet");
                }
            }
            this.a("sudo ipset create " + this.a + " hash:" + this.b + " hashsize 4096", 10000);
            if (this.a("sudo iptables --list INPUT -n", 10000).contains(" " + this.a + " ")) {
                this.d();
            }
        }
        catch (Exception exception) {
            BungeeCord.getInstance().getLogger().info("An error occured while attempting to register IPTables/IPSet");
            exception.printStackTrace();
            this.a = true;
        }
    }
}

