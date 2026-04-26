package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/ChorusPlantConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ChorusPlantConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler {

    // ========== ПОЛЯ ==========
    private final int endstone;

    // ========== МЕТОДЫ ==========

    static java.util.List init() {
        // Байткод инструкций: 22
        // Строковые константы: "minecraft:chorus_plant"
        // Вызовы методов: java.util.ArrayList.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.getInitAction, java.util.List.add, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.getExtraAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ChorusPlantConnectionHandler() {
        // Байткод инструкций: 8
        // Строковые константы: "minecraft:end_stone"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.getId
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.endstone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction getExtraAction() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte getStates(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "up", "true", "down" и еще 1
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler.getStates, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte getStates(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler.getStates, com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.getBlockData, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.connects
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.TOP, com.viaversion.viaversion.api.minecraft.BlockFace.BOTTOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean connects(com.viaversion.viaversion.api.minecraft.BlockFace arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.getBlockStates, java.lang.Integer.valueOf, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.BOTTOM, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.endstone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$getExtraAction$0(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "minecraft:chorus_flower"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.lang.String.equals, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ChorusPlantConnectionHandler.getBlockStates, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getSavedBlockStateId, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
