package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/JsonStreamParser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class JsonStreamParser implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final com.google.gson.stream.JsonReader parser;
    private final java.lang.Object lock;

    // ========== МЕТОДЫ ==========

    public JsonStreamParser(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.StringReader.<init>, com.google.gson.JsonStreamParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonStreamParser(java.io.Reader arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.stream.JsonReader.<init>, com.google.gson.stream.JsonReader.setLenient
        // Доступ к полям: com.google.gson.JsonStreamParser.parser, com.google.gson.JsonStreamParser.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.JsonElement next() throws com.google.gson.JsonParseException {
        // Байткод инструкций: 43
        // Строковые константы: "Failed parsing JSON source to ...", "Failed parsing JSON source to ..."
        // Вызовы методов: com.google.gson.JsonStreamParser.hasNext, java.util.NoSuchElementException.<init>, com.google.gson.internal.Streams.parse, com.google.gson.JsonParseException.<init>, com.google.gson.JsonParseException.getCause
        // Доступ к полям: com.google.gson.JsonStreamParser.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.JsonSyntaxException.<init>, com.google.gson.JsonIOException.<init>
        // Доступ к полям: com.google.gson.JsonStreamParser.lock, com.google.gson.JsonStreamParser.parser, com.google.gson.stream.JsonToken.END_DOCUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.JsonStreamParser.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
