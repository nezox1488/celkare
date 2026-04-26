package com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16_2to1_16_1/data/MappingData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MappingData extends com.viaversion.viaversion.api.data.MappingDataBase {

    // ========== ПОЛЯ ==========
    private final java.util.Map dimensionDataMap;
    private com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag dimensionRegistry;

    // ========== МЕТОДЫ ==========

    public MappingData() {
        // Байткод инструкций: 11
        // Строковые константы: "1.16", "1.16.2"
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData.dimensionDataMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "dimension-registry-1.16.2.nbt", "Error loading dimension regist...", "minecraft:dimension_type" и еще 3
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.getResource, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.readCompressedInputStream, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.severe и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData.dimensionRegistry, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData.dimensionDataMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getDimensionDataMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData.dimensionDataMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag getDimensionRegistry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData.dimensionRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
