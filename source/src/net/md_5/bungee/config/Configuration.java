/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public final class Configuration {
    private static final char SEPARATOR = '.';
    final Map<String, Object> self = new LinkedHashMap<String, Object>();
    private final Configuration defaults;

    public Configuration() {
        this(null);
    }

    public Configuration(Configuration configuration) {
        this(new LinkedHashMap(), configuration);
    }

    Configuration(Map<?, ?> map, Configuration configuration) {
        this.defaults = configuration;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            String string;
            String string2 = string = entry.getKey() == null ? "null" : entry.getKey().toString();
            if (entry.getValue() instanceof Map) {
                this.self.put(string, new Configuration((Map)entry.getValue(), configuration == null ? null : configuration.getSection(string)));
                continue;
            }
            this.self.put(string, entry.getValue());
        }
    }

    public Configuration(Configuration configuration, Configuration configuration2) {
        this(configuration.self, configuration2);
    }

    private Configuration getSectionFor(String string) {
        int n2 = string.indexOf(46);
        if (n2 == -1) {
            return this;
        }
        String string2 = string.substring(0, n2);
        Object object = this.self.get(string2);
        if (object == null) {
            object = new Configuration(this.defaults == null ? null : this.defaults.getSection(string2));
            this.self.put(string2, object);
        }
        return (Configuration)object;
    }

    private String getChild(String string) {
        int n2 = string.indexOf(46);
        return n2 == -1 ? string : string.substring(n2 + 1);
    }

    public <T> T get(String string, T t2) {
        Configuration configuration = this.getSectionFor(string);
        Object object = configuration == this ? this.self.get(string) : configuration.get(this.getChild(string), t2);
        if (object == null && t2 instanceof Configuration) {
            this.self.put(string, t2);
        }
        return (T)(object != null ? object : t2);
    }

    public boolean contains(String string) {
        return this.get(string, null) != null;
    }

    public Object get(String string) {
        return this.get(string, this.getDefault(string));
    }

    public Object getDefault(String string) {
        return this.defaults == null ? null : this.defaults.get(string);
    }

    public void set(String string, Object object) {
        Configuration configuration;
        if (object instanceof Map) {
            object = new Configuration((Map)object, this.defaults == null ? null : this.defaults.getSection(string));
        }
        if ((configuration = this.getSectionFor(string)) == this) {
            if (object == null) {
                this.self.remove(string);
            } else {
                this.self.put(string, object);
            }
        } else {
            configuration.set(this.getChild(string), object);
        }
    }

    public Configuration getSection(String string) {
        Object object = this.getDefault(string);
        return (Configuration)this.get(string, object instanceof Configuration ? object : new Configuration(this.defaults == null ? null : this.defaults.getSection(string)));
    }

    public Collection<String> getKeys() {
        return new LinkedHashSet<String>(this.self.keySet());
    }

    public byte getByte(String string) {
        Object object = this.getDefault(string);
        return this.getByte(string, object instanceof Number ? ((Number)object).byteValue() : (byte)0);
    }

    public byte getByte(String string, byte by) {
        Byte by2 = this.get(string, by);
        return by2 instanceof Number ? ((Number)by2).byteValue() : by;
    }

    public List<Byte> getByteList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Byte> arrayList = new ArrayList<Byte>();
        for (Object obj : list) {
            if (!(obj instanceof Number)) continue;
            arrayList.add(((Number)obj).byteValue());
        }
        return arrayList;
    }

    public short getShort(String string) {
        Object object = this.getDefault(string);
        return this.getShort(string, object instanceof Number ? ((Number)object).shortValue() : (short)0);
    }

    public short getShort(String string, short s2) {
        Short s3 = this.get(string, s2);
        return s3 instanceof Number ? ((Number)s3).shortValue() : s2;
    }

    public List<Short> getShortList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Short> arrayList = new ArrayList<Short>();
        for (Object obj : list) {
            if (!(obj instanceof Number)) continue;
            arrayList.add(((Number)obj).shortValue());
        }
        return arrayList;
    }

    public int getInt(String string) {
        Object object = this.getDefault(string);
        return this.getInt(string, object instanceof Number ? ((Number)object).intValue() : 0);
    }

    public int getInt(String string, int n2) {
        Integer n3 = this.get(string, n2);
        return n3 instanceof Number ? ((Number)n3).intValue() : n2;
    }

    public List<Integer> getIntList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Object obj : list) {
            if (!(obj instanceof Number)) continue;
            arrayList.add(((Number)obj).intValue());
        }
        return arrayList;
    }

    public long getLong(String string) {
        Object object = this.getDefault(string);
        return this.getLong(string, object instanceof Number ? ((Number)object).longValue() : 0L);
    }

    public long getLong(String string, long l2) {
        Long l3 = this.get(string, l2);
        return l3 instanceof Number ? ((Number)l3).longValue() : l2;
    }

    public List<Long> getLongList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Long> arrayList = new ArrayList<Long>();
        for (Object obj : list) {
            if (!(obj instanceof Number)) continue;
            arrayList.add(((Number)obj).longValue());
        }
        return arrayList;
    }

    public float getFloat(String string) {
        Object object = this.getDefault(string);
        return this.getFloat(string, object instanceof Number ? ((Number)object).floatValue() : 0.0f);
    }

    public float getFloat(String string, float f2) {
        Float f3 = this.get(string, Float.valueOf(f2));
        return f3 instanceof Number ? ((Number)f3).floatValue() : f2;
    }

    public List<Float> getFloatList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Float> arrayList = new ArrayList<Float>();
        for (Object obj : list) {
            if (!(obj instanceof Number)) continue;
            arrayList.add(Float.valueOf(((Number)obj).floatValue()));
        }
        return arrayList;
    }

    public double getDouble(String string) {
        Object object = this.getDefault(string);
        return this.getDouble(string, object instanceof Number ? ((Number)object).doubleValue() : 0.0);
    }

    public double getDouble(String string, double d2) {
        Double d3 = this.get(string, d2);
        return d3 instanceof Number ? ((Number)d3).doubleValue() : d2;
    }

    public List<Double> getDoubleList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Double> arrayList = new ArrayList<Double>();
        for (Object obj : list) {
            if (!(obj instanceof Number)) continue;
            arrayList.add(((Number)obj).doubleValue());
        }
        return arrayList;
    }

    public boolean getBoolean(String string) {
        Object object = this.getDefault(string);
        return this.getBoolean(string, object instanceof Boolean ? (Boolean)object : false);
    }

    public boolean getBoolean(String string, boolean bl) {
        Boolean bl2 = this.get(string, bl);
        return bl2 instanceof Boolean ? bl2 : bl;
    }

    public List<Boolean> getBooleanList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Boolean> arrayList = new ArrayList<Boolean>();
        for (Object obj : list) {
            if (!(obj instanceof Boolean)) continue;
            arrayList.add((Boolean)obj);
        }
        return arrayList;
    }

    public char getChar(String string) {
        Object object = this.getDefault(string);
        return this.getChar(string, object instanceof Character ? ((Character)object).charValue() : (char)'\u0000');
    }

    public char getChar(String string, char c2) {
        Character c3 = this.get(string, Character.valueOf(c2));
        return c3 instanceof Character ? c3.charValue() : c2;
    }

    public List<Character> getCharList(String string) {
        List<?> list = this.getList(string);
        ArrayList<Character> arrayList = new ArrayList<Character>();
        for (Object obj : list) {
            if (!(obj instanceof Character)) continue;
            arrayList.add((Character)obj);
        }
        return arrayList;
    }

    public String getString(String string) {
        Object object = this.getDefault(string);
        return this.getString(string, object instanceof String ? (String)object : "");
    }

    public String getString(String string, String string2) {
        String string3 = this.get(string, string2);
        return string3 instanceof String ? string3 : string2;
    }

    public List<String> getStringList(String string) {
        List<?> list = this.getList(string);
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Object obj : list) {
            if (!(obj instanceof String)) continue;
            arrayList.add((String)obj);
        }
        return arrayList;
    }

    public List<?> getList(String string) {
        Object object = this.getDefault(string);
        return this.getList(string, object instanceof List ? (List)object : Collections.EMPTY_LIST);
    }

    public List<?> getList(String string, List<?> list) {
        List<?> list2 = this.get(string, list);
        return list2 instanceof List ? list2 : list;
    }
}

