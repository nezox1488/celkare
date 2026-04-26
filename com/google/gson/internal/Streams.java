package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/Streams.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Streams {

    // ========== МЕТОДЫ ==========

    private Streams() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader arg0) throws com.google.gson.JsonParseException {
        // Байткод инструкций: 47
        // Вызовы методов: com.google.gson.stream.JsonReader.peek, com.google.gson.TypeAdapter.read, com.google.gson.JsonSyntaxException.<init>, com.google.gson.JsonIOException.<init>
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT, com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void write(com.google.gson.JsonElement arg0, com.google.gson.stream.JsonWriter arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.TypeAdapter.write
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.Writer writerForAppendable(java.lang.Appendable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.Streams$AppendableWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
