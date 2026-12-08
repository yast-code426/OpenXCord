/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.plugin;

import java.io.File;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class PluginDescription {
    private String name;
    private String main;
    private String version;
    private String author;
    private Set<String> depends = new HashSet<String>();
    private Set<String> softDepends = new HashSet<String>();
    private File file = null;
    private String description = null;
    private List<String> libraries = new LinkedList<String>();

    public String getName() {
        return this.name;
    }

    public String getMain() {
        return this.main;
    }

    public String getVersion() {
        return this.version;
    }

    public String getAuthor() {
        return this.author;
    }

    public Set<String> getDepends() {
        return this.depends;
    }

    public Set<String> getSoftDepends() {
        return this.softDepends;
    }

    public File getFile() {
        return this.file;
    }

    public String getDescription() {
        return this.description;
    }

    public List<String> getLibraries() {
        return this.libraries;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setMain(String string) {
        this.main = string;
    }

    public void setVersion(String string) {
        this.version = string;
    }

    public void setAuthor(String string) {
        this.author = string;
    }

    public void setDepends(Set<String> set) {
        this.depends = set;
    }

    public void setSoftDepends(Set<String> set) {
        this.softDepends = set;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public void setDescription(String string) {
        this.description = string;
    }

    public void setLibraries(List<String> list) {
        this.libraries = list;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PluginDescription)) {
            return false;
        }
        PluginDescription pluginDescription = (PluginDescription)object;
        if (!pluginDescription.canEqual(this)) {
            return false;
        }
        String string = this.getName();
        String string2 = pluginDescription.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getMain();
        String string4 = pluginDescription.getMain();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getVersion();
        String string6 = pluginDescription.getVersion();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getAuthor();
        String string8 = pluginDescription.getAuthor();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        Set<String> set = this.getDepends();
        Set<String> set2 = pluginDescription.getDepends();
        if (set == null ? set2 != null : !((Object)set).equals(set2)) {
            return false;
        }
        Set<String> set3 = this.getSoftDepends();
        Set<String> set4 = pluginDescription.getSoftDepends();
        if (set3 == null ? set4 != null : !((Object)set3).equals(set4)) {
            return false;
        }
        File file = this.getFile();
        File file2 = pluginDescription.getFile();
        if (file == null ? file2 != null : !((Object)file).equals(file2)) {
            return false;
        }
        String string9 = this.getDescription();
        String string10 = pluginDescription.getDescription();
        if (string9 == null ? string10 != null : !string9.equals(string10)) {
            return false;
        }
        List<String> list = this.getLibraries();
        List<String> list2 = pluginDescription.getLibraries();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof PluginDescription;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getMain();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getVersion();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getAuthor();
        n3 = n3 * 59 + (string4 == null ? 43 : string4.hashCode());
        Set<String> set = this.getDepends();
        n3 = n3 * 59 + (set == null ? 43 : ((Object)set).hashCode());
        Set<String> set2 = this.getSoftDepends();
        n3 = n3 * 59 + (set2 == null ? 43 : ((Object)set2).hashCode());
        File file = this.getFile();
        n3 = n3 * 59 + (file == null ? 43 : ((Object)file).hashCode());
        String string5 = this.getDescription();
        n3 = n3 * 59 + (string5 == null ? 43 : string5.hashCode());
        List<String> list = this.getLibraries();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n3;
    }

    public String toString() {
        return "PluginDescription(name=" + this.getName() + ", main=" + this.getMain() + ", version=" + this.getVersion() + ", author=" + this.getAuthor() + ", depends=" + this.getDepends() + ", softDepends=" + this.getSoftDepends() + ", file=" + this.getFile() + ", description=" + this.getDescription() + ", libraries=" + this.getLibraries() + ")";
    }

    public PluginDescription() {
    }

    public PluginDescription(String string, String string2, String string3, String string4, Set<String> set, Set<String> set2, File file, String string5, List<String> list) {
        this.name = string;
        this.main = string2;
        this.version = string3;
        this.author = string4;
        this.depends = set;
        this.softDepends = set2;
        this.file = file;
        this.description = string5;
        this.libraries = list;
    }
}

