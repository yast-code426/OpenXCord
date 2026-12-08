/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee.api;

import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.imageio.ImageIO;
import lombok.NonNull;

public class Favicon {
    private static final TypeAdapter<Favicon> FAVICON_TYPE_ADAPTER = new TypeAdapter<Favicon>(){

        @Override
        public void write(JsonWriter jsonWriter, Favicon favicon) throws IOException {
            TypeAdapters.STRING.write(jsonWriter, favicon == null ? null : favicon.getEncoded());
        }

        @Override
        public Favicon read(JsonReader jsonReader) throws IOException {
            String string = TypeAdapters.STRING.read(jsonReader);
            return string == null ? null : Favicon.create(string);
        }
    };
    @NonNull
    private final String encoded;

    public static TypeAdapter<Favicon> getFaviconTypeAdapter() {
        return FAVICON_TYPE_ADAPTER;
    }

    public static Favicon create(BufferedImage bufferedImage) {
        byte[] byArray;
        Object object;
        Preconditions.checkArgument(bufferedImage != null, "image is null");
        if (bufferedImage.getWidth() != 64 || bufferedImage.getHeight() != 64) {
            throw new IllegalArgumentException("Server icon must be exactly 64x64 pixels");
        }
        try {
            object = new ByteArrayOutputStream();
            ImageIO.write((RenderedImage)bufferedImage, "PNG", (OutputStream)object);
            byArray = ((ByteArrayOutputStream)object).toByteArray();
        }
        catch (IOException iOException) {
            throw new AssertionError((Object)iOException);
        }
        object = "data:image/png;base64," + BaseEncoding.base64().encode(byArray);
        if (((String)object).length() > Short.MAX_VALUE) {
            throw new IllegalArgumentException("Favicon file too large for server to process");
        }
        return new Favicon((String)object);
    }

    @Deprecated
    public static Favicon create(String string) {
        return new Favicon(string);
    }

    private Favicon(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("encoded is marked non-null but is null");
        }
        this.encoded = string;
    }

    @NonNull
    public String getEncoded() {
        return this.encoded;
    }
}

