/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.chat;

import com.google.common.base.Preconditions;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Locale;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.chat.ComponentStyleSerializer;

public class BaseComponentSerializer {
    protected void deserialize(JsonObject jsonObject, BaseComponent baseComponent, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject2;
        baseComponent.applyStyle((ComponentStyle)jsonDeserializationContext.deserialize(jsonObject, (Type)((Object)ComponentStyle.class)));
        if (jsonObject.has("insertion")) {
            baseComponent.setInsertion(jsonObject.get("insertion").getAsString());
        }
        if (jsonObject.has("clickEvent")) {
            jsonObject2 = jsonObject.getAsJsonObject("clickEvent");
            baseComponent.setClickEvent(new ClickEvent(ClickEvent.Action.valueOf(jsonObject2.get("action").getAsString().toUpperCase(Locale.ROOT)), jsonObject2.has("value") ? jsonObject2.get("value").getAsString() : ""));
        }
        if (jsonObject.has("hoverEvent")) {
            jsonObject2 = jsonObject.getAsJsonObject("hoverEvent");
            HoverEvent hoverEvent = null;
            HoverEvent.Action action = HoverEvent.Action.valueOf(jsonObject2.get("action").getAsString().toUpperCase(Locale.ROOT));
            if (jsonObject2.has("value")) {
                JsonElement jsonElement = jsonObject2.get("value");
                BaseComponent[] baseComponentArray = jsonElement.isJsonArray() ? (BaseComponent[])jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)BaseComponent[].class)) : new BaseComponent[]{(BaseComponent)jsonDeserializationContext.deserialize(jsonElement, (Type)((Object)BaseComponent.class))};
                hoverEvent = new HoverEvent(action, baseComponentArray);
            } else if (jsonObject2.has("contents")) {
                JsonElement jsonElement = jsonObject2.get("contents");
                Content[] contentArray = jsonElement.isJsonArray() ? (Content[])jsonDeserializationContext.deserialize(jsonElement, HoverEvent.getClass(action, true)) : new Content[]{(Content)jsonDeserializationContext.deserialize(jsonElement, HoverEvent.getClass(action, false))};
                hoverEvent = new HoverEvent(action, new ArrayList<Content>(Arrays.asList(contentArray)));
            }
            if (hoverEvent != null) {
                baseComponent.setHoverEvent(hoverEvent);
            }
        }
        if (jsonObject.has("extra")) {
            baseComponent.setExtra(Arrays.asList((BaseComponent[])jsonDeserializationContext.deserialize(jsonObject.get("extra"), (Type)((Object)BaseComponent[].class))));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void serialize(JsonObject jsonObject, BaseComponent baseComponent, JsonSerializationContext jsonSerializationContext) {
        boolean bl = false;
        if (ComponentSerializer.serializedComponents.get() == null) {
            bl = true;
            ComponentSerializer.serializedComponents.set(Collections.newSetFromMap(new IdentityHashMap()));
        }
        try {
            JsonObject jsonObject2;
            Preconditions.checkArgument(!ComponentSerializer.serializedComponents.get().contains(baseComponent), "Component loop");
            ComponentSerializer.serializedComponents.get().add(baseComponent);
            ComponentStyleSerializer.serializeTo(baseComponent.getStyle(), jsonObject);
            if (baseComponent.getInsertion() != null) {
                jsonObject.addProperty("insertion", baseComponent.getInsertion());
            }
            if (baseComponent.getClickEvent() != null) {
                jsonObject2 = new JsonObject();
                jsonObject2.addProperty("action", baseComponent.getClickEvent().getAction().toString().toLowerCase(Locale.ROOT));
                jsonObject2.addProperty("value", baseComponent.getClickEvent().getValue());
                jsonObject.add("clickEvent", jsonObject2);
            }
            if (baseComponent.getHoverEvent() != null) {
                jsonObject2 = new JsonObject();
                jsonObject2.addProperty("action", baseComponent.getHoverEvent().getAction().toString().toLowerCase(Locale.ROOT));
                if (baseComponent.getHoverEvent().isLegacy()) {
                    jsonObject2.add("value", jsonSerializationContext.serialize(baseComponent.getHoverEvent().getContents().get(0)));
                } else {
                    jsonObject2.add("contents", jsonSerializationContext.serialize(baseComponent.getHoverEvent().getContents().size() == 1 ? baseComponent.getHoverEvent().getContents().get(0) : baseComponent.getHoverEvent().getContents()));
                }
                jsonObject.add("hoverEvent", jsonObject2);
            }
            if (baseComponent.getExtra() != null) {
                jsonObject.add("extra", jsonSerializationContext.serialize(baseComponent.getExtra()));
            }
        }
        finally {
            ComponentSerializer.serializedComponents.get().remove(baseComponent);
            if (bl) {
                ComponentSerializer.serializedComponents.set(null);
            }
        }
    }
}

