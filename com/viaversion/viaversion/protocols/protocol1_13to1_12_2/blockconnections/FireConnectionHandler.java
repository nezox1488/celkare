package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/FireConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FireConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] WOOD_TYPES;
    private static final java.util.Map connectedBlocks;
    private static final java.util.Set flammableBlocks;

    // ========== МЕТОДЫ ==========

    public FireConnectionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addWoodTypes(java.util.Set arg0, java.lang.String arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "minecraft:"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.WOOD_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction init() {
        // Байткод инструкций: 53
        // Строковые константы: "minecraft:tnt", "minecraft:vine", "minecraft:bookshelf" и еще 9
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.add, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.addWoodTypes, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte getStates(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg0) {
        // Байткод инструкций: 64
        // Строковые константы: "east", "true", "north" и еще 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 89
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.getBlockData, java.lang.Integer.valueOf, java.util.Set.contains, java.lang.Byte.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.flammableBlocks, com.viaversion.viaversion.api.minecraft.BlockFace.EAST, com.viaversion.viaversion.api.minecraft.BlockFace.NORTH, com.viaversion.viaversion.api.minecraft.BlockFace.SOUTH, com.viaversion.viaversion.api.minecraft.BlockFace.TOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$init$0(java.util.Set arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler arg1, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "_wool", "_carpet", "minecraft:fire"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.lang.String.contains, java.util.Set.contains, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.flammableBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.FireConnectionHandler.connectedBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
