package me.minebuilders.xcordapi;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * In-memory whitelist/blacklist state retained from the legacy XCord API.
 * This compatibility layer does not execute the legacy native database backend.
 */
public class XCordWhitelistManager
{

    private final Map<String, WhitelistEntry> whitelistedPlayers = new ConcurrentHashMap<>();
    private final Set<String> whitelistedIps = new CopyOnWriteArraySet<>();
    private final Set<String> blacklistedIps = new CopyOnWriteArraySet<>();

    public void addWhitelist(String player, String ip, long expiresAt)
    {
        if (player != null && !player.isEmpty())
        {
            whitelistedPlayers.put(player.toLowerCase(), new WhitelistEntry(player, ip, expiresAt));
        }
        if (ip != null && !ip.isEmpty())
        {
            whitelistedIps.add(ip);
        }
    }

    public boolean isWhitelisted(String player, String ip)
    {
        long now = System.currentTimeMillis();
        if (player != null)
        {
            WhitelistEntry entry = whitelistedPlayers.get(player.toLowerCase());
            if (entry != null && (entry.expiresAt <= 0 || entry.expiresAt >= now))
            {
                return true;
            }
            if (entry != null)
            {
                whitelistedPlayers.remove(player.toLowerCase());
            }
        }
        return ip != null && whitelistedIps.contains(ip);
    }

    public void addBlacklist(String ip)
    {
        if (ip != null && !ip.isEmpty())
        {
            blacklistedIps.add(ip);
        }
    }

    public boolean isBlacklisted(String ip)
    {
        return ip != null && blacklistedIps.contains(ip);
    }

    public void clearWhitelist()
    {
        whitelistedPlayers.clear();
        whitelistedIps.clear();
    }

    public void clearBlacklist()
    {
        blacklistedIps.clear();
    }

    public Set<String> getBlacklistedIps()
    {
        return blacklistedIps;
    }

    public Set<String> getWhitelistedIps()
    {
        return whitelistedIps;
    }

    public Map<String, WhitelistEntry> getWhitelistedPlayers()
    {
        return whitelistedPlayers;
    }

    /**
     * Immutable whitelist record.
     */
    public static final class WhitelistEntry
    {

        private final String player;
        private final String ip;
        private final long expiresAt;

        public WhitelistEntry(String player, String ip, long expiresAt)
        {
            this.player = player;
            this.ip = ip;
            this.expiresAt = expiresAt;
        }

        public String getPlayer()
        {
            return player;
        }

        public String getIp()
        {
            return ip;
        }

        public long getExpiresAt()
        {
            return expiresAt;
        }
    }
}
