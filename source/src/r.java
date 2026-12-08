/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.timeout.ReadTimeoutException;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.netty.PipelineUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r
extends ChannelDuplexHandler {
    private final long a;
    private Future<?> a;
    private long b;
    private byte a;
    private boolean a;
    private boolean b = false;

    public r(long l2, TimeUnit timeUnit) {
        ObjectUtil.checkNotNull(timeUnit, "unit");
        this.a = Math.max(timeUnit.toMillis(l2), 1L);
    }

    @Override
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isActive() && channelHandlerContext.channel().isRegistered()) {
            this.a(channelHandlerContext);
        }
    }

    @Override
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.a();
    }

    @Override
    public void channelRegistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isActive()) {
            this.a(channelHandlerContext);
        }
        super.channelRegistered(channelHandlerContext);
    }

    @Override
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.a(channelHandlerContext);
        super.channelActive(channelHandlerContext);
    }

    @Override
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.a();
        super.channelInactive(channelHandlerContext);
    }

    @Override
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        this.a = true;
        channelHandlerContext.fireChannelRead(object);
    }

    @Override
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.a) {
            this.b = System.currentTimeMillis();
            this.a = false;
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    private void a(ChannelHandlerContext channelHandlerContext) {
        switch (this.a) {
            case 1: 
            case 2: {
                return;
            }
        }
        this.a = 1;
        this.b = System.currentTimeMillis();
        this.a = (long)channelHandlerContext.executor().schedule(new a(channelHandlerContext), this.a, TimeUnit.MILLISECONDS);
    }

    private Future<?> a(ChannelHandlerContext channelHandlerContext, Runnable runnable, long l2, TimeUnit timeUnit) {
        return channelHandlerContext.executor().schedule(runnable, l2, timeUnit);
    }

    private void a() {
        this.a = (byte)2;
        if (this.a != null) {
            this.a.cancel(false);
            this.a = (long)null;
        }
    }

    static /* synthetic */ Future a(r r2, Future future) {
        Future future2 = future;
        r2.a = (long)future2;
        return future2;
    }

    /*
     * Duplicate member names - consider using --renamedupmembers true
     */
    private final class a
    implements Runnable {
        private final ChannelHandlerContext a;

        a(ChannelHandlerContext channelHandlerContext) {
            this.a = channelHandlerContext;
        }

        @Override
        public void run() {
            if (!r.this.b && this.a.channel().isOpen()) {
                long l2 = r.this.a;
                if (!r.this.a) {
                    l2 -= System.currentTimeMillis() - r.this.b;
                }
                if (l2 <= 0L) {
                    r.this.b = true;
                    try {
                        this.a.fireExceptionCaught(ReadTimeoutException.INSTANCE);
                        if (this.a.channel().isActive()) {
                            PipelineUtils.CHANNEL_UTILITY.a(this.a.channel());
                        }
                    }
                    catch (Throwable throwable) {
                        this.a.fireExceptionCaught(throwable);
                    }
                } else {
                    r.a(r.this, r.this.a(this.a, this, l2, TimeUnit.MILLISECONDS));
                }
            }
        }
    }
}

