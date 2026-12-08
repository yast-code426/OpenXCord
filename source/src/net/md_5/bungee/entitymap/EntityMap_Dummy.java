/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.entitymap;

import io.netty.buffer.ByteBuf;
import net.md_5.bungee.entitymap.EntityMap;

public class EntityMap_Dummy
extends EntityMap {
    public static final EntityMap_Dummy INSTANCE = new EntityMap_Dummy();

    EntityMap_Dummy() {
    }

    @Override
    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3) {
    }

    @Override
    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3, int n4) {
    }

    @Override
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3) {
    }

    @Override
    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3, int n4) {
    }
}

