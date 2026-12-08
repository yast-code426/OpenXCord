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
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.chat.BaseComponentSerializer;

public class TextComponentSerializer
extends BaseComponentSerializer
implements JsonDeserializer<TextComponent>,
JsonSerializer<TextComponent> {
    @Override
    public TextComponent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        TextComponent textComponent = new TextComponent();
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.has("text")) {
            textComponent.setText(jsonObject.get("text").getAsString());
        }
        this.deserialize(jsonObject, textComponent, jsonDeserializationContext);
        return textComponent;
    }

    @Override
    public JsonElement serialize(TextComponent textComponent, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        this.serialize(jsonObject, textComponent, jsonSerializationContext);
        jsonObject.addProperty("text", textComponent.getText());
        return jsonObject;
    }
}

