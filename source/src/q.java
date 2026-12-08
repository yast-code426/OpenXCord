/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.packet.Chat;
import net.md_5.bungee.protocol.packet.SystemChat;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class q {
    private final Chat a;
    private final SystemChat a;

    public q(List<BaseComponent> list) {
        BaseComponent[] baseComponentArray = list.toArray(new BaseComponent[0]);
        String string = ComponentSerializer.toString(baseComponentArray);
        BaseComponent baseComponent = ComponentSerializer.deserialize(string);
        this.a = new Chat(string);
        this.a = new SystemChat(baseComponent, ChatMessageType.SYSTEM.ordinal());
    }

    public DefinedPacket a(int n2) {
        if (n2 < 759) {
            return this.a;
        }
        return this.a;
    }
}

