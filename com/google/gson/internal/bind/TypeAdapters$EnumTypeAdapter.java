package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/TypeAdapters$EnumTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class TypeAdapters$EnumTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final java.util.Map nameToConstant;
    private final java.util.Map constantToName;

    // ========== МЕТОДЫ ==========

    public TypeAdapters$EnumTypeAdapter(java.lang.Class arg0) {
        // Байткод инструкций: 95
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, java.util.HashMap.<init>, java.lang.Class.getEnumConstants, java.lang.Enum.name, java.lang.Class.getField и другие...
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter.nameToConstant, com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter.constantToName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Enum read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, com.google.gson.stream.JsonReader.nextString, java.util.Map.get
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter.nameToConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Enum arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, com.google.gson.stream.JsonWriter.value
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter.constantToName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
