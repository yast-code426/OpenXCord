/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.score.Scoreboard;

public class p
implements y {
    @Override
    public void a(int n2) {
        if (n2 % 10 == 0) {
            for (UserConnection userConnection : BungeeCord.getInstance().getUserConnections()) {
                Scoreboard scoreboard;
                if (userConnection.getPendingConnects().size() > 20) {
                    g.a("[LeakWatch] UserConnection %s getPendingConnects() has an abnormal %d entries", userConnection.getName(), userConnection.getPendingConnects().size());
                }
                if (userConnection.getModList().size() > 500) {
                    g.a("[LeakWatch] UserConnection %s getModList() has an abnormal %d entries", userConnection.getName(), userConnection.getPendingConnects().size());
                }
                if (userConnection.getPotions().size() > 100) {
                    g.a("[LeakWatch] UserConnection %s getPotions() has an abnormal %d entries", userConnection.getName(), userConnection.getPendingConnects().size());
                }
                if (userConnection.getPermissions().size() > 5000) {
                    g.a("[LeakWatch] UserConnection %s getPermissions() has an abnormal %d entries", userConnection.getName(), userConnection.getPendingConnects().size());
                }
                if (userConnection.getSentBossBars().size() > 50) {
                    g.a("[LeakWatch] UserConnection %s getSentBossBars() has an abnormal %d entries", userConnection.getName(), userConnection.getPendingConnects().size());
                }
                if (userConnection.getGroups().size() > 150) {
                    g.a("[LeakWatch] UserConnection %s getGroups() has an abnormal %d entries", userConnection.getName(), userConnection.getPendingConnects().size());
                }
                if (userConnection.getServerSentScoreboard() != null) {
                    scoreboard = userConnection.getServerSentScoreboard();
                    if (scoreboard.getTeams().size() > 1200) {
                        g.a("[LeakWatch] getServerSentScoreboard %s for user %s getTeams() has an abnormal %d entries", scoreboard.getName() == null ? "N/A" : scoreboard.getName(), userConnection.getName(), scoreboard.getTeams().size());
                    }
                    if (scoreboard.getObjectives().size() > 50) {
                        g.a("[LeakWatch] getServerSentScoreboard %s for user %s getObjectives() has an abnormal %d entries", scoreboard.getName() == null ? "N/A" : scoreboard.getName(), userConnection.getName(), scoreboard.getObjectives().size());
                    }
                    if (scoreboard.getScores().size() > 1000) {
                        g.a("[LeakWatch] getServerSentScoreboard %s for user %s getScores() has an abnormal %d entries", scoreboard.getName() == null ? "N/A" : scoreboard.getName(), userConnection.getName(), scoreboard.getScores().size());
                    }
                }
                if (userConnection.getScoreboard() == null) continue;
                scoreboard = userConnection.getScoreboard();
                if (scoreboard.getTeams().size() > 1200) {
                    g.a("[LeakWatch] getScoreboard %s for user %s getTeams() has an abnormal %d entries", scoreboard.getName() == null ? "N/A" : scoreboard.getName(), userConnection.getName(), scoreboard.getTeams().size());
                }
                if (scoreboard.getObjectives().size() > 50) {
                    g.a("[LeakWatch] getScoreboard %s for user %s getObjectives() has an abnormal %d entries", scoreboard.getName() == null ? "N/A" : scoreboard.getName(), userConnection.getName(), scoreboard.getObjectives().size());
                }
                if (scoreboard.getScores().size() <= 1000) continue;
                g.a("[LeakWatch] getScoreboard %s for user %s getScores() has an abnormal %d entries", scoreboard.getName() == null ? "N/A" : scoreboard.getName(), userConnection.getName(), scoreboard.getScores().size());
            }
        }
    }
}

