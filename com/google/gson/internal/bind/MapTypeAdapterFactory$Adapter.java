package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/MapTypeAdapterFactory$Adapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class MapTypeAdapterFactory$Adapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.google.gson.TypeAdapter keyTypeAdapter;
    private final com.google.gson.TypeAdapter valueTypeAdapter;
    private final com.google.gson.internal.ObjectConstructor constructor;
    final com.google.gson.internal.bind.MapTypeAdapterFactory this$0;

    // ========== МЕТОДЫ ==========

    public MapTypeAdapterFactory$Adapter(com.google.gson.internal.bind.MapTypeAdapterFactory arg0, com.google.gson.Gson arg1, java.lang.reflect.Type arg2, com.google.gson.TypeAdapter arg3, java.lang.reflect.Type arg4, com.google.gson.TypeAdapter arg5, com.google.gson.internal.ObjectConstructor arg6) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>
        // Доступ к полям: com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.this$0, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.keyTypeAdapter, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.valueTypeAdapter, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 111
        // Строковые константы: "duplicate key: ", "duplicate key: "
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, com.google.gson.internal.ObjectConstructor.construct, com.google.gson.stream.JsonReader.beginArray, com.google.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.constructor, com.google.gson.stream.JsonToken.BEGIN_ARRAY, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.keyTypeAdapter, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.valueTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.util.Map arg1) throws java.io.IOException {
        // Байткод инструкций: 178
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.beginObject, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.this$0, com.google.gson.internal.bind.MapTypeAdapterFactory.complexMapKeySerialization, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.valueTypeAdapter, com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.keyTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String keyToString(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "null"
        // Вызовы методов: com.google.gson.JsonElement.isJsonPrimitive, com.google.gson.JsonElement.getAsJsonPrimitive, com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
