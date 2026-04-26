package com.viaversion.viaversion.libs.gson.stream;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/stream/JsonWriter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JsonWriter implements java.io.Closeable, java.io.Flushable {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern VALID_JSON_NUMBER_PATTERN;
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
        // Байткод инструкций: 25
        // Строковые константы: ":", "out == null"
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.push, java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.stack, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonWriter.separator, com.viaversion.viaversion.libs.gson.stream.JsonWriter.serializeNulls, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setIndent(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: ":", ": "
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.indent, com.viaversion.viaversion.libs.gson.stream.JsonWriter.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setLenient(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLenient() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setHtmlSafe(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.htmlSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isHtmlSafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.htmlSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setSerializeNulls(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getSerializeNulls() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.serializeNulls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter beginArray() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter endArray() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter beginObject() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter endObject() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.gson.stream.JsonWriter open(int arg0, char arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.push, java.io.Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.gson.stream.JsonWriter close(int arg0, int arg1, char arg2) throws java.io.IOException {
        // Байткод инструкций: 50
        // Строковые константы: "Nesting problem.", "Dangling name: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.peek, java.lang.IllegalStateException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.deferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void push(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int peek() {
        // Байткод инструкций: 17
        // Строковые константы: "JsonWriter is closed."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void replaceTop(int arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.stack, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter name(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "name == null", "JsonWriter is closed."
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.deferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeDeferredName() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.string
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.deferredName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter jsonValue(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, java.io.Writer.append
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter nullValue() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "null"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, java.io.Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.deferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.serializeNulls, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "true", "false"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, java.io.Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(java.lang.Boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "true", "false"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, java.lang.Boolean.booleanValue, java.io.Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(float arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Numeric values must be finite,..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, java.lang.Float.isNaN, java.lang.Float.isInfinite, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.lenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(double arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Numeric values must be finite,..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, java.lang.Double.isNaN, java.lang.Double.isInfinite, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.lenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(long arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beforeValue, java.lang.Long.toString, java.io.Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isTrustedNumberType(java.lang.Class arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.stream.JsonWriter value(java.lang.Number arg0) throws java.io.IOException {
        // Байткод инструкций: 77
        // Строковые константы: "-Infinity", "Infinity", "NaN" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.writeDeferredName, java.lang.Object.toString, java.lang.String.equals, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.lenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.VALID_JSON_NUMBER_PATTERN, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "JsonWriter is closed."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.io.Writer.flush
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "Incomplete document"
        // Вызовы методов: java.io.Writer.close, java.io.IOException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void string(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 93
        // Строковые константы: "\u2028", "\u2029"
        // Вызовы методов: java.io.Writer.write, java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.htmlSafe, com.viaversion.viaversion.libs.gson.stream.JsonWriter.HTML_SAFE_REPLACEMENT_CHARS, com.viaversion.viaversion.libs.gson.stream.JsonWriter.REPLACEMENT_CHARS, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void newline() throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.indent, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out, com.viaversion.viaversion.libs.gson.stream.JsonWriter.stackSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void beforeName() throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Nesting problem."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.peek, java.io.Writer.write, java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.newline, com.viaversion.viaversion.libs.gson.stream.JsonWriter.replaceTop
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void beforeValue() throws java.io.IOException {
        // Байткод инструкций: 52
        // Строковые константы: "JSON must have only one top-le...", "Nesting problem."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.peek, java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.replaceTop, com.viaversion.viaversion.libs.gson.stream.JsonWriter.newline, java.io.Writer.append и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonWriter.lenient, com.viaversion.viaversion.libs.gson.stream.JsonWriter.out, com.viaversion.viaversion.libs.gson.stream.JsonWriter.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
