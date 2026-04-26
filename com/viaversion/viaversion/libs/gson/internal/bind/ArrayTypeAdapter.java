package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ArrayTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ArrayTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.gson.TypeAdapterFactory FACTORY;
    private final java.lang.Class componentType;
    private final com.viaversion.viaversion.libs.gson.TypeAdapter componentTypeAdapter;

    // ========== МЕТОДЫ ==========

    public ArrayTypeAdapter(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.TypeAdapter arg1, java.lang.Class arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ArrayTypeAdapter.componentTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.ArrayTypeAdapter.componentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 72
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginArray, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.ArrayTypeAdapter.componentTypeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.ArrayTypeAdapter.componentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginArray, java.lang.reflect.Array.getLength, java.lang.reflect.Array.get, com.viaversion.viaversion.libs.gson.TypeAdapter.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ArrayTypeAdapter.componentTypeAdapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
