/*
 * Decompiled with CFR 0.152.
 */
import gnu.trove.set.TIntSet;
import gnu.trove.set.hash.TIntHashSet;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class R
implements M,
O {
    private TIntSet a = new TIntHashSet(120000);

    @Override
    public boolean blacklist(String string) {
        throw new UnsupportedOperationException("This blacklist type cannot support dynamic writing!");
    }

    @Override
    public boolean isBlacklisted(String string) {
        return this.a.contains(aV.a(string));
    }

    @Override
    public void a(File file, String string) {
        int n2;
        TIntHashSet tIntHashSet;
        block12: {
            String string2 = string.trim() + " ";
            tIntHashSet = new TIntHashSet(120000);
            n2 = 0;
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), StandardCharsets.UTF_8));
                block9: while (true) {
                    String string3;
                    while ((string3 = bufferedReader.readLine()) != null) {
                        String string4;
                        int n3 = string3.indexOf(string2);
                        if (n3 <= 1 || (string4 = string3.substring(n3 + string2.length()).trim()).length() >= 20) continue;
                        try {
                            tIntHashSet.add(aV.a(string4));
                            continue block9;
                        }
                        catch (Exception exception) {
                            ++n2;
                        }
                    }
                    break block12;
                    {
                        continue block9;
                        break;
                    }
                    break;
                }
                finally {
                    bufferedReader.close();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        this.a = tIntHashSet;
        if (g.a().at()) {
            System.out.println("Loaded " + tIntHashSet.size() + " compatible IPV4 addresses to the global blacklist (" + n2 + " IP ranges could not be loaded)");
        }
    }

    @Override
    public int clear() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override
    public int getEstimatedSize() {
        return this.a.size();
    }
}

