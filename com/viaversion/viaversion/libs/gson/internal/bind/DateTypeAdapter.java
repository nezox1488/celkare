package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/DateTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DateTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.gson.TypeAdapterFactory FACTORY;
    private final java.util.List dateFormats;

    // ========== МЕТОДЫ ==========

    public DateTypeAdapter() {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, java.util.ArrayList.<init>, java.text.DateFormat.getDateTimeInstance, java.util.List.add, java.util.Locale.getDefault
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DateTypeAdapter.dateFormats, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.internal.bind.DateTypeAdapter.deserializeToDate
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Date deserializeToDate(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 74
        // Строковые константы: "Failed parsing '", "' as Date; at path "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.text.DateFormat.parse и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DateTypeAdapter.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.util.Date arg1) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, java.util.List.get, java.text.DateFormat.format, com.viaversion.viaversion.libs.gson.stream.JsonWriter.value
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.DateTypeAdapter.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DateTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.DateTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
