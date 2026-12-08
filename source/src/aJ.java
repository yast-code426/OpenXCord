/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class aJ
implements aK {
    @Override
    public void a(List<aG<?>> list) {
        StringBuilder stringBuilder = new StringBuilder(128);
        stringBuilder.append("Anti-bot Stats> ");
        for (aG<?> aG2 : list) {
            stringBuilder.append(String.format(aG2.a().a(), aG2.a().toString())).append(' ');
        }
        System.out.println(stringBuilder.toString());
    }
}

