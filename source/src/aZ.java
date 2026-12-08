/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Iterator;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aZ
extends at<String, Long>
implements bb {
    public aZ(File file) {
        super(file);
    }

    @Override
    private String a(String string, String string2) {
        return string2 + ":" + string;
    }

    @Override
    public boolean a(String string, String string2) {
        return this.a(this.a(string, string2)) != null;
    }

    @Override
    public boolean a(String string, String string2, long l2) {
        return this.a(this.a(string, string2), l2) == null;
    }

    @Override
    public int a(long l2) {
        int n2 = 0;
        Iterator iterator = this.a().entrySet().iterator();
        while (iterator.hasNext()) {
            if ((Long)iterator.next().getValue() >= l2) continue;
            iterator.remove();
            ++n2;
        }
        return n2;
    }
}

