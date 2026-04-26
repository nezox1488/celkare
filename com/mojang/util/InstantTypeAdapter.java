package com.mojang.util;

// Декомпилировано с демаппингом из: com/mojang/util/InstantTypeAdapter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InstantTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private static final java.time.format.DateTimeFormatter FORMATTER;

    // ========== МЕТОДЫ ==========

    public InstantTypeAdapter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.time.Instant arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.time.format.DateTimeFormatter.format, com.google.gson.stream.JsonWriter.value
        // Доступ к полям: com.mojang.util.InstantTypeAdapter.FORMATTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.time.Instant read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Malformed ISO instant format"
        // Вызовы методов: com.google.gson.stream.JsonReader.nextString, java.time.format.DateTimeFormatter.parse, java.time.Instant.from, com.google.gson.JsonParseException.<init>
        // Доступ к полям: com.mojang.util.InstantTypeAdapter.FORMATTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.util.InstantTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.util.InstantTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
