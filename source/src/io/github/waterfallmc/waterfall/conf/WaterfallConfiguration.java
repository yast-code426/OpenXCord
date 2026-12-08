/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.conf;

import java.io.File;
import net.md_5.bungee.conf.Configuration;
import net.md_5.bungee.conf.YamlConfig;
import net.md_5.bungee.protocol.ProtocolConstants;

public class WaterfallConfiguration
extends Configuration {
    private boolean logInitialHandlerConnections = true;
    private String gameVersion;
    private boolean useNettyDnsResolver = true;
    private int tabThrottle = 1000;
    private boolean disableModernTabLimiter = true;
    private boolean disableEntityMetadataRewrite = false;
    private boolean disableTabListRewrite = false;

    @Override
    public void load() {
        super.load();
        YamlConfig yamlConfig = new YamlConfig(new File("waterfall.yml"));
        yamlConfig.load(false);
        this.logInitialHandlerConnections = yamlConfig.getBoolean("log_initial_handler_connections", this.logInitialHandlerConnections);
        this.gameVersion = yamlConfig.getString("game_version", "").isEmpty() ? ProtocolConstants.SUPPORTED_VERSIONS.get(0) + " - " + ProtocolConstants.SUPPORTED_VERSIONS.get(ProtocolConstants.SUPPORTED_VERSIONS.size() - 1) : yamlConfig.getString("game_version", "");
        this.useNettyDnsResolver = yamlConfig.getBoolean("use_netty_dns_resolver", this.useNettyDnsResolver);
        this.tabThrottle = yamlConfig.getInt("throttling.tab_complete", this.tabThrottle);
        this.disableModernTabLimiter = yamlConfig.getBoolean("disable_modern_tab_limiter", this.disableModernTabLimiter);
        this.disableEntityMetadataRewrite = yamlConfig.getBoolean("disable_entity_metadata_rewrite", this.disableEntityMetadataRewrite);
        this.disableTabListRewrite = yamlConfig.getBoolean("disable_tab_list_rewrite", this.disableTabListRewrite);
    }

    @Override
    public boolean isLogInitialHandlerConnections() {
        return this.logInitialHandlerConnections;
    }

    @Override
    public String getGameVersion() {
        return this.gameVersion;
    }

    @Override
    public boolean isUseNettyDnsResolver() {
        return this.useNettyDnsResolver;
    }

    @Override
    public int getTabThrottle() {
        return this.tabThrottle;
    }

    @Override
    public boolean isDisableModernTabLimiter() {
        return this.disableModernTabLimiter;
    }

    @Override
    public boolean isDisableEntityMetadataRewrite() {
        return this.disableEntityMetadataRewrite || g.a().F();
    }

    @Override
    public boolean isDisableTabListRewrite() {
        return this.disableTabListRewrite;
    }
}

