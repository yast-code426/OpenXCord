/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.stream.Stream;
import net.md_5.bungee.BungeeCord;

public class N
extends P {
    public N(String string) {
        super(string, "net", "", false);
    }

    public void a(String ... stringArray) {
        if (!this.a) {
            this.a.execute(() -> {
                BungeeCord.getInstance().getLogger().info("XCord is downloading your country block zone files... This shouldn't take long. Please note, it's recommended to use XProtect for this instead now");
                File file = new File("tmp-" + System.currentTimeMillis());
                ArrayList arrayList = new ArrayList();
                for (String string : stringArray) {
                    try {
                        HttpURLConnection exception = (HttpURLConnection)new URL("http://" + aT.a("ipdeny.com") + "/ipblocks/data/countries/" + string + ".zone").openConnection();
                        exception.setConnectTimeout(15000);
                        exception.setReadTimeout(15000);
                        if (exception.getResponseCode() != 200) {
                            BungeeCord.getInstance().getLogger().warning("XCord could not find a zone file for the ISO code '" + string + "'. Maybe you misspelled it, or it is not supported?");
                            continue;
                        }
                        try (InputStream inputStream = exception.getInputStream();
                             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                             Stream<String> stream = bufferedReader.lines();){
                            stream.forEach(arrayList::add);
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                if (arrayList.isEmpty()) {
                    BungeeCord.getInstance().getLogger().info("XCord found no zones for the given ISO codes.");
                    super.a();
                } else {
                    try {
                        String exception = this.a + "-tmp";
                        PrintWriter printWriter = new PrintWriter(file.getName(), "UTF-8");
                        printWriter.println("create " + exception + " hash:net family inet hashsize 65536 maxelem 555536");
                        for (String string : arrayList) {
                            printWriter.println("add " + exception + " " + string);
                        }
                        printWriter.close();
                        super.a(file, exception);
                        BungeeCord.getInstance().getLogger().info("XCord blocked " + arrayList.size() + " IP ranges from your specified ISO codes!");
                        BungeeCord.getInstance().getLogger().info("For maximum performance, it is advised to move the " + this.a + " IPTables rule below your RELATED,ESTABLISHED rule (Assuming your IPTables is setup correctly..)");
                        Thread.sleep(15000L);
                        file.delete();
                    }
                    catch (Exception exception) {
                        BungeeCord.getInstance().getLogger().info("XCord FAILED to block your ISO codes. Please check the exception below");
                        exception.printStackTrace();
                    }
                }
            });
        }
    }
}

