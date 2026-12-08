/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat.hover.content;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.md_5.bungee.api.chat.ItemTag;
import net.md_5.bungee.api.chat.hover.content.Item;

public class ItemSerializer
implements JsonDeserializer<Item>,
JsonSerializer<Item> {
    @Override
    public Item deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        int n2 = -1;
        if (jsonObject.has("Count")) {
            JsonPrimitive jsonPrimitive = jsonObject.get("Count").getAsJsonPrimitive();
            if (jsonPrimitive.isNumber()) {
                n2 = jsonPrimitive.getAsInt();
            } else if (jsonPrimitive.isString()) {
                String string = jsonPrimitive.getAsString();
                char c2 = string.charAt(string.length() - 1);
                if (c2 == 'b' || c2 == 's' || c2 == 'l' || c2 == 'f' || c2 == 'd') {
                    string = string.substring(0, string.length() - 1);
                }
                try {
                    n2 = Integer.parseInt(string);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new JsonParseException("Could not parse count: " + numberFormatException);
                }
            }
        }
        return new Item(jsonObject.has("id") ? jsonObject.get("id").getAsString() : null, n2, jsonObject.has("tag") ? (ItemTag)jsonDeserializationContext.deserialize(jsonObject.get("tag"), (Type)((Object)ItemTag.class)) : null);
    }

    @Override
    public JsonElement serialize(Item item, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", item.getId() == null ? "minecraft:air" : item.getId());
        if (item.getCount() != -1) {
            jsonObject.addProperty("Count", item.getCount());
        }
        if (item.getTag() != null) {
            jsonObject.add("tag", jsonSerializationContext.serialize(item.getTag()));
        }
        return jsonObject;
    }
}

