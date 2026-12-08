/*
 * Decompiled with CFR 0.152.
 */
package io.github.waterfallmc.travertine.protocol;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public abstract class MultiVersionPacketV17
extends DefinedPacket {
    protected void v17Read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.v17Read(byteBuf);
    }

    @Override
    public void read0(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        switch (n2) {
            case 4: 
            case 5: {
                this.v17Read(byteBuf, direction, n2);
                break;
            }
            default: {
                this.read(byteBuf, direction, n2);
            }
        }
    }

    @Override
    public void read0(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        switch (n2) {
            case 4: 
            case 5: {
                this.v17Read(byteBuf, direction, n2);
                break;
            }
            default: {
                this.read(byteBuf, protocol, direction, n2);
            }
        }
    }

    protected void v17Write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.v17Write(byteBuf);
    }

    @Override
    public void write0(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        switch (n2) {
            case 4: 
            case 5: {
                this.v17Write(byteBuf, direction, n2);
                break;
            }
            default: {
                this.write(byteBuf, direction, n2);
            }
        }
    }

    @Override
    public void write0(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        switch (n2) {
            case 4: 
            case 5: {
                this.v17Write(byteBuf, direction, n2);
                break;
            }
            default: {
                this.write(byteBuf, protocol, direction, n2);
            }
        }
    }

    protected void v17Read(ByteBuf byteBuf) {
        throw new UnsupportedOperationException("Packet must implement read method");
    }

    protected void v17Write(ByteBuf byteBuf) {
        throw new UnsupportedOperationException("Packet must implement write method");
    }

    public static void v17writeArray(byte[] byArray, ByteBuf byteBuf, boolean bl) {
        if (bl) {
            Preconditions.checkArgument(byArray.length <= 2097050, "Cannot send array longer than 2097050 (got %s bytes)", byArray.length);
        } else {
            Preconditions.checkArgument(byArray.length <= Short.MAX_VALUE, "Cannot send array longer than Short.MAX_VALUE (got %s bytes)", byArray.length);
        }
        MultiVersionPacketV17.writeVarShort(byteBuf, byArray.length);
        byteBuf.writeBytes(byArray);
    }

    public static byte[] v17readArray(ByteBuf byteBuf) {
        int n2 = MultiVersionPacketV17.readVarShort(byteBuf);
        Preconditions.checkArgument(n2 <= 2097050, "Cannot receive array longer than 2097050 (got %s bytes)", n2);
        byte[] byArray = new byte[n2];
        byteBuf.readBytes(byArray);
        return byArray;
    }
}

