/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import se.llbit.nbt.ByteArrayTag;
import se.llbit.nbt.ByteTag;
import se.llbit.nbt.CompoundTag;
import se.llbit.nbt.DoubleTag;
import se.llbit.nbt.FloatTag;
import se.llbit.nbt.IntArrayTag;
import se.llbit.nbt.IntTag;
import se.llbit.nbt.ListTag;
import se.llbit.nbt.LongArrayTag;
import se.llbit.nbt.LongTag;
import se.llbit.nbt.NamedTag;
import se.llbit.nbt.ShortTag;
import se.llbit.nbt.SpecificTag;
import se.llbit.nbt.StringTag;
import se.llbit.nbt.Tag;

public final class TagUtil {
    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static SpecificTag fromJson(JsonElement jsonElement) {
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement;
            if (jsonPrimitive.isNumber()) {
                Number number = jsonElement.getAsNumber();
                if (number instanceof Byte) {
                    return new ByteTag(((Byte)number).byteValue());
                }
                if (number instanceof Short) {
                    return new ShortTag((Short)number);
                }
                if (number instanceof Integer) {
                    return new IntTag((Integer)number);
                }
                if (number instanceof Long) {
                    return new LongTag((Long)number);
                }
                if (number instanceof Float) {
                    return new FloatTag(((Float)number).floatValue());
                }
                if (!(number instanceof Double)) throw new IllegalArgumentException("Unknown JSON element: " + jsonElement);
                return new DoubleTag((Double)number);
            }
            if (jsonPrimitive.isString()) {
                return new StringTag(jsonPrimitive.getAsString());
            }
            if (!jsonPrimitive.isBoolean()) throw new IllegalArgumentException("Unknown JSON primitive: " + jsonPrimitive);
            return new ByteTag(jsonPrimitive.getAsBoolean() ? 1 : 0);
        }
        if (jsonElement instanceof JsonObject) {
            CompoundTag compoundTag = new CompoundTag();
            for (Map.Entry<String, JsonElement> entry : ((JsonObject)jsonElement).entrySet()) {
                compoundTag.add(entry.getKey(), TagUtil.fromJson(entry.getValue()));
            }
            return compoundTag;
        }
        if (jsonElement instanceof JsonArray) {
            void var2_10;
            List<JsonElement> list = ((JsonArray)jsonElement).asList();
            if (list.isEmpty()) {
                return new ListTag(0, Collections.emptyList());
            }
            int n2 = TagUtil.fromJson(list.get(0)).tagType();
            switch (n2) {
                case 1: {
                    byte[] byArray = new byte[list.size()];
                    for (int i2 = 0; i2 < byArray.length; ++i2) {
                        byArray[i2] = (Byte)((JsonPrimitive)list.get(i2)).getAsNumber();
                    }
                    ByteArrayTag byteArrayTag = new ByteArrayTag(byArray);
                    return var2_10;
                }
                case 3: {
                    int[] nArray = new int[list.size()];
                    for (int i3 = 0; i3 < nArray.length; ++i3) {
                        nArray[i3] = (Integer)((JsonPrimitive)list.get(i3)).getAsNumber();
                    }
                    IntArrayTag intArrayTag = new IntArrayTag(nArray);
                    return var2_10;
                }
                case 4: {
                    long[] lArray = new long[list.size()];
                    for (int i4 = 0; i4 < lArray.length; ++i4) {
                        lArray[i4] = (Long)((JsonPrimitive)list.get(i4)).getAsNumber();
                    }
                    LongArrayTag longArrayTag = new LongArrayTag(lArray);
                    return var2_10;
                }
                default: {
                    ArrayList<SpecificTag> arrayList = new ArrayList<SpecificTag>(list.size());
                    for (JsonElement jsonElement2 : list) {
                        SpecificTag specificTag = TagUtil.fromJson(jsonElement2);
                        if (!(specificTag instanceof CompoundTag)) {
                            CompoundTag compoundTag = new CompoundTag();
                            compoundTag.add("", specificTag);
                            specificTag = compoundTag;
                        }
                        arrayList.add(specificTag);
                    }
                    ListTag listTag = new ListTag(n2, arrayList);
                }
            }
            return var2_10;
        }
        if (!(jsonElement instanceof JsonNull)) throw new IllegalArgumentException("Unknown JSON element: " + jsonElement);
        return Tag.END;
    }

    public static JsonElement toJson(SpecificTag specificTag) {
        switch (specificTag.tagType()) {
            case 1: {
                return new JsonPrimitive((byte)((ByteTag)specificTag).getData());
            }
            case 2: {
                return new JsonPrimitive(((ShortTag)specificTag).getData());
            }
            case 3: {
                return new JsonPrimitive(((IntTag)specificTag).getData());
            }
            case 4: {
                return new JsonPrimitive(((LongTag)specificTag).getData());
            }
            case 5: {
                return new JsonPrimitive(Float.valueOf(((FloatTag)specificTag).getData()));
            }
            case 6: {
                return new JsonPrimitive(((DoubleTag)specificTag).getData());
            }
            case 7: {
                byte[] byArray = ((ByteArrayTag)specificTag).getData();
                JsonArray jsonArray = new JsonArray(byArray.length);
                for (byte by : byArray) {
                    jsonArray.add(new JsonPrimitive(by));
                }
                return jsonArray;
            }
            case 8: {
                return new JsonPrimitive(((StringTag)specificTag).getData());
            }
            case 9: {
                List<SpecificTag> list = ((ListTag)specificTag).items;
                JsonArray jsonArray = new JsonArray(list.size());
                for (SpecificTag specificTag2 : list) {
                    SpecificTag specificTag3;
                    CompoundTag compoundTag;
                    if (specificTag2 instanceof CompoundTag && (compoundTag = (CompoundTag)specificTag2).size() == 1 && !(specificTag3 = (SpecificTag)compoundTag.get("")).isError()) {
                        jsonArray.add(TagUtil.toJson(specificTag3));
                        continue;
                    }
                    jsonArray.add(TagUtil.toJson(specificTag2));
                }
                return jsonArray;
            }
            case 10: {
                JsonObject jsonObject = new JsonObject();
                for (NamedTag namedTag : (CompoundTag)specificTag) {
                    jsonObject.add(namedTag.name(), TagUtil.toJson(namedTag.getTag()));
                }
                return jsonObject;
            }
            case 11: {
                int[] nArray = ((IntArrayTag)specificTag).getData();
                JsonArray jsonArray = new JsonArray(nArray.length);
                for (int n2 : nArray) {
                    jsonArray.add(new JsonPrimitive(n2));
                }
                return jsonArray;
            }
            case 12: {
                long[] lArray = ((LongArrayTag)specificTag).getData();
                JsonArray jsonArray = new JsonArray(lArray.length);
                for (long l2 : lArray) {
                    jsonArray.add(new JsonPrimitive(l2));
                }
                return jsonArray;
            }
        }
        throw new IllegalArgumentException("Unknown NBT tag: " + specificTag);
    }

    private TagUtil() {
    }
}

