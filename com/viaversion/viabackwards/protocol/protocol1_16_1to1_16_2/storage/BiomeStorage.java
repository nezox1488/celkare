package com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_16_1to1_16_2/storage/BiomeStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BiomeStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap modernToLegacyBiomes;

    // ========== МЕТОДЫ ==========

    public BiomeStorage() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.defaultReturnValue
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.storage.BiomeStorage.modernToLegacyBiomes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addBiome(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.data.BiomeMappings.toLegacyBiome, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.storage.BiomeStorage.modernToLegacyBiomes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int legacyBiome(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.get
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.storage.BiomeStorage.modernToLegacyBiomes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.clear
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.storage.BiomeStorage.modernToLegacyBiomes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
