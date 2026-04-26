package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/CollectionTypeAdapterFactory$Adapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollectionTypeAdapterFactory$Adapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.gson.TypeAdapter elementTypeAdapter;
    private final com.viaversion.viaversion.libs.gson.internal.ObjectConstructor constructor;

    // ========== МЕТОДЫ ==========

    public CollectionTypeAdapterFactory$Adapter(com.viaversion.viaversion.libs.gson.Gson arg0, java.lang.reflect.Type arg1, com.viaversion.viaversion.libs.gson.TypeAdapter arg2, com.viaversion.viaversion.libs.gson.internal.ObjectConstructor arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.elementTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.internal.ObjectConstructor.construct, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginArray, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.constructor, com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.elementTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.util.Collection arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginArray, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.elementTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.CollectionTypeAdapterFactory$Adapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
