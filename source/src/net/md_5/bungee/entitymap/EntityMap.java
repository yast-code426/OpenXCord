/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  edu.umd.cs.findbugs.annotations.SuppressFBWarnings
 */
package net.md_5.bungee.entitymap;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import java.io.DataInputStream;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.entitymap.EntityMap_1_10;
import net.md_5.bungee.entitymap.EntityMap_1_11;
import net.md_5.bungee.entitymap.EntityMap_1_12;
import net.md_5.bungee.entitymap.EntityMap_1_12_1;
import net.md_5.bungee.entitymap.EntityMap_1_13;
import net.md_5.bungee.entitymap.EntityMap_1_14;
import net.md_5.bungee.entitymap.EntityMap_1_15;
import net.md_5.bungee.entitymap.EntityMap_1_16;
import net.md_5.bungee.entitymap.EntityMap_1_16_2;
import net.md_5.bungee.entitymap.EntityMap_1_7_2;
import net.md_5.bungee.entitymap.EntityMap_1_7_6;
import net.md_5.bungee.entitymap.EntityMap_1_8;
import net.md_5.bungee.entitymap.EntityMap_1_9;
import net.md_5.bungee.entitymap.EntityMap_1_9_4;
import net.md_5.bungee.entitymap.EntityMap_Dummy;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import se.llbit.nbt.NamedTag;
import se.llbit.nbt.Tag;

public abstract class EntityMap {
    private final boolean[] clientboundInts = new boolean[256];
    private final boolean[] clientboundVarInts = new boolean[256];
    private final boolean[] serverboundInts = new boolean[256];
    private final boolean[] serverboundVarInts = new boolean[256];

    public static EntityMap getEntityMap(int n2) {
        return EntityMap.getEntityMap(n2, false);
    }

    public static EntityMap getEntityMap(int n2, boolean bl) {
        if (ProxyServer.getInstance().getConfig().isDisableEntityMetadataRewrite() && !bl) {
            return EntityMap_Dummy.INSTANCE;
        }
        switch (n2) {
            case 4: {
                return EntityMap_1_7_2.INSTANCE;
            }
            case 5: {
                return EntityMap_1_7_6.INSTANCE;
            }
            case 47: {
                return EntityMap_1_8.INSTANCE;
            }
            case 107: 
            case 108: 
            case 109: {
                return EntityMap_1_9.INSTANCE;
            }
            case 110: {
                return EntityMap_1_9_4.INSTANCE;
            }
            case 210: {
                return EntityMap_1_10.INSTANCE;
            }
            case 315: 
            case 316: {
                return EntityMap_1_11.INSTANCE;
            }
            case 335: {
                return EntityMap_1_12.INSTANCE;
            }
            case 338: 
            case 340: {
                return EntityMap_1_12_1.INSTANCE;
            }
            case 393: 
            case 401: 
            case 404: {
                return EntityMap_1_13.INSTANCE;
            }
            case 477: 
            case 480: 
            case 485: 
            case 490: 
            case 498: {
                return EntityMap_1_14.INSTANCE;
            }
            case 573: 
            case 575: 
            case 578: {
                return EntityMap_1_15.INSTANCE;
            }
            case 735: 
            case 736: {
                return EntityMap_1_16.INSTANCE;
            }
            case 751: 
            case 753: 
            case 754: {
                return EntityMap_1_16_2.INSTANCE_1_16_2;
            }
            case 755: 
            case 756: {
                return EntityMap_1_16_2.INSTANCE_1_17;
            }
            case 757: 
            case 758: {
                return EntityMap_1_16_2.INSTANCE_1_18;
            }
            case 759: {
                return EntityMap_1_16_2.INSTANCE_1_19;
            }
            case 760: 
            case 761: {
                return EntityMap_1_16_2.INSTANCE_1_19_1;
            }
            case 762: 
            case 763: {
                return EntityMap_1_16_2.INSTANCE_1_19_4;
            }
            case 764: {
                return EntityMap_1_16_2.INSTANCE_1_20_2;
            }
            case 765: {
                return EntityMap_1_16_2.INSTANCE_1_20_3;
            }
            case 766: {
                return EntityMap_1_16_2.INSTANCE_1_20_5;
            }
        }
        throw new RuntimeException("Version " + n2 + " has no entity map");
    }

