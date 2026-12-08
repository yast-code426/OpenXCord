/*
 * Decompiled with CFR 0.152.
 */
import java.lang.management.ManagementFactory;
import java.util.function.Supplier;
import javax.management.Attribute;
import javax.management.AttributeList;
import javax.management.ObjectName;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aF
implements Supplier<Integer> {
    private boolean a = true;

    private double a() {
        if (this.a) {
            try {
                Attribute attribute;
                Double d2;
                ObjectName objectName = ObjectName.getInstance("java.lang:type=OperatingSystem");
                AttributeList attributeList = ManagementFactory.getPlatformMBeanServer().getAttributes(objectName, new String[]{"ProcessCpuLoad"});
                if (!attributeList.isEmpty() && (d2 = (Double)(attribute = (Attribute)attributeList.get(0)).getValue()) > 0.0) {
                    return (double)((int)(d2 * 1000.0)) / 10.0;
                }
            }
            catch (Exception exception) {
                this.a = false;
            }
        }
        return 0.0;
    }

    public Integer a() {
        return (int)this.a();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.a();
    }
}

