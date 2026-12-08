/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.module;

public class ModuleVersion {
    private final String build;
    private final String git;

    public static ModuleVersion parse(String string) {
        int n2 = string.lastIndexOf(58);
        int n3 = string.lastIndexOf(58, n2 - 1);
        if (n2 == -1 || n3 == -1) {
            return null;
        }
        String string2 = string.substring(n2 + 1, string.length());
        String string3 = string.substring(n3 + 1, n2).replaceAll("\"", "");
        if ("unknown".equals(string2) || "unknown".equals(string3)) {
            return null;
        }
        return new ModuleVersion(string2, string3);
    }

    public String getBuild() {
        return this.build;
    }

    public String getGit() {
        return this.git;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ModuleVersion)) {
            return false;
        }
        ModuleVersion moduleVersion = (ModuleVersion)object;
        if (!moduleVersion.canEqual(this)) {
            return false;
        }
        String string = this.getBuild();
        String string2 = moduleVersion.getBuild();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getGit();
        String string4 = moduleVersion.getGit();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof ModuleVersion;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getBuild();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getGit();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n3;
    }

    public String toString() {
        return "ModuleVersion(build=" + this.getBuild() + ", git=" + this.getGit() + ")";
    }

    private ModuleVersion(String string, String string2) {
        this.build = string;
        this.git = string2;
    }
}

