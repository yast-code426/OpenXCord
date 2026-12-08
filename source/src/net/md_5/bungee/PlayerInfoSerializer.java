/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.UUID;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerInfoSerializer
implements JsonDeserializer<ServerPing.PlayerInfo>,
JsonSerializer<ServerPing.PlayerInfo> {
    private final int protocol;

    public PlayerInfoSerializer() {
        this.protocol = 5;
    }

    public PlayerInfoSerializer(int n2) {
        this.protocol = n2;
    }

    @Override
    public ServerPing.PlayerInfo deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        ServerPing.PlayerInfo playerInfo = new ServerPing.PlayerInfo(jsonObject.get("name").getAsString(), (UUID)null);
        String string = jsonObject.get("id").getAsString();
        if (ProtocolConstants.isBeforeOrEq(this.protocol, 4) || !string.contains("-")) {
            playerInfo.setId(string);
        } else {
            playerInfo.setUniqueId(UUID.fromString(string));
        }
        return playerInfo;
    }

    @Override
    public JsonElement serialize(ServerPing.PlayerInfo playerInfo, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", playerInfo.getName());
        if (ProtocolConstants.isBeforeOrEq(this.protocol, 4)) {
            jsonObject.addProperty("id", playerInfo.getId());
        } else {
            jsonObject.addProperty("id", playerInfo.getUniqueId().toString());
        }
        return jsonObject;
    }
}

