/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.log4j;

import java.util.Map;
import java.util.MissingResourceException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.jul.LevelTranslator;
import org.apache.logging.log4j.message.MessageFormatMessage;

class Log4JLogHandler
extends Handler {
    private final Map<String, Logger> cache = new ConcurrentHashMap<String, Logger>();

    Log4JLogHandler() {
    }

    @Override
    public void publish(LogRecord logRecord) {
        if (!this.isLoggable(logRecord)) {
            return;
        }
        Logger logger = this.cache.computeIfAbsent(logRecord.getLoggerName() == null ? "" : logRecord.getLoggerName(), LogManager::getLogger);
        String string = logRecord.getMessage();
        if (logRecord.getResourceBundle() != null) {
            try {
                string = logRecord.getResourceBundle().getString(string);
            }
            catch (MissingResourceException missingResourceException) {
                // empty catch block
            }
        }
        Level level = LevelTranslator.toLevel(logRecord.getLevel());
        if (logRecord.getParameters() != null && logRecord.getParameters().length > 0) {
            logger.log(level, new MessageFormatMessage(string, logRecord.getParameters()), logRecord.getThrown());
        } else {
            logger.log(level, string, logRecord.getThrown());
        }
    }

    @Override
    public void flush() {
    }

    @Override
    public void close() {
    }
}

