/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.chat;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public final class TranslationRegistry {
    public static final TranslationRegistry INSTANCE = new TranslationRegistry();
    private final List<TranslationProvider> providers = new LinkedList<TranslationProvider>();

    private void addProvider(TranslationProvider translationProvider) {
        this.providers.add(translationProvider);
    }

    public String translate(String string) {
        for (TranslationProvider translationProvider : this.providers) {
            String string2 = translationProvider.translate(string);
            if (string2 == null) continue;
            return string2;
        }
        return string;
    }

    public List<TranslationProvider> getProviders() {
        return this.providers;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TranslationRegistry)) {
            return false;
        }
        TranslationRegistry translationRegistry = (TranslationRegistry)object;
        List<TranslationProvider> list = this.getProviders();
        List<TranslationProvider> list2 = translationRegistry.getProviders();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        List<TranslationProvider> list = this.getProviders();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n3;
    }

    public String toString() {
        return "TranslationRegistry(providers=" + this.getProviders() + ")";
    }

    private TranslationRegistry() {
    }

    static {
        try {
            INSTANCE.addProvider(new JsonProvider("/assets/minecraft/lang/en_us.json"));
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            INSTANCE.addProvider(new JsonProvider("/mojang-translations/en_us.json"));
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            INSTANCE.addProvider(new ResourceBundleProvider("mojang-translations/en_US"));
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static interface TranslationProvider {
        public String translate(String var1);
    }

    private static class JsonProvider
    implements TranslationProvider {
        private final Map<String, String> translations = new HashMap<String, String>();

        public JsonProvider(String string) throws IOException {
            try (InputStreamReader inputStreamReader = new InputStreamReader(JsonProvider.class.getResourceAsStream(string), StandardCharsets.UTF_8);){
                JsonObject jsonObject = new Gson().fromJson((Reader)inputStreamReader, JsonObject.class);
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    this.translations.put(entry.getKey(), entry.getValue().getAsString());
                }
            }
        }

        @Override
        public String translate(String string) {
            return this.translations.get(string);
        }

        public Map<String, String> getTranslations() {
            return this.translations;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof JsonProvider)) {
                return false;
            }
            JsonProvider jsonProvider = (JsonProvider)object;
            if (!jsonProvider.canEqual(this)) {
                return false;
            }
            Map<String, String> map = this.getTranslations();
            Map<String, String> map2 = jsonProvider.getTranslations();
            return !(map == null ? map2 != null : !((Object)map).equals(map2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof JsonProvider;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            Map<String, String> map = this.getTranslations();
            n3 = n3 * 59 + (map == null ? 43 : ((Object)map).hashCode());
            return n3;
        }

        public String toString() {
            return "TranslationRegistry.JsonProvider()";
        }
    }

    private static class ResourceBundleProvider
    implements TranslationProvider {
        private final ResourceBundle bundle;

        public ResourceBundleProvider(String string) {
            this.bundle = ResourceBundle.getBundle(string);
        }

        @Override
        public String translate(String string) {
            return this.bundle.containsKey(string) ? this.bundle.getString(string) : null;
        }

        public ResourceBundle getBundle() {
            return this.bundle;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ResourceBundleProvider)) {
                return false;
            }
            ResourceBundleProvider resourceBundleProvider = (ResourceBundleProvider)object;
            if (!resourceBundleProvider.canEqual(this)) {
                return false;
            }
            ResourceBundle resourceBundle = this.getBundle();
            ResourceBundle resourceBundle2 = resourceBundleProvider.getBundle();
            return !(resourceBundle == null ? resourceBundle2 != null : !resourceBundle.equals(resourceBundle2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof ResourceBundleProvider;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            ResourceBundle resourceBundle = this.getBundle();
            n3 = n3 * 59 + (resourceBundle == null ? 43 : resourceBundle.hashCode());
            return n3;
        }

        public String toString() {
            return "TranslationRegistry.ResourceBundleProvider(bundle=" + this.getBundle() + ")";
        }
    }
}

