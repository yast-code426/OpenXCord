/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.BadPacketException;
import net.md_5.bungee.protocol.Either;
import net.md_5.bungee.protocol.NumberFormat;
import net.md_5.bungee.protocol.OverflowPacketException;
import net.md_5.bungee.protocol.PlayerPublicKey;
import net.md_5.bungee.protocol.Property;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.TagUtil;
import se.llbit.nbt.ErrorTag;
import se.llbit.nbt.NamedTag;
import se.llbit.nbt.SpecificTag;
import se.llbit.nbt.Tag;

public abstract class DefinedPacket {
    private static final boolean PROCESS_TRACES = Boolean.getBoolean("waterfall.bad-packet-traces");
    private static final BadPacketException OVERSIZED_VAR_INT_EXCEPTION = new BadPacketException("VarInt too big");
    private static final BadPacketException NO_MORE_BYTES_EXCEPTION = new BadPacketException("No more bytes reading varint");
    private static final OverflowPacketException STRING_TOO_LONG_EXCEPTION = new OverflowPacketException("A string was longer than allowed. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");
    private static final OverflowPacketException STRING_TOO_MANY_BYTES_EXCEPTION = new OverflowPacketException("A string had more data than allowed. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");

    public <T> T readNullable(Function<ByteBuf, T> function, ByteBuf byteBuf) {
        return byteBuf.readBoolean() ? (T)function.apply(byteBuf) : null;
    }

    public <T> void writeNullable(T t2, BiConsumer<T, ByteBuf> biConsumer, ByteBuf byteBuf) {
        if (t2 != null) {
            byteBuf.writeBoolean(true);
            biConsumer.accept(t2, byteBuf);
        } else {
            byteBuf.writeBoolean(false);
        }
    }

    public static void writeString(String string, ByteBuf byteBuf) {
        DefinedPacket.writeString(string, byteBuf, Short.MAX_VALUE);
    }

    public static void writeString(String string, ByteBuf byteBuf, int n2) {
        if (string.length() > n2) {
            throw new OverflowPacketException("Cannot send string longer than " + n2 + " (got " + string.length() + " characters)");
        }
        byte[] byArray = string.getBytes(StandardCharsets.UTF_8);
        if (byArray.length > n2 * 3) {
            throw new OverflowPacketException("Cannot send string longer than " + n2 * 3 + " (got " + byArray.length + " bytes)");
        }
        DefinedPacket.writeVarInt(byArray.length, byteBuf);
        byteBuf.writeBytes(byArray);
    }

    public static String readString(ByteBuf byteBuf) {
        return DefinedPacket.readString(byteBuf, Short.MAX_VALUE);
    }

    public static String readString(ByteBuf byteBuf, int n2) {
        int n3 = DefinedPacket.readVarInt(byteBuf);
        if (n3 > n2 * 3) {
            throw new OverflowPacketException("Cannot receive string longer than " + n2 * 3 + " (got " + n3 + " bytes)");
        }
        String string = byteBuf.toString(byteBuf.readerIndex(), n3, StandardCharsets.UTF_8);
        byteBuf.readerIndex(byteBuf.readerIndex() + n3);
        if (string.length() > n2) {
            throw new OverflowPacketException("Cannot receive string longer than " + n2 + " (got " + string.length() + " characters)");
        }
        return string;
    }

    public static void writeString(String string, int n2, ByteBuf byteBuf) {
        if (string.length() > n2) {
            throw new OverflowPacketException(String.format("Cannot send string longer than %s (got %s characters)", n2, string.length()));
        }
        byte[] byArray = string.getBytes(StandardCharsets.UTF_8);
        DefinedPacket.writeVarInt(byArray.length, byteBuf);
        byteBuf.writeBytes(byArray);
    }

    public static Either<String, BaseComponent> readEitherBaseComponent(ByteBuf byteBuf, int n2, boolean bl) {
        return bl ? Either.left(DefinedPacket.readString(byteBuf)) : Either.right(DefinedPacket.readBaseComponent(byteBuf, n2));
    }

    public static BaseComponent readBaseComponent(ByteBuf byteBuf, int n2) {
        return DefinedPacket.readBaseComponent(byteBuf, Short.MAX_VALUE, n2);
    }

    public static BaseComponent readBaseComponent(ByteBuf byteBuf, int n2, int n3) {
        if (n3 >= 765) {
            SpecificTag specificTag = (SpecificTag)DefinedPacket.readTag(byteBuf, n3);
            JsonElement jsonElement = TagUtil.toJson(specificTag);
            return ComponentSerializer.deserialize(jsonElement);
        }
        String string = DefinedPacket.readString(byteBuf, n2);
        return ComponentSerializer.deserialize(string);
    }

