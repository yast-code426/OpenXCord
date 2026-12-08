/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.proxyfork.antiproxy;

import com.google.common.collect.Sets;
import gnu.trove.set.TIntSet;
import gnu.trove.set.hash.TIntHashSet;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Set;

public class AntiProxyWhitelistManager
implements Serializable {
    private static final long serialVersionUID = 5518619159099964693L;
    private final Set<String> whitelistedUsernames = Sets.newConcurrentHashSet();
    private TIntSet whitelistedIps = new TIntHashSet();
    private File backendFile;

    public AntiProxyWhitelistManager(File file) {
        this.backendFile = file;
    }

    public AntiProxyWhitelistManager() {
    }

    public void setBackendFile(File file) {
        this.backendFile = file;
    }

    private void saveToFile() {
        new Thread(() -> {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.backendFile));){
                objectOutputStream.writeObject(this);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }).start();
    }

    public void whitelistEntry(String string) {
        if (aV.a(string)) {
            int n2 = aV.a(string);
            TIntHashSet tIntHashSet = new TIntHashSet(this.whitelistedIps);
            tIntHashSet.add(n2);
            this.whitelistedIps = tIntHashSet;
        } else {
            this.whitelistedUsernames.add(string);
        }
        this.saveToFile();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean removeWhitelistedEntry(String string) {
        try {
            if (aV.a(string)) {
                int n2 = aV.a(string);
                TIntHashSet tIntHashSet = new TIntHashSet(this.whitelistedIps);
                boolean bl = tIntHashSet.remove(n2);
                this.whitelistedIps = tIntHashSet;
                boolean bl2 = bl;
                return bl2;
            }
            boolean bl = this.whitelistedUsernames.remove(string);
            return bl;
        }
        finally {
            this.saveToFile();
        }
    }

    public boolean isEntryWhitelisted(String string) {
        if (aV.a(string)) {
            return this.whitelistedIps.contains(aV.a(string));
        }
        return this.whitelistedUsernames.contains(string);
    }

    public boolean isIPWhitelisted(int n2) {
        return this.whitelistedIps.contains(n2);
    }

    public boolean isUsernameWhitelisted(String string) {
        return this.whitelistedUsernames.contains(string);
    }

    public Set<String> getWhitelistedUsernames() {
        return this.whitelistedUsernames;
    }

    public TIntSet getWhitelistedIps() {
        return this.whitelistedIps;
    }
}

