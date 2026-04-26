package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/JsonTreeWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class JsonTreeWriter extends com.google.gson.stream.JsonWriter {

    // ========== ПОЛЯ ==========
    private static final java.io.Writer UNWRITABLE_WRITER;
    private static final com.google.gson.JsonPrimitive SENTINEL_CLOSED;
    private final java.util.List stack;
    private java.lang.String pendingName;
    private com.google.gson.JsonElement product;

    // ========== МЕТОДЫ ==========

    public JsonTreeWriter() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.gson.stream.JsonWriter.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.UNWRITABLE_WRITER, com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.JsonNull.INSTANCE, com.google.gson.internal.bind.JsonTreeWriter.product
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.JsonElement get() {
        // Байткод инструкций: 21
        // Строковые константы: "Expected one JSON element but ..."
        // Вызовы методов: java.util.List.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.internal.bind.JsonTreeWriter.product
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.gson.JsonElement peek() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.size, java.util.List.get
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void put(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.google.gson.JsonElement.isJsonNull, com.google.gson.internal.bind.JsonTreeWriter.getSerializeNulls, com.google.gson.internal.bind.JsonTreeWriter.peek, com.google.gson.JsonObject.add, java.util.List.isEmpty и другие...
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.pendingName, com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.internal.bind.JsonTreeWriter.product
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.stream.JsonWriter beginArray() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.JsonArray.<init>, com.google.gson.internal.bind.JsonTreeWriter.put, java.util.List.add
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter endArray() throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.List.isEmpty, java.lang.IllegalStateException.<init>, com.google.gson.internal.bind.JsonTreeWriter.peek, java.util.List.size, java.util.List.remove
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.internal.bind.JsonTreeWriter.pendingName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter beginObject() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.JsonObject.<init>, com.google.gson.internal.bind.JsonTreeWriter.put, java.util.List.add
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter endObject() throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.List.isEmpty, java.lang.IllegalStateException.<init>, com.google.gson.internal.bind.JsonTreeWriter.peek, java.util.List.size, java.util.List.remove
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.internal.bind.JsonTreeWriter.pendingName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter name(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.List.isEmpty, java.lang.IllegalStateException.<init>, com.google.gson.internal.bind.JsonTreeWriter.peek
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.internal.bind.JsonTreeWriter.pendingName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeWriter.nullValue, com.google.gson.JsonPrimitive.<init>, com.google.gson.internal.bind.JsonTreeWriter.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter nullValue() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeWriter.put
        // Доступ к полям: com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Boolean.valueOf, com.google.gson.JsonPrimitive.<init>, com.google.gson.internal.bind.JsonTreeWriter.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeWriter.nullValue, com.google.gson.JsonPrimitive.<init>, com.google.gson.internal.bind.JsonTreeWriter.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(double arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "JSON forbids NaN and infinitie..."
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeWriter.isLenient, java.lang.Double.isNaN, java.lang.Double.isInfinite, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(long arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Long.valueOf, com.google.gson.JsonPrimitive.<init>, com.google.gson.internal.bind.JsonTreeWriter.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Number arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Строковые константы: "JSON forbids NaN and infinitie..."
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeWriter.nullValue, com.google.gson.internal.bind.JsonTreeWriter.isLenient, java.lang.Number.doubleValue, java.lang.Double.isNaN, java.lang.Double.isInfinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "Incomplete document"
        // Вызовы методов: java.util.List.isEmpty, java.io.IOException.<init>, java.util.List.add
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeWriter.stack, com.google.gson.internal.bind.JsonTreeWriter.SENTINEL_CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
