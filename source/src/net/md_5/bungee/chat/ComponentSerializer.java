/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.chat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import java.util.Set;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.ItemTag;
import net.md_5.bungee.api.chat.KeybindComponent;
import net.md_5.bungee.api.chat.ScoreComponent;
import net.md_5.bungee.api.chat.SelectorComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.TranslatableComponent;
import net.md_5.bungee.api.chat.hover.content.Entity;
import net.md_5.bungee.api.chat.hover.content.EntitySerializer;
import net.md_5.bungee.api.chat.hover.content.Item;
import net.md_5.bungee.api.chat.hover.content.ItemSerializer;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.md_5.bungee.api.chat.hover.content.TextSerializer;
import net.md_5.bungee.chat.ComponentStyleSerializer;
import net.md_5.bungee.chat.KeybindComponentSerializer;
import net.md_5.bungee.chat.ScoreComponentSerializer;
import net.md_5.bungee.chat.SelectorComponentSerializer;
import net.md_5.bungee.chat.TextComponentSerializer;
import net.md_5.bungee.chat.TranslatableComponentSerializer;

public class ComponentSerializer
implements JsonDeserializer<BaseComponent> {
    private static final Gson gson = new GsonBuilder().registerTypeAdapter((Type)((Object)BaseComponent.class), new ComponentSerializer()).registerTypeAdapter((Type)((Object)TextComponent.class), new TextComponentSerializer()).registerTypeAdapter((Type)((Object)TranslatableComponent.class), new TranslatableComponentSerializer()).registerTypeAdapter((Type)((Object)KeybindComponent.class), new KeybindComponentSerializer()).registerTypeAdapter((Type)((Object)ScoreComponent.class), new ScoreComponentSerializer()).registerTypeAdapter((Type)((Object)SelectorComponent.class), new SelectorComponentSerializer()).registerTypeAdapter((Type)((Object)ComponentStyle.class), new ComponentStyleSerializer()).registerTypeAdapter((Type)((Object)ComponentStyle.class), new ComponentStyleSerializer()).registerTypeAdapter((Type)((Object)Entity.class), new EntitySerializer()).registerTypeAdapter((Type)((Object)Text.class), new TextSerializer()).registerTypeAdapter((Type)((Object)Item.class), new ItemSerializer()).registerTypeAdapter((Type)((Object)ItemTag.class), new ItemTag.Serializer()).create();
    public static final ThreadLocal<Set<BaseComponent>> serializedComponents = new ThreadLocal();

    public static BaseComponent[] parse(String string) {
        JsonElement jsonElement = JsonParser.parseString(string);
        if (jsonElement.isJsonArray()) {
            return gson.fromJson(jsonElement, BaseComponent[].class);
        }
        return new BaseComponent[]{gson.fromJson(jsonElement, BaseComponent.class)};
    }

    public static BaseComponent deserialize(String string) {
        JsonElement jsonElement = JsonParser.parseString(string);
        return ComponentSerializer.deserialize(jsonElement);
    }

    public static BaseComponent deserialize(JsonElement jsonElement) {
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement;
            if (jsonPrimitive.isString()) {
                return new TextComponent(jsonPrimitive.getAsString());
            }
        } else if (jsonElement instanceof JsonArray) {
            BaseComponent[] baseComponentArray = gson.fromJson(jsonElement, BaseComponent[].class);
            return TextComponent.fromArray(baseComponentArray);
        }
        return gson.fromJson(jsonElement, BaseComponent.class);
    }

    public static ComponentStyle deserializeStyle(String string) {
        JsonElement jsonElement = JsonParser.parseString(string);
        return ComponentSerializer.deserializeStyle(jsonElement);
    }

    public static ComponentStyle deserializeStyle(JsonElement jsonElement) {
        return gson.fromJson(jsonElement, ComponentStyle.class);
    }

    public static JsonElement toJson(BaseComponent baseComponent) {
        return gson.toJsonTree(baseComponent);
    }

    public static JsonElement toJson(ComponentStyle componentStyle) {
        return gson.toJsonTree(componentStyle);
    }

    public static String toString(Object object) {
        return gson.toJson(object);
    }

    public static String toString(BaseComponent baseComponent) {
        return gson.toJson(baseComponent);
    }

    public static String toString(BaseComponent ... baseComponentArray) {
        if (baseComponentArray.length == 1) {
            return gson.toJson(baseComponentArray[0]);
        }
        return gson.toJson(new TextComponent(baseComponentArray));
    }

    public static String toString(ComponentStyle componentStyle) {
        return gson.toJson(componentStyle);
    }

    @Override
    public BaseComponent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement.isJsonPrimitive()) {
            return new TextComponent(jsonElement.getAsString());
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.has("translate")) {
            return (BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)TranslatableComponent.class));
        }
        if (jsonObject.has("keybind")) {
            return (BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)KeybindComponent.class));
        }
        if (jsonObject.has("score")) {
            return (BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)ScoreComponent.class));
        }
        if (jsonObject.has("selector")) {
            return (BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)SelectorComponent.class));
        }
        return (BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)TextComponent.class));
    }
}

