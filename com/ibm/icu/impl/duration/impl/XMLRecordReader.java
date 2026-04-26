package com.ibm.icu.impl.duration.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/impl/XMLRecordReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class XMLRecordReader implements com.ibm.icu.impl.duration.impl.RecordReader {

    // ========== ПОЛЯ ==========
    private java.io.Reader field53;
    private java.util.List nameStack;
    private boolean atTag;
    private java.lang.String tag;

    // ========== МЕТОДЫ ==========

    public XMLRecordReader(java.io.Reader arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "?xml", "!--"
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.ibm.icu.impl.duration.impl.XMLRecordReader.getTag, java.lang.String.startsWith, com.ibm.icu.impl.duration.impl.XMLRecordReader.advance
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.r, com.ibm.icu.impl.duration.impl.XMLRecordReader.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean open(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.getTag, java.lang.String.equals, java.util.List.add, com.ibm.icu.impl.duration.impl.XMLRecordReader.advance
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean close() {
        // Байткод инструкций: 36
        // Строковые константы: "/"
        // Вызовы методов: java.util.List.size, java.util.List.get, com.ibm.icu.impl.duration.impl.XMLRecordReader.getTag, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.nameStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean bool(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "true"
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.string, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean[] boolArray(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "true"
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.stringArray, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char character(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.string, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char[] characterArray(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.stringArray, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte namedIndex(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.string, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] namedIndexArray(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.stringArray, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String string(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "/"
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.match, com.ibm.icu.impl.duration.impl.XMLRecordReader.readData, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] stringArray(java.lang.String arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "List", "Null", "/" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordReader.match, java.util.ArrayList.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[][] stringTable(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "Table", "/", "Table"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.duration.impl.XMLRecordReader.match, java.util.ArrayList.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean match(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.getTag, java.lang.String.equals, com.ibm.icu.impl.duration.impl.XMLRecordReader.advance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String getTag() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.readNextTag
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void advance() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String readData() {
        // Байткод инструкций: 208
        // Строковые константы: "numbuf: ", " radix: ", "lt" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.duration.impl.XMLRecordReader.readChar, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Integer.parseInt и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.atTag, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String readNextTag() {
        // Байткод инструкций: 75
        // Строковые константы: "Unexpected non-whitespace char..."
        // Вызовы методов: com.ibm.icu.impl.duration.impl.XMLRecordReader.readChar, com.ibm.icu.lang.UCharacter.isWhitespace, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.atTag, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int readChar() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.Reader.read
        // Доступ к полям: com.ibm.icu.impl.duration.impl.XMLRecordReader.r
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
