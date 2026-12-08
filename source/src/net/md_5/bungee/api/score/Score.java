/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.score;

public class Score {
    private final String itemName;
    private final String scoreName;
    private final int value;

    public Score(String string, String string2, int n2) {
        this.itemName = string;
        this.scoreName = string2;
        this.value = n2;
    }

    public String getItemName() {
        return this.itemName;
    }

    public String getScoreName() {
        return this.scoreName;
    }

    public int getValue() {
        return this.value;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Score)) {
            return false;
        }
        Score score = (Score)object;
        if (!score.canEqual(this)) {
            return false;
        }
        if (this.getValue() != score.getValue()) {
            return false;
        }
        String string = this.getItemName();
        String string2 = score.getItemName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getScoreName();
        String string4 = score.getScoreName();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Score;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getValue();
        String string = this.getItemName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getScoreName();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n3;
    }

    public String toString() {
        return "Score(itemName=" + this.getItemName() + ", scoreName=" + this.getScoreName() + ", value=" + this.getValue() + ")";
    }
}

