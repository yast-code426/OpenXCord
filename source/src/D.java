/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class D {
    private final String[] a;
    private final Map<String, String[]> a = new HashMap();

    public D(String ... stringArray) {
        this.a = stringArray;
    }

    public D a(String string, String ... stringArray) {
        this.a.put(string, stringArray);
        return this;
    }

    public void a(File file) throws IOException {
        if (!file.isFile()) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(250);
        arrayList.addAll(Arrays.asList(this.a));
        Path path = file.toPath();
        Files.lines(path).filter(string -> !string.startsWith("#")).forEach(arrayList::add);
        for (int i2 = this.a.length; i2 < arrayList.size(); ++i2) {
            String string2 = (String)arrayList.get(i2);
            for (Map.Entry entry : this.a.entrySet()) {
                if (!string2.contains((CharSequence)entry.getKey())) continue;
                int n2 = 0;
                for (String string3 : (String[])entry.getValue()) {
                    arrayList.add(i2 + n2++, string3);
                }
                i2 += n2;
            }
        }
        Files.write(path, arrayList, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}

