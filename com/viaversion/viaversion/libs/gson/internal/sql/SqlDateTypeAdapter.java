package com.viaversion.viaversion.libs.gson.internal.sql;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/sql/SqlDateTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class SqlDateTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.gson.TypeAdapterFactory FACTORY;
    private final java.text.DateFormat format;

    // ========== МЕТОДЫ ==========

    private SqlDateTypeAdapter() {
        // Байткод инструкций: 9
        // Строковые константы: "MMM d, yyyy"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>, java.text.SimpleDateFormat.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.sql.Date read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 62
        // Строковые константы: "Failed parsing '", "' as SQL Date; at path "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, java.text.DateFormat.parse, java.util.Date.getTime и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.sql.Date arg1) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, java.text.DateFormat.format, com.viaversion.viaversion.libs.gson.stream.JsonWriter.value
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SqlDateTypeAdapter(com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.sql.SqlDateTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
