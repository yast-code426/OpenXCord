/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.jni.zlib.JavaZlib;
import net.md_5.bungee.protocol.DefinedPacket;

public class ax {
    private Map<Integer, Map<Integer, az[]>> a = new HashMap<Integer, Map<Integer, az[]>>();

    public void a() {
        JavaZlib javaZlib = new JavaZlib();
        javaZlib.init(true, 9);
        for (Map.Entry<Integer, Map<Integer, az[]>> entry : this.a.entrySet()) {
            for (Map.Entry<Integer, az[]> entry2 : entry.getValue().entrySet()) {
                if (BungeeCord.getInstance().getConfig().getCompressionThreshold() > 0 && entry2.getKey() >= 47) {
                    for (az az2 : entry2.getValue()) {
                        ByteBuf byteBuf = az2.b();
                        ByteBuf byteBuf2 = Unpooled.directBuffer(10);
                        int n2 = byteBuf.readableBytes();
                        if (n2 < BungeeCord.getInstance().getConfig().getCompressionThreshold()) {
                            DefinedPacket.writeVarInt(0, byteBuf2);
                            byteBuf2.writeBytes(byteBuf);
                        } else {
                            DefinedPacket.writeVarInt(n2, byteBuf2);
                            try {
                                javaZlib.deflate(byteBuf, byteBuf2);
                            }
                            catch (Exception exception) {
                                exception.printStackTrace();
                            }
                        }
                        byteBuf.release();
                        az2.b(null);
                        az2.a(byteBuf2);
                    }
                    continue;
                }
                for (az az2 : entry2.getValue()) {
                    az2.a(az2.b());
                }
            }
        }
        javaZlib.free();
    }

    public az[] a(int n2, int n3) {
        Map<Integer, az[]> map = this.a.get(n2);
        if (map == null) {
            return null;
        }
        return map.get(n3);
    }

    public az[] b(int n2, int n3) {
        Map<Integer, az[]> map = this.a.get(n2);
        if (map == null) {
            return null;
        }
        az[] azArray = map.get(n3);
        if (azArray == null) {
            return null;
        }
        if (azArray[0].b() != null) {
            return azArray;
        }
        if (n3 >= 47) {
            JavaZlib javaZlib = new JavaZlib();
            javaZlib.init(false, 6);
            for (az az2 : azArray) {
                ByteBuf byteBuf = az2.a().slice();
                ByteBuf byteBuf2 = Unpooled.directBuffer(byteBuf.readableBytes());
                int n4 = DefinedPacket.readVarInt(byteBuf);
                if (n4 <= 0) {
                    byteBuf2.writeBytes(byteBuf);
                } else {
                    try {
                        javaZlib.inflate(byteBuf, byteBuf2, n4);
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                az2.b(byteBuf2);
            }
            javaZlib.free();
        }
        return map.get(n3);
    }

    public void a(DataInputStream dataInputStream) throws IOException {
        int n2 = dataInputStream.readInt();
        this.a = new HashMap<Integer, Map<Integer, az[]>>(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readShort();
            HashMap<Integer, az[]> hashMap = new HashMap<Integer, az[]>(n4 * 2);
            for (int i3 = 0; i3 < n4; ++i3) {
                int n5 = dataInputStream.readInt();
                az[] azArray = new az[dataInputStream.readByte()];
                for (int i4 = 0; i4 < azArray.length; ++i4) {
                    az az2 = new az();
                    az2.a(dataInputStream);
                    azArray[i4] = az2;
                }
                hashMap.put(n5, azArray);
            }
            this.a.put(n3, hashMap);
        }
    }
}

