/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.log4j;

import io.github.waterfallmc.waterfall.log4j.Log4JLogHandler;
import java.util.logging.Handler;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.io.IoBuilder;

public final class WaterfallLogger {
    private WaterfallLogger() {
    }

    public static java.util.logging.Logger create() {
        Logger logger = LogManager.getRootLogger();
        System.setOut(IoBuilder.forLogger(logger).setLevel(Level.INFO).buildPrintStream());
        System.setErr(IoBuilder.forLogger(logger).setLevel(Level.ERROR).buildPrintStream());
        java.util.logging.Logger logger2 = java.util.logging.Logger.getLogger("");
        logger2.setUseParentHandlers(false);
        for (Handler handler : logger2.getHandlers()) {
            logger2.removeHandler(handler);
        }
        logger2.setLevel(java.util.logging.Level.ALL);
        logger2.addHandler(new Log4JLogHandler());
        return java.util.logging.Logger.getLogger("BungeeCord");
    }
}

