package me.minebuilders.xcordapi.security;

import java.io.File;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Deque;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/**
 * Stateful proxy-side security checks. This layer protects the proxy login, chat/command flood,
 * multi-account-per-IP, IP/name/UUID blacklist, and configured proxy CIDR surface. It does not
 * replace a backend movement/combat anticheat.
 */
public class XCordSecurityManager
{

    private final XCordSecurityConfig config = new XCordSecurityConfig();
    private final File configFile = new File( "openxcord-security.properties" );
    private final Map<String, Deque<Long>> loginAttemptsByIp = new ConcurrentHashMap<>();
    private final Map<String, Long> blockedUntilByIp = new ConcurrentHashMap<>();
    private final Map<String, Map<UUID, String>> accountsByIp = new ConcurrentHashMap<>();
    private final Map<UUID, Deque<Long>> messagesByUuid = new ConcurrentHashMap<>();
    private volatile long lastReloadedAt = System.currentTimeMillis();

    public XCordSecurityManager()
    {
        reload();
    }

    public void reload()
    {
        config.load( configFile );
        lastReloadedAt = System.currentTimeMillis();
    }

    public SecurityRejection checkLogin(PendingConnection connection)
    {
        if (!config.enabled || connection == null)
        {
            return null;
        }

        String ip = ip( connection.getSocketAddress() );
        String name = connection.getName() == null ? null : connection.getName().toLowerCase();
        UUID uuid = connection.getUniqueId();
        String uuidText = uuid == null ? null : uuid.toString().toLowerCase();

        if (isAllowlisted( ip, name, uuidText ))
        {
            return null;
        }

        long now = System.currentTimeMillis();
        Long blockedUntil = blockedUntilByIp.get( ip );
        if (blockedUntil != null && blockedUntil > now)
        {
            return new SecurityRejection( "OpenXCord: temporarily blocked by anti-bot protection." );
        }

        if (config.antiVpnEnabled && matchesAnyVpnCidr( ip ))
        {
            return new SecurityRejection( "OpenXCord: proxy/VPN address is blocked." );
        }

        if (config.accountBlacklistEnabled)
        {
            if (name != null && config.blacklistedNames.contains( name ))
            {
                return new SecurityRejection( "OpenXCord: account is blacklisted." );
            }
            if (uuidText != null && config.blacklistedUuids.contains( uuidText ))
            {
                return new SecurityRejection( "OpenXCord: account is blacklisted." );
            }
            if (config.rejectOfflineConnections && !connection.isOnlineMode())
            {
                return new SecurityRejection( "OpenXCord: offline/cracked-style connections are not allowed on this proxy." );
            }
        }

        if (config.maxAccountsPerIp > 0 && onlineCount( ip ) >= config.maxAccountsPerIp)
        {
            return new SecurityRejection( "OpenXCord: too many accounts are already connected from this IP." );
        }

        if (config.antiBotEnabled)
        {
            Deque<Long> attempts = loginAttemptsByIp.computeIfAbsent( ip == null ? "unknown" : ip, k -> new ConcurrentLinkedDeque<>() );
            prune( attempts, config.joinWindowSeconds * 1000L, now );
            attempts.add( now );

            if (attempts.size() > config.maxJoinsPerIp)
            {
                blockedUntilByIp.put( ip == null ? "unknown" : ip, now + config.blockMinutes * 60_000L );
                return new SecurityRejection( "OpenXCord: login rate limit exceeded; try again later." );
            }
        }

        return null;
    }

    public void recordPostLogin(ProxiedPlayer player)
    {
        if (player == null)
        {
            return;
        }
        String ip = ip( player.getAddress() );
        UUID uuid = player.getUniqueId();
        if (uuid != null && ip != null)
        {
            accountsByIp.computeIfAbsent( ip, k -> new ConcurrentHashMap<>() ).put( uuid, player.getName() );
        }
    }

    public void recordDisconnect(ProxiedPlayer player)
    {
        if (player == null)
        {
            return;
        }
        UUID uuid = player.getUniqueId();
        if (uuid != null)
        {
            messagesByUuid.remove( uuid );
            for (Map<UUID, String> accounts : accountsByIp.values())
            {
                accounts.remove( uuid );
            }
        }
    }

