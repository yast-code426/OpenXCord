package me.minebuilders.xcordapi;

import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

/**
 * Event representing an anti-bot state transition in the XCord-compatibility layer.
 */
public class XCordToggleAntibotEvent extends Event implements Cancellable
{

    private boolean toggleState;
    private int connectionsPerSecond;
    private int blacklists;
    private int totalConnectionsDuringAttack;
    private boolean cancelled;

    public XCordToggleAntibotEvent(boolean toggleState, int connectionsPerSecond, int blacklists, int totalConnectionsDuringAttack)
    {
        this.toggleState = toggleState;
        this.connectionsPerSecond = connectionsPerSecond;
        this.blacklists = blacklists;
        this.totalConnectionsDuringAttack = totalConnectionsDuringAttack;
    }

    public boolean isAntiBotToggledOn()
    {
        return toggleState;
    }

    public void setToggleState(boolean toggleState)
    {
        this.toggleState = toggleState;
    }

    public int getConnectionsPerSecond()
    {
        return connectionsPerSecond;
    }

    public int getBlacklists()
    {
        return blacklists;
    }

    public int getTotalConnectionsDuringAttack()
    {
        return totalConnectionsDuringAttack;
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
