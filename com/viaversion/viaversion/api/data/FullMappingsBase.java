package com.viaversion.viaversion.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/FullMappingsBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FullMappingsBase implements com.viaversion.viaversion.api.data.FullMappings {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap stringToId;
    private final com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap mappedStringToId;
    private final java.lang.String[] idToString;
    private final java.lang.String[] mappedIdToString;
    private final com.viaversion.viaversion.api.data.Mappings mappings;

    // ========== МЕТОДЫ ==========

    public FullMappingsBase(com.viaversion.viaversion.libs.gson.JsonArray arg0, com.viaversion.viaversion.libs.gson.JsonArray arg1, com.viaversion.viaversion.api.data.Mappings arg2) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.api.data.MappingDataLoader.arrayToMap, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.defaultReturnValue, com.viaversion.viaversion.libs.gson.JsonArray.size, com.viaversion.viaversion.libs.gson.JsonArray.get и другие...
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.mappings, com.viaversion.viaversion.api.data.FullMappingsBase.stringToId, com.viaversion.viaversion.api.data.FullMappingsBase.mappedStringToId, com.viaversion.viaversion.api.data.FullMappingsBase.idToString, com.viaversion.viaversion.api.data.FullMappingsBase.mappedIdToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.data.Mappings mappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int method10(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getInt
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.stringToId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int mappedId(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getInt
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.mappedStringToId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String identifier(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.idToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String mappedIdentifier(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.mappedIdToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String mappedIdentifier(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.api.data.FullMappingsBase.id, com.viaversion.viaversion.api.data.Mappings.getNewId, com.viaversion.viaversion.api.data.FullMappingsBase.mappedIdentifier
        // Доступ к полям: com.viaversion.viaversion.api.data.FullMappingsBase.mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
