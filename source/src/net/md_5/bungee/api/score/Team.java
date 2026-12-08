/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee.api.score;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import lombok.NonNull;

public class Team {
    @NonNull
    private final String name;
    private String displayName;
    private String prefix;
    private String suffix;
    private byte friendlyFire;
    private String nameTagVisibility;
    private String collisionRule;
    private int color;
    private Set<String> players = new HashSet<String>();

    public Collection<String> getPlayers() {
        return Collections.unmodifiableSet(this.players);
    }

    public void addPlayer(String string) {
        this.players.add(string);
    }

    public void removePlayer(String string) {
        this.players.remove(string);
    }

    public Team(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        this.name = string;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public byte getFriendlyFire() {
        return this.friendlyFire;
    }

    public String getNameTagVisibility() {
        return this.nameTagVisibility;
    }

    public String getCollisionRule() {
        return this.collisionRule;
    }

    public int getColor() {
        return this.color;
    }

    public void setDisplayName(String string) {
        this.displayName = string;
    }

    public void setPrefix(String string) {
        this.prefix = string;
    }

    public void setSuffix(String string) {
        this.suffix = string;
    }

    public void setFriendlyFire(byte by) {
        this.friendlyFire = by;
    }

    public void setNameTagVisibility(String string) {
        this.nameTagVisibility = string;
    }

    public void setCollisionRule(String string) {
        this.collisionRule = string;
    }

    public void setColor(int n2) {
        this.color = n2;
    }

    public void setPlayers(Set<String> set) {
        this.players = set;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Team)) {
            return false;
        }
        Team team = (Team)object;
        if (!team.canEqual(this)) {
            return false;
        }
        if (this.getFriendlyFire() != team.getFriendlyFire()) {
            return false;
        }
        if (this.getColor() != team.getColor()) {
            return false;
        }
        String string = this.getName();
        String string2 = team.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getDisplayName();
        String string4 = team.getDisplayName();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getPrefix();
        String string6 = team.getPrefix();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getSuffix();
        String string8 = team.getSuffix();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        String string9 = this.getNameTagVisibility();
        String string10 = team.getNameTagVisibility();
        if (string9 == null ? string10 != null : !string9.equals(string10)) {
            return false;
        }
        String string11 = this.getCollisionRule();
        String string12 = team.getCollisionRule();
        if (string11 == null ? string12 != null : !string11.equals(string12)) {
            return false;
        }
        Collection<String> collection = this.getPlayers();
        Collection<String> collection2 = team.getPlayers();
        return !(collection == null ? collection2 != null : !((Object)collection).equals(collection2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Team;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getFriendlyFire();
        n3 = n3 * 59 + this.getColor();
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getDisplayName();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getPrefix();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getSuffix();
        n3 = n3 * 59 + (string4 == null ? 43 : string4.hashCode());
        String string5 = this.getNameTagVisibility();
        n3 = n3 * 59 + (string5 == null ? 43 : string5.hashCode());
        String string6 = this.getCollisionRule();
        n3 = n3 * 59 + (string6 == null ? 43 : string6.hashCode());
        Collection<String> collection = this.getPlayers();
        n3 = n3 * 59 + (collection == null ? 43 : ((Object)collection).hashCode());
        return n3;
    }

    public String toString() {
        return "Team(name=" + this.getName() + ", displayName=" + this.getDisplayName() + ", prefix=" + this.getPrefix() + ", suffix=" + this.getSuffix() + ", friendlyFire=" + this.getFriendlyFire() + ", nameTagVisibility=" + this.getNameTagVisibility() + ", collisionRule=" + this.getCollisionRule() + ", color=" + this.getColor() + ", players=" + this.getPlayers() + ")";
    }
}

