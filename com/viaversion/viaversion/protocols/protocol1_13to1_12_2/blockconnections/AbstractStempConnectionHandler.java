package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/AbstractStempConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractStempConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.minecraft.BlockFace[] BLOCK_FACES;
    private final int baseStateId;
    private final java.util.Set blockId;
    private final java.util.Map stemps;

    // ========== МЕТОДЫ ==========

    protected AbstractStempConnectionHandler(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>, java.util.HashSet.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.getId
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.blockId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.stemps, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.baseStateId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction getInitAction(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.getBlockData, java.lang.Integer.valueOf, java.util.Set.contains, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.baseStateId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.BLOCK_FACES, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.blockId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.stemps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lambda$getInitAction$0(java.lang.String arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler arg1, java.lang.String arg2, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg3) {
        // Байткод инструкций: 53
        // Строковые константы: "facing"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.lang.String.equals, java.lang.Integer.valueOf, java.util.Set.add и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.baseStateId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.blockId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap, java.util.Locale.ROOT, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractStempConnectionHandler.stemps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
