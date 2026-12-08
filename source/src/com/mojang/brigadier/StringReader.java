/*
 * Decompiled with CFR 0.152.
 */
package com.mojang.brigadier;

import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

public class StringReader
implements ImmutableStringReader {
    private static final char SYNTAX_ESCAPE = '\\';
    private static final char SYNTAX_DOUBLE_QUOTE = '\"';
    private static final char SYNTAX_SINGLE_QUOTE = '\'';
    private final String string;
    private int cursor;

    public StringReader(StringReader stringReader) {
        this.string = stringReader.string;
        this.cursor = stringReader.cursor;
    }

    public StringReader(String string) {
        this.string = string;
    }

    @Override
    public String getString() {
        return this.string;
    }

    public void setCursor(int n2) {
        this.cursor = n2;
    }

    @Override
    public int getRemainingLength() {
        return this.string.length() - this.cursor;
    }

    @Override
    public int getTotalLength() {
        return this.string.length();
    }

    @Override
    public int getCursor() {
        return this.cursor;
    }

    @Override
    public String getRead() {
        return this.string.substring(0, this.cursor);
    }

    @Override
    public String getRemaining() {
        return this.string.substring(this.cursor);
    }

    @Override
    public boolean canRead(int n2) {
        return this.cursor + n2 <= this.string.length();
    }

    @Override
    public boolean canRead() {
        return this.canRead(1);
    }

    @Override
    public char peek() {
        return this.string.charAt(this.cursor);
    }

    @Override
    public char peek(int n2) {
        return this.string.charAt(this.cursor + n2);
    }

    public char read() {
        return this.string.charAt(this.cursor++);
    }

    public void skip() {
        ++this.cursor;
    }

    public static boolean isAllowedNumber(char c2) {
        return c2 >= '0' && c2 <= '9' || c2 == '.' || c2 == '-';
    }

    public static boolean isQuotedStringStart(char c2) {
        return c2 == '\"' || c2 == '\'';
    }

    public void skipWhitespace() {
        while (this.canRead() && Character.isWhitespace(this.peek())) {
            this.skip();
        }
    }

    public int readInt() throws CommandSyntaxException {
        int n2 = this.cursor;
        while (this.canRead() && StringReader.isAllowedNumber(this.peek())) {
            this.skip();
        }
        String string = this.string.substring(n2, this.cursor);
        if (string.isEmpty()) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedInt().createWithContext(this);
        }
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cursor = n2;
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidInt().createWithContext(this, string);
        }
    }

    public long readLong() throws CommandSyntaxException {
        int n2 = this.cursor;
        while (this.canRead() && StringReader.isAllowedNumber(this.peek())) {
            this.skip();
        }
        String string = this.string.substring(n2, this.cursor);
        if (string.isEmpty()) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedLong().createWithContext(this);
        }
        try {
            return Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cursor = n2;
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidLong().createWithContext(this, string);
        }
    }

    public double readDouble() throws CommandSyntaxException {
        int n2 = this.cursor;
        while (this.canRead() && StringReader.isAllowedNumber(this.peek())) {
            this.skip();
        }
        String string = this.string.substring(n2, this.cursor);
        if (string.isEmpty()) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedDouble().createWithContext(this);
        }
        try {
            return Double.parseDouble(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cursor = n2;
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidDouble().createWithContext(this, string);
        }
    }

    public float readFloat() throws CommandSyntaxException {
        int n2 = this.cursor;
        while (this.canRead() && StringReader.isAllowedNumber(this.peek())) {
            this.skip();
        }
        String string = this.string.substring(n2, this.cursor);
        if (string.isEmpty()) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedFloat().createWithContext(this);
        }
        try {
            return Float.parseFloat(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cursor = n2;
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidFloat().createWithContext(this, string);
        }
    }

    public static boolean isAllowedInUnquotedString(char c2) {
        return c2 >= '0' && c2 <= '9' || c2 >= 'A' && c2 <= 'Z' || c2 >= 'a' && c2 <= 'z' || c2 == '_' || c2 == '-' || c2 == '.' || c2 == '+';
    }

    public String readUnquotedString() {
        int n2 = this.cursor;
        while (this.canRead() && StringReader.isAllowedInUnquotedString(this.peek())) {
            this.skip();
        }
        return this.string.substring(n2, this.cursor);
    }

    public String readQuotedString() throws CommandSyntaxException {
        if (!this.canRead()) {
            return "";
        }
        char c2 = this.peek();
        if (!StringReader.isQuotedStringStart(c2)) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedStartOfQuote().createWithContext(this);
        }
        this.skip();
        return this.readStringUntil(c2);
    }

    public String readStringUntil(char c2) throws CommandSyntaxException {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        while (this.canRead()) {
            char c3 = this.read();
            if (bl) {
                if (c3 == c2 || c3 == '\\') {
                    stringBuilder.append(c3);
                    bl = false;
                    continue;
                }
                this.setCursor(this.getCursor() - 1);
                throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidEscape().createWithContext(this, String.valueOf(c3));
            }
            if (c3 == '\\') {
                bl = true;
                continue;
            }
            if (c3 == c2) {
                return stringBuilder.toString();
            }
            stringBuilder.append(c3);
        }
        throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedEndOfQuote().createWithContext(this);
    }

    public String readString() throws CommandSyntaxException {
        if (!this.canRead()) {
            return "";
        }
        char c2 = this.peek();
        if (StringReader.isQuotedStringStart(c2)) {
            this.skip();
            return this.readStringUntil(c2);
        }
        return this.readUnquotedString();
    }

    public boolean readBoolean() throws CommandSyntaxException {
        int n2 = this.cursor;
        String string = this.readString();
        if (string.isEmpty()) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedBool().createWithContext(this);
        }
        if (string.equals("true")) {
            return true;
        }
        if (string.equals("false")) {
            return false;
        }
        this.cursor = n2;
        throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidBool().createWithContext(this, string);
    }

    public void expect(char c2) throws CommandSyntaxException {
        if (!this.canRead() || this.peek() != c2) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerExpectedSymbol().createWithContext(this, String.valueOf(c2));
        }
        this.skip();
    }
}

