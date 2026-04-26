package com.ibm.icu.impl.data;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/data/TokenIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TokenIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.data.ResourceReader reader;
    private java.lang.String line;
    private java.lang.StringBuffer buf;
    private boolean done;
    private int pos;
    private int lastpos;

    // ========== МЕТОДЫ ==========

    public TokenIterator(com.ibm.icu.impl.data.ResourceReader arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuffer.<init>
        // Доступ к полям: com.ibm.icu.impl.data.TokenIterator.reader, com.ibm.icu.impl.data.TokenIterator.line, com.ibm.icu.impl.data.TokenIterator.done, com.ibm.icu.impl.data.TokenIterator.buf, com.ibm.icu.impl.data.TokenIterator.lastpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String next() throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader.readLineSkippingComments, java.lang.StringBuffer.setLength, com.ibm.icu.impl.data.TokenIterator.nextToken, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.data.TokenIterator.done, com.ibm.icu.impl.data.TokenIterator.line, com.ibm.icu.impl.data.TokenIterator.reader, com.ibm.icu.impl.data.TokenIterator.pos, com.ibm.icu.impl.data.TokenIterator.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLineNumber() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.data.ResourceReader.getLineNumber
        // Доступ к полям: com.ibm.icu.impl.data.TokenIterator.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String describePosition() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.data.ResourceReader.describePosition, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.data.TokenIterator.reader, com.ibm.icu.impl.data.TokenIterator.lastpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int nextToken(int arg0) {
        // Байткод инструкций: 159
        // Строковые константы: "Invalid escape at ", "Unterminated quote at "
        // Вызовы методов: com.ibm.icu.impl.PatternProps.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuffer.append, com.ibm.icu.impl.Utility.unescapeAt и другие...
        // Доступ к полям: com.ibm.icu.impl.data.TokenIterator.line, com.ibm.icu.impl.data.TokenIterator.buf, com.ibm.icu.impl.data.TokenIterator.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
