package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/JsonTreeReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class JsonTreeReader extends com.google.gson.stream.JsonReader {

    // ========== ПОЛЯ ==========
    private static final java.io.Reader UNREADABLE_READER;
    private static final java.lang.Object SENTINEL_CLOSED;
    private java.lang.Object[] stack;
    private int stackSize;
    private java.lang.String[] pathNames;
    private int[] pathIndices;

    // ========== МЕТОДЫ ==========

    public JsonTreeReader(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.gson.stream.JsonReader.<init>, com.google.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.UNREADABLE_READER, com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathNames, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beginArray() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.peekStack, com.google.gson.JsonArray.iterator, com.google.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.google.gson.stream.JsonToken.BEGIN_ARRAY, com.google.gson.internal.bind.JsonTreeReader.pathIndices, com.google.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endArray() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.google.gson.stream.JsonToken.END_ARRAY, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beginObject() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.peekStack, com.google.gson.JsonObject.entrySet, java.util.Set.iterator, com.google.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.google.gson.stream.JsonToken.BEGIN_OBJECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endObject() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.google.gson.stream.JsonToken.END_OBJECT, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek
        // Доступ к полям: com.google.gson.stream.JsonToken.END_OBJECT, com.google.gson.stream.JsonToken.END_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.gson.stream.JsonToken peek() throws java.io.IOException {
        // Байткод инструкций: 109
        // Строковые константы: "JsonReader is closed"
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peekStack, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.gson.internal.bind.JsonTreeReader.push, com.google.gson.internal.bind.JsonTreeReader.peek и другие...
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.stream.JsonToken.END_DOCUMENT, com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.stream.JsonToken.NAME, com.google.gson.stream.JsonToken.END_OBJECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object peekStack() {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object popStack() {
        // Байткод инструкций: 19
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void expect(com.google.gson.stream.JsonToken arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String nextName() throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.peekStack, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue
        // Доступ к полям: com.google.gson.stream.JsonToken.NAME, com.google.gson.internal.bind.JsonTreeReader.pathNames, com.google.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextString() throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.STRING, com.google.gson.stream.JsonToken.NUMBER, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean nextBoolean() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.popStack, com.google.gson.JsonPrimitive.getAsBoolean
        // Доступ к полям: com.google.gson.stream.JsonToken.BOOLEAN, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void nextNull() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.google.gson.stream.JsonToken.NULL, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double nextDouble() throws java.io.IOException {
        // Байткод инструкций: 77
        // Строковые константы: "Expected ", " but was ", "JSON forbids NaN and infinitie..."
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.NUMBER, com.google.gson.stream.JsonToken.STRING, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long nextLong() throws java.io.IOException {
        // Байткод инструкций: 54
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.NUMBER, com.google.gson.stream.JsonToken.STRING, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int nextInt() throws java.io.IOException {
        // Байткод инструкций: 54
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.stream.JsonToken.NUMBER, com.google.gson.stream.JsonToken.STRING, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.SENTINEL_CLOSED, com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void skipValue() throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "null", "null"
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.peek, com.google.gson.internal.bind.JsonTreeReader.nextName, com.google.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.google.gson.stream.JsonToken.NAME, com.google.gson.internal.bind.JsonTreeReader.pathNames, com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void promoteNameToValue() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.gson.internal.bind.JsonTreeReader.expect, com.google.gson.internal.bind.JsonTreeReader.peekStack, java.util.Iterator.next, java.util.Map$Entry.getValue, com.google.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.google.gson.stream.JsonToken.NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void push(java.lang.Object arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.internal.bind.JsonTreeReader.pathIndices, com.google.gson.internal.bind.JsonTreeReader.pathNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.internal.bind.JsonTreeReader.stackSize, com.google.gson.internal.bind.JsonTreeReader.stack, com.google.gson.internal.bind.JsonTreeReader.pathIndices, com.google.gson.internal.bind.JsonTreeReader.pathNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String locationString() {
        // Байткод инструкций: 10
        // Строковые константы: " at path "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.internal.bind.JsonTreeReader.getPath, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
