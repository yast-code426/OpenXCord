/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

public class Property {
    private String name;
    private String value;
    private String signature;

    public Property(String string, String string2) {
        this(string, string2, null);
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setValue(String string) {
        this.value = string;
    }

    public void setSignature(String string) {
        this.signature = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Property)) {
            return false;
        }
        Property property = (Property)object;
        if (!property.canEqual(this)) {
            return false;
        }
        String string = this.getName();
        String string2 = property.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getValue();
        String string4 = property.getValue();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getSignature();
        String string6 = property.getSignature();
        return !(string5 == null ? string6 != null : !string5.equals(string6));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Property;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getValue();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getSignature();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        return n3;
    }

    public String toString() {
        return "Property(name=" + this.getName() + ", value=" + this.getValue() + ", signature=" + this.getSignature() + ")";
    }

    public Property(String string, String string2, String string3) {
        this.name = string;
        this.value = string2;
        this.signature = string3;
    }
}

