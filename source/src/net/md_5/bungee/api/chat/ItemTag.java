/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public final class ItemTag {
    private final String nbt;

    private ItemTag(String string) {
        this.nbt = string;
    }

    public static ItemTag ofNbt(String string) {
        return new ItemTag(string);
    }

    private static Builder builder() {
        return new Builder();
    }

    public String toString() {
        return "ItemTag(nbt=" + this.getNbt() + ")";
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ItemTag)) {
            return false;
        }
        ItemTag itemTag = (ItemTag)object;
        String string = this.getNbt();
        String string2 = itemTag.getNbt();
        return !(string == null ? string2 != null : !string.equals(string2));
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        String string = this.getNbt();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        return n3;
    }

    public String getNbt() {
        return this.nbt;
    }

    private static class Builder {
        private String nbt;

        Builder() {
        }

        private Builder nbt(String string) {
            this.nbt = string;
            return this;
        }

        private ItemTag build() {
            return new ItemTag(this.nbt);
        }

        public String toString() {
            return "ItemTag.Builder(nbt=" + this.nbt + ")";
        }
    }

    public static class Serializer
    implements JsonDeserializer<ItemTag>,
    JsonSerializer<ItemTag> {
        @Override
        public ItemTag deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return ItemTag.ofNbt(jsonElement.getAsJsonPrimitive().getAsString());
        }

        @Override
        public JsonElement serialize(ItemTag itemTag, Type type, JsonSerializationContext jsonSerializationContext) {
            return jsonSerializationContext.serialize(itemTag.getNbt());
        }
    }
}

