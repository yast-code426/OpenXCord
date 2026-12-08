/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import net.md_5.bungee.conf.YamlConfig;

public class C {
    private final h a;
    private final h b;
    private final h c;
    private final h d;
    private final h e;
    private final h f;
    private final h g;
    private final h h;
    private final h i;

    public C() {
        YamlConfig yamlConfig = new YamlConfig(new File("xcord-messages.yml"));
        yamlConfig.load(false);
        String string = "kick-messages.";
        this.a = new h(yamlConfig.getString(string + "slow-login", "You took too long to join! (Lag?)"));
        this.b = new h(yamlConfig.getString(string + "failed-connection", "You failed to connect to the server, please try again in a few seconds!"));
        this.c = new h(yamlConfig.getString(string + "linux-check-fail", "You were detected as a bot. Please wait before re-connecting..."));
        this.d = new h(yamlConfig.getString(string + "speed-join-fail", "You're connecting too quickly! Slow down or you'll be temporarily blacklisted"));
        this.e = new h(yamlConfig.getString(string + "short-name", "Your name must be over 2 characters long"));
        this.f = new h(yamlConfig.getString(string + "illegal-name", "Your name contains illegal characters"));
        this.g = new h(yamlConfig.getString(string + "vpn", "VPN/Proxy's are not allowed on this server"));
        this.h = new h(yamlConfig.getString(string + "high-ping", "Your ping is too high to play. Try again later"));
        this.i = new h(yamlConfig.getString(string + "proxy-logic-detection-verifyv2", "Strange connection, appears to be proxy? Try to login again if this is an error."));
    }

    public h a() {
        return this.i;
    }

    public h b() {
        return this.h;
    }

    public h c() {
        return this.g;
    }

    public h d() {
        return this.b;
    }

    public h e() {
        return this.c;
    }

    public h f() {
        return this.d;
    }

    public h g() {
        return this.e;
    }
}

