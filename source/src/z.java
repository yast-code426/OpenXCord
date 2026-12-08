/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;
import net.md_5.bungee.protocol.MutedCorruptedFrameException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class z
extends ByteToMessageDecoder {
    private static final MutedCorruptedFrameException a = new MutedCorruptedFrameException("Frame broken length");
    private static final MutedCorruptedFrameException b = new MutedCorruptedFrameException("Frame too big");
    private static final MutedCorruptedFrameException c = new MutedCorruptedFrameException("Potential Frame exploit");
    private int a = 0;

    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (!channelHandlerContext.channel().isActive()) {
            byteBuf.clear();
            return;
        }
        A a2 = new A();
        int n2 = byteBuf.forEachByte(a2);
        if (n2 == -1) {
            if (a2.a() == A.a.d) {
                byteBuf.clear();
            }
            if (++this.a > g.a().m()) {
                byteBuf.clear();
                throw c;
            }
            return;
        }
        if (a2.a() == A.a.a) {
            int n3 = a2.a();
            int n4 = a2.b();
            if (n3 < 0) {
                byteBuf.clear();
                throw a;
            }
            if (n3 == 0) {
                if (++this.a > g.a().m()) {
                    byteBuf.clear();
                    throw c;
                }
                byteBuf.readerIndex(n2 + 1);
            } else {
                int n5 = n4 + n3;
                if (byteBuf.isReadable(n5)) {
                    list.add(byteBuf.retainedSlice(n2 + 1, n3));
                    byteBuf.skipBytes(n5);
                    this.a = 0;
                }
            }
        } else {
            if (a2.a() == A.a.c) {
                byteBuf.clear();
                throw b;
            }
            if (a2.a() == A.a.d) {
                byteBuf.readerIndex(n2);
                if (++this.a > g.a().m()) {
                    byteBuf.clear();
                    throw c;
                }
            }
        }
    }
}

