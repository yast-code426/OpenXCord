/*
 * Decompiled with CFR 0.152.
 */
package com.mojang.brigadier.context;

import com.mojang.brigadier.context.StringRange;
import java.util.Objects;

public class ParsedArgument<S, T> {
    private final StringRange range;
    private final T result;

    public ParsedArgument(int n2, int n3, T t2) {
        this.range = StringRange.between(n2, n3);
        this.result = t2;
    }

    public StringRange getRange() {
        return this.range;
    }

    public T getResult() {
        return this.result;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ParsedArgument)) {
            return false;
        }
        ParsedArgument parsedArgument = (ParsedArgument)object;
        return Objects.equals(this.range, parsedArgument.range) && Objects.equals(this.result, parsedArgument.result);
    }

    public int hashCode() {
        return Objects.hash(this.range, this.result);
    }
}

