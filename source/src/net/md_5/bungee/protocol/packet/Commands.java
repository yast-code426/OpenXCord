/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol.packet;

import com.google.common.base.Preconditions;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import io.netty.buffer.ByteBuf;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Commands
extends DefinedPacket {
    private static final int FLAG_TYPE = 3;
    private static final int FLAG_EXECUTABLE = 4;
    private static final int FLAG_REDIRECT = 8;
    private static final int FLAG_SUGGESTIONS = 16;
    private static final int NODE_ROOT = 0;
    private static final int NODE_LITERAL = 1;
    private static final int NODE_ARGUMENT = 2;
    private RootCommandNode root;

    @Override
    public void read(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        Object object;
        int n3;
        int n4 = Commands.readVarInt(byteBuf);
        NetworkNode[] networkNodeArray = new NetworkNode[n4];
        ArrayDeque<Object> arrayDeque = new ArrayDeque<Object>(networkNodeArray.length);
        for (n3 = 0; n3 < n4; ++n3) {
            Object object2;
            ArgumentBuilder argumentBuilder;
            byte by = byteBuf.readByte();
            object = Commands.readVarIntArray(byteBuf);
            int n5 = (by & 8) != 0 ? Commands.readVarInt(byteBuf) : 0;
            switch (by & 3) {
                case 0: {
                    argumentBuilder = null;
                    break;
                }
                case 1: {
                    argumentBuilder = LiteralArgumentBuilder.literal(Commands.readString(byteBuf));
                    break;
                }
                case 2: {
                    object2 = Commands.readString(byteBuf);
                    argumentBuilder = RequiredArgumentBuilder.argument((String)object2, ArgumentRegistry.read(byteBuf, n2));
                    if ((by & 0x10) == 0) break;
                    String string = Commands.readString(byteBuf);
                    ((RequiredArgumentBuilder)argumentBuilder).suggests(SuggestionRegistry.getProvider(string));
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unhandled node type " + by);
                }
            }
            networkNodeArray[n3] = object2 = new NetworkNode(argumentBuilder, by, n5, (int[])object);
            arrayDeque.add(object2);
        }
        do {
            if (arrayDeque.isEmpty()) {
                int n6 = Commands.readVarInt(byteBuf);
                this.root = (RootCommandNode)networkNodeArray[n6].command;
                return;
            }
            n3 = 0;
            Iterator iterator = arrayDeque.iterator();
            while (iterator.hasNext()) {
                object = (NetworkNode)iterator.next();
                if (!((NetworkNode)object).buildSelf(networkNodeArray)) continue;
                iterator.remove();
                n3 = 1;
            }
        } while (n3 != 0);
        throw new IllegalStateException("Did not finish building root node");
    }

    @Override
    public void write(ByteBuf byteBuf, ProtocolConstants.Direction direction, int n2) {
        LinkedHashMap<CommandNode, Integer> linkedHashMap = new LinkedHashMap<CommandNode, Integer>();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.root);
        while (!arrayDeque.isEmpty()) {
            CommandNode commandNode = (CommandNode)arrayDeque.pollFirst();
            if (linkedHashMap.containsKey(commandNode)) continue;
            int n3 = linkedHashMap.size();
            linkedHashMap.put(commandNode, n3);
            arrayDeque.addAll(commandNode.getChildren());
            if (commandNode.getRedirect() == null) continue;
            arrayDeque.add(commandNode.getRedirect());
        }
        Commands.writeVarInt(linkedHashMap.size(), byteBuf);
        int n4 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Preconditions.checkState((Integer)entry.getValue() == n4++, "Iteration out of order!");
            CommandNode commandNode = (CommandNode)entry.getKey();
            int n5 = 0;
            if (commandNode.getRedirect() != null) {
                n5 = (byte)(n5 | 8);
            }
            if (commandNode.getCommand() != null) {
                n5 = (byte)(n5 | 4);
            }
            if (commandNode instanceof RootCommandNode) {
                n5 = (byte)(n5 | 0);
            } else if (commandNode instanceof LiteralCommandNode) {
                n5 = (byte)(n5 | 1);
            } else if (commandNode instanceof ArgumentCommandNode) {
                n5 = (byte)(n5 | 2);
                if (((ArgumentCommandNode)commandNode).getCustomSuggestions() != null) {
                    n5 = (byte)(n5 | 0x10);
                }
            } else {
                throw new IllegalArgumentException("Unhandled node type " + commandNode);
            }
            byteBuf.writeByte(n5);
            Commands.writeVarInt(commandNode.getChildren().size(), byteBuf);
            for (CommandNode commandNode2 : commandNode.getChildren()) {
                Commands.writeVarInt((Integer)linkedHashMap.get(commandNode2), byteBuf);
            }
            if (commandNode.getRedirect() != null) {
                Commands.writeVarInt((Integer)linkedHashMap.get(commandNode.getRedirect()), byteBuf);
            }
            if (commandNode instanceof LiteralCommandNode) {
                Commands.writeString(((LiteralCommandNode)commandNode).getLiteral(), byteBuf);
                continue;
            }
            if (!(commandNode instanceof ArgumentCommandNode)) continue;
            ArgumentCommandNode argumentCommandNode = (ArgumentCommandNode)commandNode;
            Commands.writeString(argumentCommandNode.getName(), byteBuf);
            ArgumentRegistry.write(argumentCommandNode.getType(), byteBuf, n2);
            if (argumentCommandNode.getCustomSuggestions() == null) continue;
            Commands.writeString(SuggestionRegistry.getKey(argumentCommandNode.getCustomSuggestions()), byteBuf);
        }
        int n6 = (Integer)linkedHashMap.get(this.root);
        Preconditions.checkState(n6 == 0, "How did root not land up at index 0?!?");
        Commands.writeVarInt(n6, byteBuf);
    }

    @Override
    public void handle(AbstractPacketHandler abstractPacketHandler) throws Exception {
        abstractPacketHandler.handle(this);
    }

    private static byte binaryFlag(boolean bl, boolean bl2) {
        byte by = 0;
        if (bl) {
            by = (byte)(by | 1);
        }
        if (bl2) {
            by = (byte)(by | 2);
        }
        return by;
    }

    public RootCommandNode getRoot() {
        return this.root;
    }

    public void setRoot(RootCommandNode rootCommandNode) {
        this.root = rootCommandNode;
    }

    @Override
    public String toString() {
        return "Commands(root=" + this.getRoot() + ")";
    }

    public Commands() {
    }

    public Commands(RootCommandNode rootCommandNode) {
        this.root = rootCommandNode;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Commands)) {
            return false;
        }
        Commands commands = (Commands)object;
        if (!commands.canEqual(this)) {
            return false;
        }
        RootCommandNode rootCommandNode = this.getRoot();
        RootCommandNode rootCommandNode2 = commands.getRoot();
        return !(rootCommandNode == null ? rootCommandNode2 != null : !((Object)rootCommandNode).equals(rootCommandNode2));
    }

    protected boolean canEqual(Object object) {
        return object instanceof Commands;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        RootCommandNode rootCommandNode = this.getRoot();
        n3 = n3 * 59 + (rootCommandNode == null ? 43 : ((Object)rootCommandNode).hashCode());
        return n3;
    }

    private static class NetworkNode {
        private final ArgumentBuilder argumentBuilder;
        private final byte flags;
        private final int redirectNode;
        private final int[] children;
        private CommandNode command;

        private boolean buildSelf(NetworkNode[] networkNodeArray) {
            if (this.command == null) {
                if (this.argumentBuilder == null) {
                    this.command = new RootCommandNode();
                } else {
                    if ((this.flags & 8) != 0) {
                        if (networkNodeArray[this.redirectNode].command == null) {
                            return false;
                        }
                        this.argumentBuilder.redirect(networkNodeArray[this.redirectNode].command);
                    }
                    if ((this.flags & 4) != 0) {
                        this.argumentBuilder.executes(new Command(){

                            public int run(CommandContext commandContext) throws CommandSyntaxException {
                                return 0;
                            }
                        });
                    }
                    this.command = this.argumentBuilder.build();
                }
            }
            for (int n2 : this.children) {
                if (networkNodeArray[n2].command != null) continue;
                return false;
            }
            for (int n2 : this.children) {
                CommandNode commandNode = networkNodeArray[n2].command;
                Preconditions.checkArgument(!(commandNode instanceof RootCommandNode), "Cannot have RootCommandNode as child");
                this.command.addChild(commandNode);
            }
            return true;
        }

        public NetworkNode(ArgumentBuilder argumentBuilder, byte by, int n2, int[] nArray) {
            this.argumentBuilder = argumentBuilder;
            this.flags = by;
            this.redirectNode = n2;
            this.children = nArray;
        }

        public ArgumentBuilder getArgumentBuilder() {
            return this.argumentBuilder;
        }

        public byte getFlags() {
            return this.flags;
        }

        public int getRedirectNode() {
            return this.redirectNode;
        }

        public int[] getChildren() {
            return this.children;
        }

        public CommandNode getCommand() {
            return this.command;
        }

        public void setCommand(CommandNode commandNode) {
            this.command = commandNode;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof NetworkNode)) {
                return false;
            }
            NetworkNode networkNode = (NetworkNode)object;
            if (!networkNode.canEqual(this)) {
                return false;
            }
            if (this.getFlags() != networkNode.getFlags()) {
                return false;
            }
            if (this.getRedirectNode() != networkNode.getRedirectNode()) {
                return false;
            }
            ArgumentBuilder argumentBuilder = this.getArgumentBuilder();
            ArgumentBuilder argumentBuilder2 = networkNode.getArgumentBuilder();
            if (argumentBuilder == null ? argumentBuilder2 != null : !argumentBuilder.equals(argumentBuilder2)) {
                return false;
            }
            if (!Arrays.equals(this.getChildren(), networkNode.getChildren())) {
                return false;
            }
            CommandNode commandNode = this.getCommand();
            CommandNode commandNode2 = networkNode.getCommand();
            return !(commandNode == null ? commandNode2 != null : !((Object)commandNode).equals(commandNode2));
        }

        protected boolean canEqual(Object object) {
            return object instanceof NetworkNode;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            n3 = n3 * 59 + this.getFlags();
            n3 = n3 * 59 + this.getRedirectNode();
            ArgumentBuilder argumentBuilder = this.getArgumentBuilder();
            n3 = n3 * 59 + (argumentBuilder == null ? 43 : argumentBuilder.hashCode());
            n3 = n3 * 59 + Arrays.hashCode(this.getChildren());
            CommandNode commandNode = this.getCommand();
            n3 = n3 * 59 + (commandNode == null ? 43 : ((Object)commandNode).hashCode());
            return n3;
        }

        public String toString() {
            return "Commands.NetworkNode(argumentBuilder=" + this.getArgumentBuilder() + ", flags=" + this.getFlags() + ", redirectNode=" + this.getRedirectNode() + ", children=" + Arrays.toString(this.getChildren()) + ", command=" + this.getCommand() + ")";
        }
    }

    private static class ArgumentRegistry {
        private static final Map<String, ArgumentSerializer> PROVIDERS = new HashMap<String, ArgumentSerializer>();
        private static final ArgumentSerializer[] IDS_1_19;
        private static final ArgumentSerializer[] IDS_1_19_3;
        private static final ArgumentSerializer[] IDS_1_19_4;
        private static final ArgumentSerializer[] IDS_1_20_3;
        private static final ArgumentSerializer[] IDS_1_20_5;
        private static final Map<Class<?>, ProperArgumentSerializer<?>> PROPER_PROVIDERS;
        private static final ArgumentSerializer<Void> VOID;
        private static final ArgumentSerializer<Boolean> BOOLEAN;
        private static final ArgumentSerializer<Byte> BYTE;
        private static final ArgumentSerializer<FloatArgumentType> FLOAT_RANGE;
        private static final ArgumentSerializer<DoubleArgumentType> DOUBLE_RANGE;
        private static final ArgumentSerializer<IntegerArgumentType> INTEGER_RANGE;
        private static final ArgumentSerializer<Integer> INTEGER;
        private static final ArgumentSerializer<LongArgumentType> LONG_RANGE;
        private static final ProperArgumentSerializer<StringArgumentType> STRING;
        private static final ArgumentSerializer<String> RAW_STRING;

        private static void register(String string, ArgumentSerializer argumentSerializer) {
            PROVIDERS.put(string, argumentSerializer);
        }

        private static ArgumentSerializer get(String string, ArgumentSerializer argumentSerializer) {
            return argumentSerializer;
        }

        private static ArgumentType<?> read(ByteBuf byteBuf, int n2) {
            ArgumentSerializer argumentSerializer;
            Object object;
            if (n2 >= 759) {
                object = DefinedPacket.readVarInt(byteBuf);
                argumentSerializer = n2 >= 766 ? IDS_1_20_5[(Integer)object] : (n2 >= 765 ? IDS_1_20_3[(Integer)object] : (n2 >= 762 ? IDS_1_19_4[(Integer)object] : (n2 >= 761 ? IDS_1_19_3[(Integer)object] : IDS_1_19[(Integer)object])));
            } else {
                object = DefinedPacket.readString(byteBuf);
                argumentSerializer = PROVIDERS.get((String)object);
            }
            Preconditions.checkArgument(argumentSerializer != null, "No provider for argument " + object);
            Object t2 = argumentSerializer.read(byteBuf);
            return t2 != null && PROPER_PROVIDERS.containsKey(t2.getClass()) ? (ArgumentType)t2 : new DummyType(object, argumentSerializer, t2);
        }

        private static void write(ArgumentType<?> argumentType, ByteBuf byteBuf, int n2) {
            ProperArgumentSerializer<?> properArgumentSerializer = PROPER_PROVIDERS.get(argumentType.getClass());
            if (properArgumentSerializer != null) {
                if (n2 >= 759) {
                    DefinedPacket.writeVarInt(properArgumentSerializer.getIntKey(), byteBuf);
                } else {
                    DefinedPacket.writeString(properArgumentSerializer.getKey(), byteBuf);
                }
                properArgumentSerializer.write(byteBuf, argumentType);
            } else {
                Preconditions.checkArgument(argumentType instanceof DummyType, "Non dummy arg " + argumentType.getClass());
                DummyType dummyType = (DummyType)argumentType;
                if (dummyType.key instanceof Integer) {
                    DefinedPacket.writeVarInt((Integer)dummyType.key, byteBuf);
                } else {
                    DefinedPacket.writeString((String)dummyType.key, byteBuf);
                }
                dummyType.serializer.write(byteBuf, dummyType.value);
            }
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ArgumentRegistry)) {
                return false;
            }
            ArgumentRegistry argumentRegistry = (ArgumentRegistry)object;
            return argumentRegistry.canEqual(this);
        }

        protected boolean canEqual(Object object) {
            return object instanceof ArgumentRegistry;
        }

        public int hashCode() {
            boolean bl = true;
            return 1;
        }

        public String toString() {
            return "Commands.ArgumentRegistry()";
        }

        static {
            PROPER_PROVIDERS = new HashMap();
            VOID = new ArgumentSerializer<Void>(){

                @Override
                protected Void read(ByteBuf byteBuf) {
                    return null;
                }

                @Override
                protected void write(ByteBuf byteBuf, Void void_) {
                }
            };
            BOOLEAN = new ArgumentSerializer<Boolean>(){

                @Override
                protected Boolean read(ByteBuf byteBuf) {
                    return byteBuf.readBoolean();
                }

                @Override
                protected void write(ByteBuf byteBuf, Boolean bl) {
                    byteBuf.writeBoolean(bl);
                }
            };
            BYTE = new ArgumentSerializer<Byte>(){

                @Override
                protected Byte read(ByteBuf byteBuf) {
                    return byteBuf.readByte();
                }

                @Override
                protected void write(ByteBuf byteBuf, Byte by) {
                    byteBuf.writeByte(by.byteValue());
                }
            };
            FLOAT_RANGE = new ArgumentSerializer<FloatArgumentType>(){

                @Override
                protected FloatArgumentType read(ByteBuf byteBuf) {
                    byte by = byteBuf.readByte();
                    float f2 = (by & 1) != 0 ? byteBuf.readFloat() : -3.4028235E38f;
                    float f3 = (by & 2) != 0 ? byteBuf.readFloat() : Float.MAX_VALUE;
                    return FloatArgumentType.floatArg(f2, f3);
                }

                @Override
                protected void write(ByteBuf byteBuf, FloatArgumentType floatArgumentType) {
                    boolean bl = floatArgumentType.getMinimum() != -3.4028235E38f;
                    boolean bl2 = floatArgumentType.getMaximum() != Float.MAX_VALUE;
                    byteBuf.writeByte(Commands.binaryFlag(bl, bl2));
                    if (bl) {
                        byteBuf.writeFloat(floatArgumentType.getMinimum());
                    }
                    if (bl2) {
                        byteBuf.writeFloat(floatArgumentType.getMaximum());
                    }
                }
            };
            DOUBLE_RANGE = new ArgumentSerializer<DoubleArgumentType>(){

                @Override
                protected DoubleArgumentType read(ByteBuf byteBuf) {
                    byte by = byteBuf.readByte();
                    double d2 = (by & 1) != 0 ? byteBuf.readDouble() : -1.7976931348623157E308;
                    double d3 = (by & 2) != 0 ? byteBuf.readDouble() : Double.MAX_VALUE;
                    return DoubleArgumentType.doubleArg(d2, d3);
                }

                @Override
                protected void write(ByteBuf byteBuf, DoubleArgumentType doubleArgumentType) {
                    boolean bl = doubleArgumentType.getMinimum() != -1.7976931348623157E308;
                    boolean bl2 = doubleArgumentType.getMaximum() != Double.MAX_VALUE;
                    byteBuf.writeByte(Commands.binaryFlag(bl, bl2));
                    if (bl) {
                        byteBuf.writeDouble(doubleArgumentType.getMinimum());
                    }
                    if (bl2) {
                        byteBuf.writeDouble(doubleArgumentType.getMaximum());
                    }
                }
            };
            INTEGER_RANGE = new ArgumentSerializer<IntegerArgumentType>(){

                @Override
                protected IntegerArgumentType read(ByteBuf byteBuf) {
                    byte by = byteBuf.readByte();
                    int n2 = (by & 1) != 0 ? byteBuf.readInt() : Integer.MIN_VALUE;
                    int n3 = (by & 2) != 0 ? byteBuf.readInt() : Integer.MAX_VALUE;
                    return IntegerArgumentType.integer(n2, n3);
                }

                @Override
                protected void write(ByteBuf byteBuf, IntegerArgumentType integerArgumentType) {
                    boolean bl = integerArgumentType.getMinimum() != Integer.MIN_VALUE;
                    boolean bl2 = integerArgumentType.getMaximum() != Integer.MAX_VALUE;
                    byteBuf.writeByte(Commands.binaryFlag(bl, bl2));
                    if (bl) {
                        byteBuf.writeInt(integerArgumentType.getMinimum());
                    }
                    if (bl2) {
                        byteBuf.writeInt(integerArgumentType.getMaximum());
                    }
                }
            };
            INTEGER = new ArgumentSerializer<Integer>(){

                @Override
                protected Integer read(ByteBuf byteBuf) {
                    return byteBuf.readInt();
                }

                @Override
                protected void write(ByteBuf byteBuf, Integer n2) {
                    byteBuf.writeInt(n2);
                }
            };
            LONG_RANGE = new ArgumentSerializer<LongArgumentType>(){

                @Override
                protected LongArgumentType read(ByteBuf byteBuf) {
                    byte by = byteBuf.readByte();
                    long l2 = (by & 1) != 0 ? byteBuf.readLong() : Long.MIN_VALUE;
                    long l3 = (by & 2) != 0 ? byteBuf.readLong() : Long.MAX_VALUE;
                    return LongArgumentType.longArg(l2, l3);
                }

                @Override
                protected void write(ByteBuf byteBuf, LongArgumentType longArgumentType) {
                    boolean bl = longArgumentType.getMinimum() != Long.MIN_VALUE;
                    boolean bl2 = longArgumentType.getMaximum() != Long.MAX_VALUE;
                    byteBuf.writeByte(Commands.binaryFlag(bl, bl2));
                    if (bl) {
                        byteBuf.writeLong(longArgumentType.getMinimum());
                    }
                    if (bl2) {
                        byteBuf.writeLong(longArgumentType.getMaximum());
                    }
                }
            };
            STRING = new ProperArgumentSerializer<StringArgumentType>(){

                @Override
                protected StringArgumentType read(ByteBuf byteBuf) {
                    int n2 = DefinedPacket.readVarInt(byteBuf);
                    switch (n2) {
                        case 0: {
                            return StringArgumentType.word();
                        }
                        case 1: {
                            return StringArgumentType.string();
                        }
                        case 2: {
                            return StringArgumentType.greedyString();
                        }
                    }
                    throw new IllegalArgumentException("Unknown string type " + n2);
                }

                @Override
                protected void write(ByteBuf byteBuf, StringArgumentType stringArgumentType) {
                    DefinedPacket.writeVarInt(stringArgumentType.getType().ordinal(), byteBuf);
                }

                @Override
                protected int getIntKey() {
                    return 5;
                }

                @Override
                protected String getKey() {
                    return "brigadier:string";
                }
            };
            RAW_STRING = new ArgumentSerializer<String>(){

                @Override
                protected String read(ByteBuf byteBuf) {
                    return DefinedPacket.readString(byteBuf);
                }

                @Override
                protected void write(ByteBuf byteBuf, String string) {
                    DefinedPacket.writeString(string, byteBuf);
                }
            };
            ArgumentRegistry.register("brigadier:bool", VOID);
            ArgumentRegistry.register("brigadier:float", FLOAT_RANGE);
            ArgumentRegistry.register("brigadier:double", DOUBLE_RANGE);
            ArgumentRegistry.register("brigadier:integer", INTEGER_RANGE);
            ArgumentRegistry.register("brigadier:long", LONG_RANGE);
            ArgumentRegistry.register("brigadier:string", STRING);
            PROPER_PROVIDERS.put(StringArgumentType.class, STRING);
            ArgumentRegistry.register("minecraft:entity", BYTE);
            ArgumentRegistry.register("minecraft:game_profile", VOID);
            ArgumentRegistry.register("minecraft:block_pos", VOID);
            ArgumentRegistry.register("minecraft:column_pos", VOID);
            ArgumentRegistry.register("minecraft:vec3", VOID);
            ArgumentRegistry.register("minecraft:vec2", VOID);
            ArgumentRegistry.register("minecraft:block_state", VOID);
            ArgumentRegistry.register("minecraft:block_predicate", VOID);
            ArgumentRegistry.register("minecraft:item_stack", VOID);
            ArgumentRegistry.register("minecraft:item_predicate", VOID);
            ArgumentRegistry.register("minecraft:color", VOID);
            ArgumentRegistry.register("minecraft:component", VOID);
            ArgumentRegistry.register("minecraft:message", VOID);
            ArgumentRegistry.register("minecraft:nbt_compound_tag", VOID);
            ArgumentRegistry.register("minecraft:nbt_tag", VOID);
            ArgumentRegistry.register("minecraft:nbt_path", VOID);
            ArgumentRegistry.register("minecraft:objective", VOID);
            ArgumentRegistry.register("minecraft:objective_criteria", VOID);
            ArgumentRegistry.register("minecraft:operation", VOID);
            ArgumentRegistry.register("minecraft:particle", VOID);
            ArgumentRegistry.register("minecraft:angle", VOID);
            ArgumentRegistry.register("minecraft:rotation", VOID);
            ArgumentRegistry.register("minecraft:scoreboard_slot", VOID);
            ArgumentRegistry.register("minecraft:score_holder", BYTE);
            ArgumentRegistry.register("minecraft:swizzle", VOID);
            ArgumentRegistry.register("minecraft:team", VOID);
            ArgumentRegistry.register("minecraft:item_slot", VOID);
            ArgumentRegistry.register("minecraft:resource_location", VOID);
            ArgumentRegistry.register("minecraft:mob_effect", VOID);
            ArgumentRegistry.register("minecraft:function", VOID);
            ArgumentRegistry.register("minecraft:entity_anchor", VOID);
            ArgumentRegistry.register("minecraft:int_range", VOID);
            ArgumentRegistry.register("minecraft:float_range", VOID);
            ArgumentRegistry.register("minecraft:item_enchantment", VOID);
            ArgumentRegistry.register("minecraft:entity_summon", VOID);
            ArgumentRegistry.register("minecraft:dimension", VOID);
            ArgumentRegistry.register("minecraft:time", VOID);
            ArgumentRegistry.register("minecraft:resource_or_tag", RAW_STRING);
            ArgumentRegistry.register("minecraft:resource", RAW_STRING);
            ArgumentRegistry.register("minecraft:uuid", VOID);
            ArgumentRegistry.register("minecraft:nbt", VOID);
            IDS_1_19 = new ArgumentSerializer[]{ArgumentRegistry.get("brigadier:bool", VOID), ArgumentRegistry.get("brigadier:float", FLOAT_RANGE), ArgumentRegistry.get("brigadier:double", DOUBLE_RANGE), ArgumentRegistry.get("brigadier:integer", INTEGER_RANGE), ArgumentRegistry.get("brigadier:long", LONG_RANGE), ArgumentRegistry.get("brigadier:string", STRING), ArgumentRegistry.get("minecraft:entity", BYTE), ArgumentRegistry.get("minecraft:game_profile", VOID), ArgumentRegistry.get("minecraft:block_pos", VOID), ArgumentRegistry.get("minecraft:column_pos", VOID), ArgumentRegistry.get("minecraft:vec3", VOID), ArgumentRegistry.get("minecraft:vec2", VOID), ArgumentRegistry.get("minecraft:block_state", VOID), ArgumentRegistry.get("minecraft:block_predicate", VOID), ArgumentRegistry.get("minecraft:item_stack", VOID), ArgumentRegistry.get("minecraft:item_predicate", VOID), ArgumentRegistry.get("minecraft:color", VOID), ArgumentRegistry.get("minecraft:component", VOID), ArgumentRegistry.get("minecraft:message", VOID), ArgumentRegistry.get("minecraft:nbt_compound_tag", VOID), ArgumentRegistry.get("minecraft:nbt_tag", VOID), ArgumentRegistry.get("minecraft:nbt_path", VOID), ArgumentRegistry.get("minecraft:objective", VOID), ArgumentRegistry.get("minecraft:objective_criteria", VOID), ArgumentRegistry.get("minecraft:operation", VOID), ArgumentRegistry.get("minecraft:particle", VOID), ArgumentRegistry.get("minecraft:angle", VOID), ArgumentRegistry.get("minecraft:rotation", VOID), ArgumentRegistry.get("minecraft:scoreboard_slot", VOID), ArgumentRegistry.get("minecraft:score_holder", BYTE), ArgumentRegistry.get("minecraft:swizzle", VOID), ArgumentRegistry.get("minecraft:team", VOID), ArgumentRegistry.get("minecraft:item_slot", VOID), ArgumentRegistry.get("minecraft:resource_location", VOID), ArgumentRegistry.get("minecraft:mob_effect", VOID), ArgumentRegistry.get("minecraft:function", VOID), ArgumentRegistry.get("minecraft:entity_anchor", VOID), ArgumentRegistry.get("minecraft:int_range", VOID), ArgumentRegistry.get("minecraft:float_range", VOID), ArgumentRegistry.get("minecraft:item_enchantment", VOID), ArgumentRegistry.get("minecraft:entity_summon", VOID), ArgumentRegistry.get("minecraft:dimension", VOID), ArgumentRegistry.get("minecraft:time", VOID), ArgumentRegistry.get("minecraft:resource_or_tag", RAW_STRING), ArgumentRegistry.get("minecraft:resource", RAW_STRING), ArgumentRegistry.get("minecraft:template_mirror", VOID), ArgumentRegistry.get("minecraft:template_rotation", VOID), ArgumentRegistry.get("minecraft:uuid", VOID)};
            IDS_1_19_3 = new ArgumentSerializer[]{ArgumentRegistry.get("brigadier:bool", VOID), ArgumentRegistry.get("brigadier:float", FLOAT_RANGE), ArgumentRegistry.get("brigadier:double", DOUBLE_RANGE), ArgumentRegistry.get("brigadier:integer", INTEGER_RANGE), ArgumentRegistry.get("brigadier:long", LONG_RANGE), ArgumentRegistry.get("brigadier:string", STRING), ArgumentRegistry.get("minecraft:entity", BYTE), ArgumentRegistry.get("minecraft:game_profile", VOID), ArgumentRegistry.get("minecraft:block_pos", VOID), ArgumentRegistry.get("minecraft:column_pos", VOID), ArgumentRegistry.get("minecraft:vec3", VOID), ArgumentRegistry.get("minecraft:vec2", VOID), ArgumentRegistry.get("minecraft:block_state", VOID), ArgumentRegistry.get("minecraft:block_predicate", VOID), ArgumentRegistry.get("minecraft:item_stack", VOID), ArgumentRegistry.get("minecraft:item_predicate", VOID), ArgumentRegistry.get("minecraft:color", VOID), ArgumentRegistry.get("minecraft:component", VOID), ArgumentRegistry.get("minecraft:message", VOID), ArgumentRegistry.get("minecraft:nbt_compound_tag", VOID), ArgumentRegistry.get("minecraft:nbt_tag", VOID), ArgumentRegistry.get("minecraft:nbt_path", VOID), ArgumentRegistry.get("minecraft:objective", VOID), ArgumentRegistry.get("minecraft:objective_criteria", VOID), ArgumentRegistry.get("minecraft:operation", VOID), ArgumentRegistry.get("minecraft:particle", VOID), ArgumentRegistry.get("minecraft:angle", VOID), ArgumentRegistry.get("minecraft:rotation", VOID), ArgumentRegistry.get("minecraft:scoreboard_slot", VOID), ArgumentRegistry.get("minecraft:score_holder", BYTE), ArgumentRegistry.get("minecraft:swizzle", VOID), ArgumentRegistry.get("minecraft:team", VOID), ArgumentRegistry.get("minecraft:item_slot", VOID), ArgumentRegistry.get("minecraft:resource_location", VOID), ArgumentRegistry.get("minecraft:function", VOID), ArgumentRegistry.get("minecraft:entity_anchor", VOID), ArgumentRegistry.get("minecraft:int_range", VOID), ArgumentRegistry.get("minecraft:float_range", VOID), ArgumentRegistry.get("minecraft:dimension", VOID), ArgumentRegistry.get("minecraft:gamemode", VOID), ArgumentRegistry.get("minecraft:time", VOID), ArgumentRegistry.get("minecraft:resource_or_tag", RAW_STRING), ArgumentRegistry.get("minecraft:resource_or_tag_key", RAW_STRING), ArgumentRegistry.get("minecraft:resource", RAW_STRING), ArgumentRegistry.get("minecraft:resource_key", RAW_STRING), ArgumentRegistry.get("minecraft:template_mirror", VOID), ArgumentRegistry.get("minecraft:template_rotation", VOID), ArgumentRegistry.get("minecraft:uuid", VOID)};
            IDS_1_19_4 = new ArgumentSerializer[]{ArgumentRegistry.get("brigadier:bool", VOID), ArgumentRegistry.get("brigadier:float", FLOAT_RANGE), ArgumentRegistry.get("brigadier:double", DOUBLE_RANGE), ArgumentRegistry.get("brigadier:integer", INTEGER_RANGE), ArgumentRegistry.get("brigadier:long", LONG_RANGE), ArgumentRegistry.get("brigadier:string", STRING), ArgumentRegistry.get("minecraft:entity", BYTE), ArgumentRegistry.get("minecraft:game_profile", VOID), ArgumentRegistry.get("minecraft:block_pos", VOID), ArgumentRegistry.get("minecraft:column_pos", VOID), ArgumentRegistry.get("minecraft:vec3", VOID), ArgumentRegistry.get("minecraft:vec2", VOID), ArgumentRegistry.get("minecraft:block_state", VOID), ArgumentRegistry.get("minecraft:block_predicate", VOID), ArgumentRegistry.get("minecraft:item_stack", VOID), ArgumentRegistry.get("minecraft:item_predicate", VOID), ArgumentRegistry.get("minecraft:color", VOID), ArgumentRegistry.get("minecraft:component", VOID), ArgumentRegistry.get("minecraft:message", VOID), ArgumentRegistry.get("minecraft:nbt_compound_tag", VOID), ArgumentRegistry.get("minecraft:nbt_tag", VOID), ArgumentRegistry.get("minecraft:nbt_path", VOID), ArgumentRegistry.get("minecraft:objective", VOID), ArgumentRegistry.get("minecraft:objective_criteria", VOID), ArgumentRegistry.get("minecraft:operation", VOID), ArgumentRegistry.get("minecraft:particle", VOID), ArgumentRegistry.get("minecraft:angle", VOID), ArgumentRegistry.get("minecraft:rotation", VOID), ArgumentRegistry.get("minecraft:scoreboard_slot", VOID), ArgumentRegistry.get("minecraft:score_holder", BYTE), ArgumentRegistry.get("minecraft:swizzle", VOID), ArgumentRegistry.get("minecraft:team", VOID), ArgumentRegistry.get("minecraft:item_slot", VOID), ArgumentRegistry.get("minecraft:resource_location", VOID), ArgumentRegistry.get("minecraft:function", VOID), ArgumentRegistry.get("minecraft:entity_anchor", VOID), ArgumentRegistry.get("minecraft:int_range", VOID), ArgumentRegistry.get("minecraft:float_range", VOID), ArgumentRegistry.get("minecraft:dimension", VOID), ArgumentRegistry.get("minecraft:gamemode", VOID), ArgumentRegistry.get("minecraft:time", INTEGER), ArgumentRegistry.get("minecraft:resource_or_tag", RAW_STRING), ArgumentRegistry.get("minecraft:resource_or_tag_key", RAW_STRING), ArgumentRegistry.get("minecraft:resource", RAW_STRING), ArgumentRegistry.get("minecraft:resource_key", RAW_STRING), ArgumentRegistry.get("minecraft:template_mirror", VOID), ArgumentRegistry.get("minecraft:template_rotation", VOID), ArgumentRegistry.get("minecraft:uuid", VOID), ArgumentRegistry.get("minecraft:heightmap", VOID)};
            IDS_1_20_3 = new ArgumentSerializer[]{ArgumentRegistry.get("brigadier:bool", VOID), ArgumentRegistry.get("brigadier:float", FLOAT_RANGE), ArgumentRegistry.get("brigadier:double", DOUBLE_RANGE), ArgumentRegistry.get("brigadier:integer", INTEGER_RANGE), ArgumentRegistry.get("brigadier:long", LONG_RANGE), ArgumentRegistry.get("brigadier:string", STRING), ArgumentRegistry.get("minecraft:entity", BYTE), ArgumentRegistry.get("minecraft:game_profile", VOID), ArgumentRegistry.get("minecraft:block_pos", VOID), ArgumentRegistry.get("minecraft:column_pos", VOID), ArgumentRegistry.get("minecraft:vec3", VOID), ArgumentRegistry.get("minecraft:vec2", VOID), ArgumentRegistry.get("minecraft:block_state", VOID), ArgumentRegistry.get("minecraft:block_predicate", VOID), ArgumentRegistry.get("minecraft:item_stack", VOID), ArgumentRegistry.get("minecraft:item_predicate", VOID), ArgumentRegistry.get("minecraft:color", VOID), ArgumentRegistry.get("minecraft:component", VOID), ArgumentRegistry.get("minecraft:style", VOID), ArgumentRegistry.get("minecraft:message", VOID), ArgumentRegistry.get("minecraft:nbt_compound_tag", VOID), ArgumentRegistry.get("minecraft:nbt_tag", VOID), ArgumentRegistry.get("minecraft:nbt_path", VOID), ArgumentRegistry.get("minecraft:objective", VOID), ArgumentRegistry.get("minecraft:objective_criteria", VOID), ArgumentRegistry.get("minecraft:operation", VOID), ArgumentRegistry.get("minecraft:particle", VOID), ArgumentRegistry.get("minecraft:angle", VOID), ArgumentRegistry.get("minecraft:rotation", VOID), ArgumentRegistry.get("minecraft:scoreboard_slot", VOID), ArgumentRegistry.get("minecraft:score_holder", BYTE), ArgumentRegistry.get("minecraft:swizzle", VOID), ArgumentRegistry.get("minecraft:team", VOID), ArgumentRegistry.get("minecraft:item_slot", VOID), ArgumentRegistry.get("minecraft:resource_location", VOID), ArgumentRegistry.get("minecraft:function", VOID), ArgumentRegistry.get("minecraft:entity_anchor", VOID), ArgumentRegistry.get("minecraft:int_range", VOID), ArgumentRegistry.get("minecraft:float_range", VOID), ArgumentRegistry.get("minecraft:dimension", VOID), ArgumentRegistry.get("minecraft:gamemode", VOID), ArgumentRegistry.get("minecraft:time", INTEGER), ArgumentRegistry.get("minecraft:resource_or_tag", RAW_STRING), ArgumentRegistry.get("minecraft:resource_or_tag_key", RAW_STRING), ArgumentRegistry.get("minecraft:resource", RAW_STRING), ArgumentRegistry.get("minecraft:resource_key", RAW_STRING), ArgumentRegistry.get("minecraft:template_mirror", VOID), ArgumentRegistry.get("minecraft:template_rotation", VOID), ArgumentRegistry.get("minecraft:uuid", VOID), ArgumentRegistry.get("minecraft:heightmap", VOID)};
            IDS_1_20_5 = new ArgumentSerializer[]{ArgumentRegistry.get("brigadier:bool", VOID), ArgumentRegistry.get("brigadier:float", FLOAT_RANGE), ArgumentRegistry.get("brigadier:double", DOUBLE_RANGE), ArgumentRegistry.get("brigadier:integer", INTEGER_RANGE), ArgumentRegistry.get("brigadier:long", LONG_RANGE), ArgumentRegistry.get("brigadier:string", STRING), ArgumentRegistry.get("minecraft:entity", BYTE), ArgumentRegistry.get("minecraft:game_profile", VOID), ArgumentRegistry.get("minecraft:block_pos", VOID), ArgumentRegistry.get("minecraft:column_pos", VOID), ArgumentRegistry.get("minecraft:vec3", VOID), ArgumentRegistry.get("minecraft:vec2", VOID), ArgumentRegistry.get("minecraft:block_state", VOID), ArgumentRegistry.get("minecraft:block_predicate", VOID), ArgumentRegistry.get("minecraft:item_stack", VOID), ArgumentRegistry.get("minecraft:item_predicate", VOID), ArgumentRegistry.get("minecraft:color", VOID), ArgumentRegistry.get("minecraft:component", VOID), ArgumentRegistry.get("minecraft:style", VOID), ArgumentRegistry.get("minecraft:message", VOID), ArgumentRegistry.get("minecraft:nbt_compound_tag", VOID), ArgumentRegistry.get("minecraft:nbt_tag", VOID), ArgumentRegistry.get("minecraft:nbt_path", VOID), ArgumentRegistry.get("minecraft:objective", VOID), ArgumentRegistry.get("minecraft:objective_criteria", VOID), ArgumentRegistry.get("minecraft:operation", VOID), ArgumentRegistry.get("minecraft:particle", VOID), ArgumentRegistry.get("minecraft:angle", VOID), ArgumentRegistry.get("minecraft:rotation", VOID), ArgumentRegistry.get("minecraft:scoreboard_slot", VOID), ArgumentRegistry.get("minecraft:score_holder", BYTE), ArgumentRegistry.get("minecraft:swizzle", VOID), ArgumentRegistry.get("minecraft:team", VOID), ArgumentRegistry.get("minecraft:item_slot", VOID), ArgumentRegistry.get("minecraft:item_slots", VOID), ArgumentRegistry.get("minecraft:resource_location", VOID), ArgumentRegistry.get("minecraft:function", VOID), ArgumentRegistry.get("minecraft:entity_anchor", VOID), ArgumentRegistry.get("minecraft:int_range", VOID), ArgumentRegistry.get("minecraft:float_range", VOID), ArgumentRegistry.get("minecraft:dimension", VOID), ArgumentRegistry.get("minecraft:gamemode", VOID), ArgumentRegistry.get("minecraft:time", INTEGER), ArgumentRegistry.get("minecraft:resource_or_tag", RAW_STRING), ArgumentRegistry.get("minecraft:resource_or_tag_key", RAW_STRING), ArgumentRegistry.get("minecraft:resource", RAW_STRING), ArgumentRegistry.get("minecraft:resource_key", RAW_STRING), ArgumentRegistry.get("minecraft:template_mirror", VOID), ArgumentRegistry.get("minecraft:template_rotation", VOID), ArgumentRegistry.get("minecraft:uuid", VOID), ArgumentRegistry.get("minecraft:heightmap", VOID)};
        }

        private static abstract class ArgumentSerializer<T> {
            private ArgumentSerializer() {
            }

            protected abstract T read(ByteBuf var1);

            protected abstract void write(ByteBuf var1, T var2);
        }

        private static class DummyType<T>
        implements ArgumentType<T> {
            private final Object key;
            private final ArgumentSerializer<T> serializer;
            private final T value;

            @Override
            public T parse(StringReader stringReader) throws CommandSyntaxException {
                throw new UnsupportedOperationException("Not supported.");
            }

            public DummyType(Object object, ArgumentSerializer<T> argumentSerializer, T t2) {
                this.key = object;
                this.serializer = argumentSerializer;
                this.value = t2;
            }

            public Object getKey() {
                return this.key;
            }

            public ArgumentSerializer<T> getSerializer() {
                return this.serializer;
            }

            public T getValue() {
                return this.value;
            }

            public boolean equals(Object object) {
                if (object == this) {
                    return true;
                }
                if (!(object instanceof DummyType)) {
                    return false;
                }
                DummyType dummyType = (DummyType)object;
                if (!dummyType.canEqual(this)) {
                    return false;
                }
                Object object2 = this.getKey();
                Object object3 = dummyType.getKey();
                if (object2 == null ? object3 != null : !object2.equals(object3)) {
                    return false;
                }
                ArgumentSerializer<T> argumentSerializer = this.getSerializer();
                ArgumentSerializer<T> argumentSerializer2 = dummyType.getSerializer();
                if (argumentSerializer == null ? argumentSerializer2 != null : !argumentSerializer.equals(argumentSerializer2)) {
                    return false;
                }
                T t2 = this.getValue();
                T t3 = dummyType.getValue();
                return !(t2 == null ? t3 != null : !t2.equals(t3));
            }

            protected boolean canEqual(Object object) {
                return object instanceof DummyType;
            }

            public int hashCode() {
                int n2 = 59;
                int n3 = 1;
                Object object = this.getKey();
                n3 = n3 * 59 + (object == null ? 43 : object.hashCode());
                ArgumentSerializer<T> argumentSerializer = this.getSerializer();
                n3 = n3 * 59 + (argumentSerializer == null ? 43 : argumentSerializer.hashCode());
                T t2 = this.getValue();
                n3 = n3 * 59 + (t2 == null ? 43 : t2.hashCode());
                return n3;
            }

            public String toString() {
                return "Commands.ArgumentRegistry.DummyType(key=" + this.getKey() + ", serializer=" + this.getSerializer() + ", value=" + this.getValue() + ")";
            }
        }

        private static abstract class ProperArgumentSerializer<T>
        extends ArgumentSerializer<T> {
            private ProperArgumentSerializer() {
            }

            protected abstract int getIntKey();

            protected abstract String getKey();
        }
    }

    public static class SuggestionRegistry {
        public static final SuggestionProvider ASK_SERVER = new DummyProvider("minecraft:ask_server");
        private static final Map<String, SuggestionProvider<DummyProvider>> PROVIDERS = new HashMap<String, SuggestionProvider<DummyProvider>>();

        private static void registerDummy(String string) {
            PROVIDERS.put(string, new DummyProvider(string));
        }

        private static SuggestionProvider<DummyProvider> getProvider(String string) {
            SuggestionProvider<DummyProvider> suggestionProvider = PROVIDERS.get(string);
            Preconditions.checkArgument(suggestionProvider != null, "Unknown completion provider " + string);
            return suggestionProvider;
        }

        private static String getKey(SuggestionProvider<DummyProvider> suggestionProvider) {
            Preconditions.checkArgument(suggestionProvider instanceof DummyProvider, "Non dummy provider " + suggestionProvider);
            return ((DummyProvider)suggestionProvider).key;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof SuggestionRegistry)) {
                return false;
            }
            SuggestionRegistry suggestionRegistry = (SuggestionRegistry)object;
            return suggestionRegistry.canEqual(this);
        }

        protected boolean canEqual(Object object) {
            return object instanceof SuggestionRegistry;
        }

        public int hashCode() {
            boolean bl = true;
            return 1;
        }

        public String toString() {
            return "Commands.SuggestionRegistry()";
        }

        static {
            PROVIDERS.put("minecraft:ask_server", ASK_SERVER);
            SuggestionRegistry.registerDummy("minecraft:all_recipes");
            SuggestionRegistry.registerDummy("minecraft:available_sounds");
            SuggestionRegistry.registerDummy("minecraft:available_biomes");
            SuggestionRegistry.registerDummy("minecraft:summonable_entities");
        }

        private static final class DummyProvider
        implements SuggestionProvider<DummyProvider> {
            private final String key;

            @Override
            public CompletableFuture<Suggestions> getSuggestions(CommandContext<DummyProvider> commandContext, SuggestionsBuilder suggestionsBuilder) throws CommandSyntaxException {
                return suggestionsBuilder.buildFuture();
            }

            public DummyProvider(String string) {
                this.key = string;
            }

            public String getKey() {
                return this.key;
            }

            public boolean equals(Object object) {
                if (object == this) {
                    return true;
                }
                if (!(object instanceof DummyProvider)) {
                    return false;
                }
                DummyProvider dummyProvider = (DummyProvider)object;
                String string = this.getKey();
                String string2 = dummyProvider.getKey();
                return !(string == null ? string2 != null : !string.equals(string2));
            }

            public int hashCode() {
                int n2 = 59;
                int n3 = 1;
                String string = this.getKey();
                n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
                return n3;
            }

            public String toString() {
                return "Commands.SuggestionRegistry.DummyProvider(key=" + this.getKey() + ")";
            }
        }
    }
}

