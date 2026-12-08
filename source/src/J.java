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

public class J
implements K {
    @Override
    public c a(String string, String string2) {
        b b2;
        c c2;
        block8: {
            c2 = new c();
            b2 = b.b;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL("http://v2.api.iphub.info/ip/" + string2).openConnection();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
                if (g.a().h().length() > 4) {
                    httpURLConnection.setRequestProperty("X-Key", g.a().h());
                }
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 429) {
                    BungeeCord.getInstance().getLogger().warning("IPHub daily quota has been exceeded (Failed: " + string2 + ")");
                    return c2;
                }
                JsonObject jsonObject = new JsonParser().parse(new InputStreamReader((InputStream)httpURLConnection.getContent())).getAsJsonObject();
                if (jsonObject.has("countryCode")) {
                    c2.a(jsonObject.get("countryCode").getAsString());
                }
                if (jsonObject.has("asn")) {
                    c2.b(jsonObject.get("asn").getAsString());
                }
                if (jsonObject.has("block") && jsonObject.get("block").getAsInt() == 1) {
                    b2 = b.c;
                }
                if (g.a().at()) {
                    System.out.println(jsonObject);
                }
            }
            catch (Exception exception) {
                if (!g.a().at()) break block8;
                exception.printStackTrace();
            }
        }
        c2.a(b2);
        return c2;
    }
}

