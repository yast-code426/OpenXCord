/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.resolver.ResolvedAddressTypes;
import io.netty.resolver.dns.DnsAddressResolverGroup;
import io.netty.resolver.dns.DnsNameResolverBuilder;
import io.netty.resolver.dns.DnsServerAddressStreamProviders;
import java.net.InetAddress;
import net.md_5.bungee.netty.PipelineUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aT {
    private static final DnsNameResolverBuilder a = new DnsNameResolverBuilder().resolvedAddressTypes(ResolvedAddressTypes.IPV4_PREFERRED).queryTimeoutMillis(5000L).channelType(PipelineUtils.getDatagramChannel()).channelFactory(PipelineUtils.getDatagramChannelFactory()).socketChannelType(PipelineUtils.usingEpoll() ? EpollSocketChannel.class : NioSocketChannel.class).nameServerProvider(DnsServerAddressStreamProviders.platformDefault()).maxQueriesPerResolve(5).ttl(30, Integer.MAX_VALUE).negativeTtl(0);
    private static final DnsAddressResolverGroup a = new DnsAddressResolverGroup(a);

    public static DnsAddressResolverGroup a() {
        return a;
    }

    public static String a(String string) {
        InetAddress inetAddress = null;
        try {
            inetAddress = InetAddress.getByName(string);
        }
        catch (Exception exception) {
            g.a("Failed to resolve " + string + " using UDP. Attempting TCP...");
        }
        if (inetAddress == null) {
            try {
                inetAddress = InetAddress.getByName(new x().a(string, PipelineUtils.newEventLoopGroup(1, null).next()).get());
            }
            catch (Exception exception) {
                g.a("Failed to resolve " + string + " using TCP + Google's DNS.");
            }
        }
        if (inetAddress == null) {
            return string;
        }
        return inetAddress.getHostAddress();
    }
}

