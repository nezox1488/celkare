package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/RuleCharacterIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RuleCharacterIterator {

    // ========== ПОЛЯ ==========
    private java.lang.String text;
    private java.text.ParsePosition pos;
    private com.ibm.icu.text.SymbolTable sym;
    private char[] buf;
    private int bufPos;
    private boolean isEscaped;
    public static final int DONE = -1;
    public static final int PARSE_VARIABLES = 1;
    public static final int PARSE_ESCAPES = 2;
    public static final int SKIP_WHITESPACE = 4;

    // ========== МЕТОДЫ ==========

    public RuleCharacterIterator(java.lang.String arg0, com.ibm.icu.text.SymbolTable arg1, java.text.ParsePosition arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, java.text.ParsePosition.getIndex, java.lang.String.length, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.text, com.ibm.icu.impl.RuleCharacterIterator.sym, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean atEnd() {
        // Байткод инструкций: 16
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int next(int arg0) {
        // Байткод инструкций: 123
        // Строковые константы: "Undefined variable: ", "Invalid escape"
        // Вызовы методов: com.ibm.icu.impl.RuleCharacterIterator._current, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.impl.RuleCharacterIterator._advance, java.lang.String.length, com.ibm.icu.text.SymbolTable.parseReference и другие...
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.isEscaped, com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.sym, com.ibm.icu.impl.RuleCharacterIterator.text, com.ibm.icu.impl.RuleCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEscaped() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.isEscaped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean inVariable() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getPos(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.text.ParsePosition.getIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.bufPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPos(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.text.ParsePosition.setIndex
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.bufPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void skipIgnored(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.RuleCharacterIterator._current, com.ibm.icu.impl.PatternProps.isWhiteSpace, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.impl.RuleCharacterIterator._advance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String lookahead() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.String.<init>, java.text.ParsePosition.getIndex, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.bufPos, com.ibm.icu.impl.RuleCharacterIterator.text, com.ibm.icu.impl.RuleCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void jumpahead(int arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.text.ParsePosition.getIndex, java.text.ParsePosition.setIndex, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.bufPos, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.StringBuilder.<init>, java.lang.String.substring, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int _current() {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.UTF16.charAt, java.text.ParsePosition.getIndex, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.bufPos, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void _advance(int arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.text.ParsePosition.getIndex, java.text.ParsePosition.setIndex, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.RuleCharacterIterator.buf, com.ibm.icu.impl.RuleCharacterIterator.bufPos, com.ibm.icu.impl.RuleCharacterIterator.pos, com.ibm.icu.impl.RuleCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
