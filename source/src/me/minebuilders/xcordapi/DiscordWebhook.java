/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.xcordapi;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.net.URL;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.lang3.StringUtils;

public class DiscordWebhook {
    private final transient Map<String, String> replacers = new HashMap<String, String>();
    private String url;
    private String content;
    private String username;
    private String avatarUrl;
    private boolean tts;
    private List<EmbedObject> embeds = new ArrayList<EmbedObject>();

    private String swap(String string) {
        if (string == null) {
            return string;
        }
        for (Map.Entry<String, String> entry : this.replacers.entrySet()) {
            string = StringUtils.replace(string, entry.getKey(), entry.getValue());
        }
        return string;
    }

    public DiscordWebhook setReplacer(String string, String string2) {
        this.replacers.put(string, string2);
        return this;
    }

    public Map<String, String> getReplacers() {
        return this.replacers;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String string) {
        this.url = string;
    }

    public String getContent() {
        return this.content;
    }

    public String getUsername() {
        return this.username;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public boolean isTts() {
        return this.tts;
    }

    public List<EmbedObject> getEmbeds() {
        return this.embeds;
    }

    public void setEmbeds(List<EmbedObject> list) {
        this.embeds = list;
    }

    public void loadAndExecute(File file) throws Exception {
        try (BufferedReader bufferedReader = Files.newBufferedReader(file.toPath());){
            InstanceCreator<DiscordWebhook> instanceCreator = type -> this;
            Gson gson = new GsonBuilder().registerTypeAdapter((Type)((Object)DiscordWebhook.class), instanceCreator).setLenient().create();
            gson.fromJson((Reader)bufferedReader, DiscordWebhook.class);
        }
        this.execute();
    }

    public DiscordWebhook(String string) {
        this.url = string;
    }

    public DiscordWebhook() {
    }

    public void setContent(String string) {
        this.content = string;
    }

    public void setUsername(String string) {
        this.username = string;
    }

    public void setAvatarUrl(String string) {
        this.avatarUrl = string;
    }

    public void setTts(boolean bl) {
        this.tts = bl;
    }

    public void addEmbed(EmbedObject embedObject) {
        this.embeds.add(embedObject);
    }

    public void execute() throws IOException {
        Serializable serializable;
        if (this.content == null && this.embeds.isEmpty()) {
            throw new IllegalArgumentException("Set content or add at least one EmbedObject");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", this.swap(this.content));
        jSONObject.put("username", this.swap(this.username));
        jSONObject.put("avatar_url", this.swap(this.avatarUrl));
        jSONObject.put("tts", this.tts);
        if (!this.embeds.isEmpty()) {
            serializable = new ArrayList();
            for (EmbedObject object2 : this.embeds) {
                Object object;
                Object object3;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("title", this.swap(object2.getTitle()));
                jSONObject2.put("description", this.swap(object2.getDescription()));
                jSONObject2.put("url", this.swap(object2.getUrl()));
                if (object2.getColor() != null) {
                    object3 = object2.getColor();
                    int n2 = ((Color)object3).red;
                    n2 = (n2 << 8) + ((Color)object3).green;
                    n2 = (n2 << 8) + ((Color)object3).blue;
                    jSONObject2.put("color", n2);
                }
                object3 = object2.getFooter();
                EmbedObject.Image n2 = object2.getImage();
                EmbedObject.Thumbnail thumbnail = object2.getThumbnail();
                EmbedObject.Author author = object2.getAuthor();
                List<EmbedObject.Field> list = object2.getFields();
                if (object3 != null) {
                    object = new JSONObject();
                    ((JSONObject)object).put("text", this.swap(((EmbedObject.Footer)object3).getText()));
                    ((JSONObject)object).put("icon_url", ((EmbedObject.Footer)object3).getIconUrl());
                    jSONObject2.put("footer", object);
                }
                if (n2 != null) {
                    object = new JSONObject();
                    ((JSONObject)object).put("url", this.swap(n2.getUrl()));
                    jSONObject2.put("image", object);
                }
                if (thumbnail != null) {
                    object = new JSONObject();
                    ((JSONObject)object).put("url", thumbnail.getUrl());
                    jSONObject2.put("thumbnail", object);
                }
                if (author != null) {
                    object = new JSONObject();
                    ((JSONObject)object).put("name", this.swap(author.getName()));
                    ((JSONObject)object).put("url", author.getUrl());
                    ((JSONObject)object).put("icon_url", author.getIconUrl());
                    jSONObject2.put("author", object);
                }
                object = new ArrayList();
                for (EmbedObject.Field field : list) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("name", this.swap(field.getName()));
                    jSONObject3.put("value", this.swap(field.getValue()));
                    jSONObject3.put("inline", field.isInline());
                    object.add(jSONObject3);
                }
                jSONObject2.put("fields", object.toArray());
                serializable.add(jSONObject2);
            }
            jSONObject.put("embeds", serializable.toArray());
        }
        serializable = new URL(this.url);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((URL)serializable).openConnection();
        httpsURLConnection.addRequestProperty("Content-Type", "application/json");
        httpsURLConnection.addRequestProperty("User-Agent", "Java-DiscordWebhook");
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestMethod("POST");
        OutputStream outputStream = httpsURLConnection.getOutputStream();
        outputStream.write(jSONObject.toString().getBytes());
        outputStream.flush();
        outputStream.close();
        httpsURLConnection.getInputStream().close();
        httpsURLConnection.disconnect();
    }

    private class JSONObject {
        private final HashMap<String, Object> map = new HashMap();

        private JSONObject() {
        }

        void put(String string, Object object) {
            if (object != null) {
                this.map.put(string, object);
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            Set<Map.Entry<String, Object>> set = this.map.entrySet();
            stringBuilder.append("{");
            int n2 = 0;
            for (Map.Entry<String, Object> entry : set) {
                Object object = entry.getValue();
                stringBuilder.append(this.quote(entry.getKey())).append(":");
                if (object instanceof String) {
                    stringBuilder.append(this.quote(String.valueOf(object)));
                } else if (object instanceof Integer) {
                    stringBuilder.append(Integer.valueOf(String.valueOf(object)));
                } else if (object instanceof Boolean) {
                    stringBuilder.append(object);
                } else if (object instanceof JSONObject) {
                    stringBuilder.append(object.toString());
                } else if (object.getClass().isArray()) {
                    stringBuilder.append("[");
                    int n3 = Array.getLength(object);
                    for (int i2 = 0; i2 < n3; ++i2) {
                        stringBuilder.append(Array.get(object, i2).toString()).append(i2 != n3 - 1 ? "," : "");
                    }
                    stringBuilder.append("]");
                }
                stringBuilder.append(++n2 == set.size() ? "}" : ",");
            }
            return stringBuilder.toString();
        }

        private String quote(String string) {
            return "\"" + string + "\"";
        }
    }

    public static class EmbedObject {
        private String title;
        private String description;
        private String url;
        private Color color;
        private Footer footer;
        private Thumbnail thumbnail;
        private Image image;
        private Author author;
        private List<Field> fields = new ArrayList<Field>();

        public String getTitle() {
            return this.title;
        }

        public String getDescription() {
            return this.description;
        }

        public String getUrl() {
            return this.url;
        }

        public Color getColor() {
            return this.color;
        }

        public Footer getFooter() {
            return this.footer;
        }

        public Thumbnail getThumbnail() {
            return this.thumbnail;
        }

        public Image getImage() {
            return this.image;
        }

        public Author getAuthor() {
            return this.author;
        }

        public List<Field> getFields() {
            return this.fields;
        }

        public EmbedObject setTitle(String string) {
            this.title = string;
            return this;
        }

        public EmbedObject setDescription(String string) {
            this.description = string;
            return this;
        }

        public EmbedObject setUrl(String string) {
            this.url = string;
            return this;
        }

        public EmbedObject setColor(Color color) {
            this.color = color;
            return this;
        }

        public EmbedObject setFooter(String string, String string2) {
            this.footer = new Footer(string, string2);
            return this;
        }

        public EmbedObject setThumbnail(String string) {
            this.thumbnail = new Thumbnail(string);
            return this;
        }

        public EmbedObject setImage(String string) {
            this.image = new Image(string);
            return this;
        }

        public EmbedObject setAuthor(String string, String string2, String string3) {
            this.author = new Author(string, string2, string3);
            return this;
        }

        public EmbedObject addField(String string, String string2, boolean bl) {
            this.fields.add(new Field(string, string2, bl));
            return this;
        }

        private class Footer {
            private String text;
            private String iconUrl;

            private Footer(String string, String string2) {
                this.text = string;
                this.iconUrl = string2;
            }

            private String getText() {
                return this.text;
            }

            private String getIconUrl() {
                return this.iconUrl;
            }
        }

        private class Thumbnail {
            private String url;

            private Thumbnail(String string) {
                this.url = string;
            }

            private String getUrl() {
                return this.url;
            }
        }

        private class Image {
            private String url;

            private Image(String string) {
                this.url = string;
            }

            private String getUrl() {
                return this.url;
            }
        }

        private class Author {
            private String name;
            private String url;
            private String iconUrl;

            private Author(String string, String string2, String string3) {
                this.name = string;
                this.url = string2;
                this.iconUrl = string3;
            }

            private String getName() {
                return this.name;
            }

            private String getUrl() {
                return this.url;
            }

            private String getIconUrl() {
                return this.iconUrl;
            }
        }

        private class Field {
            private String name;
            private String value;
            private boolean inline;

            private Field(String string, String string2, boolean bl) {
                this.name = string;
                this.value = string2;
                this.inline = bl;
            }

            private String getName() {
                return this.name;
            }

            private String getValue() {
                return this.value;
            }

            private boolean isInline() {
                return this.inline;
            }
        }
    }

    public static class Color {
        public int red;
        public int green;
        public int blue;

        public Color(int n2, int n3, int n4) {
            this.red = n2;
            this.green = n3;
            this.blue = n4;
        }
    }
}

