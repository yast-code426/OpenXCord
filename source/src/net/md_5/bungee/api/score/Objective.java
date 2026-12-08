/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.score;

public class Objective {
    private final String name;
    private String value;
    private String type;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public String getType() {
        return this.type;
    }

    public void setValue(String string) {
        this.value = string;
    }

    public void setType(String string) {
        this.type = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Objective)) {
            return false;
        }
        Objective objective = (Objective)object;
        if (!objective.canEqual(this)) {
            return false;
        }
        String string = this.getName();
        String string2 = objective.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getValue();
        String string4 = objective.getValue();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getType();
        String string6 = objective.getType();
        return !(string5 == null ? string6 != null : !string5.equals(string6));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Objective;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getValue();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getType();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        return n3;
    }

    public String toString() {
        return "Objective(name=" + this.getName() + ", value=" + this.getValue() + ", type=" + this.getType() + ")";
    }

    public Objective(String string, String string2, String string3) {
        this.name = string;
        this.value = string2;
        this.type = string3;
    }
}

