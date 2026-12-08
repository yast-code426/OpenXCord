/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.util;

import com.google.common.base.Preconditions;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ScoreComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.score.Score;

public final class ChatComponentTransformer {
    private static final ChatComponentTransformer INSTANCE = new ChatComponentTransformer();
    private static final Pattern SELECTOR_PATTERN = Pattern.compile("^@([pares])(?:\\[([^ ]*)\\])?$");

    public BaseComponent legacyHoverTransform(ProxiedPlayer proxiedPlayer, BaseComponent baseComponent) {
        if (proxiedPlayer.getPendingConnection().getVersion() < 735) {
            if (baseComponent.getHoverEvent() == null || baseComponent.getHoverEvent().isLegacy()) {
                return baseComponent;
            }
            baseComponent = baseComponent.duplicate();
            baseComponent.getHoverEvent().setLegacy(true);
            if (baseComponent.getHoverEvent().getContents().size() > 1) {
                Content content = baseComponent.getHoverEvent().getContents().get(0);
                baseComponent.getHoverEvent().getContents().clear();
                baseComponent.getHoverEvent().getContents().add(content);
            }
        }
        return baseComponent;
    }

    public static ChatComponentTransformer getInstance() {
        return INSTANCE;
    }

    public BaseComponent transform(ProxiedPlayer proxiedPlayer, BaseComponent baseComponent) {
        return this.transform(proxiedPlayer, false, baseComponent);
    }

    public BaseComponent transform(ProxiedPlayer proxiedPlayer, boolean bl, BaseComponent baseComponent2) {
        if (baseComponent2 == null) {
            return new TextComponent("");
        }
        if (bl) {
            baseComponent2 = this.legacyHoverTransform(proxiedPlayer, baseComponent2);
        }
        if (baseComponent2.getExtra() != null && !baseComponent2.getExtra().isEmpty()) {
            List<BaseComponent> list = baseComponent2.getExtra().stream().map(baseComponent -> this.transform(proxiedPlayer, bl, (BaseComponent)baseComponent)).collect(Collectors.toList());
            baseComponent2.setExtra(list);
        }
        if (baseComponent2 instanceof ScoreComponent) {
            this.transformScoreComponent(proxiedPlayer, (ScoreComponent)baseComponent2);
        }
        return baseComponent2;
    }

    private void transformScoreComponent(ProxiedPlayer proxiedPlayer, ScoreComponent scoreComponent) {
        Score score;
        Preconditions.checkArgument(!this.isSelectorPattern(scoreComponent.getName()), "Cannot transform entity selector patterns");
        if (scoreComponent.getValue() != null && !scoreComponent.getValue().isEmpty()) {
            return;
        }
        if (scoreComponent.getName().equals("*")) {
            scoreComponent.setName(proxiedPlayer.getName());
        }
        if (proxiedPlayer.getScoreboard().getObjective(scoreComponent.getObjective()) != null && (score = proxiedPlayer.getScoreboard().getScore(scoreComponent.getName())) != null) {
            scoreComponent.setValue(Integer.toString(score.getValue()));
        }
    }

    public boolean isSelectorPattern(String string) {
        return SELECTOR_PATTERN.matcher(string).matches();
    }

    private ChatComponentTransformer() {
    }
}

