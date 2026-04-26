package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/ArrayTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ArrayTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    public static final com.google.gson.TypeAdapterFactory FACTORY;
    private final java.lang.Class componentType;
    private final com.google.gson.TypeAdapter componentTypeAdapter;

    // ========== МЕТОДЫ ==========

    public ArrayTypeAdapter(com.google.gson.Gson arg0, com.google.gson.TypeAdapter arg1, java.lang.Class arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>
        // Доступ к полям: com.google.gson.internal.bind.ArrayTypeAdapter.componentTypeAdapter, com.google.gson.internal.bind.ArrayTypeAdapter.componentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, java.util.ArrayList.<init>, com.google.gson.stream.JsonReader.beginArray, com.google.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.ArrayTypeAdapter.componentTypeAdapter, com.google.gson.internal.bind.ArrayTypeAdapter.componentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.beginArray, java.lang.reflect.Array.getLength, java.lang.reflect.Array.get, com.google.gson.TypeAdapter.write
        // Доступ к полям: com.google.gson.internal.bind.ArrayTypeAdapter.componentTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
