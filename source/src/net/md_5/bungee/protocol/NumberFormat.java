/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

public class NumberFormat {
    private final Type type;
    private final Object value;

    public NumberFormat(Type type, Object object) {
        this.type = type;
        this.value = object;
    }

    public Type getType() {
        return this.type;
    }

    public Object getValue() {
        return this.value;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof NumberFormat)) {
            return false;
        }
        NumberFormat numberFormat = (NumberFormat)object;
        if (!numberFormat.canEqual(this)) {
            return false;
        }
        Type type = this.getType();
        Type type2 = numberFormat.getType();
        if (type == null ? type2 != null : !((Object)((Object)type)).equals((Object)type2)) {
            return false;
        }
        Object object2 = this.getValue();
        Object object3 = numberFormat.getValue();
        return !(object2 == null ? object3 != null : !object2.equals(object3));
    }

    protected boolean canEqual(Object object) {
        return object instanceof NumberFormat;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        Type type = this.getType();
        n3 = n3 * 59 + (type == null ? 43 : ((Object)((Object)type)).hashCode());
        Object object = this.getValue();
        n3 = n3 * 59 + (object == null ? 43 : object.hashCode());
        return n3;
    }

    public String toString() {
        return "NumberFormat(type=" + (Object)((Object)this.getType()) + ", value=" + this.getValue() + ")";
    }

    public static enum Type {
        BLANK,
        STYLED,
        FIXED;

    }
}

