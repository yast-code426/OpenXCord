/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.DataInputStream;
import java.io.IOException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class az {
    private int a;
    private ByteBuf a = null;
    private ByteBuf b = null;

    public ByteBuf a() {
        return this.a;
    }

    public void a(ByteBuf byteBuf) {
        this.a = byteBuf;
    }

    public ByteBuf b() {
        return this.b;
    }

    public void b(ByteBuf byteBuf) {
        this.b = byteBuf;
    }

    public void a(DataInputStream dataInputStream) throws IOException {
        this.a = dataInputStream.readShort();
        int n2 = dataInputStream.readInt();
        byte[] byArray = new byte[n2];
        for (int i2 = 0; i2 < n2; i2 += dataInputStream.read(byArray, i2, n2 - i2)) {
        }
        this.b = Unpooled.directBuffer(byArray.length);
        this.b.writeBytes(byArray);
    }
}

