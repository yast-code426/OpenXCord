/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.epoll.EpollTcpInfo;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aa<T extends EpollSocketChannel>
implements Z<T> {
    @Override
    public void a(EpollSocketChannel epollSocketChannel) {
        if (epollSocketChannel.isActive()) {
            epollSocketChannel.config().setSoLinger(0);
            epollSocketChannel.close();
        }
    }

    @Override
    public int a(EpollSocketChannel epollSocketChannel) {
        return (int)(epollSocketChannel.tcpInfo().rtt() / 1000L);
    }

    @Override
    public boolean a(EpollSocketChannel epollSocketChannel) {
        if (g.a().i() && (g.a().a() || !g.a().j()) && Math.max(g.a().b(), g.a().c()) >= g.a().h()) {
            F f2;
            EpollTcpInfo epollTcpInfo = epollSocketChannel.tcpInfo();
            if (epollTcpInfo.sndMss() < 700L && g.a().k()) {
                f2 = F.t;
            } else if (epollTcpInfo.options() == 7 && g.a().n()) {
                f2 = F.v;
            } else {
                if (epollTcpInfo.rtt() == 0L) {
                    return false;
                }
                int n2 = (int)Math.abs(epollTcpInfo.advmss() - epollTcpInfo.sndMss());
                if (n2 > 127 && g.a().l()) {
                    f2 = F.s;
                } else if (epollTcpInfo.options() == 0 && g.a().m()) {
                    f2 = F.u;
                } else {
                    return false;
                }
            }
            if (!g.a().h()) {
                g.a().a(epollSocketChannel.remoteAddress(), f2);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean b(EpollSocketChannel epollSocketChannel) {
        EpollTcpInfo epollTcpInfo = epollSocketChannel.tcpInfo();
        int n2 = (int)Math.abs(epollTcpInfo.advmss() - epollTcpInfo.sndMss());
        return n2 > g.a().e();
    }
}

