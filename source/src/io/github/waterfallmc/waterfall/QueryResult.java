/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package io.github.waterfallmc.waterfall;

import java.util.List;
import lombok.NonNull;

public class QueryResult {
    @NonNull
    private String motd;
    @NonNull
    private String gameType;
    @NonNull
    private String worldName;
    private int onlinePlayers;
    private int maxPlayers;
    private int port;
    @NonNull
    private String address;
    @NonNull
    private String gameId;
    @NonNull
    private final List<String> players;
    @NonNull
    private String version;

    @NonNull
    public String getMotd() {
        return this.motd;
    }

    @NonNull
    public String getGameType() {
        return this.gameType;
    }

    @NonNull
    public String getWorldName() {
        return this.worldName;
    }

    public int getOnlinePlayers() {
        return this.onlinePlayers;
    }

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public int getPort() {
        return this.port;
    }

    @NonNull
    public String getAddress() {
        return this.address;
    }

    @NonNull
    public String getGameId() {
        return this.gameId;
    }

    @NonNull
    public List<String> getPlayers() {
        return this.players;
    }

    @NonNull
    public String getVersion() {
        return this.version;
    }

    public void setMotd(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("motd is marked non-null but is null");
        }
        this.motd = string;
    }

    public void setGameType(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("gameType is marked non-null but is null");
        }
        this.gameType = string;
    }

    public void setWorldName(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("worldName is marked non-null but is null");
        }
        this.worldName = string;
    }

    public void setOnlinePlayers(int n2) {
        this.onlinePlayers = n2;
    }

    public void setMaxPlayers(int n2) {
        this.maxPlayers = n2;
    }

    public void setPort(int n2) {
        this.port = n2;
    }

    public void setAddress(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("address is marked non-null but is null");
        }
        this.address = string;
    }

    public void setGameId(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("gameId is marked non-null but is null");
        }
        this.gameId = string;
    }

    public void setVersion(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("version is marked non-null but is null");
        }
        this.version = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof QueryResult)) {
            return false;
        }
        QueryResult queryResult = (QueryResult)object;
        if (!queryResult.canEqual(this)) {
            return false;
        }
        if (this.getOnlinePlayers() != queryResult.getOnlinePlayers()) {
            return false;
        }
        if (this.getMaxPlayers() != queryResult.getMaxPlayers()) {
            return false;
        }
        if (this.getPort() != queryResult.getPort()) {
            return false;
        }
        String string = this.getMotd();
        String string2 = queryResult.getMotd();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getGameType();
        String string4 = queryResult.getGameType();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getWorldName();
        String string6 = queryResult.getWorldName();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        String string7 = this.getAddress();
        String string8 = queryResult.getAddress();
        if (string7 == null ? string8 != null : !string7.equals(string8)) {
            return false;
        }
        String string9 = this.getGameId();
        String string10 = queryResult.getGameId();
        if (string9 == null ? string10 != null : !string9.equals(string10)) {
            return false;
        }
        List<String> list = this.getPlayers();
        List<String> list2 = queryResult.getPlayers();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        String string11 = this.getVersion();
        String string12 = queryResult.getVersion();
        return !(string11 == null ? string12 != null : !string11.equals(string12));
    }

    protected boolean canEqual(Object object) {
        return object instanceof QueryResult;
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getOnlinePlayers();
        n3 = n3 * 59 + this.getMaxPlayers();
        n3 = n3 * 59 + this.getPort();
        String string = this.getMotd();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getGameType();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getWorldName();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        String string4 = this.getAddress();
        n3 = n3 * 59 + (string4 == null ? 43 : string4.hashCode());
        String string5 = this.getGameId();
        n3 = n3 * 59 + (string5 == null ? 43 : string5.hashCode());
        List<String> list = this.getPlayers();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        String string6 = this.getVersion();
        n3 = n3 * 59 + (string6 == null ? 43 : string6.hashCode());
        return n3;
    }

    public String toString() {
        return "QueryResult(motd=" + this.getMotd() + ", gameType=" + this.getGameType() + ", worldName=" + this.getWorldName() + ", onlinePlayers=" + this.getOnlinePlayers() + ", maxPlayers=" + this.getMaxPlayers() + ", port=" + this.getPort() + ", address=" + this.getAddress() + ", gameId=" + this.getGameId() + ", players=" + this.getPlayers() + ", version=" + this.getVersion() + ")";
    }

    public QueryResult(@NonNull String string, @NonNull String string2, @NonNull String string3, int n2, int n3, int n4, @NonNull String string4, @NonNull String string5, @NonNull List<String> list, @NonNull String string6) {
        if (string == null) {
            throw new NullPointerException("motd is marked non-null but is null");
        }
        if (string2 == null) {
            throw new NullPointerException("gameType is marked non-null but is null");
        }
        if (string3 == null) {
            throw new NullPointerException("worldName is marked non-null but is null");
        }
        if (string4 == null) {
            throw new NullPointerException("address is marked non-null but is null");
        }
        if (string5 == null) {
            throw new NullPointerException("gameId is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("players is marked non-null but is null");
        }
        if (string6 == null) {
            throw new NullPointerException("version is marked non-null but is null");
        }
        this.motd = string;
        this.gameType = string2;
        this.worldName = string3;
        this.onlinePlayers = n2;
        this.maxPlayers = n3;
        this.port = n4;
        this.address = string4;
        this.gameId = string5;
        this.players = list;
        this.version = string6;
    }
}

