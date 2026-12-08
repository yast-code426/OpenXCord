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
import java.util.Arrays;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TranslatableComponent;
import net.md_5.bungee.chat.BaseComponentSerializer;

public class TranslatableComponentSerializer
extends BaseComponentSerializer
implements JsonDeserializer<TranslatableComponent>,
JsonSerializer<TranslatableComponent> {
    @Override
    public TranslatableComponent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        TranslatableComponent translatableComponent = new TranslatableComponent();
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        this.deserialize(jsonObject, translatableComponent, jsonDeserializationContext);
        if (!jsonObject.has("translate")) {
            throw new JsonParseException("Could not parse JSON: missing 'translate' property");
        }
        translatableComponent.setTranslate(jsonObject.get("translate").getAsString());
        if (jsonObject.has("with")) {
            translatableComponent.setWith(Arrays.asList((BaseComponent[])jsonDeserializationContext.deserialize(jsonObject.get("with"), (Type)((Object)BaseComponent[].class))));
        }
        if (jsonObject.has("fallback")) {
            translatableComponent.setFallback(jsonObject.get("fallback").getAsString());
        }
        return translatableComponent;
    }

    @Override
    public JsonElement serialize(TranslatableComponent translatableComponent, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        this.serialize(jsonObject, translatableComponent, jsonSerializationContext);
        jsonObject.addProperty("translate", translatableComponent.getTranslate());
        if (translatableComponent.getWith() != null) {
            jsonObject.add("with", jsonSerializationContext.serialize(translatableComponent.getWith()));
        }
        if (translatableComponent.getFallback() != null) {
            jsonObject.addProperty("fallback", translatableComponent.getFallback());
        }
        return jsonObject;
    }
}

