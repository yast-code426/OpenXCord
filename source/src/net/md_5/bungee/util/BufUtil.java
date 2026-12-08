/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;

public class BufUtil {
    public static String dump(ByteBuf byteBuf, int n2) {
        return ByteBufUtil.hexDump(byteBuf, 0, Math.min(byteBuf.writerIndex(), n2));
    }
}

