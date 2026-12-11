package me.minebuilders.xcordapi.security;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Level;
import net.md_5.bungee.api.ProxyServer;

/**
 * Configuration for the OpenXCord proxy-side security layer.
 *
 * <p>This implementation intentionally keeps detection policy explicit and local. It does not
 * pretend to perform backend movement/combat anticheat, Mojang payment validation, or GeoIP/ASN
 * classification without a supplied list or plugin adapter.</p>
 */
public class XCordSecurityConfig
{

    public boolean enabled = true;

    public boolean antiBotEnabled = true;
    public int maxJoinsPerIp = 5;
    public int joinWindowSeconds = 10;
    public int blockMinutes = 10;

    public boolean antiVpnEnabled = true;
    public final List<String> vpnBlockCidrs = new ArrayList<>();

    public boolean accountBlacklistEnabled = true;
    public final Set<String> blacklistedNames = new HashSet<>();
    public final Set<String> blacklistedUuids = new HashSet<>();

    public boolean rejectOfflineConnections = false;
    public int maxAccountsPerIp = 2;
    public final Set<String> allowlist = new HashSet<>();

    public boolean floodEnabled = true;
    public int maxMessages = 5;
    public int floodWindowSeconds = 5;

    public void load(File file)
    {
        Properties properties = new Properties();
        if (file.exists())
        {
            try (FileInputStream in = new FileInputStream( file ))
            {
                properties.load( in );
            }
            catch (Exception ex)
            {
                ProxyServer.getInstance().getLogger().log( Level.WARNING, "Could not load OpenXCord security config", ex );
            }
        }

        enabled = getBoolean( properties, "security.enabled", enabled );
        antiBotEnabled = getBoolean( properties, "security.anti-bot.enabled", antiBotEnabled );
        maxJoinsPerIp = getInt( properties, "security.anti-bot.max-joins-per-ip", maxJoinsPerIp );
        joinWindowSeconds = getInt( properties, "security.anti-bot.window-seconds", joinWindowSeconds );
        blockMinutes = getInt( properties, "security.anti-bot.block-minutes", blockMinutes );

        antiVpnEnabled = getBoolean( properties, "security.anti-vpn.enabled", antiVpnEnabled );
        vpnBlockCidrs.clear();
        vpnBlockCidrs.addAll( split( properties.getProperty( "security.anti-vpn.block-cidrs" ) ) );

        accountBlacklistEnabled = getBoolean( properties, "security.account-blacklist.enabled", accountBlacklistEnabled );
        blacklistedNames.clear();
        blacklistedNames.addAll( splitLower( properties.getProperty( "security.account-blacklist.names" ) ) );
        blacklistedUuids.clear();
        blacklistedUuids.addAll( splitLower( properties.getProperty( "security.account-blacklist.uuids" ) ) );

        rejectOfflineConnections = getBoolean( properties, "security.account-blacklist.reject-offline-connections", rejectOfflineConnections );
        maxAccountsPerIp = getInt( properties, "security.account-blacklist.max-accounts-per-ip", maxAccountsPerIp );
        allowlist.clear();
        allowlist.addAll( splitLower( properties.getProperty( "security.allowlist" ) ) );

        floodEnabled = getBoolean( properties, "security.flood.enabled", floodEnabled );
        maxMessages = getInt( properties, "security.flood.max-messages", maxMessages );
        floodWindowSeconds = getInt( properties, "security.flood.window-seconds", floodWindowSeconds );

        if (!file.exists())
        {
            saveDefaults( file );
        }
    }

    private void saveDefaults(File file)
    {
        Properties properties = new Properties();
        properties.setProperty( "security.enabled", "true" );
        properties.setProperty( "security.anti-bot.enabled", "true" );
        properties.setProperty( "security.anti-bot.max-joins-per-ip", String.valueOf( maxJoinsPerIp ) );
        properties.setProperty( "security.anti-bot.window-seconds", String.valueOf( joinWindowSeconds ) );
        properties.setProperty( "security.anti-bot.block-minutes", String.valueOf( blockMinutes ) );
        properties.setProperty( "security.anti-vpn.enabled", "true" );
        properties.setProperty( "security.anti-vpn.block-cidrs", "" );
        properties.setProperty( "security.account-blacklist.enabled", "true" );
        properties.setProperty( "security.account-blacklist.names", "" );
        properties.setProperty( "security.account-blacklist.uuids", "" );
        properties.setProperty( "security.account-blacklist.reject-offline-connections", "false" );
        properties.setProperty( "security.account-blacklist.max-accounts-per-ip", String.valueOf( maxAccountsPerIp ) );
        properties.setProperty( "security.allowlist", "" );
        properties.setProperty( "security.flood.enabled", "true" );
        properties.setProperty( "security.flood.max-messages", String.valueOf( maxMessages ) );
        properties.setProperty( "security.flood.window-seconds", String.valueOf( floodWindowSeconds ) );

        try (FileOutputStream out = new FileOutputStream( file ))
        {
            properties.store( out, "OpenXCord proxy-side security configuration. Reload with /xcord reload." );
        }
        catch (Exception ex)
        {
            ProxyServer.getInstance().getLogger().log( Level.WARNING, "Could not write default OpenXCord security config", ex );
        }
    }

    private static boolean getBoolean(Properties properties, String key, boolean defaultValue)
    {
        return Boolean.parseBoolean( properties.getProperty( key, String.valueOf( defaultValue ) ) );
    }

    private static int getInt(Properties properties, String key, int defaultValue)
    {
        try
        {
            return Math.max( 1, Integer.parseInt( properties.getProperty( key, String.valueOf( defaultValue ) ).trim() ) );
        }
        catch (NumberFormatException ex)
        {
            return defaultValue;
        }
    }

    private static List<String> split(String value)
    {
        if (value == null || value.isEmpty())
        {
            return new ArrayList<>();
        }
        return Arrays.asList( value.split( "," ) );
    }

    private static Set<String> splitLower(String value)
    {
        Set<String> result = new HashSet<>();
        for (String item : split( value ))
        {
            if (!item.trim().isEmpty())
            {
                result.add( item.trim().toLowerCase() );
            }
        }
        return result;
    }
}
