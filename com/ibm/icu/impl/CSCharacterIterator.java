package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CSCharacterIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CSCharacterIterator implements java.text.CharacterIterator {

    // ========== ПОЛЯ ==========
    private int index;
    private java.lang.CharSequence seq;

    // ========== МЕТОДЫ ==========

    public CSCharacterIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.seq, com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char first() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CSCharacterIterator.current
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char last() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.CSCharacterIterator.previous
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.seq, com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char current() {
        // Байткод инструкций: 15
        // Числовые константы: 65535
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.index, com.ibm.icu.impl.CSCharacterIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char next() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.CSCharacterIterator.current
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.index, com.ibm.icu.impl.CSCharacterIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previous() {
        // Байткод инструкций: 15
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.CSCharacterIterator.current
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char setIndex(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.CSCharacterIterator.current
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.seq, com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int getBeginIndex() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEndIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.CSCharacterIterator.<init>, com.ibm.icu.impl.CSCharacterIterator.setIndex
        // Доступ к полям: com.ibm.icu.impl.CSCharacterIterator.seq, com.ibm.icu.impl.CSCharacterIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
