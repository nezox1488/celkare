package com.google.gson.stream;

// Декомпилировано с демаппингом из: com/google/gson/stream/JsonWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JsonWriter implements java.io.Closeable, java.io.Flushable {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] REPLACEMENT_CHARS;
    private static final java.lang.String[] HTML_SAFE_REPLACEMENT_CHARS;
    private final java.io.Writer out;
    private int[] stack;
    private int stackSize;
    private java.lang.String indent;
    private java.lang.String separator;
    private boolean lenient;
    private boolean htmlSafe;
    private java.lang.String deferredName;
    private boolean serializeNulls;

    // ========== МЕТОДЫ ==========

    public JsonWriter(java.io.Writer arg0) {
        // Байткод инструкций: 30
        // Строковые константы: ":", "out == null"
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.stream.JsonWriter.push, java.lang.NullPointerException.<init>
        // Доступ к полям: com.google.gson.stream.JsonWriter.stack, com.google.gson.stream.JsonWriter.stackSize, com.google.gson.stream.JsonWriter.separator, com.google.gson.stream.JsonWriter.serializeNulls, com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setIndent(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: ":", ": "
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.google.gson.stream.JsonWriter.indent, com.google.gson.stream.JsonWriter.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setLenient(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.stream.JsonWriter.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLenient() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.stream.JsonWriter.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setHtmlSafe(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.stream.JsonWriter.htmlSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isHtmlSafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.stream.JsonWriter.htmlSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setSerializeNulls(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.stream.JsonWriter.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getSerializeNulls() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.stream.JsonWriter.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.gson.stream.JsonWriter beginArray() throws java.io.IOException {
        // Байткод инструкций: 7
        // Строковые константы: "["
        // Вызовы методов: com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter endArray() throws java.io.IOException {
        // Байткод инструкций: 6
        // Строковые константы: "]"
        // Вызовы методов: com.google.gson.stream.JsonWriter.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter beginObject() throws java.io.IOException {
        // Байткод инструкций: 7
        // Строковые константы: "{"
        // Вызовы методов: com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter endObject() throws java.io.IOException {
        // Байткод инструкций: 6
        // Строковые константы: "}"
        // Вызовы методов: com.google.gson.stream.JsonWriter.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.gson.stream.JsonWriter open(int arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.gson.stream.JsonWriter.beforeValue, com.google.gson.stream.JsonWriter.push, java.io.Writer.write
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.gson.stream.JsonWriter close(int arg0, int arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 50
        // Строковые константы: "Nesting problem.", "Dangling name: "
        // Вызовы методов: com.google.gson.stream.JsonWriter.peek, java.lang.IllegalStateException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.stream.JsonWriter.deferredName, com.google.gson.stream.JsonWriter.stackSize, com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void push(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.google.gson.stream.JsonWriter.stackSize, com.google.gson.stream.JsonWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int peek() {
        // Байткод инструкций: 17
        // Строковые константы: "JsonWriter is closed."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.google.gson.stream.JsonWriter.stackSize, com.google.gson.stream.JsonWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void replaceTop(int arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.gson.stream.JsonWriter.stack, com.google.gson.stream.JsonWriter.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.stream.JsonWriter name(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "name == null", "JsonWriter is closed."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.google.gson.stream.JsonWriter.deferredName, com.google.gson.stream.JsonWriter.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeDeferredName() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.stream.JsonWriter.beforeName, com.google.gson.stream.JsonWriter.string
        // Доступ к полям: com.google.gson.stream.JsonWriter.deferredName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.stream.JsonWriter value(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.beforeValue, com.google.gson.stream.JsonWriter.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter jsonValue(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.beforeValue, java.io.Writer.append
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter nullValue() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "null"
        // Вызовы методов: com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.beforeValue, java.io.Writer.write
        // Доступ к полям: com.google.gson.stream.JsonWriter.deferredName, com.google.gson.stream.JsonWriter.serializeNulls, com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "true", "false"
        // Вызовы методов: com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.beforeValue, java.io.Writer.write
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "true", "false"
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.beforeValue, java.lang.Boolean.booleanValue, java.io.Writer.write
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(double arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "Numeric values must be finite,..."
        // Вызовы методов: java.lang.Double.isNaN, java.lang.Double.isInfinite, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(long arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.gson.stream.JsonWriter.writeDeferredName, com.google.gson.stream.JsonWriter.beforeValue, java.lang.Long.toString, java.io.Writer.write
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Number arg0) throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "-Infinity", "Infinity", "NaN" и еще 1
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.stream.JsonWriter.writeDeferredName, java.lang.Object.toString, java.lang.String.equals, java.lang.StringBuilder.<init>
        // Доступ к полям: com.google.gson.stream.JsonWriter.lenient, com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "JsonWriter is closed."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.io.Writer.flush
        // Доступ к полям: com.google.gson.stream.JsonWriter.stackSize, com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "Incomplete document"
        // Вызовы методов: java.io.Writer.close, java.io.IOException.<init>
        // Доступ к полям: com.google.gson.stream.JsonWriter.out, com.google.gson.stream.JsonWriter.stackSize, com.google.gson.stream.JsonWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void string(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 93
        // Строковые константы: """, "\u2028", "\u2029" и еще 1
        // Вызовы методов: java.io.Writer.write, java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.google.gson.stream.JsonWriter.htmlSafe, com.google.gson.stream.JsonWriter.HTML_SAFE_REPLACEMENT_CHARS, com.google.gson.stream.JsonWriter.REPLACEMENT_CHARS, com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void newline() throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "\n"
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: com.google.gson.stream.JsonWriter.indent, com.google.gson.stream.JsonWriter.out, com.google.gson.stream.JsonWriter.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void beforeName() throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Nesting problem."
        // Вызовы методов: com.google.gson.stream.JsonWriter.peek, java.io.Writer.write, java.lang.IllegalStateException.<init>, com.google.gson.stream.JsonWriter.newline, com.google.gson.stream.JsonWriter.replaceTop
        // Доступ к полям: com.google.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void beforeValue() throws java.io.IOException {
        // Байткод инструкций: 52
        // Строковые константы: "JSON must have only one top-le...", "Nesting problem."
        // Вызовы методов: com.google.gson.stream.JsonWriter.peek, java.lang.IllegalStateException.<init>, com.google.gson.stream.JsonWriter.replaceTop, com.google.gson.stream.JsonWriter.newline, java.io.Writer.append и другие...
        // Доступ к полям: com.google.gson.stream.JsonWriter.lenient, com.google.gson.stream.JsonWriter.out, com.google.gson.stream.JsonWriter.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
