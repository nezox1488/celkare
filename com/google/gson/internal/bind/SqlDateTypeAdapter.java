package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/SqlDateTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SqlDateTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    public static final com.google.gson.TypeAdapterFactory FACTORY;
    private final java.text.DateFormat format;

    // ========== МЕТОДЫ ==========

    public SqlDateTypeAdapter() {
        // Байткод инструкций: 9
        // Строковые константы: "MMM d, yyyy"
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, java.text.SimpleDateFormat.<init>
        // Доступ к полям: com.google.gson.internal.bind.SqlDateTypeAdapter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.sql.Date read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.nextNull, com.google.gson.stream.JsonReader.nextString, java.text.DateFormat.parse, java.util.Date.getTime
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.SqlDateTypeAdapter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void write(com.google.gson.stream.JsonWriter arg0, java.sql.Date arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.text.DateFormat.format, com.google.gson.stream.JsonWriter.value
        // Доступ к полям: com.google.gson.internal.bind.SqlDateTypeAdapter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.bind.SqlDateTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.bind.SqlDateTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
