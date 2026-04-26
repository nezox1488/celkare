package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/ObjectTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ObjectTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    public static final com.google.gson.TypeAdapterFactory FACTORY;
    private final com.google.gson.Gson gson;

    // ========== МЕТОДЫ ==========

    ObjectTypeAdapter(com.google.gson.Gson arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // Доступ к полям: com.google.gson.internal.bind.ObjectTypeAdapter.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 80
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonToken.ordinal, java.util.ArrayList.<init>, com.google.gson.stream.JsonReader.beginArray, com.google.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.google.gson.internal.bind.ObjectTypeAdapter$2.$SwitchMap$com$google$gson$stream$JsonToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, java.lang.Object.getClass, com.google.gson.Gson.getAdapter, com.google.gson.stream.JsonWriter.beginObject, com.google.gson.stream.JsonWriter.endObject
        // Доступ к полям: com.google.gson.internal.bind.ObjectTypeAdapter.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
