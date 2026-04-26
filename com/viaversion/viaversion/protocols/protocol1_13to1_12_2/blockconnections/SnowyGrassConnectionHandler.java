package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/SnowyGrassConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SnowyGrassConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final java.util.Map grassBlocks;
    private static final java.util.Set snows;

    // ========== МЕТОДЫ ==========

    public SnowyGrassConnectionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction init() {
        // Байткод инструкций: 24
        // Строковые константы: "minecraft:grass_block", "minecraft:podzol", "minecraft:mycelium"
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.add, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler.getBlockData, java.lang.Integer.valueOf, java.util.Set.contains, java.lang.Boolean.valueOf
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.TOP, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler.grassBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler.snows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$init$0(java.util.Set arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler arg1, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg2) {
        // Байткод инструкций: 75
        // Строковые константы: "snowy", "true", "snowy" и еще 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.util.Set.contains, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.set и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler.grassBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.SnowyGrassConnectionHandler.snows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
