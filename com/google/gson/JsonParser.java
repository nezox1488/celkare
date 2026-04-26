package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/JsonParser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class JsonParser {

    // ========== МЕТОДЫ ==========

    public JsonParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.JsonElement parse(java.lang.String arg0) throws com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.StringReader.<init>, com.google.gson.JsonParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement parse(java.io.Reader arg0) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 47
        // Строковые константы: "Did not consume the entire doc..."
        // Вызовы методов: com.google.gson.stream.JsonReader.<init>, com.google.gson.JsonParser.parse, com.google.gson.JsonElement.isJsonNull, com.google.gson.stream.JsonReader.peek, com.google.gson.JsonSyntaxException.<init>
        // Доступ к полям: com.google.gson.stream.JsonToken.END_DOCUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader arg0) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        // Байткод инструкций: 58
        // Строковые константы: "Failed parsing JSON source: ", " to Json", "Failed parsing JSON source: " и еще 1
        // Вызовы методов: com.google.gson.stream.JsonReader.isLenient, com.google.gson.stream.JsonReader.setLenient, com.google.gson.internal.Streams.parse, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
