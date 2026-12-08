/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.score;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.md_5.bungee.api.score.Objective;
import net.md_5.bungee.api.score.Position;
import net.md_5.bungee.api.score.Score;
import net.md_5.bungee.api.score.Team;

public class Scoreboard {
    private String name;
    private Position position;
    private final Map<String, Objective> objectives = new HashMap<String, Objective>();
    private final Map<String, Score> scores = new HashMap<String, Score>();
    private final Map<String, Team> teams = new HashMap<String, Team>();

    public Collection<Objective> getObjectives() {
        return Collections.unmodifiableCollection(this.objectives.values());
    }

    public Collection<Score> getScores() {
        return Collections.unmodifiableCollection(this.scores.values());
    }

    public Collection<Team> getTeams() {
        return Collections.unmodifiableCollection(this.teams.values());
    }

    public void addObjective(Objective objective) {
        Preconditions.checkNotNull(objective, "objective");
        this.objectives.put(objective.getName(), objective);
    }

    public void addScore(Score score) {
        Preconditions.checkNotNull(score, "score");
        this.scores.put(score.getItemName(), score);
    }

    public Score getScore(String string) {
        return this.scores.get(string);
    }

    public void addTeam(Team team) {
        Preconditions.checkNotNull(team, "team");
        this.teams.put(team.getName(), team);
    }

    public boolean addTeamNoErr(Team team) {
        Preconditions.checkNotNull(team, "team");
        return this.teams.put(team.getName(), team) != null;
    }

    public Team getTeam(String string) {
        return this.teams.get(string);
    }

    public Objective getObjective(String string) {
        return this.objectives.get(string);
    }

    public void removeObjective(String string) {
        this.objectives.remove(string);
    }

    public void removeScore(String string) {
        this.scores.remove(string);
    }

    public void removeTeam(String string) {
        this.teams.remove(string);
    }

    public void clear() {
        this.name = null;
        this.position = null;
        this.objectives.clear();
        this.scores.clear();
        this.teams.clear();
    }

    public String getName() {
        return this.name;
    }

    public Position getPosition() {
        return this.position;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Scoreboard)) {
            return false;
        }
        Scoreboard scoreboard = (Scoreboard)object;
        if (!scoreboard.canEqual(this)) {
            return false;
        }
        String string = this.getName();
        String string2 = scoreboard.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        Position position = this.getPosition();
        Position position2 = scoreboard.getPosition();
        if (position == null ? position2 != null : !((Object)((Object)position)).equals((Object)position2)) {
            return false;
        }
        Collection<Objective> collection = this.getObjectives();
        Collection<Objective> collection2 = scoreboard.getObjectives();
        if (collection == null ? collection2 != null : !((Object)collection).equals(collection2)) {
            return false;
        }
        Collection<Score> collection3 = this.getScores();
        Collection<Score> collection4 = scoreboard.getScores();
        if (collection3 == null ? collection4 != null : !((Object)collection3).equals(collection4)) {
            return false;
        }
        Collection<Team> collection5 = this.getTeams();
        Collection<Team> collection6 = scoreboard.getTeams();
        return !(collection5 == null ? collection6 != null : !((Object)collection5).equals(collection6));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Scoreboard;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        Position position = this.getPosition();
        n3 = n3 * 59 + (position == null ? 43 : ((Object)((Object)position)).hashCode());
        Collection<Objective> collection = this.getObjectives();
        n3 = n3 * 59 + (collection == null ? 43 : ((Object)collection).hashCode());
        Collection<Score> collection2 = this.getScores();
        n3 = n3 * 59 + (collection2 == null ? 43 : ((Object)collection2).hashCode());
        Collection<Team> collection3 = this.getTeams();
        n3 = n3 * 59 + (collection3 == null ? 43 : ((Object)collection3).hashCode());
        return n3;
    }

    public String toString() {
        return "Scoreboard(name=" + this.getName() + ", position=" + (Object)((Object)this.getPosition()) + ", objectives=" + this.getObjectives() + ", scores=" + this.getScores() + ", teams=" + this.getTeams() + ")";
    }
}