    public static ComponentStyle readComponentStyle(ByteBuf byteBuf, int n2) {
        SpecificTag specificTag = (SpecificTag)DefinedPacket.readTag(byteBuf, n2);
        JsonElement jsonElement = TagUtil.toJson(specificTag);
        return ComponentSerializer.deserializeStyle(jsonElement);
    }

    public static void writeEitherBaseComponent(Either<String, BaseComponent> either, ByteBuf byteBuf, int n2) {
        if (either.isLeft()) {
            DefinedPacket.writeString(either.getLeft(), byteBuf);
        } else {
            DefinedPacket.writeBaseComponent(either.getRight(), byteBuf, n2);
        }
    }

    public static void writeBaseComponent(BaseComponent baseComponent, ByteBuf byteBuf, int n2) {
        if (n2 >= 765) {
            JsonElement jsonElement = ComponentSerializer.toJson(baseComponent);
            SpecificTag specificTag = TagUtil.fromJson(jsonElement);
            DefinedPacket.writeTag(specificTag, byteBuf, n2);
        } else {
            String string = ComponentSerializer.toString(baseComponent);
            DefinedPacket.writeString(string, byteBuf);
        }
    }

    public static void writeComponentStyle(ComponentStyle componentStyle, ByteBuf byteBuf, int n2) {
        JsonElement jsonElement = ComponentSerializer.toJson(componentStyle);
        SpecificTag specificTag = TagUtil.fromJson(jsonElement);
        DefinedPacket.writeTag(specificTag, byteBuf, n2);
    }

    public static void writeArray(byte[] byArray, ByteBuf byteBuf) {
        if (byArray.length > Short.MAX_VALUE) {
            throw new OverflowPacketException("Cannot send byte array longer than Short.MAX_VALUE (got " + byArray.length + " bytes)");
        }
        DefinedPacket.writeVarInt(byArray.length, byteBuf);
        byteBuf.writeBytes(byArray);
    }

    public static byte[] toArray(ByteBuf byteBuf) {
        byte[] byArray = new byte[byteBuf.readableBytes()];
        byteBuf.readBytes(byArray);
        return byArray;
    }

    public static byte[] readArray(ByteBuf byteBuf) {
        return DefinedPacket.readArray(byteBuf, byteBuf.readableBytes());
    }

    public static byte[] readArray(ByteBuf byteBuf, int n2) {
        int n3 = DefinedPacket.readVarInt(byteBuf);
        if (n3 > n2) {
            throw new OverflowPacketException("Cannot receive byte array longer than " + n2 + " (got " + n3 + " bytes)");
        }
        byte[] byArray = new byte[n3];
        byteBuf.readBytes(byArray);
        return byArray;
    }

