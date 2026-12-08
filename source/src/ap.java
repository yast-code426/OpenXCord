/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import java.util.ArrayList;
import java.util.List;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.compress.CompressFactory;
import net.md_5.bungee.jni.zlib.BungeeZlib;
import org.apache.commons.lang3.StringUtils;

public class ap
extends ae {
    public ap() {
        this.b = "xcord.command.compressiontest";
        this.a = 1;
        this.a = "<seconds>";
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) throws IllegalArgumentException {
        if (!StringUtils.isNumeric(stringArray[0])) {
            throw new IllegalArgumentException("Invalid seconds specified '" + stringArray[0] + "'");
        }
        int n2 = Math.max(1, Integer.parseInt(stringArray[0]));
        UserConnection userConnection = (UserConnection)commandSender;
        Channel channel = userConnection.getCh().getChannel();
        if (channel.pipeline().get("buffer-tester-in") != null) {
            channel.pipeline().remove("buffer-test-in");
            ((UserConnection)commandSender).sendMessage("\u00a7cDisabled compression metrics!");
        } else {
            long l2 = System.currentTimeMillis() + (long)n2 * 1000L;
            Runnable runnable = () -> channel.pipeline().remove("buffer-test-in");
            int n3 = stringArray.length >= 2 && StringUtils.isNumeric(stringArray[1]) ? Integer.parseInt(stringArray[1]) : BungeeCord.getInstance().config.getCompressionThreshold();
            channel.pipeline().addAfter("compress", "buffer-test-in", new a(false, "Compress", commandSender, n3, runnable, l2));
            ((UserConnection)commandSender).sendMessage("\u00a7aStarted compression metrics for " + n2 + " seconds...");
            ((UserConnection)commandSender).sendMessage("\u00a7aCheck the logs for results. Please note, ignore low-length packet timings as the timestamps are hardly relevant.");
        }
    }

    public static class a
    extends b {
        private final long[] a = new long[9];
        private final long[] b = new long[9];

        public a(boolean bl, String string, CommandSender commandSender, int n2, Runnable runnable, long l2) {
            super(bl, string, commandSender, n2, runnable, l2);
        }

        @Override
        protected String a(List<String> list, ByteBuf byteBuf) {
            StringBuilder stringBuilder = new StringBuilder();
            long l2 = this.a[5];
            long l3 = this.b[5];
            stringBuilder.append(String.format("%s at from-size: %d", this.a, byteBuf.readableBytes())).append(System.lineSeparator());
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                double d2 = 100.0 - (double)this.a[i2] / (double)l2 * 100.0;
                double d3 = (double)this.b[i2] / (double)l3 * 100.0 - 100.0;
                stringBuilder.append(String.format(" > Lvl: %d  NanoTime: %d  Length: %d  Speed-Increase: %.02f%%  Length-Increase: %.02f%%", i2 + 1, this.a[i2], this.b[i2], d2, d3)).append(System.lineSeparator());
            }
            return stringBuilder.toString();
        }

        @Override
        protected boolean a(ChannelHandlerContext channelHandlerContext, int n2, BungeeZlib bungeeZlib, ByteBuf byteBuf) throws Exception {
            if (byteBuf.readableBytes() < this.a) {
                return false;
            }
            ByteBuf byteBuf2 = bungeeZlib.requiresDirectMemory() ? channelHandlerContext.alloc().directBuffer(byteBuf.readableBytes() + 1) : channelHandlerContext.alloc().heapBuffer(byteBuf.readableBytes() + 1);
            long l2 = System.nanoTime();
            bungeeZlib.deflate(byteBuf, byteBuf2);
            long l3 = System.nanoTime();
            byteBuf2.release();
            this.a[n2 - 1] = l3 - l2;
            this.b[n2 - 1] = byteBuf2.readableBytes();
            return true;
        }
    }

    /*
     * Duplicate member names - consider using --renamedupmembers true
     */
    public static abstract class b
    extends ChannelDuplexHandler {
        protected final BungeeZlib[] a;
        private final boolean a;
        protected CommandSender a;
        protected String a;
        protected int a;
        private final Runnable a;
        private final long a = new BungeeZlib[9];

        public b(boolean bl, String string, CommandSender commandSender, int n2, Runnable runnable, long l2) {
            this.a = bl;
            this.a = string;
            this.a = commandSender;
            this.a = n2;
            this.a = runnable;
            this.a = l2;
            for (int i2 = 1; i2 < 10; ++i2) {
                BungeeZlib bungeeZlib = CompressFactory.zlib.newInstance();
                bungeeZlib.init(true, i2);
                this.a[i2 - 1] = bungeeZlib;
            }
        }

        @Override
        public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
            if (this.a) {
                this.a(channelHandlerContext, object);
            }
            super.channelRead(channelHandlerContext, object);
        }

        @Override
        public void write(ChannelHandlerContext channelHandlerContext, Object object, ChannelPromise channelPromise) throws Exception {
            if (!this.a) {
                this.a(channelHandlerContext, object);
            }
            super.write(channelHandlerContext, object, channelPromise);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        private void a(ChannelHandlerContext channelHandlerContext, Object object) {
            if (this.a < System.currentTimeMillis()) {
                this.a.run();
            } else if (object instanceof ByteBuf) {
                ArrayList<String> arrayList = new ArrayList<String>();
                ByteBuf byteBuf = (ByteBuf)object;
                for (int i2 = 0; i2 < this.a.length; ++i2) {
                    BungeeZlib bungeeZlib = this.a[i2];
                    ByteBuf byteBuf2 = byteBuf.copy();
                    try {
                        if (this.a(channelHandlerContext, i2 + 1, bungeeZlib, byteBuf2)) continue;
                        return;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                        continue;
                    }
                    finally {
                        byteBuf2.release();
                    }
                }
                try {
                    System.out.print(this.a(arrayList, byteBuf));
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }

        @Override
        public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
            for (BungeeZlib bungeeZlib : this.a) {
                bungeeZlib.free();
            }
            super.handlerRemoved(channelHandlerContext);
        }

        protected abstract boolean a(ChannelHandlerContext var1, int var2, BungeeZlib var3, ByteBuf var4) throws Exception;

        protected abstract String a(List<String> var1, ByteBuf var2);
    }
}

