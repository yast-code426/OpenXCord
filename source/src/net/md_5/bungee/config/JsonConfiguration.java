/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;

public class JsonConfiguration
extends ConfigurationProvider {
    private final Gson json = new GsonBuilder().serializeNulls().setPrettyPrinting().registerTypeAdapter((Type)((Object)Configuration.class), new JsonSerializer<Configuration>(){

        @Override
        public JsonElement serialize(Configuration configuration, Type type, JsonSerializationContext jsonSerializationContext) {
            return jsonSerializationContext.serialize(configuration.self);
        }
    }).create();

    @Override
    public void save(Configuration configuration, File file) throws IOException {
        try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            this.save(configuration, outputStreamWriter);
        }
    }

    @Override
    public void save(Configuration configuration, Writer writer) {
        this.json.toJson(configuration.self, (Appendable)writer);
    }

    @Override
    public Configuration load(File file) throws IOException {
        return this.load(file, null);
    }

    @Override
    public Configuration load(File file, Configuration configuration) throws IOException {
        try (FileInputStream fileInputStream = new FileInputStream(file);){
            Configuration configuration2 = this.load(fileInputStream, configuration);
            return configuration2;
        }
    }

    @Override
    public Configuration load(Reader reader) {
        return this.load(reader, null);
    }

    @Override
    public Configuration load(Reader reader, Configuration configuration) {
        LinkedHashMap linkedHashMap = this.json.fromJson(reader, LinkedHashMap.class);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        return new Configuration(linkedHashMap, configuration);
    }

    @Override
    public Configuration load(InputStream inputStream) {
        return this.load(inputStream, null);
    }

    @Override
    public Configuration load(InputStream inputStream, Configuration configuration) {
        return this.load(new InputStreamReader(inputStream, StandardCharsets.UTF_8), configuration);
    }

    @Override
    public Configuration load(String string) {
        return this.load(string, null);
    }

    @Override
    public Configuration load(String string, Configuration configuration) {
        LinkedHashMap linkedHashMap = this.json.fromJson(string, LinkedHashMap.class);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        return new Configuration(linkedHashMap, configuration);
    }

    JsonConfiguration() {
    }
}

