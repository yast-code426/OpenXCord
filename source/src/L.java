/*
 * Decompiled with CFR 0.152.
 */
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import me.minebuilders.proxyfork.antiproxy.b;
import me.minebuilders.proxyfork.antiproxy.c;
import net.md_5.bungee.BungeeCord;

public class L
implements K {
    @Override
    public c a(String string, String string2) {
        b b2;
        c c2;
        block7: {
            c2 = new c();
            b2 = b.b;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL("http://proxycheck.io/v2/" + string2 + "?key=" + g.a().f() + g.a().g().replace("{name}", string)).openConnection();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 429) {
                    BungeeCord.getInstance().getLogger().warning("ProxyChecker daily quota has been exceeded (Failed: " + string2 + ")");
                    return c2;
                }
                JsonObject jsonObject = new JsonParser().parse(new InputStreamReader((InputStream)httpURLConnection.getContent())).getAsJsonObject();
                if (jsonObject.get("status").getAsString().equals("ok")) {
                    JsonObject jsonObject2 = jsonObject.getAsJsonObject(string2);
                    b2 = jsonObject2.get("proxy").getAsString().equals("yes") || jsonObject2.get("type").getAsString().equalsIgnoreCase("VPN") || jsonObject2.get("type").getAsString().equalsIgnoreCase("proxy") ? b.c : b.a;
                    if (jsonObject2.has("isocode")) {
                        c2.a(jsonObject2.get("isocode").getAsString());
                    }
                    if (jsonObject2.has("asn")) {
                        c2.b(jsonObject2.get("asn").getAsString());
                    }
                }
                if (g.a().at()) {
                    System.out.println(jsonObject);
                }
            }
            catch (Exception exception) {
                if (!g.a().at()) break block7;
                exception.printStackTrace();
            }
        }
        c2.a(b2);
        return c2;
    }
}

