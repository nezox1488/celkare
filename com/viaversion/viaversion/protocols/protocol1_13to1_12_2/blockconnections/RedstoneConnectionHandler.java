package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/RedstoneConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class RedstoneConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final java.util.Set redstone;
    private static final com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap connectedBlockStates;
    private static final com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap powerMappings;

    // ========== МЕТОДЫ ==========

    public RedstoneConnectionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction init() {
        // Байткод инструкций: 9
        // Строковые константы: "minecraft:redstone_wire"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static short getStates(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "east", "north", "south" и еще 2
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.getState, java.lang.Integer.parseInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getState(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "none", "side", "up"
        // Вызовы методов: java.lang.String.hashCode, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.connects, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.get, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.getOrDefault и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.EAST, com.viaversion.viaversion.api.minecraft.BlockFace.NORTH, com.viaversion.viaversion.api.minecraft.BlockFace.SOUTH, com.viaversion.viaversion.api.minecraft.BlockFace.WEST, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.powerMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int connects(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, com.viaversion.viaversion.api.minecraft.BlockFace arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.getBlockData, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.connects, java.lang.Integer.valueOf, java.util.Set.contains и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.TOP, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.redstone, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.occludingStates, com.viaversion.viaversion.api.minecraft.BlockFace.BOTTOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean connects(com.viaversion.viaversion.api.minecraft.BlockFace arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "redstoneConnections"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.api.minecraft.BlockFace.opposite, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.BlockData.connectsTo
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$init$0(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "minecraft:redstone_wire", "power"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.lang.String.equals, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, java.lang.Integer.valueOf, java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.redstone, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.connectedBlockStates, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.RedstoneConnectionHandler.powerMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
