/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.socket.nio.NioSocketChannel;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ab<T extends NioSocketChannel>
implements Z<T> {
    @Override
    public void a(NioSocketChannel nioSocketChannel) {
        if (nioSocketChannel.isActive()) {
            nioSocketChannel.config().setSoLinger(0);
            nioSocketChannel.close();
        }
    }

    @Override
    public boolean a(T t2) {
        return false;
    }

    @Override
    public int a(T t2) {
        return -1;
    }

    @Override
    public boolean b(T t2) {
        return false;
    }
}

