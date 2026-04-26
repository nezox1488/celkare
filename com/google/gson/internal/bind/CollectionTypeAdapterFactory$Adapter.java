package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/CollectionTypeAdapterFactory$Adapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CollectionTypeAdapterFactory$Adapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.google.gson.TypeAdapter elementTypeAdapter;
    private final com.google.gson.internal.ObjectConstructor constructor;

    // ========== МЕТОДЫ ==========

    public CollectionTypeAdapterFactory$Adapter(com.google.gson.Gson arg0, java.lang.reflect.Type arg1, com.google.gson.TypeAdapter arg2, com.google.gson.internal.ObjectConstructor arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>
        // Доступ к полям: com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.elementTypeAdapter, com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, com.google.gson.internal.ObjectConstructor.construct, com.google.gson.stream.JsonReader.beginArray, com.google.gson.stream.JsonReader.hasNext
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.constructor, com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.elementTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.util.Collection arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.beginArray, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.elementTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
