package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UCharArrayIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UCharArrayIterator extends com.ibm.icu.text.UCharacterIterator {

    // ========== ПОЛЯ ==========
    private final char[] text;
    private final int start;
    private final int limit;
    private int pos;

    // ========== МЕТОДЫ ==========

    public UCharArrayIterator(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "start: ", " or limit: ", " out of range [0, " и еще 1
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.text, com.ibm.icu.impl.UCharArrayIterator.start, com.ibm.icu.impl.UCharArrayIterator.limit, com.ibm.icu.impl.UCharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int current() {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.pos, com.ibm.icu.impl.UCharArrayIterator.limit, com.ibm.icu.impl.UCharArrayIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.limit, com.ibm.icu.impl.UCharArrayIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.pos, com.ibm.icu.impl.UCharArrayIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next() {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.pos, com.ibm.icu.impl.UCharArrayIterator.limit, com.ibm.icu.impl.UCharArrayIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.pos, com.ibm.icu.impl.UCharArrayIterator.start, com.ibm.icu.impl.UCharArrayIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIndex(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "index: ", " out of range [0, ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.limit, com.ibm.icu.impl.UCharArrayIterator.start, com.ibm.icu.impl.UCharArrayIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getText(char[] arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.UCharArrayIterator.limit, com.ibm.icu.impl.UCharArrayIterator.start, com.ibm.icu.impl.UCharArrayIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
