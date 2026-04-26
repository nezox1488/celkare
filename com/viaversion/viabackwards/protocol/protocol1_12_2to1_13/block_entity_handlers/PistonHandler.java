package com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_12_2to1_13/block_entity_handlers/PistonHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PistonHandler implements com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.providers.BackwardsBlockEntityProvider$BackwardsBlockEntityHandler {

    // ========== ПОЛЯ ==========
    private final java.util.Map pistonIds;

    // ========== МЕТОДЫ ==========

    public PistonHandler() {
        // Байткод инструкций: 104
        // Строковые константы: "keyToId", "piston", "mapping-1.13.json" и еще 2
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isServersideBlockConnections, java.lang.Class.getDeclaredField и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.PistonHandler.pistonIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addEntries(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "piston", "sticky_piston", "\[" и еще 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.getNewBlockStateId, java.lang.Integer.valueOf, java.util.Map.put, java.lang.String.substring, java.lang.String.startsWith и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.Protocol1_12_2To1_13.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.PistonHandler.pistonIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag transform(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "blockState", "blockId", "blockData"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.PistonHandler.getDataFromTag, java.util.Map.get, java.lang.Integer.intValue, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.PistonHandler.pistonIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getDataFromTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "Name", "Properties", "," и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
