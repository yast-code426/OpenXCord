/*
 * Decompiled with CFR 0.152.
 */
package com.mojang.brigadier.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Arrays;
import java.util.Collection;

public class LongArgumentType
implements ArgumentType<Long> {
    private static final Collection<String> EXAMPLES = Arrays.asList("0", "123", "-123");
    private final long minimum;
    private final long maximum;

    private LongArgumentType(long l2, long l3) {
        this.minimum = l2;
        this.maximum = l3;
    }

    public static LongArgumentType longArg() {
        return LongArgumentType.longArg(Long.MIN_VALUE);
    }

    public static LongArgumentType longArg(long l2) {
        return LongArgumentType.longArg(l2, Long.MAX_VALUE);
    }

    public static LongArgumentType longArg(long l2, long l3) {
        return new LongArgumentType(l2, l3);
    }

    public static long getLong(CommandContext<?> commandContext, String string) {
        return commandContext.getArgument(string, Long.TYPE);
    }

    public long getMinimum() {
        return this.minimum;
    }

    public long getMaximum() {
        return this.maximum;
    }

    @Override
    public Long parse(StringReader stringReader) throws CommandSyntaxException {
        int n2 = stringReader.getCursor();
        long l2 = stringReader.readLong();
        if (l2 < this.minimum) {
            stringReader.setCursor(n2);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.longTooLow().createWithContext(stringReader, l2, this.minimum);
        }
        if (l2 > this.maximum) {
            stringReader.setCursor(n2);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.longTooHigh().createWithContext(stringReader, l2, this.maximum);
        }
        return l2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof LongArgumentType)) {
            return false;
        }
        LongArgumentType longArgumentType = (LongArgumentType)object;
        return this.maximum == longArgumentType.maximum && this.minimum == longArgumentType.minimum;
    }

    public int hashCode() {
        return 31 * Long.hashCode(this.minimum) + Long.hashCode(this.maximum);
    }

    public String toString() {
        if (this.minimum == Long.MIN_VALUE && this.maximum == Long.MAX_VALUE) {
            return "longArg()";
        }
        if (this.maximum == Long.MAX_VALUE) {
            return "longArg(" + this.minimum + ")";
        }
        return "longArg(" + this.minimum + ", " + this.maximum + ")";
    }

    @Override
    public Collection<String> getExamples() {
        return EXAMPLES;
    }
}

