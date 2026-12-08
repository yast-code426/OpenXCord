/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat.hover.content;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.hover.content.Text;

public class TextSerializer
implements JsonDeserializer<Text>,
JsonSerializer<Text> {
    @Override
    public Text deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement.isJsonArray()) {
            return new Text((BaseComponent[])jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)BaseComponent[].class)));
        }
        if (jsonElement.isJsonPrimitive()) {
            return new Text(jsonElement.getAsJsonPrimitive().getAsString());
        }
        return new Text(new BaseComponent[]{(BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)BaseComponent.class))});
    }

    @Override
    public JsonElement serialize(Text text, Type type, JsonSerializationContext jsonSerializationContext) {
        return jsonSerializationContext.serialize(text.getValue());
    }
}

