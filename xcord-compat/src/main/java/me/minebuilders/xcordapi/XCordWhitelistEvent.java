package me.minebuilders.xcordapi;

import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

/**
 * Fired before a player/IP is added to the XCord-compatible whitelist.
 */
public class XCordWhitelistEvent extends Event implements Cancellable
{

    private String player;
    private String ip;
    private long time;
    private boolean cancelled;

    public XCordWhitelistEvent(String player, String ip, long time)
    {
        this.player = player;
        this.ip = ip;
        this.time = time;
    }

    public String getPlayer()
    {
        return player;
    }

    public void setPlayer(String player)
    {
        this.player = player;
    }

    public String getIp()
    {
        return ip;
    }

    public void setIp(String ip)
    {
        this.ip = ip;
    }

    public long getTime()
    {
        return time;
    }

    @Override
    public boolean isCancelled()
    {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled)
    {
        this.cancelled = cancelled;
    }
}
