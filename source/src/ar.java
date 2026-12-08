/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.md_5.bungee.jni.zlib.BungeeZlib;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ar
extends MessageToByteEncoder<ByteBuf> {
    private final int a;
    private final BungeeZlib a;

    public ar(int n2, BungeeZlib bungeeZlib) {
        this.a = n2;
        this.a = bungeeZlib;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int n2 = byteBuf.readableBytes();
        if (n2 < this.a) {
            aB.a(byteBuf2, 0);
            byteBuf2.writeBytes(byteBuf);
        } else {
            aB.a(byteBuf2, n2);
            boolean bl = false;
            if (this.a.requiresDirectMemory() && !byteBuf.hasMemoryAddress()) {
                ByteBuf byteBuf3 = channelHandlerContext.alloc().directBuffer(byteBuf.readableBytes());
                byteBuf3.writeBytes(byteBuf);
                byteBuf = byteBuf3;
                bl = true;
            }
            try {
                this.a.deflate(byteBuf, byteBuf2);
            }
            finally {
                if (bl) {
                    byteBuf.release();
                }
            }
        }
    }

    protected ByteBuf a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean bl) throws Exception {
        if (this.a.requiresDirectMemory()) {
            return channelHandlerContext.alloc().directBuffer(byteBuf.readableBytes() + 1);
        }
        return channelHandlerContext.alloc().heapBuffer(byteBuf.readableBytes() + 1);
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.a.free();
    }

    @Override
    protected /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, Object object, ByteBuf byteBuf) throws Exception {
        this.a(channelHandlerContext, (ByteBuf)object, byteBuf);
    }

    @Override
    protected /* synthetic */ ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, Object object, boolean bl) throws Exception {
        return this.a(channelHandlerContext, (ByteBuf)object, bl);
    }
}