    public boolean shouldCancelChat(ProxiedPlayer player, String message)
    {
        if (!config.enabled || !config.floodEnabled || player == null || message == null)
        {
            return false;
        }

        String ip = ip( player.getAddress() );
        String name = player.getName() == null ? null : player.getName().toLowerCase();
        UUID uuid = player.getUniqueId();
        String uuidText = uuid == null ? null : uuid.toString().toLowerCase();

        if (isAllowlisted( ip, name, uuidText ))
        {
            return false;
        }

        long now = System.currentTimeMillis();
        Deque<Long> messages = messagesByUuid.computeIfAbsent( uuid == null ? UUID.nameUUIDFromBytes( (name == null ? "unknown" : name).getBytes() ) : uuid, k -> new ConcurrentLinkedDeque<>() );
        prune( messages, config.floodWindowSeconds * 1000L, now );
        messages.add( now );
        return messages.size() > config.maxMessages;
    }

    public String status()
    {
        return "OpenXCord security: enabled=" + config.enabled
                + ", antiBot=" + config.antiBotEnabled
                + ", antiVpnCidrs=" + config.vpnBlockCidrs.size()
                + ", maxAccountsPerIp=" + config.maxAccountsPerIp
                + ", floodMaxMessages=" + config.maxMessages
                + ", trackedIps=" + accountsByIp.size()
                + ", blockedIps=" + blockedUntilByIp.size()
                + ", lastReload=" + lastReloadedAt;
    }

    private int onlineCount(String ip)
    {
        if (ip == null)
        {
            return 0;
        }
        int count = 0;
        for (ProxiedPlayer player : ProxyServer.getInstance().getPlayers())
        {
            if (ip.equals( ip( player.getAddress() ) ))
            {
                count++;
            }
        }
        return count;
    }

    private boolean isAllowlisted(String ip, String name, String uuid)
    {
        return (ip != null && config.allowlist.contains( ip ))
                || (name != null && config.allowlist.contains( name ))
                || (uuid != null && config.allowlist.contains( uuid ));
    }

    private boolean matchesAnyVpnCidr(String ip)
    {
        if (ip == null)
        {
            return false;
        }
        for (String cidr : config.vpnBlockCidrs)
        {
            if (matchesCidr( cidr.trim(), ip ))
            {
                return true;
            }
        }
        return false;
    }

    private static boolean matchesCidr(String cidr, String ip)
    {
        if (cidr.isEmpty())
        {
            return false;
        }
        if (!cidr.contains( "/" ))
        {
            return cidr.equals( ip );
        }
        if (!ip.contains( "." ) || !cidr.contains( "." ))
        {
            return false;
        }

        String[] baseAndPrefix = cidr.split( "/", 2 );
        String[] base = baseAndPrefix[0].split( "\\." );
        String[] address = ip.split( "\\." );
        if (base.length != 4 || address.length != 4)
        {
            return false;
        }

        int prefix;
        try
        {
            prefix = Integer.parseInt( baseAndPrefix[1] );
        }
        catch (NumberFormatException ex)
        {
            return false;
        }
        if (prefix < 0 || prefix > 32)
        {
            return false;
        }

        int mask = prefix == 0 ? 0 : -1 << (32 - prefix);
        return (pack( base ) & mask) == (pack( address ) & mask);
    }

    private static int pack(String[] octets)
    {
        int value = 0;
        for (String octet : octets)
        {
            int parsed = Integer.parseInt( octet );
            value = (value << 8) | (parsed & 0xFF);
        }
        return value;
    }

    private static void prune(Deque<Long> timestamps, long windowMillis, long now)
    {
        Long oldest;
        while ((oldest = timestamps.peekFirst()) != null && oldest < now - windowMillis)
        {
            timestamps.pollFirst();
        }
    }

    private static String ip(SocketAddress address)
    {
        if (address instanceof InetSocketAddress)
        {
            return ((InetSocketAddress) address).getAddress().getHostAddress();
        }
        return null;
    }

    /**
     * Login rejection result.
     */
    public static final class SecurityRejection
    {

        private final String reason;

        public SecurityRejection(String reason)
        {
            this.reason = reason;
        }

        public String getReason()
        {
            return reason;
        }
    }
}
