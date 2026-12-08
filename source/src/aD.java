/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.BungeeCord;

public class aD
implements aE {
    @Override
    public void a(String string, F f2, String string2) {
        if (string2 != null) {
            BungeeCord.getInstance().getLogger().info("X " + string + " for " + (Object)((Object)f2) + " (" + string2 + ")");
        } else {
            BungeeCord.getInstance().getLogger().info("X " + string + " for " + (Object)((Object)f2));
        }
    }

    @Override
    public void b(String string, F f2, String string2) {
        if (string2 != null) {
            BungeeCord.getInstance().getLogger().info("Kicked " + string + " for " + (Object)((Object)f2) + " (" + string2 + ")");
        } else {
            BungeeCord.getInstance().getLogger().info("Kicked " + string + " for " + (Object)((Object)f2));
        }
    }
}

