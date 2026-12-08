/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.Channel;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import net.md_5.bungee.BungeeCord;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aV {
    public static boolean a(Channel channel) {
        return !(channel instanceof EpollSocketChannel) && !(channel instanceof NioSocketChannel);
    }

    public static int a(String string) {
        if (string.length() > 16 || string.contains(":")) {
            return 0;
        }
        int n2 = 0;
        StringBuilder stringBuilder = new StringBuilder(3);
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 == '.') {
                n2 <<= 8;
                n2 |= Integer.parseInt(stringBuilder.toString());
                stringBuilder = new StringBuilder(3);
                continue;
            }
            stringBuilder.append(string.charAt(i2));
        }
        n2 <<= 8;
        return n2 |= Integer.parseInt(stringBuilder.toString());
    }

    public static boolean a(String string) {
        try {
            if (string == null || string.isEmpty()) {
                return false;
            }
            String[] stringArray = string.split("\\.");
            if (stringArray.length != 4) {
                return false;
            }
            for (String string2 : stringArray) {
                int n2 = Integer.parseInt(string2);
                if (n2 >= 0 && n2 <= 255) continue;
                return false;
            }
            return !string.endsWith(".");
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    public static String a(ProcessBuilder processBuilder, int n2) {
        Process process = null;
        String string = "";
        try {
            Object object;
            process = processBuilder.start();
            if (n2 > 0) {
                object = process;
                new Thread(() -> aV.a(n2, (Process)object, processBuilder)).start();
            }
            StringBuilder stringBuilder = new StringBuilder();
            try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));){
                while ((object = bufferedReader.readLine()) != null) {
                    stringBuilder.append((String)object).append(System.lineSeparator());
                }
            }
            string = stringBuilder.toString();
        }
        catch (Exception exception) {
            if (exception instanceof IOException) {
                string = exception.getMessage();
            }
            exception.printStackTrace();
        }
        if (process != null) {
            try {
                process.destroyForcibly();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (g.a() != null && g.a().at()) {
            System.out.println("-> Executed: " + processBuilder.command().toString() + " -> Response: " + string);
        }
        return string;
    }

    private static /* synthetic */ void a(int n2, Process process, ProcessBuilder processBuilder) {
        try {
            Thread.sleep(n2);
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
                BungeeCord.getInstance().getLogger().warning("XCord Failed to execute: " + processBuilder.command().toString() + ", timed out.");
            }
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }
}

