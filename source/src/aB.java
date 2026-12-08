/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.MutedCorruptedFrameException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aB
extends Enum<aB> {
    private static final MutedCorruptedFrameException a;
    private static final boolean a;
    private static final int[] a;
    private static final /* synthetic */ aB[] a;

    public static aB[] values() {
        return (aB[])a.clone();
    }

    public static aB valueOf(String string) {
        return Enum.valueOf(aB.class, string);
    }

    public static int a(ByteBuf byteBuf) {
        int n2 = aB.b(byteBuf);
        if (n2 == Integer.MIN_VALUE) {
            throw a ? new MutedCorruptedFrameException("Bad VarInt decoded") : a;
        }
        return n2;
    }

    public static int b(ByteBuf byteBuf) {
        int n2 = 0;
        int n3 = Math.min(5, byteBuf.readableBytes());
        for (int i2 = 0; i2 < n3; ++i2) {
            byte by = byteBuf.readByte();
            n2 |= (by & 0x7F) << i2 * 7;
            if ((by & 0x80) == 128) continue;
            return n2;
        }
        return Integer.MIN_VALUE;
    }

    public static int a(int n2) {
        return a[Integer.numberOfLeadingZeros(n2)];
    }

    public static void a(ByteBuf byteBuf, int n2) {
        if ((n2 & 0xFFFFFF80) == 0) {
            byteBuf.writeByte(n2);
        } else if ((n2 & 0xFFFFC000) == 0) {
            int n3 = (n2 & 0x7F | 0x80) << 8 | n2 >>> 7;
            byteBuf.writeShort(n3);
        } else {
            aB.c(byteBuf, n2);
        }
    }

    private static void c(ByteBuf byteBuf, int n2) {
        if ((n2 & 0xFFFFFF80) == 0) {
            byteBuf.writeByte(n2);
        } else if ((n2 & 0xFFFFC000) == 0) {
            int n3 = (n2 & 0x7F | 0x80) << 8 | n2 >>> 7;
            byteBuf.writeShort(n3);
        } else if ((n2 & 0xFFE00000) == 0) {
            int n4 = (n2 & 0x7F | 0x80) << 16 | (n2 >>> 7 & 0x7F | 0x80) << 8 | n2 >>> 14;
            byteBuf.writeMedium(n4);
        } else if ((n2 & 0xF0000000) == 0) {
            int n5 = (n2 & 0x7F | 0x80) << 24 | (n2 >>> 7 & 0x7F | 0x80) << 16 | (n2 >>> 14 & 0x7F | 0x80) << 8 | n2 >>> 21;
            byteBuf.writeInt(n5);
        } else {
            int n6 = (n2 & 0x7F | 0x80) << 24 | (n2 >>> 7 & 0x7F | 0x80) << 16 | (n2 >>> 14 & 0x7F | 0x80) << 8 | (n2 >>> 21 & 0x7F | 0x80);
            byteBuf.writeInt(n6);
            byteBuf.writeByte(n2 >>> 28);
        }
    }

    public static void b(ByteBuf byteBuf, int n2) {
        int n3 = (n2 & 0x7F | 0x80) << 16 | (n2 >>> 7 & 0x7F | 0x80) << 8 | n2 >>> 14;
        byteBuf.writeMedium(n3);
    }

    private static /* synthetic */ aB[] a() {
        return new aB[0];
    }

    static {
        a = aB.a();
        a = new MutedCorruptedFrameException("Bad VarInt decoded");
        a = Boolean.getBoolean("waterfall.packet-decode-logging");
        a = new int[33];
        for (int i2 = 0; i2 <= 32; ++i2) {
            aB.a[i2] = (int)Math.ceil((31.0 - (double)(i2 - 1)) / 7.0);
        }
        aB.a[32] = 1;
    }
}

