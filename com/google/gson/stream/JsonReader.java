package com.google.gson.stream;

// Декомпилировано с демаппингом из: com/google/gson/stream/JsonReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JsonReader implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private static final char[] NON_EXECUTE_PREFIX;
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_EOF = 17;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private final java.io.Reader field42;
    private boolean lenient;
    private final char[] buffer;
    private int pos;
    private int limit;
    private int lineNumber;
    private int lineStart;
    int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private java.lang.String peekedString;
    private int[] stack;
    private int stackSize;
    private java.lang.String[] pathNames;
    private int[] pathIndices;

    // ========== МЕТОДЫ ==========

    public JsonReader(java.io.Reader arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "in == null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init> и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.lenient, com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.lineNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setLenient(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.stream.JsonReader.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isLenient() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.stream.JsonReader.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beginArray() throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "Expected BEGIN_ARRAY but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, com.google.gson.stream.JsonReader.push, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.peek
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endArray() throws java.io.IOException {
        // Байткод инструкций: 52
        // Строковые константы: "Expected END_ARRAY but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.locationString и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beginObject() throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Expected BEGIN_OBJECT but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, com.google.gson.stream.JsonReader.push, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.peek
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endObject() throws java.io.IOException {
        // Байткод инструкций: 58
        // Строковые константы: "Expected END_OBJECT but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.locationString и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.pathNames, com.google.gson.stream.JsonReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.gson.stream.JsonToken peek() throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonToken.BEGIN_OBJECT, com.google.gson.stream.JsonToken.END_OBJECT, com.google.gson.stream.JsonToken.BEGIN_ARRAY, com.google.gson.stream.JsonToken.END_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int doPeek() throws java.io.IOException {
        // Байткод инструкций: 367
        // Строковые константы: "Unterminated array", "Unterminated object", "Expected name" и еще 5
        // Вызовы методов: com.google.gson.stream.JsonReader.nextNonWhitespace, com.google.gson.stream.JsonReader.checkLenient, com.google.gson.stream.JsonReader.syntaxError, com.google.gson.stream.JsonReader.isLiteral, com.google.gson.stream.JsonReader.fillBuffer и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.stack, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int peekKeyword() throws java.io.IOException {
        // Байткод инструкций: 141
        // Строковые константы: "true", "TRUE", "false" и еще 3
        // Вызовы методов: java.lang.String.length, com.google.gson.stream.JsonReader.fillBuffer, java.lang.String.charAt, com.google.gson.stream.JsonReader.isLiteral и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.peeked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int peekNumber() throws java.io.IOException {
        // Байткод инструкций: 259
        // Числовые константы: 10, -922337203685477580, -922337203685477580, -9223372036854775808
        // Вызовы методов: com.google.gson.stream.JsonReader.fillBuffer, com.google.gson.stream.JsonReader.isLiteral и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.peekedLong, com.google.gson.stream.JsonReader.peeked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isLiteral(char arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.gson.stream.JsonReader.checkLenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String nextName() throws java.io.IOException {
        // Байткод инструкций: 65
        // Строковые константы: "Expected a name but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, com.google.gson.stream.JsonReader.nextUnquotedValue, com.google.gson.stream.JsonReader.nextQuotedValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pathNames, com.google.gson.stream.JsonReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextString() throws java.io.IOException {
        // Байткод инструкций: 110
        // Строковые константы: "Expected a string but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, com.google.gson.stream.JsonReader.nextUnquotedValue, com.google.gson.stream.JsonReader.nextQuotedValue, java.lang.Long.toString, java.lang.String.<init> и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.peekedString, com.google.gson.stream.JsonReader.peekedLong, com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean nextBoolean() throws java.io.IOException {
        // Байткод инструкций: 65
        // Строковые константы: "Expected a boolean but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.locationString и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void nextNull() throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "Expected null but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.peek, com.google.gson.stream.JsonReader.locationString
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double nextDouble() throws java.io.IOException {
        // Байткод инструкций: 156
        // Строковые константы: "Expected a double but was ", "JSON forbids NaN and infinitie..."
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.String.<init>, com.google.gson.stream.JsonReader.nextQuotedValue, com.google.gson.stream.JsonReader.nextUnquotedValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.peekedLong, com.google.gson.stream.JsonReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long nextLong() throws java.io.IOException {
        // Байткод инструкций: 178
        // Строковые константы: "Expected a long but was ", "Expected a long but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.String.<init>, com.google.gson.stream.JsonReader.nextUnquotedValue, com.google.gson.stream.JsonReader.nextQuotedValue, java.lang.Long.parseLong и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.peekedLong, com.google.gson.stream.JsonReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.String nextQuotedValue(char arg0) throws java.io.IOException {
        // Байткод инструкций: 112
        // Строковые константы: "Unterminated string"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.gson.stream.JsonReader.readEscapeCharacter, com.google.gson.stream.JsonReader.fillBuffer и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String nextUnquotedValue() throws java.io.IOException {
        // Байткод инструкций: 104
        // Вызовы методов: com.google.gson.stream.JsonReader.checkLenient, com.google.gson.stream.JsonReader.fillBuffer, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.<init> и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skipQuotedValue(char arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "Unterminated string"
        // Вызовы методов: com.google.gson.stream.JsonReader.readEscapeCharacter, com.google.gson.stream.JsonReader.fillBuffer, com.google.gson.stream.JsonReader.syntaxError и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipUnquotedValue() throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.gson.stream.JsonReader.checkLenient, com.google.gson.stream.JsonReader.fillBuffer
        // Доступ к полям: com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextInt() throws java.io.IOException {
        // Байткод инструкций: 204
        // Строковые константы: "Expected an int but was ", "Expected an int but was ", "Expected an int but was "
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.locationString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.peekedLong, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.stack, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void skipValue() throws java.io.IOException {
        // Байткод инструкций: 125
        // Строковые константы: "null"
        // Вызовы методов: com.google.gson.stream.JsonReader.doPeek, com.google.gson.stream.JsonReader.push, com.google.gson.stream.JsonReader.skipUnquotedValue, com.google.gson.stream.JsonReader.skipQuotedValue и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.peeked, com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.peekedNumberLength, com.google.gson.stream.JsonReader.pathIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void push(int arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.stack, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.pathNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean fillBuffer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 98
        // Числовые константы: 65279
        // Вызовы методов: java.lang.System.arraycopy, java.io.Reader.read и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.lineStart, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int nextNonWhitespace(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 187
        // Строковые константы: "*/", "Unterminated comment", "End of input"
        // Вызовы методов: com.google.gson.stream.JsonReader.fillBuffer, com.google.gson.stream.JsonReader.checkLenient, com.google.gson.stream.JsonReader.skipTo, com.google.gson.stream.JsonReader.syntaxError, com.google.gson.stream.JsonReader.skipToEndOfLine и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkLenient() throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "Use JsonReader.setLenient(true..."
        // Вызовы методов: com.google.gson.stream.JsonReader.syntaxError
        // Доступ к полям: com.google.gson.stream.JsonReader.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipToEndOfLine() throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.gson.stream.JsonReader.fillBuffer
        // Доступ к полям: com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean skipTo(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.String.length, com.google.gson.stream.JsonReader.fillBuffer, java.lang.String.charAt и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.locationString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String locationString() {
        // Байткод инструкций: 31
        // Строковые константы: " at line ", " column ", " path "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.getPath, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.stackSize, com.google.gson.stream.JsonReader.stack, com.google.gson.stream.JsonReader.pathIndices, com.google.gson.stream.JsonReader.pathNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char readEscapeCharacter() throws java.io.IOException {
        // Байткод инструкций: 181
        // Строковые константы: "Unterminated escape sequence", "Unterminated escape sequence", "\u" и еще 1
        // Вызовы методов: com.google.gson.stream.JsonReader.fillBuffer, com.google.gson.stream.JsonReader.syntaxError, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.<init> и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.buffer, com.google.gson.stream.JsonReader.lineNumber, com.google.gson.stream.JsonReader.lineStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private java.io.IOException syntaxError(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.gson.stream.JsonReader.locationString, java.lang.StringBuilder.toString, com.google.gson.stream.MalformedJsonException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void consumeNonExecutePrefix() throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: com.google.gson.stream.JsonReader.nextNonWhitespace, com.google.gson.stream.JsonReader.fillBuffer и другие...
        // Доступ к полям: com.google.gson.stream.JsonReader.pos, com.google.gson.stream.JsonReader.NON_EXECUTE_PREFIX, com.google.gson.stream.JsonReader.limit, com.google.gson.stream.JsonReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$000(com.google.gson.stream.JsonReader arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.stream.JsonReader.locationString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
