package com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.providers;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_12_2to1_13/providers/BackwardsBlockEntityProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BackwardsBlockEntityProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== ПОЛЯ ==========
    private final java.util.Map handlers;

    // ========== МЕТОДЫ ==========

    public BackwardsBlockEntityProvider() {
        // Байткод инструкций: 56
        // Строковые константы: "minecraft:flower_pot", "minecraft:bed", "minecraft:banner" и еще 3
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.FlowerPotHandler.<init>, java.util.Map.put, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.BedHandler.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.providers.BackwardsBlockEntityProvider.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isHandled(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.providers.BackwardsBlockEntityProvider.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg2) throws java.lang.Exception {
        // Байткод инструкций: 84
        // Строковые константы: "id", "Unhandled BlockEntity ", " full tag: " и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue, java.util.Map.get, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.isDebug и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.providers.BackwardsBlockEntityProvider.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, java.lang.String arg2) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Строковые константы: "id", "x", "y" и еще 1
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, com.viaversion.viaversion.api.minecraft.Position.getX, java.lang.Math.toIntExact и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
