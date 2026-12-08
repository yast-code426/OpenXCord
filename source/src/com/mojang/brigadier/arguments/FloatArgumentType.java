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

public class FloatArgumentType
implements ArgumentType<Float> {
    private static final Collection<String> EXAMPLES = Arrays.asList("0", "1.2", ".5", "-1", "-.5", "-1234.56");
    private final float minimum;
    private final float maximum;

    private FloatArgumentType(float f2, float f3) {
        this.minimum = f2;
        this.maximum = f3;
    }

    public static FloatArgumentType floatArg() {
        return FloatArgumentType.floatArg(-3.4028235E38f);
    }

    public static FloatArgumentType floatArg(float f2) {
        return FloatArgumentType.floatArg(f2, Float.MAX_VALUE);
    }

    public static FloatArgumentType floatArg(float f2, float f3) {
        return new FloatArgumentType(f2, f3);
    }

    public static float getFloat(CommandContext<?> commandContext, String string) {
        return commandContext.getArgument(string, Float.class).floatValue();
    }

    public float getMinimum() {
        return this.minimum;
    }

    public float getMaximum() {
        return this.maximum;
    }

    @Override
    public Float parse(StringReader stringReader) throws CommandSyntaxException {
        int n2 = stringReader.getCursor();
        float f2 = stringReader.readFloat();
        if (f2 < this.minimum) {
            stringReader.setCursor(n2);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.floatTooLow().createWithContext(stringReader, Float.valueOf(f2), Float.valueOf(this.minimum));
        }
        if (f2 > this.maximum) {
            stringReader.setCursor(n2);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.floatTooHigh().createWithContext(stringReader, Float.valueOf(f2), Float.valueOf(this.maximum));
        }
        return Float.valueOf(f2);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof FloatArgumentType)) {
            return false;
        }
        FloatArgumentType floatArgumentType = (FloatArgumentType)object;
        return this.maximum == floatArgumentType.maximum && this.minimum == floatArgumentType.minimum;
    }

    public int hashCode() {
        return (int)(31.0f * this.minimum + this.maximum);
    }

    public String toString() {
        if (this.minimum == -3.4028235E38f && this.maximum == Float.MAX_VALUE) {
            return "float()";
        }
        if (this.maximum == Float.MAX_VALUE) {
            return "float(" + this.minimum + ")";
        }
        return "float(" + this.minimum + ", " + this.maximum + ")";
    }

    @Override
    public Collection<String> getExamples() {
        return EXAMPLES;
    }
}

