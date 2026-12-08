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
import net.md_5.bungee.api.chat.KeybindComponent;
import net.md_5.bungee.chat.BaseComponentSerializer;

public class KeybindComponentSerializer
extends BaseComponentSerializer
implements JsonDeserializer<KeybindComponent>,
JsonSerializer<KeybindComponent> {
    @Override
    public KeybindComponent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (!jsonObject.has("keybind")) {
            throw new JsonParseException("Could not parse JSON: missing 'keybind' property");
        }
        KeybindComponent keybindComponent = new KeybindComponent();
        this.deserialize(jsonObject, keybindComponent, jsonDeserializationContext);
        keybindComponent.setKeybind(jsonObject.get("keybind").getAsString());
        return keybindComponent;
    }

    @Override
    public JsonElement serialize(KeybindComponent keybindComponent, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        this.serialize(jsonObject, keybindComponent, jsonSerializationContext);
        jsonObject.addProperty("keybind", keybindComponent.getKeybind());
        return jsonObject;
    }
}

