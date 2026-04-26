package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/TreeTypeAdapter$SingleTypeFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class TreeTypeAdapter$SingleTypeFactory implements com.google.gson.TypeAdapterFactory {

    // ========== ПОЛЯ ==========
    private final com.google.gson.reflect.TypeToken exactType;
    private final boolean matchRawType;
    private final java.lang.Class hierarchyType;
    private final com.google.gson.JsonSerializer serializer;
    private final com.google.gson.JsonDeserializer deserializer;

    // ========== МЕТОДЫ ==========

    TreeTypeAdapter$SingleTypeFactory(java.lang.Object arg0, com.google.gson.reflect.TypeToken arg1, boolean arg2, java.lang.Class arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.internal.$Gson$Preconditions.checkArgument
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.serializer, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.deserializer, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.exactType, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.matchRawType, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.hierarchyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.TypeAdapter create(com.google.gson.Gson arg0, com.google.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.gson.reflect.TypeToken.equals, com.google.gson.reflect.TypeToken.getType, com.google.gson.reflect.TypeToken.getRawType, java.lang.Class.isAssignableFrom, com.google.gson.internal.bind.TreeTypeAdapter.<init>
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.exactType, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.matchRawType, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.hierarchyType, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.serializer, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.deserializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
