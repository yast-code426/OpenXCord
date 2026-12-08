/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.module;

import java.io.File;
import net.md_5.bungee.module.ModuleSource;

public class ModuleSpec {
    private final String name;
    private final File file;
    private final ModuleSource provider;

    public ModuleSpec(String string, File file, ModuleSource moduleSource) {
        this.name = string;
        this.file = file;
        this.provider = moduleSource;
    }

    public String getName() {
        return this.name;
    }

    public File getFile() {
        return this.file;
    }

    public ModuleSource getProvider() {
        return this.provider;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ModuleSpec)) {
            return false;
        }
        ModuleSpec moduleSpec = (ModuleSpec)object;
        if (!moduleSpec.canEqual(this)) {
            return false;
        }
        String string = this.getName();
        String string2 = moduleSpec.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        File file = this.getFile();
        File file2 = moduleSpec.getFile();
        if (file == null ? file2 != null : !((Object)file).equals(file2)) {
            return false;
        }
        ModuleSource moduleSource = this.getProvider();
        ModuleSource moduleSource2 = moduleSpec.getProvider();
        return !(moduleSource == null ? moduleSource2 != null : !moduleSource.equals(moduleSource2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ModuleSpec;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        File file = this.getFile();
        n3 = n3 * 59 + (file == null ? 43 : ((Object)file).hashCode());
        ModuleSource moduleSource = this.getProvider();
        n3 = n3 * 59 + (moduleSource == null ? 43 : moduleSource.hashCode());
        return n3;
    }

    public String toString() {
        return "ModuleSpec(name=" + this.getName() + ", file=" + this.getFile() + ", provider=" + this.getProvider() + ")";
    }
}

