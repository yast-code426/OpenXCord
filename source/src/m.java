/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import net.md_5.bungee.BungeeCord;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class m
implements t,
y {
    protected String a;
    protected O a;
    protected int a = -1;
    protected String b = "xcordgb";

    @Override
    public void a(int n2) {
        if (g.a().M() && n2 > this.a && this.a != null) {
            this.a = n2 + g.a().o();
            new Thread(new a("http://" + aT.a("127.0.0.1") + ":2052/blacklistv2.txt", "global-blacklist")).start();
        }
    }

    public boolean a(String string) {
        return this.a.isBlacklisted(string);
    }

    @Override
    public void a() throws Exception {
        if (g.a().M()) {
            if (g.a().N()) {
                boolean bl = this.a != null;
                this.a = new P(this.b, "-m state --state NEW");
                if (!bl) {
                    this.a = g.a() + 20;
                }
            } else {
                BungeeCord.getInstance().getLogger().warning("You're not using IPSet with the global-blacklist. It's highly recommended to use the IPSet option as this will result in FAR superior protection (If you're able to..)");
                this.a = new R();
                this.a = g.a() + 1;
            }
        } else {
            this.a = "NA";
            if (this.a instanceof P) {
                ((P)this.a).a();
            }
            this.a = null;
        }
    }

    /*
     * Duplicate member names - consider using --renamedupmembers true
     */
    protected class a
    implements Runnable {
        private String a;
        private String b;

        public a(String string, String string2) {
            this.a = string;
            this.b = string2;
        }

        @Override
        public void run() {
            try {
                URL uRL = new URL(this.a);
                HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
                httpURLConnection.setReadTimeout(40000);
                httpURLConnection.setConnectTimeout(40000);
                httpURLConnection.setRequestProperty("User-Agent", "OpenXCord-Fetcher");
                httpURLConnection.setRequestProperty("charset", "utf-8");
                httpURLConnection.setRequestProperty("license-key", g.a().d());
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 401) {
                    System.out.println("[!]==> Critical Error <==[!]");
                    System.out.println("> OpenXCord: this feature runs without a license. " + this.b);
                    System.out.println("> OpenXCord is free and open source. Dev Duotage ♡");
                    System.out.println("[!]==> Critical Error <==[!]");
                    return;
                }
                if (httpURLConnection.getResponseCode() != 200) {
                    g.a("XCord failed to update your %s: %s", this.b, httpURLConnection.getResponseCode());
                    return;
                }
                String string = httpURLConnection.getHeaderField("last-modified");
                if (string.equals(m.this.a)) {
                    return;
                }
                g.a("XCord is updating your %s: %s", this.b, string);
                m.this.a = string;
                File file = new File(System.currentTimeMillis() + ".tmp");
                try (InputStream inputStream = httpURLConnection.getInputStream();
                     ReadableByteChannel readableByteChannel = Channels.newChannel(inputStream);
                     FileOutputStream fileOutputStream = new FileOutputStream(file);){
                    fileOutputStream.getChannel().transferFrom(readableByteChannel, 0L, Long.MAX_VALUE);
                }
                if (file.isFile()) {
                    m.this.a.a(file, m.this.b + "-temp");
                    g.a("XCord successfully updated your %s: %s", this.b, string);
                    Thread.sleep(2000L);
                    file.delete();
                } else {
                    g.a("XCord failed to download the %s: %s", this.b, string);
                }
                httpURLConnection.disconnect();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

