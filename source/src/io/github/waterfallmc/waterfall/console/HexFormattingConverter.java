/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.waterfall.console;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecrell.terminalconsole.TerminalConsoleAppender;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.layout.PatternLayout;
import org.apache.logging.log4j.core.pattern.ConverterKeys;
import org.apache.logging.log4j.core.pattern.LogEventPatternConverter;
import org.apache.logging.log4j.core.pattern.PatternFormatter;
import org.apache.logging.log4j.core.pattern.PatternParser;
import org.apache.logging.log4j.util.PerformanceSensitive;
import org.apache.logging.log4j.util.PropertiesUtil;

@Plugin(name="paperMinecraftFormatting", category="Converter")
@ConverterKeys(value={"paperMinecraftFormatting"})
@PerformanceSensitive(value={"allocation"})
public final class HexFormattingConverter
extends LogEventPatternConverter {
    private static final boolean KEEP_FORMATTING = PropertiesUtil.getProperties().getBooleanProperty("terminal.keepMinecraftFormatting");
    private static final String ANSI_RESET = "\u001b[m";
    private static final char COLOR_CHAR = '\u00a7';
    private static final String LOOKUP = "0123456789abcdefklmnor";
    private static final String RGB_ANSI = "\u001b[38;2;%d;%d;%dm";
    private static final Pattern NAMED_PATTERN = Pattern.compile("\u00a7[0-9a-fk-orA-FK-OR]");
    private static final Pattern RGB_PATTERN = Pattern.compile("\u00a7x(\u00a7[0-9a-fA-F]){6}");
    private static final String[] ansiCodes = new String[]{"\u001b[0;30m", "\u001b[0;34m", "\u001b[0;32m", "\u001b[0;36m", "\u001b[0;31m", "\u001b[0;35m", "\u001b[0;33m", "\u001b[0;37m", "\u001b[0;30;1m", "\u001b[0;34;1m", "\u001b[0;32;1m", "\u001b[0;36;1m", "\u001b[0;31;1m", "\u001b[0;35;1m", "\u001b[0;33;1m", "\u001b[0;37;1m", "\u001b[5m", "\u001b[21m", "\u001b[9m", "\u001b[4m", "\u001b[3m", "\u001b[m"};
    private final boolean ansi;
    private final List<PatternFormatter> formatters;

    protected HexFormattingConverter(List<PatternFormatter> list, boolean bl) {
        super("paperMinecraftFormatting", null);
        this.formatters = list;
        this.ansi = !bl;
    }

    @Override
    public void format(LogEvent logEvent, StringBuilder stringBuilder) {
        int n2;
        int n3 = stringBuilder.length();
        int n4 = this.formatters.size();
        for (n2 = 0; n2 < n4; n2 += 1) {
            this.formatters.get(n2).format(logEvent, stringBuilder);
        }
        if (KEEP_FORMATTING || stringBuilder.length() == n3) {
            return;
        }
        n2 = this.ansi && TerminalConsoleAppender.isAnsiSupported() ? 1 : 0;
        String string = n2 != 0 ? HexFormattingConverter.convertRGBColors(stringBuilder.substring(n3)) : HexFormattingConverter.stripRGBColors(stringBuilder.substring(n3));
        HexFormattingConverter.format(string, stringBuilder, n3, n2 != 0);
    }

    private static String convertRGBColors(String string) {
        Matcher matcher = RGB_PATTERN.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String string2 = matcher.group().replace(String.valueOf('\u00a7'), "").replace('x', '#');
            int n2 = Integer.decode(string2);
            int n3 = n2 >> 16 & 0xFF;
            int n4 = n2 >> 8 & 0xFF;
            int n5 = n2 & 0xFF;
            String string3 = String.format(RGB_ANSI, n3, n4, n5);
            matcher.appendReplacement(stringBuffer, string3);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static String stripRGBColors(String string) {
        Matcher matcher = RGB_PATTERN.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, "");
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    static void format(String string, StringBuilder stringBuilder, int n2, boolean bl) {
        int n3 = string.indexOf(167);
        int n4 = string.length() - 1;
        if (n3 == -1 || n3 == n4) {
            stringBuilder.setLength(n2);
            stringBuilder.append(string);
            if (bl) {
                stringBuilder.append(ANSI_RESET);
            }
            return;
        }
        Matcher matcher = NAMED_PATTERN.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            int n5 = LOOKUP.indexOf(Character.toLowerCase(matcher.group().charAt(1)));
            if (n5 == -1) continue;
            matcher.appendReplacement(stringBuffer, bl ? ansiCodes[n5] : "");
        }
        matcher.appendTail(stringBuffer);
        stringBuilder.setLength(n2);
        stringBuilder.append(stringBuffer.toString());
        if (bl) {
            stringBuilder.append(ANSI_RESET);
        }
    }

    public static HexFormattingConverter newInstance(Configuration configuration, String[] stringArray) {
        if (stringArray.length < 1 || stringArray.length > 2) {
            LOGGER.error("Incorrect number of options on paperMinecraftFormatting. Expected at least 1, max 2 received " + stringArray.length);
            return null;
        }
        if (stringArray[0] == null) {
            LOGGER.error("No pattern supplied on paperMinecraftFormatting");
            return null;
        }
        PatternParser patternParser = PatternLayout.createPatternParser(configuration);
        List<PatternFormatter> list = patternParser.parse(stringArray[0]);
        boolean bl = stringArray.length > 1 && "strip".equals(stringArray[1]);
        return new HexFormattingConverter(list, bl);
    }
}

