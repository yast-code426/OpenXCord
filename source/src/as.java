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
public class as
extends MessageToByteEncoder<ByteBuf> {
    private int a;
    private final BungeeZlib a;

    public as(int n2, BungeeZlib bungeeZlib) {
        this.a = n2;
        this.a = bungeeZlib;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int n2 = byteBuf.readableBytes();
        if (n2 < this.a) {
            aB.a(byteBuf2, n2 + 1);
            aB.a(byteBuf2, 0);
            byteBuf2.writeBytes(byteBuf);
        } else {
            aB.b(byteBuf2, 0);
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
            int n3 = byteBuf2.readableBytes();
            int n4 = byteBuf2.writerIndex();
            byteBuf2.writerIndex(0);
            aB.b(byteBuf2, n3 - 3);
            byteBuf2.writerIndex(n4);
        }
    }

    protected ByteBuf a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean bl) throws Exception {
        int n2 = byteBuf.readableBytes();
        int n3 = n2 < this.a ? ++n2 + aB.a(n2) : n2 + 2 + aB.a(n2);
        return this.a.requiresDirectMemory() ? channelHandlerContext.alloc().directBuffer(n3) : channelHandlerContext.alloc().heapBuffer(n3);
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

