/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.Channel;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ac<T extends Channel>
implements Z<T> {
    private final aa<EpollSocketChannel> a;
    private final ab<NioSocketChannel> a = new ab();

    @Override
    public void a(T t2) {
        if (t2 instanceof EpollSocketChannel) {
            this.a.a((EpollSocketChannel)t2);
        } else if (t2 instanceof NioSocketChannel) {
            ((ab)((Object)this.a)).a((NioSocketChannel)t2);
        } else {
            t2.close();
        }
    }

    @Override
    public boolean a(T t2) {
        if (t2 instanceof EpollSocketChannel) {
            return this.a.a((EpollSocketChannel)t2);
        }
        if (t2 instanceof NioSocketChannel) {
            return ((ab)((Object)this.a)).a((EpollSocketChannel)((Object)((NioSocketChannel)t2)));
        }
        return false;
    }

    @Override
    public int a(T t2) {
        if (t2 instanceof EpollSocketChannel) {
            return this.a.a((EpollSocketChannel)t2);
        }
        return -1;
    }

    @Override
    public boolean b(T t2) {
        if (t2 instanceof EpollSocketChannel) {
            return this.a.b((EpollSocketChannel)t2);
        }
        return false;
    }
}

