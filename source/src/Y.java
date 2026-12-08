/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.Channel;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.event.SettingsChangedEvent;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.Abilities;
import net.md_5.bungee.protocol.packet.ClientSettings;
import net.md_5.bungee.protocol.packet.EntityMove;
import net.md_5.bungee.protocol.packet.KeepAlive;
import net.md_5.bungee.protocol.packet.PlayerPosition;
import net.md_5.bungee.protocol.packet.PlayerPositionAndLook;
import net.md_5.bungee.protocol.packet.PluginMessage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Y
extends V {
    protected final int b;
    protected final UserConnection a;
    protected final InitialHandler a;
    protected Runnable a;
    protected boolean b;
    protected boolean c;
    protected boolean d;
    private int d = -1;
    private boolean g;
    private int e;
    private int f;
    protected int c;
    protected boolean e = false;
    protected boolean f = false;
    private double a;
    private double b;
    private int g = 0;
    private long a;
    private boolean h;
    private boolean i;
    private byte a = 0L;
    private boolean j;
    private boolean k;
    private long b = 0L;
    private int h = 0;
    private int i = 0;
    private boolean l;
    private int j = 0;
    private boolean m = false;
    private boolean n = false;
    private int k = 0;
    private int l = 0;
    private long c = 0L;

    public Y(InitialHandler initialHandler, UserConnection userConnection, int n2, int n3, Runnable runnable) {
        this.d = !g.a().ah();
        this.a = (byte)-1;
        this.a = initialHandler;
        this.a = userConnection;
        this.b = n2;
        this.a = (UserConnection)n3;
        this.a = runnable;
    }

    public void a(boolean bl) {
        this.h = bl;
    }

    public void a(int n2) {
        this.d = n2;
        ++this.i;
        if (this.h && !this.l && n2 > g.a().a() && this.a.getCh().getHandle().isActive()) {
            int n3 = PipelineUtils.CHANNEL_UTILITY.a(this.a.getCh().getHandle());
            if (n2 - n3 > g.a().g()) {
                if (this.i >= g.a().f()) {
                    this.a.getCh().setProtocol(Protocol.GAME);
                    System.out.println("Disconnected " + this.a.getName() + ", failed verification (VerifyV2): 'block-potential-proxies-2' [Disable in XCord.yml if incorrect] --> " + (n2 - n3));
                    G g2 = g.a().a(this.a.getAddress().getHostString());
                    if (g2.a(F.d, 1) > g.a().ad()) {
                        g.a().a(this.a.getAddress(), F.q);
                    }
                    this.a.disconnect(g.a().a());
                } else {
                    this.a.getCh().getHandle().eventLoop().schedule(() -> {
                        if (this.a.getCh().getHandle().isActive()) {
                            this.d();
                        }
                    }, (long)g.a().b(), TimeUnit.MILLISECONDS);
                }
            } else {
                this.l = true;
            }
        } else {
            this.l = true;
        }
        if (this.i && this.l && this.j && this.m) {
            this.b();
        }
    }

    @Override
    public void handle(PluginMessage pluginMessage) throws Exception {
        this.c = true;
        this.a.relayMessage(pluginMessage);
    }

    @Override
    public void handle(KeepAlive keepAlive) throws Exception {
        if (this.e && (long)this.c == keepAlive.getRandomId()) {
            this.f = true;
            this.a((int)Math.max(1L, System.currentTimeMillis() - this.a));
        } else if (this.k && (long)this.h == keepAlive.getRandomId()) {
            this.k = false;
            this.a((int)Math.max(1L, System.currentTimeMillis() - this.b));
        } else if (keepAlive.getRandomId() > 1L && ++this.j > 5) {
            this.b(5);
        }
    }

    protected void b() {
        if (!this.a.getCh().isClosing()) {
            if (g.a().A() < this.d) {
                this.a.disconnect(g.a().b());
            } else {
                if (g.a().aB()) {
                    this.a.unsafe().sendPacket(g.a().b().a((int)this.a));
                }
                this.a.getCh().setProtocol(Protocol.GAME);
                this.a();
            }
        }
    }

    @Override
    public boolean shouldHandle(PacketWrapper packetWrapper) throws Exception {
        return true;
    }

    @Override
    public void handle(ClientSettings clientSettings) throws Exception {
        this.d = true;
        this.a.setSettings(clientSettings);
        SettingsChangedEvent settingsChangedEvent = new SettingsChangedEvent(this.a);
        BungeeCord.getInstance().getPluginManager().callEvent(settingsChangedEvent);
    }

    protected void c() {
        this.b = true;
        if (this.a != null) {
            this.a.run();
            this.a = null;
        }
    }

    private void d() {
        this.j = true;
        this.k = true;
        this.h = ThreadLocalRandom.current().nextInt(1000);
        this.a.getCh().getHandle().writeAndFlush(new KeepAlive(this.h)).addListener((GenericFutureListener<? extends Future<? super Void>>)((GenericFutureListener<Future>)future -> {
            this.b = System.currentTimeMillis();
        }));
    }

    @Override
    public void handle(PacketWrapper packetWrapper) throws Exception {
        super.handle(packetWrapper);
        if (!(!this.a() || this.a == null || this.i && this.m)) {
            if (this.i) {
                packetWrapper.buf.resetReaderIndex();
                if (!this.n) {
                    this.n = true;
                    this.a(this.a.getCh().getHandle(), ay.c);
                    this.c = System.currentTimeMillis();
                } else if (packetWrapper.packet == null && (packetWrapper.buf.readableBytes() == 10 || packetWrapper.buf.readableBytes() == 11)) {
                    if (++this.k % g.a().K() == 0) {
                        if (this.k >= g.a().K() * 4) {
                            double d2 = (double)(System.currentTimeMillis() - this.c) / 1000.0;
                            double d3 = (double)g.a().K() / 40.0 * 4.0 - 0.3;
                            double d4 = (double)g.a().K() / 40.0 * 4.0 + 1.1;
                            if (d2 <= d3 || d2 >= d4) {
                                this.b(8);
                            } else if (this.l > 1) {
                                this.b(9);
                            } else {
                                this.m = true;
                                if (!this.h) {
                                    this.b();
                                } else {
                                    this.d();
                                }
                            }
                        } else {
                            if (this.a.getPendingConnection().getVersion() >= 755 || this.a.getPendingConnection().getVersion() < 735) {
                                ++this.l;
                                this.a.getCh().getHandle().write(new PlayerPositionAndLook(ThreadLocalRandom.current().nextInt(2, 16), 6.0, ThreadLocalRandom.current().nextInt(2, 16), 0.0f, 0.0f, 5, false));
                            }
                            this.a.getCh().getHandle().write(new EntityMove(-100, 100, this.a <= 47 ? (short)-128 : Short.MIN_VALUE, -100, false));
                            this.a.getCh().getHandle().writeAndFlush(new EntityMove(100001, 0, this.a <= 47 ? (short)-128 : Short.MIN_VALUE, 0, false));
                        }
                    }
                } else if (!(this.k >= 1 && packetWrapper.packet instanceof PlayerPositionAndLook && --this.l >= 0 || this.k < 1 || packetWrapper.buf.readableBytes() < 4)) {
                    this.b(7);
                }
            } else if (!g.a().aB()) {
                this.i = true;
                if (this.h && !this.l) {
                    this.d();
                } else {
                    this.b();
                }
            } else if (!this.g) {
                Channel channel = this.a.getCh().getHandle();
                this.a.getCh().setProtocol(Protocol.BOT_CHECK);
                this.g = true;
                this.a(channel, ay.a);
                this.f = 8 + ThreadLocalRandom.current().nextInt(6);
                channel.write(new PlayerPositionAndLook(8.0, this.f, 8.0, 0.0f, 0.0f, 5, false));
                this.a = this.f;
                channel.write(g.a().a().a((int)this.a));
                channel.flush();
            } else if (packetWrapper.packet instanceof PlayerPosition) {
                PlayerPosition playerPosition = (PlayerPosition)packetWrapper.packet;
                if (packetWrapper.packet instanceof PlayerPositionAndLook && this.e && playerPosition.getY() == (double)this.f) {
                    this.e = false;
                    if (this.f && this.a <= 0) {
                        this.i = true;
                        if (!g.a().as()) {
                            this.m = true;
                        }
                        if (this.g < 6) {
                            this.b(2);
                        } else if (!this.h && this.m) {
                            this.b();
                        } else {
                            this.d();
                        }
                        return;
                    }
                }
                if (!this.e && playerPosition.isOnGround() && playerPosition.getY() == 4.25) {
                    if (this.e > g.a().ad()) {
                        this.b(4);
                        return;
                    }
                    this.f = false;
                    this.e = true;
                    this.c = ThreadLocalRandom.current().nextInt(1000);
                    this.f = (int)(this.a + 5.0);
                    ++this.e;
                    if (g.a().L() && this.a >= -1) {
                        this.a.getCh().getChannel().write(new Abilities(6, 0.0f, 0.0f));
                        this.a = (byte)4;
                    }
                    this.a.getCh().getHandle().write(new PlayerPositionAndLook(8.0, this.f, 8.0, 0.0f, 0.0f, 6 + this.e, false));
                    this.a.getCh().getHandle().write(new KeepAlive(this.c));
                    this.a.getCh().getHandle().flush();
                    this.a = System.currentTimeMillis();
                } else if (g.a().aC() && (playerPosition.isOnGround() && playerPosition.getY() < 5.0 && playerPosition.getY() != 4.25 || playerPosition.getY() < 4.25)) {
                    this.b(1);
                } else if (this.e == 0 && playerPosition.getY() > 5.0 && playerPosition.getY() != (double)this.f) {
                    double d5 = playerPosition.getY() - this.a;
                    if (d5 < this.b && d5 < -0.1) {
                        ++this.g;
                    }
                    if (d5 <= -5.0) {
                        this.b(5);
                        return;
                    }
                    this.b = d5;
                }
                if (this.a > 0) {
                    if (this.a == playerPosition.getY()) {
                        this.a = (byte)(this.a - 2);
                        if (this.a <= 0) {
                            this.a = (byte)-100;
                            this.a.getCh().getChannel().write(new Abilities(0, 0.0f, 0.0f));
                            this.a.getCh().getHandle().writeAndFlush(new PlayerPositionAndLook(8.0, this.f, 8.0, 0.0f, 0.0f, 6 + this.e, false));
                        }
                    } else {
                        this.a = (byte)(this.a + 1);
                    }
                }
                this.a = playerPosition.getY();
            } else if (packetWrapper.packet == null && packetWrapper.buf.readableBytes() <= 3 && this.a >= 0 && (this.a = (byte)(this.a - 1)) <= 0) {
                this.a = (byte)-100;
                this.a.getCh().getChannel().write(new Abilities(0, 0.0f, 0.0f));
                this.a.getCh().getHandle().writeAndFlush(new PlayerPositionAndLook(8.0, this.f, 8.0, 0.0f, 0.0f, 6 + this.e, false));
            }
        }
    }

    private void b(int n2) {
        this.a.getCh().setProtocol(Protocol.GAME);
        System.out.println("Disconnected " + this.a.getName() + ", failed advanced-verify bot-check ID:" + n2);
        G g2 = g.a().a(this.a.getAddress().getHostString());
        if (g2.a(F.d, 1) > g.a().ad()) {
            g.a().a(this.a.getAddress(), F.d, "Verify-" + n2);
        }
        this.a.disconnect(g.a().d());
    }

    public Runnable a() {
        return this.a;
    }

    public abstract void a();

    public boolean a() {
        return this.b && this.d && this.c;
    }

    public int a() {
        return this.d;
    }

    @Override
    public void disconnected(ChannelWrapper channelWrapper) throws Exception {
        block3: {
            if ((this.a.getPendingConnection() == null || !this.a.getPendingConnection().isPassthroughThenKick()) && g.a().o()) {
                try {
                    PlayerDisconnectEvent playerDisconnectEvent = new PlayerDisconnectEvent(this.a);
                    BungeeCord.getInstance().getPluginManager().callEvent(playerDisconnectEvent);
                }
                catch (Exception exception) {
                    if (!g.a().at()) break block3;
                    exception.printStackTrace();
                }
            }
        }
        this.a.getCh().close();
    }

    public String a() {
        return "Protocol: " + this.a.getPendingConnection().getVersion() + " > Sent-Initials: " + this.d + " > Sent-Payload: " + this.c + " > Verified: " + this.b + " Ping: " + this.d;
    }
}

