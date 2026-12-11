package me.minebuilders.xcordapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.minebuilders.xcordapi.security.XCordSecurityManager;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/**
 * Compatibility facade for plugins written against the legacy XCord API.
 */
public final class XCordAPI
{

    private static final List<BypassFilter> BYPASS_FILTERS = Collections.synchronizedList(new ArrayList<>());
    private static final List<Adapter<List<String>>> BLACKLIST_ADAPTERS = Collections.synchronizedList(new ArrayList<>());
    private static final XCordWhitelistManager WHITELIST_MANAGER = new XCordWhitelistManager();
    private static final XCordProxyWhitelistManager PROXY_WHITELIST_MANAGER = new XCordProxyWhitelistManager();
    private static final XCordSecurityManager SECURITY_MANAGER = new XCordSecurityManager();
    private static volatile boolean antiBotEnabled = true;

    private XCordAPI()
    {
    }

    public static void addBypassFilter(BypassFilter bypassFilter)
    {
        if (bypassFilter != null)
        {
            BYPASS_FILTERS.add(bypassFilter);
        }
    }

    public static void registerBlacklistAdapter(Adapter<List<String>> adapter)
    {
        if (adapter != null)
        {
            BLACKLIST_ADAPTERS.add(adapter);
        }
    }

    public static boolean canBypass(ProxiedPlayer player)
    {
        synchronized (BYPASS_FILTERS)
        {
            for (BypassFilter filter : BYPASS_FILTERS)
            {
                if (filter.canBypass(player))
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static void addBlacklist(String ip)
    {
        WHITELIST_MANAGER.addBlacklist(ip);
        List<String> ips = Collections.singletonList(ip);
        synchronized (BLACKLIST_ADAPTERS)
        {
            for (Adapter<List<String>> adapter : BLACKLIST_ADAPTERS)
            {
                adapter.adapt(ips);
            }
        }
    }

    public static XCordWhitelistManager getWhitelistManager()
    {
        return WHITELIST_MANAGER;
    }

    public static XCordProxyWhitelistManager getProxyWhitelistManager()
    {
        return PROXY_WHITELIST_MANAGER;
    }

    public static XCordSecurityManager getSecurityManager()
    {
        return SECURITY_MANAGER;
    }

    public static boolean isAntiBotEnabled()
    {
        return antiBotEnabled;
    }

    public static void setAntiBotEnabled(boolean antiBotEnabled)
    {
        XCordAPI.antiBotEnabled = antiBotEnabled;
    }
}
