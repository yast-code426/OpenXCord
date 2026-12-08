/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

public class Location {
    private final String dimension;
    private final long pos;

    public Location(String string, long l2) {
        this.dimension = string;
        this.pos = l2;
    }

    public String getDimension() {
        return this.dimension;
    }

    public long getPos() {
        return this.pos;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Location)) {
            return false;
        }
        Location location = (Location)object;
        if (!location.canEqual(this)) {
            return false;
        }
        if (this.getPos() != location.getPos()) {
            return false;
        }
        String string = this.getDimension();
        String string2 = location.getDimension();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Location;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        long l2 = this.getPos();
        n3 = n3 * 59 + (int)(l2 >>> 32 ^ l2);
        String string = this.getDimension();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }

    public String toString() {
        return "Location(dimension=" + this.getDimension() + ", pos=" + this.getPos() + ")";
    }
}

