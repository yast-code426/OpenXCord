/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.proxyfork.antiproxy;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import me.minebuilders.proxyfork.antiproxy.AntiProxyWhitelistManager;
import me.minebuilders.proxyfork.antiproxy.b;
import me.minebuilders.proxyfork.antiproxy.c;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.plugin.Command;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class a
implements t,
y {
    private final List<K> a;
    private at<Object, c> a;
    private AntiProxyWhitelistManager a;
    private int a;
    private int b;
    private aX<? extends Serializable> a = 0;

    public a() {
        Object object;
        Object object2;
        File file = new File("IPData.db");
        this.b = g.a() + g.a().B();
        Object object3 = this.a = g.a().ao() ? new aW() : new aY();
        if (file.isFile()) {
            try {
                object2 = new ObjectInputStream(new FileInputStream(file));
                try {
                    this.a = (at)((ObjectInputStream)object2).readObject();
                    ((at)((Object)this.a)).a(file);
                }
                finally {
                    ((ObjectInputStream)object2).close();
                }
            }
            catch (Exception exception) {
                file.delete();
                this.a = new at();
            }
        } else {
            this.a = new at(file);
        }
        if (((File)(object2 = new File("antivpn-whitelist.db"))).isFile()) {
            try {
                object = new ObjectInputStream(new FileInputStream((File)object2));
                try {
                    this.a = (AntiProxyWhitelistManager)((ObjectInputStream)object).readObject();
                }
                finally {
                    ((ObjectInputStream)object).close();
                }
            }
            catch (Exception exception) {
                ((File)object2).delete();
                this.a = new AntiProxyWhitelistManager((File)object2);
            }
        } else {
            this.a = new AntiProxyWhitelistManager((File)object2);
        }
        object = new ag("xvpn", "xcord.command.vpn", new String[0]);
        ((ag)object).a("whitelist", new ak(this.a));
        ((ag)object).a("listwhitelisted", new ai(this.a));
        ((ag)object).a("unwhitelist", new aj(this.a));
        ((ag)object).a("clearcache", new ah(this));
        BungeeCord.getInstance().getPluginManager().registerCommand(null, (Command)object);
    }

    @Override
    public void a() {
        this.a.clear();
        if (g.a().z()) {
            this.a.add(new I());
        }
        if (g.a().am()) {
            this.a.add(new J());
        }
        if (g.a().al()) {
            this.a.add(new L());
        }
    }

    public b a(String string, String string2, boolean bl) {
        int n2 = aV.a(string2);
        if (this.a.isIPWhitelisted(aV.a(string2)) || this.a.isUsernameWhitelisted(string)) {
            return me.minebuilders.proxyfork.antiproxy.b.a;
        }
        Object t2 = this.a.a(string2);
        c c2 = (c)((at)((Object)this.a)).a(t2);
        if (c2 == null) {
            K k2;
            if (bl) {
                return null;
            }
            Iterator<K> iterator = this.a.iterator();
            while (iterator.hasNext() && (c2 = (k2 = iterator.next()).a(string, string2)).a() != me.minebuilders.proxyfork.antiproxy.b.c) {
            }
            if (c2 == null) {
                return me.minebuilders.proxyfork.antiproxy.b.b;
            }
            if (g.a().V() && c2.a() == me.minebuilders.proxyfork.antiproxy.b.c) {
                System.out.println("Detected proxy: IP=" + string2 + " USER=" + (string != null ? string : "NA") + " ASN=" + (c2.b() != null ? c2.b() : "NA") + " COUNTRY=" + (c2.a() != null ? c2.a() : "NA"));
            }
            ((at)((Object)this.a)).a(n2, c2);
        }
        if (c2.b() != null && g.a().b().contains(c2.b())) {
            return me.minebuilders.proxyfork.antiproxy.b.c;
        }
        if (c2.a() != null && g.a().c().contains(c2.a())) {
            return me.minebuilders.proxyfork.antiproxy.b.c;
        }
        return c2.a();
    }

    @Override
    public void a(int n2) {
        if (n2 >= this.a) {
            this.a = n2 + g.a().C();
            new Thread(() -> ((at)((Object)this.a)).a().entrySet().removeIf(entry -> ((c)entry.getValue()).a() < System.currentTimeMillis() - g.a().d() * 1000L || ((c)entry.getValue()).a() == me.minebuilders.proxyfork.antiproxy.b.b)).start();
        } else if (n2 >= this.b) {
            this.b = n2 + g.a().B();
            new Thread(() -> {
                try {
                    ((at)((Object)this.a)).a();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }).start();
        }
    }

    public void b() {
        ((at)((Object)this.a)).a().clear();
        new Thread(() -> {
            try {
                ((at)((Object)this.a)).a();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }).start();
    }

    public AntiProxyWhitelistManager a() {
        return this.a;
    }
}

