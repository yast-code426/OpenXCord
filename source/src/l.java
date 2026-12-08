/*
 * Decompiled with CFR 0.152.
 */
import java.util.logging.Filter;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import net.md_5.bungee.BungeeCord;

public class l
implements Filter,
t {
    @Override
    public boolean isLoggable(LogRecord logRecord) {
        for (String string : g.a().a()) {
            if (!logRecord.getMessage().contains(string)) continue;
            return false;
        }
        if (logRecord.getParameters() != null && logRecord.getParameters().length > 0) {
            for (Object object : logRecord.getParameters()) {
                if (object == null) continue;
                for (String string : g.a().a()) {
                    if (!object.toString().contains(string)) continue;
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void a() throws Exception {
        Logger logger = BungeeCord.getInstance().getLogger();
        if (logger.getFilter() instanceof l) {
            if (!g.a().ag()) {
                logger.setFilter(null);
            }
        } else if (g.a().ag()) {
            logger.setFilter(this);
        }
    }
}

