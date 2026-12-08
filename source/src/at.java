/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class at<K, V>
implements Serializable {
    protected transient File a;
    protected final Map<K, V> a = new ConcurrentHashMap();

    public at(File file) {
        this.a = file;
    }

    public at() {
    }

    public void a(File file) {
        this.a = file;
    }

    public Map<K, V> a() {
        return this.a;
    }

    public V a(K k2, V v2) {
        return this.a.put(k2, v2);
    }

    public V a(K k2) {
        return this.a.get(k2);
    }

    public int a() {
        return this.a.size();
    }

    public void a() throws IOException {
        if (this.a != null) {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.a));){
                objectOutputStream.writeObject(this);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

