/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.forge;

import com.google.common.collect.ImmutableSet;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import net.md_5.bungee.forge.ForgeConstants;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.packet.PluginMessage;

public class ForgeUtils {
    public static Set<String> readRegisteredChannels(PluginMessage pluginMessage) {
        String string = new String(pluginMessage.getData(), StandardCharsets.UTF_8);
        String[] stringArray = string.split("\u0000");
        ImmutableSet<String> immutableSet = ImmutableSet.copyOf(stringArray);
        return immutableSet;
    }

    public static Map<String, String> readModList(PluginMessage pluginMessage) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        ByteBuf byteBuf = Unpooled.wrappedBuffer(pluginMessage.getData());
        byte by = byteBuf.readByte();
        if (by == 2) {
            ByteBuf byteBuf2 = byteBuf.slice();
            int n2 = DefinedPacket.readVarInt(byteBuf2, 2);
            for (int i2 = 0; i2 < n2; ++i2) {
                hashMap.put(DefinedPacket.readString(byteBuf2), DefinedPacket.readString(byteBuf2));
            }
        }
        return hashMap;
    }

    public static int getFmlBuildNumber(Map<String, String> map) {
        if (map.containsKey("FML")) {
            String string = map.get("FML");
            if (string.equals("7.10.99.99")) {
                Matcher matcher = ForgeConstants.FML_HANDSHAKE_VERSION_REGEX.matcher(map.get("Forge"));
                if (matcher.find()) {
                    return Integer.parseInt(matcher.group(4));
                }
            } else {
                Matcher matcher = ForgeConstants.FML_HANDSHAKE_VERSION_REGEX.matcher(string);
                if (matcher.find()) {
                    return Integer.parseInt(matcher.group(4));
                }
            }
        }
        return 0;
    }
}

