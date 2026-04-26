package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/ReflectiveTypeAdapterFactory$Adapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReflectiveTypeAdapterFactory$Adapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.google.gson.internal.ObjectConstructor constructor;
    private final java.util.Map boundFields;

    // ========== МЕТОДЫ ==========

    ReflectiveTypeAdapterFactory$Adapter(com.google.gson.internal.ObjectConstructor arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.constructor, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.boundFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 66
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, com.google.gson.internal.ObjectConstructor.construct, com.google.gson.stream.JsonReader.beginObject, com.google.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.constructor, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.boundFields, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.deserialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.beginObject, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.boundFields, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
