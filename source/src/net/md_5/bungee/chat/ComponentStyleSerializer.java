/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.chat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.ComponentStyleBuilder;

public class ComponentStyleSerializer
implements JsonDeserializer<ComponentStyle>,
JsonSerializer<ComponentStyle> {
    private static boolean getAsBoolean(JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            Number number;
            JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement;
            if (jsonPrimitive.isBoolean()) {
                return jsonPrimitive.getAsBoolean();
            }
            if (jsonPrimitive.isNumber() && (number = jsonPrimitive.getAsNumber()) instanceof Byte) {
                return number.byteValue() != 0;
            }
        }
        return false;
    }

    static void serializeTo(ComponentStyle componentStyle, JsonObject jsonObject) {
        if (componentStyle.isBoldRaw() != null) {
            jsonObject.addProperty("bold", componentStyle.isBoldRaw());
        }
        if (componentStyle.isItalicRaw() != null) {
            jsonObject.addProperty("italic", componentStyle.isItalicRaw());
        }
        if (componentStyle.isUnderlinedRaw() != null) {
            jsonObject.addProperty("underlined", componentStyle.isUnderlinedRaw());
        }
        if (componentStyle.isStrikethroughRaw() != null) {
            jsonObject.addProperty("strikethrough", componentStyle.isStrikethroughRaw());
        }
        if (componentStyle.isObfuscatedRaw() != null) {
            jsonObject.addProperty("obfuscated", componentStyle.isObfuscatedRaw());
        }
        if (componentStyle.hasColor()) {
            jsonObject.addProperty("color", componentStyle.getColor().getName());
        }
        if (componentStyle.hasFont()) {
            jsonObject.addProperty("font", componentStyle.getFont());
        }
    }

    @Override
    public ComponentStyle deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        ComponentStyleBuilder componentStyleBuilder = ComponentStyle.builder();
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.has("bold")) {
            componentStyleBuilder.bold(ComponentStyleSerializer.getAsBoolean(jsonObject.get("bold")));
        }
        if (jsonObject.has("italic")) {
            componentStyleBuilder.italic(ComponentStyleSerializer.getAsBoolean(jsonObject.get("italic")));
        }
        if (jsonObject.has("underlined")) {
            componentStyleBuilder.underlined(ComponentStyleSerializer.getAsBoolean(jsonObject.get("underlined")));
        }
        if (jsonObject.has("strikethrough")) {
            componentStyleBuilder.strikethrough(ComponentStyleSerializer.getAsBoolean(jsonObject.get("strikethrough")));
        }
        if (jsonObject.has("obfuscated")) {
            componentStyleBuilder.obfuscated(ComponentStyleSerializer.getAsBoolean(jsonObject.get("obfuscated")));
        }
        if (jsonObject.has("color")) {
            componentStyleBuilder.color(ChatColor.of(jsonObject.get("color").getAsString()));
        }
        if (jsonObject.has("font")) {
            componentStyleBuilder.font(jsonObject.get("font").getAsString());
        }
        return componentStyleBuilder.build();
    }

    @Override
    public JsonElement serialize(ComponentStyle componentStyle, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        ComponentStyleSerializer.serializeTo(componentStyle, jsonObject);
        return jsonObject;
    }
}

