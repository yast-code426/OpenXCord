/*
 * Decompiled with CFR 0.152.
 */
import me.minebuilders.xcordapi.XCordReloadEvent;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;

public class ao
extends ae {
    public ao() {
        this.b = "xcord.command.reload";
        this.a = 0;
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        g.a(new B());
        g.a(new C());
        g.a().a();
        commandSender.sendMessage(ChatColor.BOLD.toString() + ChatColor.RED.toString() + "XCord has been reloaded. Not all modules may be using new configuration values!");
        BungeeCord.getInstance().getPluginManager().callEvent(new XCordReloadEvent(commandSender));
    }
}

