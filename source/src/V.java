/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Objects;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.netty.PipelineUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class V
extends PacketHandler {
    protected static final ax a = new ax();
    protected boolean a;
    protected int a = !g.a().F();

    protected void a(Channel channel, int n2) {
        if (this.a > 5) {
            if (channel.pipeline().get("compress") == null) {
                for (az az2 : a.b(n2, this.a)) {
                    channel.write(this.a ? az2.b().copy() : az2.b().retainedSlice(), channel.voidPromise());
                }
            } else if (channel.pipeline().get("frame-prepender") == null) {
                channel.pipeline().addBefore("compress", "frame-prepender", PipelineUtils.framePrependerBackup);
                ChannelHandlerContext channelHandlerContext = channel.pipeline().context("compress");
                for (az az3 : a.a(n2, this.a)) {
                    channelHandlerContext.write(this.a ? az3.a().copy() : az3.a().retainedSlice(), channel.voidPromise());
                }
                channelHandlerContext.flush();
                channel.pipeline().remove("frame-prepender");
            } else {
                ChannelHandlerContext channelHandlerContext = channel.pipeline().context("compress");
                for (az az4 : a.a(n2, this.a)) {
                    channelHandlerContext.write(this.a ? az4.a().copy() : az4.a().retainedSlice(), channel.voidPromise());
                }
                channelHandlerContext.flush();
            }
        } else {
            for (az az5 : a.a(n2, this.a)) {
                channel.writeAndFlush(this.a ? az5.a().copy() : az5.a().retainedSlice(), channel.voidPromise());
            }
        }
    }

    static {
        try {
            a.a(new DataInputStream(new BufferedInputStream(Objects.requireNonNull(BungeeCord.class.getClassLoader().getResourceAsStream("database.dat")))));
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        a.a();
    }
}

