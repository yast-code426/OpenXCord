/*
 * Decompiled with CFR 0.152.
 */
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.dns.DefaultDnsQuery;
import io.netty.handler.codec.dns.DefaultDnsQuestion;
import io.netty.handler.codec.dns.DefaultDnsResponse;
import io.netty.handler.codec.dns.DnsOpCode;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.handler.codec.dns.TcpDnsQueryEncoder;
import io.netty.handler.codec.dns.TcpDnsResponseDecoder;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.util.NetUtil;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import net.md_5.bungee.netty.PipelineUtils;

public class x {
    public String a(DefaultDnsResponse defaultDnsResponse) {
        String string = null;
        int n2 = defaultDnsResponse.count(DnsSection.ANSWER);
        for (int i2 = 0; i2 < n2; ++i2) {
            Object t2 = defaultDnsResponse.recordAt(DnsSection.ANSWER, i2);
            if (t2.type() != DnsRecordType.A) continue;
            DnsRawRecord dnsRawRecord = (DnsRawRecord)t2;
            string = NetUtil.bytesToIpAddress(ByteBufUtil.getBytes(dnsRawRecord.content()));
        }
        return string;
    }

    public CompletableFuture<String> a(String string, EventLoop eventLoop) {
        final CompletableFuture<String> completableFuture = new CompletableFuture<String>();
        Bootstrap bootstrap = new Bootstrap();
        ((Bootstrap)((Bootstrap)bootstrap.group(eventLoop)).channel(PipelineUtils.getChannel(null))).handler(new ChannelInitializer<SocketChannel>(){

            protected void a(SocketChannel socketChannel) {
                ChannelPipeline channelPipeline = socketChannel.pipeline();
                channelPipeline.addLast("timeout", (ChannelHandler)new ReadTimeoutHandler(10));
                channelPipeline.addLast(new TcpDnsQueryEncoder()).addLast(new TcpDnsResponseDecoder()).addLast(new SimpleChannelInboundHandler<DefaultDnsResponse>(){

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     */
                    protected void a(ChannelHandlerContext channelHandlerContext, DefaultDnsResponse defaultDnsResponse) {
                        try {
                            completableFuture.complete(x.this.a(defaultDnsResponse));
                        }
                        catch (Exception exception) {
                            completableFuture.completeExceptionally(exception);
                        }
                        finally {
                            channelHandlerContext.close();
                        }
                    }

                    @Override
                    protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
                        this.a(channelHandlerContext, (DefaultDnsResponse)object);
                    }
                });
                channelPipeline.addLast(new ChannelInboundHandlerAdapter(){

                    @Override
                    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
                        completableFuture.completeExceptionally(throwable);
                    }
                });
            }

            @Override
            protected /* synthetic */ void initChannel(Channel channel) throws Exception {
                this.a((SocketChannel)channel);
            }
        });
        bootstrap.connect("8.8.8.8", 53).addListener(channelFuture -> {
            if (channelFuture.isSuccess()) {
                Channel channel = channelFuture.channel();
                int n2 = new Random().nextInt(59000) + 1000;
                DnsQuery dnsQuery = new DefaultDnsQuery(n2, DnsOpCode.QUERY).setRecord(DnsSection.QUESTION, new DefaultDnsQuestion(string, DnsRecordType.A));
                dnsQuery.setRecursionDesired(true);
                channel.writeAndFlush(dnsQuery);
            } else {
                completableFuture.completeExceptionally(channelFuture.cause());
            }
        });
        return completableFuture;
    }
}

