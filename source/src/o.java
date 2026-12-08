/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.net.InetSocketAddress;
import java.util.List;
import net.md_5.bungee.netty.PipelineUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class o
extends z {
    private int a;
    private int b = 0;
    private int c = 0;
    private final int d;
    private final int e;
    private boolean a = true;

    public o(int n2, int n3) {
        this.d = n2;
        this.e = n3;
    }

    public o a(boolean bl) {
        this.a = bl;
        return this;
    }

    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (!channelHandlerContext.channel().isActive()) {
            byteBuf.clear();
            return;
        }
        if (this.a && byteBuf.readableBytes() > 10) {
            this.a = false;
            if (byteBuf.readableBytes() > g.a().i()) {
                this.a(channelHandlerContext, byteBuf, byteBuf.readableBytes() + " initial payload");
                return;
            }
        }
        if (g.a() != this.c) {
            this.a = 0;
            this.b = 0;
            this.c = g.a();
        }
        if ((this.b += byteBuf.readableBytes()) > this.d) {
            this.a(channelHandlerContext, byteBuf, "exceeded " + this.b + " bytes /s");
        } else if (++this.a > this.e) {
            this.a(channelHandlerContext, byteBuf, "exceeded " + this.a + " packets /s");
        } else {
            super.decode(channelHandlerContext, byteBuf, list);
        }
    }

    private void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, String string) {
        String string2 = ((InetSocketAddress)channelHandlerContext.channel().remoteAddress()).getAddress().getHostAddress();
        if (g.a().Q()) {
            g.a().a(channelHandlerContext.channel().remoteAddress(), F.x, string);
        } else {
            g.a().a().b(string2, F.x, string);
        }
        byteBuf.clear();
        PipelineUtils.CHANNEL_UTILITY.a(channelHandlerContext.channel());
        if (g.a().at() || !g.a().a()) {
            System.out.println("Anti-DDOS> Disconnected " + string2 + " for: " + string);
        }
    }
}

