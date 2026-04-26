package com.ibm.icu.impl.data;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/data/ResourceReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ResourceReader implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private java.io.BufferedReader reader;
    private java.lang.String resourceName;
    private java.lang.String encoding;
    private java.lang.Class root;
    private int lineNo;

    // ========== МЕТОДЫ ==========

    public ResourceReader(java.lang.String arg0, java.lang.String arg1) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 13
        // Строковые константы: "data/"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.data.ResourceReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceReader(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "data/"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.data.ResourceReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceReader(java.lang.Class arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.data.ResourceReader._reset
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.reader, com.ibm.icu.impl.data.ResourceReader.root, com.ibm.icu.impl.data.ResourceReader.resourceName, com.ibm.icu.impl.data.ResourceReader.encoding, com.ibm.icu.impl.data.ResourceReader.lineNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceReader(java.io.InputStream arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Object.<init>, java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.reader, com.ibm.icu.impl.data.ResourceReader.root, com.ibm.icu.impl.data.ResourceReader.resourceName, com.ibm.icu.impl.data.ResourceReader.encoding, com.ibm.icu.impl.data.ResourceReader.lineNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceReader(java.io.InputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceReader(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.data.ResourceReader._reset
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.reader, com.ibm.icu.impl.data.ResourceReader.root, com.ibm.icu.impl.data.ResourceReader.resourceName, com.ibm.icu.impl.data.ResourceReader.encoding, com.ibm.icu.impl.data.ResourceReader.lineNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 44
        // Числовые константы: 65519, 65279
        // Вызовы методов: java.io.BufferedReader.readLine, java.lang.String.charAt, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.lineNo, com.ibm.icu.impl.data.ResourceReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readLineSkippingComments(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader.readLine, com.ibm.icu.impl.PatternProps.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readLineSkippingComments() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader.readLineSkippingComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLineNumber() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.lineNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String describePosition() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.resourceName, com.ibm.icu.impl.data.ResourceReader.lineNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader._reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _reset() throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 62
        // Строковые константы: "Can't open "
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader.close, com.ibm.icu.impl.ICUData.getStream, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.lineNo, com.ibm.icu.impl.data.ResourceReader.root, com.ibm.icu.impl.data.ResourceReader.resourceName, com.ibm.icu.impl.data.ResourceReader.encoding, com.ibm.icu.impl.data.ResourceReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.BufferedReader.close
        // Доступ к полям: com.ibm.icu.impl.data.ResourceReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
