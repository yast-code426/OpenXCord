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

public class IntegerArgumentType
implements ArgumentType<Integer> {
    private static final Collection<String> EXAMPLES = Arrays.asList("0", "123", "-123");
    private final int minimum;
    private final int maximum;

    private IntegerArgumentType(int n2, int n3) {
        this.minimum = n2;
        this.maximum = n3;
    }

    public static IntegerArgumentType integer() {
        return IntegerArgumentType.integer(Integer.MIN_VALUE);
    }

    public static IntegerArgumentType integer(int n2) {
        return IntegerArgumentType.integer(n2, Integer.MAX_VALUE);
    }

    public static IntegerArgumentType integer(int n2, int n3) {
        return new IntegerArgumentType(n2, n3);
    }

    public static int getInteger(CommandContext<?> commandContext, String string) {
        return commandContext.getArgument(string, Integer.TYPE);
    }

    public int getMinimum() {
        return this.minimum;
    }

    public int getMaximum() {
        return this.maximum;
    }

    @Override
    public Integer parse(StringReader stringReader) throws CommandSyntaxException {
        int n2 = stringReader.getCursor();
        int n3 = stringReader.readInt();
        if (n3 < this.minimum) {
            stringReader.setCursor(n2);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.integerTooLow().createWithContext(stringReader, n3, this.minimum);
        }
        if (n3 > this.maximum) {
            stringReader.setCursor(n2);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.integerTooHigh().createWithContext(stringReader, n3, this.maximum);
        }
        return n3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof IntegerArgumentType)) {
            return false;
        }
        IntegerArgumentType integerArgumentType = (IntegerArgumentType)object;
        return this.maximum == integerArgumentType.maximum && this.minimum == integerArgumentType.minimum;
    }

    public int hashCode() {
        return 31 * this.minimum + this.maximum;
    }

    public String toString() {
        if (this.minimum == Integer.MIN_VALUE && this.maximum == Integer.MAX_VALUE) {
            return "integer()";
        }
        if (this.maximum == Integer.MAX_VALUE) {
            return "integer(" + this.minimum + ")";
        }
        return "integer(" + this.minimum + ", " + this.maximum + ")";
    }

    @Override
    public Collection<String> getExamples() {
        return EXAMPLES;
    }
}

