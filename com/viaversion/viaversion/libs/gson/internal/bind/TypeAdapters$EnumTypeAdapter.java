package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/TypeAdapters$EnumTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class TypeAdapters$EnumTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final java.util.Map nameToConstant;
    private final java.util.Map stringToConstant;
    private final java.util.Map constantToName;

    // ========== МЕТОДЫ ==========

    public TypeAdapters$EnumTypeAdapter(java.lang.Class arg0) {
        // Байткод инструкций: 118
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter$1.<init>, java.security.AccessController.doPrivileged, java.lang.reflect.Field.get и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.nameToConstant, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.stringToConstant, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.constantToName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Enum read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.nameToConstant, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.stringToConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Enum arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.libs.gson.stream.JsonWriter.value
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.constantToName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapters$EnumTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
