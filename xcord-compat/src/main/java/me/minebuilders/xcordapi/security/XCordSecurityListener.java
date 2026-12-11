package me.minebuilders.xcordapi.security;

import me.minebuilders.xcordapi.XCordAPI;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.event.PostLoginEvent;
import net.md_5.bungee.api.event.PreLoginEvent;
import net.md_5.bungee.api.plugin.Listener;

/**
 * Bridges proxy login, disconnect, and chat events to the OpenXCord security manager.
 */
public class XCordSecurityListener implements Listener
{

    private final XCordSecurityManager manager;

    public XCordSecurityListener()
    {
        this( XCordAPI.getSecurityManager() );
    }

    public XCordSecurityListener(XCordSecurityManager manager)
    {
        this.manager = manager;
    }

    @EventHandler
    public void onPreLogin(PreLoginEvent event)
    {
        XCordSecurityManager.SecurityRejection rejection = manager.checkLogin( event.getConnection() );
        if (rejection != null)
        {
            event.setCancelled( true );
            event.setCancelReason( rejection.getReason() );
        }
    }

    @EventHandler
    public void onPostLogin(PostLoginEvent event)
    {
        manager.recordPostLogin( event.getPlayer() );
    }

    @EventHandler
    public void onDisconnect(PlayerDisconnectEvent event)
    {
        manager.recordDisconnect( event.getPlayer() );
    }

    @EventHandler
    public void onChat(ChatEvent event)
    {
        if (event.getSender() instanceof ProxiedPlayer && manager.shouldCancelChat( (ProxiedPlayer) event.getSender(), event.getMessage() ))
        {
            event.setCancelled( true );
        }
    }
}
