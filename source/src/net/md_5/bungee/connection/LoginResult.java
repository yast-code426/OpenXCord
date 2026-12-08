/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.connection;

import java.util.Arrays;
import net.md_5.bungee.protocol.Property;

public class LoginResult {
    private String id;
    private String name;
    private Property[] properties;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Property[] getProperties() {
        return this.properties;
    }

    public void setId(String string) {
        this.id = string;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setProperties(Property[] propertyArray) {
        this.properties = propertyArray;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult)object;
        if (!loginResult.canEqual(this)) {
            return false;
        }
        String string = this.getId();
        String string2 = loginResult.getId();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getName();
        String string4 = loginResult.getName();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        return Arrays.deepEquals(this.getProperties(), loginResult.getProperties());
    }

    protected boolean canEqual(Object object) {
        return object instanceof LoginResult;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getId();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getName();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        n3 = n3 * 59 + Arrays.deepHashCode(this.getProperties());
        return n3;
    }

    public String toString() {
        return "LoginResult(id=" + this.getId() + ", name=" + this.getName() + ", properties=" + Arrays.deepToString(this.getProperties()) + ")";
    }

    public LoginResult(String string, String string2, Property[] propertyArray) {
        this.id = string;
        this.name = string2;
        this.properties = propertyArray;
    }
}

