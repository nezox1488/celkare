package com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_12_2to1_13/data/BackwardsMappings.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BackwardsMappings extends com.viaversion.viabackwards.api.data.BackwardsMappings {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap statisticMappings;
    private final java.util.Map translateMappings;

    // ========== МЕТОДЫ ==========

    public BackwardsMappings() {
        // Байткод инструкций: 17
        // Строковые константы: "1.13", "1.12"
        // Вызовы методов: com.viaversion.viabackwards.api.data.BackwardsMappings.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.statisticMappings, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.translateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadVBExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1) {
        // Байткод инструкций: 65
        // Строковые константы: "enchantments", "legacy_enchantments"
        // Вызовы методов: com.viaversion.viabackwards.api.data.VBMappings.vbBuilder, com.viaversion.viaversion.api.data.Mappings$Builder.warnOnMissing, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonArray, com.viaversion.viaversion.api.data.Mappings$Builder.unmapped, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.enchantmentMappings, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.StatisticMappings.CUSTOM_STATS, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.statisticMappings, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.translateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, com.viaversion.viaversion.libs.gson.JsonObject arg3) {
        // Байткод инструкций: 148
        // Строковые константы: "id:", "id:", "" и еще 5
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.indexedObjectToMap, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.data.Mappings loadFromObject(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "blockstates", "blockstates", "blocks" и еще 1
        // Вызовы методов: java.lang.String.equals, java.util.Arrays.fill, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.mapIdentifiers, com.viaversion.viaversion.api.data.IntArrayMappings.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNewBlockStateId(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viabackwards.api.data.BackwardsMappings.getNewBlockStateId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int checkValidity(int arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean shouldWarnOnMissing(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "items"
        // Вызовы методов: com.viaversion.viabackwards.api.data.BackwardsMappings.shouldWarnOnMissing, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap getStatisticMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.statisticMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getTranslateMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.data.BackwardsMappings.translateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
