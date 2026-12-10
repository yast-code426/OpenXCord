package me.minebuilders.xcordapi;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Event;

/**
 * Fired when an operator reloads XCord-managed state.
 */
public class XCordReloadEvent extends Event
{

    private final CommandSender reloader;

    public XCordReloadEvent(CommandSender reloader)
    {
        this.reloader = reloader;
    }

    public CommandSender getReloader()
    {
        return reloader;
    }
}
