package com.ibm.icu.impl.duration.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/impl/XMLRecordWriter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class XMLRecordWriter implements com.ibm.icu.impl.duration.impl.RecordWriter {

    // ========== ПОЛЯ ==========
    private java.io.Writer field54;
    private java.util.List nameStack;
    static final java.lang.String NULL_NAME = "Null";
    private static final java.lang.String INDENT = "    ";

    // ========== МЕТОДЫ ==========

    public XMLRecordWriter(java.io.Writer arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.w, com.ibm.icu.impl.duration.impl.XMLRecordWriter.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean open(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "<", ">"
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.newline, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordWriter.writeString
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean close() {
        // Байткод инструкций: 33
        // Строковые константы: "</", ">"
        // Вызовы методов: java.util.List.size, java.util.List.remove, com.ibm.icu.impl.duration.impl.XMLRecordWriter.newline, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void flush() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.w
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bool(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void boolArray(java.lang.String arg0, boolean[] arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.String.valueOf, com.ibm.icu.impl.duration.impl.XMLRecordWriter.stringArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String ctos(char arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "&lt;", "&amp;"
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void character(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.ctos, com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void characterArray(java.lang.String arg0, char[] arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Null"
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.ctos, com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalStringArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void namedIndex(java.lang.String arg0, java.lang.String[] arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void namedIndexArray(java.lang.String arg0, java.lang.String[] arg1, byte[] arg2) {
        // Байткод инструкций: 41
        // Строковые константы: "Null"
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalStringArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String normalize(java.lang.String arg0) {
        // Байткод инструкций: 117
        // Строковые константы: "&lt;", "&amp;"
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.lang.UCharacter.isWhitespace, java.lang.String.substring, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void internalString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "<", ">", "</" и еще 1
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.newline, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordWriter.writeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void internalStringArray(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "List", "Null"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordWriter.push, com.ibm.icu.impl.duration.impl.XMLRecordWriter.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void string(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.normalize, com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stringArray(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "List", "Null"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordWriter.push, com.ibm.icu.impl.duration.impl.XMLRecordWriter.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stringTable(java.lang.String arg0, java.lang.String[][] arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Table", "List", "Null"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordWriter.push, com.ibm.icu.impl.duration.impl.XMLRecordWriter.internalString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void push(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "<", ">"
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.newline, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordWriter.writeString
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pop() {
        // Байткод инструкций: 27
        // Строковые константы: "</", ">"
        // Вызовы методов: java.util.List.size, java.util.List.remove, com.ibm.icu.impl.duration.impl.XMLRecordWriter.newline, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void newline() {
        // Байткод инструкций: 18
        // Строковые константы: "\n", "    "
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordWriter.writeString, java.util.List.size
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeString(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.Writer.write, java.io.IOException.getMessage, java.io.PrintStream.println
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordWriter.w, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
