package com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/data/MappingData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MappingData extends com.viaversion.viaversion.api.data.MappingDataBase {

    // ========== ПОЛЯ ==========
    private com.viaversion.viaversion.libs.fastutil.ints.IntSet motionBlocking;
    private com.viaversion.viaversion.libs.fastutil.ints.IntSet nonFullBlocks;

    // ========== МЕТОДЫ ==========

    public MappingData() {
        // Байткод инструкций: 5
        // Строковые константы: "1.13.2", "1.14"
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 179
        // Строковые константы: "blockstates", "heightMapData-1.14.json", "MOTION_BLOCKING" и еще 6
        // Числовые константы: 0.99, 0.99
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.size, java.util.HashMap.<init>, java.util.Set.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.motionBlocking, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.nonFullBlocks, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.blockStateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet getMotionBlocking() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.motionBlocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet getNonFullBlocks() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.nonFullBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
