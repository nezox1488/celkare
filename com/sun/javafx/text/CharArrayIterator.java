package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/CharArrayIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CharArrayIterator implements java.text.CharacterIterator {

    // ========== ПОЛЯ ==========
    private char[] chars;
    private int pos;
    private int begin;

    // ========== МЕТОДЫ ==========

    public CharArrayIterator(char[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.text.CharArrayIterator.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayIterator(char[] arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.text.CharArrayIterator.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char first() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.text.CharArrayIterator.current
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char last() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.text.CharArrayIterator.current
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.chars, com.sun.javafx.text.CharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char current() {
        // Байткод инструкций: 18
        // Числовые константы: 65535
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.pos, com.sun.javafx.text.CharArrayIterator.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char next() {
        // Байткод инструкций: 28
        // Числовые константы: 65535
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.pos, com.sun.javafx.text.CharArrayIterator.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previous() {
        // Байткод инструкций: 21
        // Числовые константы: 65535
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.pos, com.sun.javafx.text.CharArrayIterator.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char setIndex(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Invalid index"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.text.CharArrayIterator.current
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.begin, com.sun.javafx.text.CharArrayIterator.chars, com.sun.javafx.text.CharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int getBeginIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.begin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEndIndex() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.begin, com.sun.javafx.text.CharArrayIterator.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.begin, com.sun.javafx.text.CharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.text.CharArrayIterator.<init>
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.chars, com.sun.javafx.text.CharArrayIterator.begin, com.sun.javafx.text.CharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void reset(char[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.text.CharArrayIterator.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset(char[] arg0, int arg1) {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.text.CharArrayIterator.chars, com.sun.javafx.text.CharArrayIterator.begin, com.sun.javafx.text.CharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
