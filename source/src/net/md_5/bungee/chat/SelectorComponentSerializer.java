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
import net.md_5.bungee.api.chat.SelectorComponent;
import net.md_5.bungee.chat.BaseComponentSerializer;
import net.md_5.bungee.chat.ComponentSerializer;

public class SelectorComponentSerializer
extends BaseComponentSerializer
implements JsonDeserializer<SelectorComponent>,
JsonSerializer<SelectorComponent> {
    @Override
    public SelectorComponent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.has("selector")) {
            throw new JsonParseException("Could not parse JSON: missing 'selector' property");
        }
        SelectorComponent selectorComponent = new SelectorComponent(jsonObject.get("selector").getAsString());
        if (jsonObject.has("separator")) {
            selectorComponent.setSeparator(ComponentSerializer.deserialize(jsonObject.get("separator").getAsString()));
        }
        this.deserialize(jsonObject, selectorComponent, jsonDeserializationContext);
        return selectorComponent;
    }

    @Override
    public JsonElement serialize(SelectorComponent selectorComponent, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        this.serialize(jsonObject, selectorComponent, jsonSerializationContext);
        jsonObject.addProperty("selector", selectorComponent.getSelector());
        if (selectorComponent.getSeparator() != null) {
            jsonObject.addProperty("separator", ComponentSerializer.toString(selectorComponent.getSeparator()));
        }
        return jsonObject;
    }
}

