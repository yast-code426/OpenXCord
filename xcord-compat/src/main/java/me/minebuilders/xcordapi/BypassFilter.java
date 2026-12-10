package me.minebuilders.xcordapi;

import net.md_5.bungee.api.connection.ProxiedPlayer;

/**
 * Filter used to exempt a player from XCord-managed protections.
 */
public interface BypassFilter
{

    boolean canBypass(ProxiedPlayer player);
}