    protected void addRewrite(int n2, ProtocolConstants.Direction direction, boolean bl) {
        if (direction == ProtocolConstants.Direction.TO_CLIENT) {
            if (bl) {
                this.clientboundVarInts[n2] = true;
            } else {
                this.clientboundInts[n2] = true;
            }
        } else if (bl) {
            this.serverboundVarInts[n2] = true;
        } else {
            this.serverboundInts[n2] = true;
        }
    }

    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3) {
        EntityMap.rewrite(byteBuf, n2, n3, this.serverboundInts, this.serverboundVarInts);
    }

    public void rewriteServerbound(ByteBuf byteBuf, int n2, int n3, int n4) {
        this.rewriteServerbound(byteBuf, n2, n3);
    }

    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3) {
        EntityMap.rewrite(byteBuf, n2, n3, this.clientboundInts, this.clientboundVarInts);
    }

    public void rewriteClientbound(ByteBuf byteBuf, int n2, int n3, int n4) {
        this.rewriteClientbound(byteBuf, n2, n3);
    }

    protected static void rewriteInt(ByteBuf byteBuf, int n2, int n3, int n4) {
        int n5 = byteBuf.getInt(n4);
        if (n5 == n2) {
            byteBuf.setInt(n4, n3);
        } else if (n5 == n3) {
            byteBuf.setInt(n4, n2);
        }
    }

    @SuppressFBWarnings(value={"DLS_DEAD_LOCAL_STORE"})
    protected static void rewriteVarInt(ByteBuf byteBuf, int n2, int n3, int n4) {
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 == n2 || n5 == n3) {
            ByteBuf byteBuf2 = byteBuf.copy();
            byteBuf.readerIndex(n4);
            byteBuf.writerIndex(n4);
            DefinedPacket.writeVarInt(n5 == n2 ? n3 : n2, byteBuf);
            byteBuf.writeBytes(byteBuf2);
            byteBuf2.release();
        }
    }

    protected static void rewriteMetaVarInt(ByteBuf byteBuf, int n2, int n3, int n4) {
        EntityMap.rewriteMetaVarInt(byteBuf, n2, n3, n4, -1);
    }

    protected static void rewriteMetaVarInt(ByteBuf byteBuf, int n2, int n3, int n4, int n5) {
        short s2;
        int n6 = byteBuf.readerIndex();
        block32: while ((s2 = byteBuf.readUnsignedByte()) != 255) {
            int n7;
            int n8 = DefinedPacket.readVarInt(byteBuf);
            if (n5 >= 393) {
                switch (n8) {
                    case 5: {
                        if (!byteBuf.readBoolean()) continue block32;
                        DefinedPacket.readString(byteBuf);
                        continue block32;
                    }
                    case 15: {
                        n7 = DefinedPacket.readVarInt(byteBuf);
                        if (n5 >= 477) {
                            switch (n7) {
                                case 3: 
                                case 23: {
                                    DefinedPacket.readVarInt(byteBuf);
                                    break;
                                }
                                case 14: {
                                    byteBuf.skipBytes(16);
                                    break;
                                }
                                case 32: {
                                    EntityMap.readSkipSlot(byteBuf, n5);
                                }
                            }
                            continue block32;
                        }
                        switch (n7) {
                            case 3: 
                            case 20: {
                                DefinedPacket.readVarInt(byteBuf);
                                break;
                            }
                            case 11: {
                                byteBuf.skipBytes(16);
                                break;
                            }
                            case 27: {
                                EntityMap.readSkipSlot(byteBuf, n5);
                            }
                        }
                        continue block32;
                    }
                }
                if (n8 >= 6) {
                    --n8;
                }
            }
            switch (n8) {
                case 0: {
                    byteBuf.skipBytes(1);
                    continue block32;
                }
                case 1: {
                    if (s2 == n4) {
                        n7 = byteBuf.readerIndex();
                        EntityMap.rewriteVarInt(byteBuf, n2, n3, n7);
                        byteBuf.readerIndex(n7);
                    }
                    DefinedPacket.readVarInt(byteBuf);
                    continue block32;
                }
                case 2: {
                    byteBuf.skipBytes(4);
                    continue block32;
                }
                case 3: 
                case 4: {
                    DefinedPacket.readString(byteBuf);
                    continue block32;
                }
                case 5: {
                    EntityMap.readSkipSlot(byteBuf, n5);
                    continue block32;
                }
                case 6: {
                    byteBuf.skipBytes(1);
                    continue block32;
                }
                case 7: {
                    byteBuf.skipBytes(12);
                    continue block32;
                }
                case 8: {
                    byteBuf.readLong();
                    continue block32;
                }
                case 9: {
                    if (!byteBuf.readBoolean()) continue block32;
                    byteBuf.skipBytes(8);
                    continue block32;
                }
                case 10: {
                    DefinedPacket.readVarInt(byteBuf);
                    continue block32;
                }
                case 11: {
                    if (!byteBuf.readBoolean()) continue block32;
                    byteBuf.skipBytes(16);
                    continue block32;
                }
                case 12: {
                    DefinedPacket.readVarInt(byteBuf);
                    continue block32;
                }
                case 13: {
                    Tag tag = NamedTag.read(new DataInputStream(new ByteBufInputStream(byteBuf)));
                    if (!tag.isError()) continue block32;
                    throw new RuntimeException(tag.error());
                }
                case 15: {
                    DefinedPacket.readVarInt(byteBuf);
                    DefinedPacket.readVarInt(byteBuf);
                    DefinedPacket.readVarInt(byteBuf);
                    continue block32;
                }
                case 16: {
                    if (s2 == n4) {
                        int n9 = byteBuf.readerIndex();
                        EntityMap.rewriteVarInt(byteBuf, n2 + 1, n3 + 1, n9);
                        byteBuf.readerIndex(n9);
                    }
                    DefinedPacket.readVarInt(byteBuf);
                    continue block32;
                }
                case 17: {
                    DefinedPacket.readVarInt(byteBuf);
                    continue block32;
                }
            }
            if (n5 >= 393) {
                ++n8;
            }
            throw new IllegalArgumentException("Unknown meta type " + n8 + ": Using mods? refer to disable_entity_metadata_rewrite in waterfall.yml");
        }
        byteBuf.readerIndex(n6);
    }

    private static void readSkipSlot(ByteBuf byteBuf, int n2) {
        if (n2 >= 404 ? byteBuf.readBoolean() : byteBuf.readShort() != -1) {
            if (n2 >= 404) {
                DefinedPacket.readVarInt(byteBuf);
            }
            byteBuf.skipBytes(n2 >= 393 ? 1 : 3);
            int n3 = byteBuf.readerIndex();
            if (byteBuf.readByte() != 0) {
                byteBuf.readerIndex(n3);
                Tag tag = NamedTag.read(new DataInputStream(new ByteBufInputStream(byteBuf)));
                if (tag.isError()) {
                    throw new RuntimeException(tag.error());
                }
            }
        }
    }

    private static void rewrite(ByteBuf byteBuf, int n2, int n3, boolean[] blArray, boolean[] blArray2) {
        int n4 = byteBuf.readerIndex();
        int n5 = DefinedPacket.readVarInt(byteBuf);
        int n6 = byteBuf.readerIndex() - n4;
        if (n5 < 0 || n5 > blArray.length || n5 > blArray2.length) {
            byteBuf.readerIndex(n4);
            return;
        }
        if (blArray[n5]) {
            EntityMap.rewriteInt(byteBuf, n2, n3, n4 + n6);
        } else if (blArray2[n5]) {
            EntityMap.rewriteVarInt(byteBuf, n2, n3, n4 + n6);
        }
        byteBuf.readerIndex(n4);
    }

    EntityMap() {
    }
}

