/*
 * Decompiled with CFR 0.152.
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aL
implements aK {
    private final Map<aH, List<aG<?>>> a;
    private int a = 0;

    @Override
    public void a(List<aG<?>> list) {
        for (aG<?> aG2 : list) {
            this.a.computeIfAbsent(aG2.a(), aH2 -> new ArrayList(120)).add(aG2);
        }
        if (++this.a > 3000) {
            this.a((aI)null);
        }
    }

    @Override
    public void a(aI aI2) {
        if (aI2 != null) {
            aI2.a();
        }
        g.a("Publishing statistics..." + (aI2 != null));
        this.a = 0;
        EnumMap enumMap = new EnumMap(aH.class);
        enumMap.putAll(this.a);
        this.a.clear();
        new Thread(() -> {
            Object object;
            Object object2;
            HashMap<String, Object> hashMap = new HashMap<String, Object>();
            ArrayList<Object> arrayList = new ArrayList<Object>();
            int n2 = 0;
            for (Map.Entry entry : enumMap.entrySet()) {
                if (((List)entry.getValue()).size() <= 0 || !(((aG)((List)entry.getValue()).get(0)).a() instanceof Integer)) continue;
                n2 = Math.max(n2, ((List)entry.getValue()).size());
                object2 = new HashMap<String, String>();
                object = ((aH)((Object)((Object)entry.getKey()))).a();
                object2.put("label", ((aH)((Object)((Object)entry.getKey()))).name());
                object2.put("borderColor", String.format("rgb(%d,%d,%d)", ((Color)object).getRed(), ((Color)object).getGreen(), ((Color)object).getBlue()));
                object2.put("backgroundColor", String.format("rgb(%d,%d,%d)", ((Color)object).getRed(), ((Color)object).getGreen(), ((Color)object).getBlue()));
                object2.put("tension", 0.2);
                object2.put("data", ((List)entry.getValue()).stream().map(aG2 -> (int)((Integer)aG2.a())).collect(Collectors.toList()));
                arrayList.add(object2);
            }
            Object object3 = new int[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                object3[i2] = i2;
            }
            hashMap.put("labels", object3);
            hashMap.put("datasets", arrayList);
            File file = new File(System.currentTimeMillis() + ".json");
            object2 = new GsonBuilder().create();
            try {
                object = new FileWriter(file);
                try {
                    ((Gson)object2).toJson(hashMap, (Appendable)object);
                }
                finally {
                    ((Writer)object).close();
                }
                object = new aR(file, aQ.b, aQ.a);
                ((aR)object).a();
                if (((aR)object).a() == null) {
                    System.out.println("XCord failed to publish your bot attack stats :(");
                } else {
                    String string = "https://stats.xcord.world/?service=" + ((aR)object).a().ordinal() + "&id=" + StringUtils.substringAfterLast(((aR)object).a(), "/");
                    System.out.println("XCord bot stats> " + string);
                    if (aI2 != null) {
                        aI2.a("{stat_url}", string);
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            finally {
                file.delete();
                if (aI2 != null) {
                    aI2.b();
                }
            }
        }).start();
    }
}

