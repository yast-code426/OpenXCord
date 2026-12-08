/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import net.md_5.bungee.jni.zlib.BungeeZlib;
import net.md_5.bungee.protocol.MutedCorruptedFrameException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aq
extends MessageToMessageDecoder<ByteBuf> {
    private final int a;
    private final BungeeZlib a;

    public aq(int n2, BungeeZlib bungeeZlib) {
        this.a = n2;
        this.a = bungeeZlib;
    }

    protected void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int n2 = aB.a(byteBuf);
        if (n2 == 0) {
            list.add(byteBuf.retainedSlice());
        } else {
            ByteBuf byteBuf2;
            if (n2 > 0x200000) {
                throw new MutedCorruptedFrameException("Packet exceeds 16MB in size: " + n2);
            }
            if (n2 < this.a) {
                throw new MutedCorruptedFrameException("Packet smaller then threshold " + n2 + " / " + this.a);
            }
            boolean bl = false;
            if (this.a.requiresDirectMemory()) {
                if (!byteBuf.hasMemoryAddress()) {
                    ByteBuf byteBuf3 = channelHandlerContext.alloc().directBuffer(byteBuf.readableBytes());
                    byteBuf3.writeBytes(byteBuf);
                    byteBuf = byteBuf3;
                    bl = true;
                }
                byteBuf2 = channelHandlerContext.alloc().directBuffer(n2);
            } else {
                byteBuf2 = channelHandlerContext.alloc().heapBuffer(n2);
            }
            try {
                this.a.inflate(byteBuf, byteBuf2, n2);
                list.add(byteBuf2);
            }
            catch (Exception exception) {
                byteBuf2.release();
                throw exception;
            }
            finally {
                if (bl) {
                    byteBuf.release();
                }
            }
        }
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.a.free();
    }

    @Override
    protected /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, Object object, List list) throws Exception {
        this.a(channelHandlerContext, (ByteBuf)object, list);
    }
}

