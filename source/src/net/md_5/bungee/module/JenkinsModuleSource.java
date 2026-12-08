/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.module;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.module.ModuleSource;
import net.md_5.bungee.module.ModuleSpec;
import net.md_5.bungee.module.ModuleVersion;

public class JenkinsModuleSource
implements ModuleSource {
    @Override
    public void retrieve(ModuleSpec moduleSpec, ModuleVersion moduleVersion) {
        System.out.println("Attempting to Jenkins download module " + moduleSpec.getName() + " v" + moduleVersion.getBuild());
        try {
            String string = String.format("https://api.papermc.io/v2/projects/%1$s/versions/%2$s/builds/%3$s/downloads/%4$s-%2$s-%3$s.jar", "waterfall", ProxyServer.getInstance().getVersion().split(":")[2].split("-")[0], moduleVersion.getBuild(), moduleSpec.getName());
            URL uRL = new URL(string);
            URLConnection uRLConnection = uRL.openConnection();
            uRLConnection.setConnectTimeout(15000);
            uRLConnection.setReadTimeout(15000);
            uRLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/47.0.2526.106 Safari/537.36");
            Files.copy(uRLConnection.getInputStream(), moduleSpec.getFile().toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Download complete");
        }
        catch (IOException iOException) {
            System.out.println("Failed to download: " + Util.exception(iOException));
        }
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof JenkinsModuleSource)) {
            return false;
        }
        JenkinsModuleSource jenkinsModuleSource = (JenkinsModuleSource)object;
        return jenkinsModuleSource.canEqual(this);
    }

    protected boolean canEqual(Object object) {
        return object instanceof JenkinsModuleSource;
    }

    public int hashCode() {
        boolean bl = true;
        return 1;
    }

    public String toString() {
        return "JenkinsModuleSource()";
    }
}

