package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/VineConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class VineConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final java.util.Set vines;

    // ========== МЕТОДЫ ==========

    VineConnectionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction init() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.isAttachedToBlock, com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.getBlockData, java.lang.Integer.valueOf, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.TOP, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.vines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isAttachedToBlock(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.isAttachedToBlock
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.EAST, com.viaversion.viaversion.api.minecraft.BlockFace.WEST, com.viaversion.viaversion.api.minecraft.BlockFace.NORTH, com.viaversion.viaversion.api.minecraft.BlockFace.SOUTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isAttachedToBlock(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, com.viaversion.viaversion.api.minecraft.BlockFace arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.getBlockData, com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.occludingStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$init$0(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "minecraft:vine"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.lang.String.equals, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, java.lang.Integer.valueOf, java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.VineConnectionHandler.vines, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
