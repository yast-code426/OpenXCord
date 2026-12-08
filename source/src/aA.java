/*
 * Decompiled with CFR 0.152.
 */
import net.md_5.bungee.protocol.BadPacketException;
import net.md_5.bungee.protocol.ProtocolConstants;

public class aA {
    private static final BadPacketException a = new BadPacketException("Detected a Log4j expression!");

    public static String a(String string) {
        int n2 = string.indexOf("${");
        if (n2 >= 0 && string.indexOf(125, n2 + 1) > 0) {
            throw a;
        }
        return string;
    }

    public static String a(ProtocolConstants.Direction direction, String string) {
        if (direction == ProtocolConstants.Direction.TO_SERVER) {
            return aA.a(string);
        }
        return string;
    }
}

