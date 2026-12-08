/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.chat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.md_5.bungee.api.chat.ScoreComponent;
import net.md_5.bungee.chat.BaseComponentSerializer;

public class ScoreComponentSerializer
extends BaseComponentSerializer
implements JsonDeserializer<ScoreComponent>,
JsonSerializer<ScoreComponent> {
    @Override
    public ScoreComponent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.has("score")) {
            throw new JsonParseException("Could not parse JSON: missing 'score' property");
        }
        JsonObject jsonObject2 = jsonObject.get("score").getAsJsonObject();
        if (!jsonObject2.has("name") || !jsonObject2.has("objective")) {
            throw new JsonParseException("A score component needs at least a name and an objective");
        }
        String string = jsonObject2.get("name").getAsString();
        String string2 = jsonObject2.get("objective").getAsString();
        ScoreComponent scoreComponent = new ScoreComponent(string, string2);
        if (jsonObject2.has("value") && !jsonObject2.get("value").getAsString().isEmpty()) {
            scoreComponent.setValue(jsonObject2.get("value").getAsString());
        }
        this.deserialize(jsonObject, scoreComponent, jsonDeserializationContext);
        return scoreComponent;
    }

    @Override
    public JsonElement serialize(ScoreComponent scoreComponent, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        this.serialize(jsonObject, scoreComponent, jsonSerializationContext);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("name", scoreComponent.getName());
        jsonObject2.addProperty("objective", scoreComponent.getObjective());
        jsonObject2.addProperty("value", scoreComponent.getValue());
        jsonObject.add("score", jsonObject2);
        return jsonObject;
    }
}

