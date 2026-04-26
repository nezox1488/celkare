package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/MapTypeAdapterFactory$Adapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class MapTypeAdapterFactory$Adapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.gson.TypeAdapter keyTypeAdapter;
    private final com.viaversion.viaversion.libs.gson.TypeAdapter valueTypeAdapter;
    private final com.viaversion.viaversion.libs.gson.internal.ObjectConstructor constructor;
    final com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory this$0;

    // ========== МЕТОДЫ ==========

    public MapTypeAdapterFactory$Adapter(com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory arg0, com.viaversion.viaversion.libs.gson.Gson arg1, java.lang.reflect.Type arg2, com.viaversion.viaversion.libs.gson.TypeAdapter arg3, java.lang.reflect.Type arg4, com.viaversion.viaversion.libs.gson.TypeAdapter arg5, com.viaversion.viaversion.libs.gson.internal.ObjectConstructor arg6) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.this$0, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.keyTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.valueTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 111
        // Строковые константы: "duplicate key: ", "duplicate key: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.internal.ObjectConstructor.construct, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginArray, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.constructor, com.viaversion.viaversion.libs.gson.stream.JsonToken.BEGIN_ARRAY, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.keyTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.valueTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.util.Map arg1) throws java.io.IOException {
        // Байткод инструкций: 182
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginObject, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.this$0, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory.complexMapKeySerialization, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.valueTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.keyTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String keyToString(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "null"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonPrimitive, com.viaversion.viaversion.libs.gson.JsonElement.getAsJsonPrimitive, com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.MapTypeAdapterFactory$Adapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
