package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/DateTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DateTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    public static final com.google.gson.TypeAdapterFactory FACTORY;
    private final java.text.DateFormat enUsFormat;
    private final java.text.DateFormat localFormat;

    // ========== МЕТОДЫ ==========

    public DateTypeAdapter() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, java.text.DateFormat.getDateTimeInstance
        // Доступ к полям: java.util.Locale.US, com.google.gson.internal.bind.DateTypeAdapter.enUsFormat, com.google.gson.internal.bind.DateTypeAdapter.localFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, com.google.gson.stream.JsonReader.nextString, com.google.gson.internal.bind.DateTypeAdapter.deserializeToDate
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.util.Date deserializeToDate(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.text.DateFormat.parse, java.text.ParsePosition.<init>, com.google.gson.internal.bind.util.ISO8601Utils.parse, com.google.gson.JsonSyntaxException.<init>
        // Доступ к полям: com.google.gson.internal.bind.DateTypeAdapter.localFormat, com.google.gson.internal.bind.DateTypeAdapter.enUsFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void write(com.google.gson.stream.JsonWriter arg0, java.util.Date arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, java.text.DateFormat.format, com.google.gson.stream.JsonWriter.value
        // Доступ к полям: com.google.gson.internal.bind.DateTypeAdapter.enUsFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.bind.DateTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.bind.DateTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
