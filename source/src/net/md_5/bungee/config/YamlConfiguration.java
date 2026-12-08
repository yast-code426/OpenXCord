/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.representer.Represent;
import org.yaml.snakeyaml.representer.Representer;

public class YamlConfiguration
extends ConfigurationProvider {
    private final ThreadLocal<Yaml> yaml = new ThreadLocal<Yaml>(){

        @Override
        protected Yaml initialValue() {
            DumperOptions dumperOptions = new DumperOptions();
            dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            Representer representer = new Representer(dumperOptions){
                {
                    this.representers.put(Configuration.class, new Represent(){

                        @Override
                        public Node representData(Object object) {
                            return this.represent(((Configuration)object).self);
                        }
                    });
                }
            };
            return new Yaml(new Constructor(new LoaderOptions()), representer, dumperOptions);
        }
    };

    @Override
    public void save(Configuration configuration, File file) throws IOException {
        try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            this.save(configuration, outputStreamWriter);
        }
    }

    @Override
    public void save(Configuration configuration, Writer writer) {
        this.yaml.get().dump(configuration.self, writer);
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
        LinkedHashMap linkedHashMap = this.yaml.get().loadAs(reader, LinkedHashMap.class);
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
        LinkedHashMap linkedHashMap = this.yaml.get().loadAs(inputStream, LinkedHashMap.class);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        return new Configuration(linkedHashMap, configuration);
    }

    @Override
    public Configuration load(String string) {
        return this.load(string, null);
    }

    @Override
    public Configuration load(String string, Configuration configuration) {
        LinkedHashMap linkedHashMap = this.yaml.get().loadAs(string, LinkedHashMap.class);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        return new Configuration(linkedHashMap, configuration);
    }

    YamlConfiguration() {
    }
}

