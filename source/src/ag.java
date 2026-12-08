/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

public class ag
extends Command {
    private final Map<String, ae> a = new HashMap<String, ae>();

    public ag(String string, String string2, String ... stringArray) {
        super(string, string2, stringArray);
    }

    @Override
    public void execute(CommandSender commandSender, String[] stringArray) {
        block11: {
            if (stringArray.length < 1) {
                this.a(commandSender);
            } else {
                String string = stringArray[0].toLowerCase();
                ae ae2 = this.a.get(string);
                if (ae2 != null) {
                    stringArray = stringArray.length > 1 ? Arrays.copyOfRange(stringArray, 1, stringArray.length) : new String[]{};
                    if (!commandSender.hasPermission(ae2.b())) {
                        commandSender.sendMessage(ChatColor.RED + "You do not have permission to execute this command!");
                    } else if (stringArray.length < ae2.a()) {
                        commandSender.sendMessage(ChatColor.RED + "Wrong argument length: " + ChatColor.GRAY + "/" + string + " " + ae2.a());
                    } else {
                        try {
                            ae2.a(commandSender, stringArray);
                        }
                        catch (Exception exception) {
                            if (exception instanceof IllegalArgumentException) {
                                commandSender.sendMessage(ChatColor.DARK_RED + "Error: " + ChatColor.RED + exception.getMessage());
                                break block11;
                            }
                            commandSender.sendMessage("An error occurred while executing this command. Check your logs/console for more details.");
                            exception.printStackTrace();
                        }
                    }
                } else {
                    commandSender.sendMessage("\u00a7cUnknown command: \u00a77" + string);
                }
            }
        }
    }

    protected void a(CommandSender commandSender) {
        commandSender.sendMessage("\u00a7c" + this.getName() + " Commands>");
        for (Map.Entry<String, ae> entry : this.a.entrySet()) {
            commandSender.sendMessage(" \u00a74- \u00a78/\u00a77" + this.getName() + " " + entry.getKey() + " " + entry.getValue().a());
        }
    }

    public void a(String string, ae ae2) {
        this.a.put(string.toLowerCase(), ae2);
    }
}

