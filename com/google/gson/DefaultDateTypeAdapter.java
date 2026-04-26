package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/DefaultDateTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultDateTypeAdapter implements com.google.gson.JsonSerializer, com.google.gson.JsonDeserializer {

    // ========== ПОЛЯ ==========
    private final java.text.DateFormat enUsFormat;
    private final java.text.DateFormat localFormat;

    // ========== МЕТОДЫ ==========

    DefaultDateTypeAdapter() {
        // Байткод инструкций: 10
        // Вызовы методов: java.text.DateFormat.getDateTimeInstance, com.google.gson.DefaultDateTypeAdapter.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDateTypeAdapter(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.text.SimpleDateFormat.<init>, com.google.gson.DefaultDateTypeAdapter.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDateTypeAdapter(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.text.DateFormat.getDateInstance, com.google.gson.DefaultDateTypeAdapter.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDateTypeAdapter(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.text.DateFormat.getDateTimeInstance, com.google.gson.DefaultDateTypeAdapter.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDateTypeAdapter(java.text.DateFormat arg0, java.text.DateFormat arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.DefaultDateTypeAdapter.enUsFormat, com.google.gson.DefaultDateTypeAdapter.localFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.JsonElement serialize(java.util.Date arg0, java.lang.reflect.Type arg1, com.google.gson.JsonSerializationContext arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.text.DateFormat.format, com.google.gson.JsonPrimitive.<init>
        // Доступ к полям: com.google.gson.DefaultDateTypeAdapter.localFormat, com.google.gson.DefaultDateTypeAdapter.enUsFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date deserialize(com.google.gson.JsonElement arg0, java.lang.reflect.Type arg1, com.google.gson.JsonDeserializationContext arg2) throws com.google.gson.JsonParseException {
        // Байткод инструкций: 54
        // Строковые константы: "The date should be a string va...", " cannot deserialize to "
        // Вызовы методов: com.google.gson.JsonParseException.<init>, com.google.gson.DefaultDateTypeAdapter.deserializeToDate, java.util.Date.getTime, java.sql.Timestamp.<init>, java.sql.Date.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Date deserializeToDate(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: com.google.gson.JsonElement.getAsString, java.text.DateFormat.parse, java.text.ParsePosition.<init>, com.google.gson.internal.bind.util.ISO8601Utils.parse, com.google.gson.JsonSyntaxException.<init> и другие...
        // Доступ к полям: com.google.gson.DefaultDateTypeAdapter.localFormat, com.google.gson.DefaultDateTypeAdapter.enUsFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.DefaultDateTypeAdapter.localFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement serialize(java.lang.Object arg0, java.lang.reflect.Type arg1, com.google.gson.JsonSerializationContext arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.gson.DefaultDateTypeAdapter.serialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object deserialize(com.google.gson.JsonElement arg0, java.lang.reflect.Type arg1, com.google.gson.JsonDeserializationContext arg2) throws com.google.gson.JsonParseException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.DefaultDateTypeAdapter.deserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
