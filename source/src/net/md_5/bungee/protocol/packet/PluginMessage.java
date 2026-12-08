/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import io.github.waterfallmc.travertine.protocol.MultiVersionPacketV17;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.util.Arrays;
import java.util.Locale;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PluginMessage
extends MultiVersionPacketV17 {
    public static final Function<String, String> MODERNISE = new Function<String, String>(){

        @Override
        public String apply(String string) {
            if (string.equals("BungeeCord")) {
                return "bungeecord:main";
            }
            if (string.equals("bungeecord:main")) {
                return "BungeeCord";
            }
            if (string.indexOf(58) != -1) {
                return string;
            }
            return "legacy:" + string.toLowerCase(Locale.ROOT);
        }
    };
    private String tag;
    private byte[] data;
    private boolean allowExtendedPacket = false;

    public PluginMessage(String string, ByteBuf byteBuf, boolean bl) {
        this(string, ByteBufUtil.getBytes(byteBuf), bl);
    }

    public void setData(byte[] byArray) {
        this.data = Preconditions.checkNotNull(byArray, "Null data");
    }

    public void setData(ByteBuf byteBuf) {
        Preconditions.checkNotNull(byteBuf, "Null buffer");
        this.setData(ByteBufUtil.getBytes(byteBuf));
    }

    @Override
    public void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.tag = PluginMessage.readString(byteBuf);
        this.data = PluginMessage.v17readArray(byteBuf);
    }

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.tag = n2 >= 393 ? MODERNISE.apply(PluginMessage.readString(byteBuf)) : PluginMessage.readString(byteBuf, 20);
        int n3 = direction == ProtocolConstants.Direction.TO_SERVER ? Short.MAX_VALUE : 0x100000;
        Preconditions.checkArgument(byteBuf.readableBytes() <= n3, "Payload too large");
        this.data = new byte[byteBuf.readableBytes()];
        byteBuf.readBytes(this.data);
    }

    @Override
    public void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        PluginMessage.writeString(this.tag, byteBuf);
        PluginMessage.v17writeArray(this.data, byteBuf, this.allowExtendedPacket);
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        PluginMessage.writeString(n2 >= 393 ? MODERNISE.apply(this.tag) : this.tag, byteBuf);
        byteBuf.writeBytes(this.data);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    public DataInput getStream() {
        return new DataInputStream(new ByteArrayInputStream(this.data));
    }

    public String getTag() {
        return this.tag;
    }

    public byte[] getData() {
        return this.data;
    }

    public boolean isAllowExtendedPacket() {
        return this.allowExtendedPacket;
    }

    public void setTag(String string) {
        this.tag = string;
    }

    public void setAllowExtendedPacket(boolean bl) {
        this.allowExtendedPacket = bl;
    }

    @Override
    public String toString() {
        return "PluginMessage(tag=" + this.getTag() + ", data=" + Arrays.toString(this.getData()) + ", allowExtendedPacket=" + this.isAllowExtendedPacket() + ")";
    }

    public PluginMessage() {
    }

    public PluginMessage(String string, byte[] byArray, boolean bl) {
        this.tag = string;
        this.data = byArray;
        this.allowExtendedPacket = bl;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PluginMessage)) {
            return false;
        }
        PluginMessage pluginMessage = (PluginMessage)object;
        if (!pluginMessage.canEqual(this)) {
            return false;
        }
        if (this.isAllowExtendedPacket() != pluginMessage.isAllowExtendedPacket()) {
            return false;
        }
        String string = this.getTag();
        String string2 = pluginMessage.getTag();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        return Arrays.equals(this.getData(), pluginMessage.getData());
    }

    protected boolean canEqual(Object object) {
        return object instanceof PluginMessage;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        n3 = n3 * 59 + (this.isAllowExtendedPacket() ? 79 : 97);
        String string = this.getTag();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        n3 = n3 * 59 + Arrays.hashCode(this.getData());
        return n3;
    }
}

