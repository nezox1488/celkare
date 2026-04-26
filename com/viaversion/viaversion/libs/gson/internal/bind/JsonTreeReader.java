package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/JsonTreeReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JsonTreeReader extends com.viaversion.viaversion.libs.gson.stream.JsonReader {

    // ========== ПОЛЯ ==========
    private static final java.io.Reader UNREADABLE_READER;
    private static final java.lang.Object SENTINEL_CLOSED;
    private java.lang.Object[] stack;
    private int stackSize;
    private java.lang.String[] pathNames;
    private int[] pathIndices;

    // ========== МЕТОДЫ ==========

    public JsonTreeReader(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.<init>, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.UNREADABLE_READER, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathNames, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beginArray() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peekStack, com.viaversion.viaversion.libs.gson.JsonArray.iterator, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.BEGIN_ARRAY, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endArray() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.END_ARRAY, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beginObject() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peekStack, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.BEGIN_OBJECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endObject() throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.END_OBJECT, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathNames, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.END_OBJECT, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_ARRAY, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_DOCUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonToken peek() throws java.io.IOException {
        // Байткод инструкций: 121
        // Строковые константы: "JsonReader is closed", "Custom JsonElement subclass ", " is not supported"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peekStack, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.push, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_DOCUMENT, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.stream.JsonToken.NAME, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_OBJECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object peekStack() {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object popStack() {
        // Байткод инструкций: 19
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void expect(com.viaversion.viaversion.libs.gson.stream.JsonToken arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String nextName(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "<skipped>"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peekStack, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NAME, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathNames, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextName() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.nextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextString() throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean nextBoolean() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.popStack, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsBoolean
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.BOOLEAN, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void nextNull() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.popStack
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double nextDouble() throws java.io.IOException {
        // Байткод инструкций: 77
        // Строковые константы: "Expected ", " but was ", "JSON forbids NaN and infinitie..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER, com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long nextLong() throws java.io.IOException {
        // Байткод инструкций: 54
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER, com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int nextInt() throws java.io.IOException {
        // Байткод инструкций: 54
        // Строковые константы: "Expected ", " but was "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER, com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.viaversion.viaversion.libs.gson.JsonElement nextJsonElement() throws java.io.IOException {
        // Байткод инструкций: 39
        // Строковые константы: "Unexpected ", " when reading a JsonElement."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NAME, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_ARRAY, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_OBJECT, com.viaversion.viaversion.libs.gson.stream.JsonToken.END_DOCUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.SENTINEL_CLOSED, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void skipValue() throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonToken.ordinal, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.nextName, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.endArray, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.endObject
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader$2.$SwitchMap$com$google$gson$stream$JsonToken, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.locationString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void promoteNameToValue() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.expect, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.peekStack, java.util.Iterator.next, java.util.Map$Entry.getValue, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.push
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void push(java.lang.Object arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getPath(boolean arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stackSize, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.stack, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathIndices, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.pathNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPreviousPath() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.getPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.getPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String locationString() {
        // Байткод инструкций: 10
        // Строковые константы: " at path "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.getPath, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
