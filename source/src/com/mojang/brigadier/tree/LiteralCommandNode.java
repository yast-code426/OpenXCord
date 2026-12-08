/*
 * Decompiled with CFR 0.152.
 */
package com.mojang.brigadier.tree;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.RedirectModifier;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.CommandNode;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class LiteralCommandNode<S>
extends CommandNode<S> {
    private final String literal;
    private final String literalLowerCase;

    public LiteralCommandNode(String string, Command<S> command, Predicate<S> predicate, CommandNode<S> commandNode, RedirectModifier<S> redirectModifier, boolean bl) {
        super(command, predicate, commandNode, redirectModifier, bl);
        this.literal = string;
        this.literalLowerCase = string.toLowerCase(Locale.ROOT);
    }

    public String getLiteral() {
        return this.literal;
    }

    @Override
    public String getName() {
        return this.literal;
    }

    @Override
    public void parse(StringReader stringReader, CommandContextBuilder<S> commandContextBuilder) throws CommandSyntaxException {
        int n2 = stringReader.getCursor();
        int n3 = this.parse(stringReader);
        if (n3 > -1) {
            commandContextBuilder.withNode(this, StringRange.between(n2, n3));
            return;
        }
        throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect().createWithContext(stringReader, this.literal);
    }

    private int parse(StringReader stringReader) {
        int n2 = stringReader.getCursor();
        if (stringReader.canRead(this.literal.length())) {
            int n3 = n2 + this.literal.length();
            if (stringReader.getString().substring(n2, n3).equals(this.literal)) {
                stringReader.setCursor(n3);
                if (!stringReader.canRead() || stringReader.peek() == ' ') {
                    return n3;
                }
                stringReader.setCursor(n2);
            }
        }
        return -1;
    }

    @Override
    public CompletableFuture<Suggestions> listSuggestions(CommandContext<S> commandContext, SuggestionsBuilder suggestionsBuilder) {
        if (this.literalLowerCase.startsWith(suggestionsBuilder.getRemainingLowerCase())) {
            return suggestionsBuilder.suggest(this.literal).buildFuture();
        }
        return Suggestions.empty();
    }

    @Override
    public boolean isValidInput(String string) {
        return this.parse(new StringReader(string)) > -1;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof LiteralCommandNode)) {
            return false;
        }
        LiteralCommandNode literalCommandNode = (LiteralCommandNode)object;
        if (!this.literal.equals(literalCommandNode.literal)) {
            return false;
        }
        return super.equals(object);
    }

    @Override
    public String getUsageText() {
        return this.literal;
    }

    @Override
    public int hashCode() {
        int n2 = this.literal.hashCode();
        n2 = 31 * n2 + super.hashCode();
        return n2;
    }

    public LiteralArgumentBuilder<S> createBuilder() {
        LiteralArgumentBuilder literalArgumentBuilder = LiteralArgumentBuilder.literal(this.literal);
        literalArgumentBuilder.requires(this.getRequirement());
        literalArgumentBuilder.forward(this.getRedirect(), this.getRedirectModifier(), this.isFork());
        if (this.getCommand() != null) {
            literalArgumentBuilder.executes(this.getCommand());
        }
        return literalArgumentBuilder;
    }

    @Override
    protected String getSortedKey() {
        return this.literal;
    }

    @Override
    public Collection<String> getExamples() {
        return Collections.singleton(this.literal);
    }

    public String toString() {
        return "<literal " + this.literal + ">";
    }
}

