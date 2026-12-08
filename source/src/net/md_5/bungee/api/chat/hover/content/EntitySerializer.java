/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat.hover.content;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.UUID;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.hover.content.Entity;

public class EntitySerializer
implements JsonDeserializer<Entity>,
JsonSerializer<Entity> {
    @Override
    public Entity deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        JsonElement jsonElement2 = jsonObject.get("id");
        String string = jsonElement2.isJsonArray() ? EntitySerializer.parseUUID((int[])jsonDeserializationContext.deserialize(jsonElement2, (Type)((Object)int[].class))).toString() : jsonElement2.getAsString();
        return new Entity(jsonObject.has("type") ? jsonObject.get("type").getAsString() : null, string, jsonObject.has("name") ? (BaseComponent)jsonDeserializationContext.deserialize(jsonObject.get("name"), (Type)((Object)BaseComponent.class)) : null);
    }

    @Override
    public JsonElement serialize(Entity entity, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", entity.getType() != null ? entity.getType() : "minecraft:pig");
        jsonObject.addProperty("id", entity.getId());
        if (entity.getName() != null) {
            jsonObject.add("name", jsonSerializationContext.serialize(entity.getName()));
        }
        return jsonObject;
    }

    private static UUID parseUUID(int[] nArray) {
        return new UUID((long)nArray[0] << 32 | (long)nArray[1] & 0xFFFFFFFFL, (long)nArray[2] << 32 | (long)nArray[3] & 0xFFFFFFFFL);
    }
}

