package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/TripwireConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TripwireConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final java.util.Map tripwireDataMap;
    private static final java.util.Map connectedBlocks;
    private static final java.util.Map tripwireHooks;

    // ========== МЕТОДЫ ==========

    public TripwireConnectionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction init() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte getStates(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "attached", "true", "disarmed" и еще 11
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 155
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler$TripwireData.isAttached, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler$TripwireData.isDisarmed, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler$TripwireData.isPowered и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler.tripwireDataMap, com.viaversion.viaversion.api.minecraft.BlockFace.EAST, com.viaversion.viaversion.api.minecraft.BlockFace.NORTH, com.viaversion.viaversion.api.minecraft.BlockFace.SOUTH, com.viaversion.viaversion.api.minecraft.BlockFace.WEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$init$0(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "minecraft:tripwire_hook", "facing", "minecraft:tripwire" и еще 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.lang.String.equals, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, java.lang.Integer.valueOf, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler.tripwireHooks, java.util.Locale.ROOT, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler.tripwireDataMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.TripwireConnectionHandler.connectedBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