    public static int[] readVarIntArray(ByteBuf byteBuf) {
        int n2 = DefinedPacket.readVarInt(byteBuf);
        int[] nArray = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            nArray[i2] = DefinedPacket.readVarInt(byteBuf);
        }
        return nArray;
    }

    public static void writeStringArray(List<String> list, ByteBuf byteBuf) {
        DefinedPacket.writeVarInt(list.size(), byteBuf);
        for (String string : list) {
            DefinedPacket.writeString(string, byteBuf);
        }
    }

    public static List<String> readStringArray(ByteBuf byteBuf) {
        int n2 = DefinedPacket.readVarInt(byteBuf);
        ArrayList<String> arrayList = new ArrayList<String>(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            arrayList.add(DefinedPacket.readString(byteBuf));
        }
        return arrayList;
    }

    public static int readVarInt(ByteBuf byteBuf) {
        return DefinedPacket.readVarInt(byteBuf, 5);
    }

    public static int readVarInt(ByteBuf byteBuf, int n2) {
        byte by;
        int n3 = 0;
        int n4 = 0;
        do {
            if (byteBuf.readableBytes() == 0) {
                throw PROCESS_TRACES ? new BadPacketException("No more bytes reading varint") : NO_MORE_BYTES_EXCEPTION;
            }
            by = byteBuf.readByte();
            n3 |= (by & 0x7F) << n4++ * 7;
            if (n4 <= n2) continue;
            throw PROCESS_TRACES ? new BadPacketException("VarInt too big") : OVERSIZED_VAR_INT_EXCEPTION;
        } while ((by & 0x80) == 128);
        return n3;
    }

    public static void writeVarInt(int n2, ByteBuf byteBuf) {
        int n3 = (31 - Integer.numberOfLeadingZeros(n2)) / 7;
        for (int i2 = 0; i2 < n3; ++i2) {
            byteBuf.writeByte((byte)(n2 & 0x7F | 0x80));
            n2 >>>= 7;
        }
        byteBuf.writeByte((byte)n2);
    }

    public static int readVarShort(ByteBuf byteBuf) {
        int n2 = byteBuf.readUnsignedShort();
        int n3 = 0;
        if ((n2 & 0x8000) != 0) {
            n2 &= Short.MAX_VALUE;
            n3 = byteBuf.readUnsignedByte();
        }
        return (n3 & 0xFF) << 15 | n2;
    }

    public static void writeVarShort(ByteBuf byteBuf, int n2) {
        int n3 = n2 & Short.MAX_VALUE;
        int n4 = (n2 & 0x7F8000) >> 15;
        if (n4 != 0) {
            n3 |= 0x8000;
        }
        byteBuf.writeShort(n3);
        if (n4 != 0) {
            byteBuf.writeByte(n4);
        }
    }

    public static void writeUUID(UUID uUID, ByteBuf byteBuf) {
        byteBuf.writeLong(uUID.getMostSignificantBits());
        byteBuf.writeLong(uUID.getLeastSignificantBits());
    }

    public static UUID readUUID(ByteBuf byteBuf) {
        return new UUID(byteBuf.readLong(), byteBuf.readLong());
    }

    public static void writeProperties(Property[] propertyArray, ByteBuf byteBuf) {
        if (propertyArray == null) {
            DefinedPacket.writeVarInt(0, byteBuf);
            return;
        }
        DefinedPacket.writeVarInt(propertyArray.length, byteBuf);
        for (Property property : propertyArray) {
            DefinedPacket.writeString(property.getName(), byteBuf);
            DefinedPacket.writeString(property.getValue(), byteBuf);
            if (property.getSignature() != null) {
                byteBuf.writeBoolean(true);
                DefinedPacket.writeString(property.getSignature(), byteBuf);
                continue;
            }
            byteBuf.writeBoolean(false);
        }
    }

    public static Property[] readProperties(ByteBuf byteBuf) {
        Property[] propertyArray = new Property[DefinedPacket.readVarInt(byteBuf)];
        for (int i2 = 0; i2 < propertyArray.length; ++i2) {
            String string = DefinedPacket.readString(byteBuf);
            String string2 = DefinedPacket.readString(byteBuf);
            propertyArray[i2] = byteBuf.readBoolean() ? new Property(string, string2, DefinedPacket.readString(byteBuf)) : new Property(string, string2);
        }
        return propertyArray;
    }

    public static void writePublicKey(PlayerPublicKey playerPublicKey, ByteBuf byteBuf) {
        if (playerPublicKey != null) {
            byteBuf.writeBoolean(true);
            byteBuf.writeLong(playerPublicKey.getExpiry());
            DefinedPacket.writeArray(playerPublicKey.getKey(), byteBuf);
            DefinedPacket.writeArray(playerPublicKey.getSignature(), byteBuf);
        } else {
            byteBuf.writeBoolean(false);
        }
    }

    public static PlayerPublicKey readPublicKey(ByteBuf byteBuf) {
        if (byteBuf.readBoolean()) {
            return new PlayerPublicKey(byteBuf.readLong(), DefinedPacket.readArray(byteBuf, 512), DefinedPacket.readArray(byteBuf, 4096));
        }
        return null;
    }

    public static void writeNumberFormat(NumberFormat numberFormat, ByteBuf byteBuf, int n2) {
        DefinedPacket.writeVarInt(numberFormat.getType().ordinal(), byteBuf);
        switch (numberFormat.getType()) {
            case BLANK: {
                break;
            }
            case STYLED: {
                DefinedPacket.writeComponentStyle((ComponentStyle)numberFormat.getValue(), byteBuf, n2);
                break;
            }
            case FIXED: {
                DefinedPacket.writeBaseComponent((BaseComponent)numberFormat.getValue(), byteBuf, n2);
            }
        }
    }

    public static NumberFormat readNumberFormat(ByteBuf byteBuf, int n2) {
        int n3 = DefinedPacket.readVarInt(byteBuf);
        switch (n3) {
            case 0: {
                return new NumberFormat(NumberFormat.Type.BLANK, null);
            }
            case 1: {
                return new NumberFormat(NumberFormat.Type.STYLED, DefinedPacket.readComponentStyle(byteBuf, n2));
            }
            case 2: {
                return new NumberFormat(NumberFormat.Type.FIXED, DefinedPacket.readBaseComponent(byteBuf, n2));
            }
        }
        throw new IllegalArgumentException("Unknown number format " + n3);
    }

    public static Tag readTag(ByteBuf byteBuf, int n2) {
        Tag tag;
        DataInputStream dataInputStream = new DataInputStream(new ByteBufInputStream(byteBuf));
        if (n2 >= 764) {
            try {
                byte by = dataInputStream.readByte();
                if (by == 0) {
                    return Tag.END;
                }
                tag = SpecificTag.read(by, dataInputStream);
            }
            catch (IOException iOException) {
                tag = new ErrorTag("IOException while reading tag type:\n" + iOException.getMessage());
            }
        } else {
            tag = NamedTag.read(dataInputStream);
        }
        Preconditions.checkArgument(!tag.isError(), "Error reading tag: %s", (Object)tag.error());
        return tag;
    }

    public static void writeTag(Tag tag, ByteBuf byteBuf, int n2) {
        DataOutputStream dataOutputStream = new DataOutputStream(new ByteBufOutputStream(byteBuf));
        try {
            if (tag instanceof SpecificTag) {
                SpecificTag specificTag = (SpecificTag)tag;
                specificTag.writeType(dataOutputStream);
                specificTag.write(dataOutputStream);
            } else {
                tag.write(dataOutputStream);
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException("Exception writing tag", iOException);
        }
    }

    public static <E extends Enum<E>> void writeEnumSet(EnumSet<E> enumSet, Class<E> clazz, ByteBuf byteBuf) {
        Enum[] enumArray = (Enum[])clazz.getEnumConstants();
        BitSet bitSet = new BitSet(enumArray.length);
        for (int i2 = 0; i2 < enumArray.length; ++i2) {
            bitSet.set(i2, enumSet.contains(enumArray[i2]));
        }
        DefinedPacket.writeFixedBitSet(bitSet, enumArray.length, byteBuf);
    }

    public void read(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        this.read(byteBuf, direction, n2);
    }

    public static <E extends Enum<E>> EnumSet<E> readEnumSet(Class<E> clazz, ByteBuf byteBuf) {
        Enum[] enumArray = (Enum[])clazz.getEnumConstants();
        BitSet bitSet = DefinedPacket.readFixedBitSet(enumArray.length, byteBuf);
        EnumSet<Enum> enumSet = EnumSet.noneOf(clazz);
        for (int i2 = 0; i2 < enumArray.length; ++i2) {
            if (!bitSet.get(i2)) continue;
            enumSet.add(enumArray[i2]);
        }
        return enumSet;
    }

    public static BitSet readFixedBitSet(int n2, ByteBuf byteBuf) {
        byte[] byArray = new byte[n2 + 8 >> 3];
        byteBuf.readBytes(byArray);
        return BitSet.valueOf(byArray);
    }

    public static void writeFixedBitSet(BitSet bitSet, int n2, ByteBuf byteBuf) {
        if (bitSet.length() > n2) {
            throw new OverflowPacketException("BitSet too large (expected " + n2 + " got " + bitSet.size() + ")");
        }
        byteBuf.writeBytes(Arrays.copyOf(bitSet.toByteArray(), n2 + 8 >> 3));
    }

    public void write(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        this.write(byteBuf, direction, n2);
    }

    public Protocol nextProtocol() {
        return null;
    }

    public void read(ByteBuf byteBuf) {
        throw new UnsupportedOperationException("Packet must implement read method");
    }

    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.read(byteBuf);
    }

    public void read0(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.read(byteBuf, direction, n2);
    }

    public void read0(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        this.read(byteBuf, protocol, direction, n2);
    }

    public void write(ByteBuf byteBuf) {
        throw new UnsupportedOperationException("Packet must implement write method");
    }

    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.write(byteBuf);
    }

    public void write0(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        this.write(byteBuf, direction, n2);
    }

    public void write0(ByteBuf byteBuf, Protocol protocol, ProtocolConstants.Direction direction, int n2) {
        this.write(byteBuf, protocol, direction, n2);
    }

    public abstract void handle(AbstractPacketHandler var1) throws Exception;

    public abstract boolean equals(Object var1);

    public abstract int hashCode();

    public abstract String toString();

    public int expectedMaxLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return -1;
    }

    public int expectedMinLength(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        return -1;
    }
}

