/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import me.minebuilders.proxyfork.antiproxy.b;
import me.minebuilders.proxyfork.antiproxy.c;
import net.md_5.bungee.BungeeCord;

public class I
implements K {
    @Override
    public c a(String string, String string2) {
        b b2;
        c c2;
        block5: {
            c2 = new c();
            b2 = b.b;
            try {
                String string3;
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL("https://blackbox.ipinfo.app/lookup/" + string2).openConnection();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() != 200) {
                    BungeeCord.getInstance().getLogger().warning("BlackBox returned a " + httpURLConnection.getResponseCode() + " HTTP response. Ratelimited maybe?");
                    return c2;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder stringBuilder = new StringBuilder();
                while ((string3 = bufferedReader.readLine()) != null) {
                    stringBuilder.append(string3);
                }
                String string4 = stringBuilder.toString();
                if (g.a().at()) {
                    System.out.println("Blackbox query for " + string2 + " = " + string4);
                }
                c2.b("NA");
                c2.a("NA");
                b2 = string4.contains("Y") ? b.c : b.a;
            }
            catch (Exception exception) {
                if (!g.a().at()) break block5;
                exception.printStackTrace();
            }
        }
        c2.a(b2);
        return c2;
    }
}

