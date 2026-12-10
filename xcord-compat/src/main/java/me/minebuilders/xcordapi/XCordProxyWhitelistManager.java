package me.minebuilders.xcordapi;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Clean-room replacement for the legacy anti-proxy whitelist manager.
 * IPv4 integer packing and Trove collections were replaced with plain string sets
 * because the legacy obfuscated network-detection backend is not portable to 26.4.
 */
public class XCordProxyWhitelistManager
{

    private final Set<String> whitelistedUsernames = ConcurrentHashMap.newKeySet();
    private final Set<String> whitelistedIps = ConcurrentHashMap.newKeySet();

    public void whitelistEntry(String entry)
    {
        if (entry == null || entry.isEmpty())
        {
            return;
        }
        if (looksLikeIp(entry))
        {
            whitelistedIps.add(entry);
        }
        else
        {
            whitelistedUsernames.add(entry);
        }
    }

    public boolean removeWhitelistedEntry(String entry)
    {
        if (entry == null)
        {
            return false;
        }
        return looksLikeIp(entry) ? whitelistedIps.remove(entry) : whitelistedUsernames.remove(entry);
    }

    public boolean isEntryWhitelisted(String entry)
    {
        if (entry == null)
        {
            return false;
        }
        return looksLikeIp(entry) ? whitelistedIps.contains(entry) : whitelistedUsernames.contains(entry);
    }

    public Set<String> getWhitelistedUsernames()
    {
        return whitelistedUsernames;
    }

    public Set<String> getWhitelistedIps()
    {
        return whitelistedIps;
    }

    private static boolean looksLikeIp(String value)
    {
        return value.matches("\\d{1,3}(\\.\\d{1,3}){3}") || value.contains(":");
    }
}
