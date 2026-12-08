/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import io.netty.buffer.ByteBuf;
import java.util.LinkedList;
import java.util.List;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TabCompleteResponse
extends DefinedPacket {
    private int transactionId;
    private Suggestions suggestions;
    private List<String> commands;

    public TabCompleteResponse(int n2, Suggestions suggestions) {
        this.transactionId = n2;
        this.suggestions = suggestions;
    }

    public TabCompleteResponse(List<String> list) {
        this.commands = list;
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 393) {
            this.transactionId = TabCompleteResponse.readVarInt(byteBuf);
            int n3 = TabCompleteResponse.readVarInt(byteBuf);
            int n4 = TabCompleteResponse.readVarInt(byteBuf);
            StringRange stringRange = StringRange.between(n3, n3 + n4);
            int n5 = TabCompleteResponse.readVarInt(byteBuf);
            LinkedList<Suggestion> linkedList = new LinkedList<Suggestion>();
            for (int i2 = 0; i2 < n5; ++i2) {
                String string = TabCompleteResponse.readString(byteBuf);
                BaseComponent baseComponent = byteBuf.readBoolean() ? TabCompleteResponse.readBaseComponent(byteBuf, n2) : null;
                linkedList.add(new Suggestion(stringRange, string, baseComponent != null ? new ComponentMessage(baseComponent) : null));
            }
            this.suggestions = new Suggestions(stringRange, linkedList);
        } else {
            this.commands = TabCompleteResponse.readStringArray(byteBuf);
        }
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        if (n2 >= 393) {
            TabCompleteResponse.writeVarInt(this.transactionId, byteBuf);
            TabCompleteResponse.writeVarInt(this.suggestions.getRange().getStart(), byteBuf);
            TabCompleteResponse.writeVarInt(this.suggestions.getRange().getLength(), byteBuf);
            TabCompleteResponse.writeVarInt(this.suggestions.getList().size(), byteBuf);
            for (Suggestion suggestion : this.suggestions.getList()) {
                TabCompleteResponse.writeString(suggestion.getText(), byteBuf);
                byteBuf.writeBoolean(suggestion.getTooltip() != null);
                if (suggestion.getTooltip() == null) continue;
                TabCompleteResponse.writeBaseComponent(((ComponentMessage)suggestion.getTooltip()).getComponent(), byteBuf, n2);
            }
        } else {
            TabCompleteResponse.writeStringArray(this.commands, byteBuf);
        }
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public int getTransactionId() {
        return this.transactionId;
    }

    public Suggestions getSuggestions() {
        return this.suggestions;
    }

    public List<String> getCommands() {
        return this.commands;
    }

    public void setTransactionId(int n2) {
        this.transactionId = n2;
    }

    public void setSuggestions(Suggestions suggestions) {
        this.suggestions = suggestions;
    }

    public void setCommands(List<String> list) {
        this.commands = list;
    }

    @Override
    public String toString() {
        return "TabCompleteResponse(transactionId=" + this.getTransactionId() + ", suggestions=" + this.getSuggestions() + ", commands=" + this.getCommands() + ")";
    }

    public TabCompleteResponse() {
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TabCompleteResponse)) {
            return false;
        }
        TabCompleteResponse tabCompleteResponse = (TabCompleteResponse)object;
        if (!tabCompleteResponse.canEqual(this)) {
            return false;
        }
        if (this.getTransactionId() != tabCompleteResponse.getTransactionId()) {
            return false;
        }
        Suggestions suggestions = this.getSuggestions();
        Suggestions suggestions2 = tabCompleteResponse.getSuggestions();
        if (suggestions == null ? suggestions2 != null : !((Object)suggestions).equals(suggestions2)) {
            return false;
        }
        List<String> list = this.getCommands();
        List<String> list2 = tabCompleteResponse.getCommands();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof TabCompleteResponse;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + this.getTransactionId();
        Suggestions suggestions = this.getSuggestions();
        n3 = n3 * 59 + (suggestions == null ? 43 : ((Object)suggestions).hashCode());
        List<String> list = this.getCommands();
        n3 = n3 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n3;
    }

    private static class ComponentMessage
    implements Message {
        private final BaseComponent component;

        @Override
        public String getString() {
            return this.component.toPlainText();
        }

        public ComponentMessage(BaseComponent baseComponent) {
            this.component = baseComponent;
        }

        public BaseComponent getComponent() {
            return this.component;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ComponentMessage)) {
                return false;
            }
            ComponentMessage componentMessage = (ComponentMessage)object;
            if (!componentMessage.canEqual(this)) {
                return false;
            }
            BaseComponent baseComponent = this.getComponent();
            BaseComponent baseComponent2 = componentMessage.getComponent();
            return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof ComponentMessage;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            BaseComponent baseComponent = this.getComponent();
            n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
            return n3;
        }

        public String toString() {
            return "TabCompleteResponse.ComponentMessage(component=" + this.getComponent() + ")";
        }
    }
}

