package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/JsonStreamParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JsonStreamParser implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.gson.stream.JsonReader parser;
    private final java.lang.Object lock;

    // ========== МЕТОДЫ ==========

    public JsonStreamParser(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.StringReader.<init>, com.viaversion.viaversion.libs.gson.JsonStreamParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonStreamParser(java.io.Reader arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.gson.stream.JsonReader.<init>, com.viaversion.viaversion.libs.gson.stream.JsonReader.setLenient
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonStreamParser.parser, com.viaversion.viaversion.libs.gson.JsonStreamParser.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.JsonElement next() throws com.viaversion.viaversion.libs.gson.JsonParseException {
        // Байткод инструкций: 43
        // Строковые константы: "Failed parsing JSON source to ...", "Failed parsing JSON source to ..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonStreamParser.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.gson.internal.Streams.parse, com.viaversion.viaversion.libs.gson.JsonParseException.<init>, com.viaversion.viaversion.libs.gson.JsonParseException.getCause
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonStreamParser.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 41
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.JsonSyntaxException.<init>, com.viaversion.viaversion.libs.gson.JsonIOException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonStreamParser.lock, com.viaversion.viaversion.libs.gson.JsonStreamParser.parser, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_DOCUMENT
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
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonStreamParser.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
