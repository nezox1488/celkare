package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CharsTrie$Iterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CharsTrie$Iterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private java.lang.CharSequence chars_;
    private int pos_;
    private int initialPos_;
    private int remainingMatchLength_;
    private int initialRemainingMatchLength_;
    private boolean skipValue_;
    private java.lang.StringBuilder str_;
    private int maxLength_;
    private com.ibm.icu.util.CharsTrie$Entry entry_;
    private java.util.ArrayList stack_;

    // ========== МЕТОДЫ ==========

    private CharsTrie$Iterator(java.lang.CharSequence arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.util.CharsTrie$Entry.<init>, java.util.ArrayList.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Iterator.str_, com.ibm.icu.util.CharsTrie$Iterator.entry_, com.ibm.icu.util.CharsTrie$Iterator.stack_, com.ibm.icu.util.CharsTrie$Iterator.chars_, com.ibm.icu.util.CharsTrie$Iterator.initialPos_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.CharsTrie$Iterator reset() {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.StringBuilder.setLength, java.util.ArrayList.clear
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Iterator.initialPos_, com.ibm.icu.util.CharsTrie$Iterator.pos_, com.ibm.icu.util.CharsTrie$Iterator.initialRemainingMatchLength_, com.ibm.icu.util.CharsTrie$Iterator.remainingMatchLength_, com.ibm.icu.util.CharsTrie$Iterator.skipValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.ArrayList.isEmpty
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Iterator.pos_, com.ibm.icu.util.CharsTrie$Iterator.stack_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.CharsTrie$Entry next() {
        // Байткод инструкций: 257
        // Числовые константы: 65535, 32768
        // Вызовы методов: java.util.ArrayList.isEmpty, java.util.NoSuchElementException.<init>, java.util.ArrayList.size, java.util.ArrayList.remove, java.lang.Long.longValue и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Iterator.pos_, com.ibm.icu.util.CharsTrie$Iterator.stack_, com.ibm.icu.util.CharsTrie$Iterator.str_, com.ibm.icu.util.CharsTrie$Iterator.entry_, com.ibm.icu.util.CharsTrie$Iterator.chars_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.util.CharsTrie$Entry truncateAndStop() {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Iterator.pos_, com.ibm.icu.util.CharsTrie$Iterator.entry_, com.ibm.icu.util.CharsTrie$Iterator.str_, com.ibm.icu.util.CharsTrie$Entry.chars, com.ibm.icu.util.CharsTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int branchNext(int arg0, int arg1) {
        // Байткод инструкций: 125
        // Числовые константы: 32768
        // Вызовы методов: com.ibm.icu.util.CharsTrie.access$800, java.lang.StringBuilder.length, java.lang.Long.valueOf, java.util.ArrayList.add, com.ibm.icu.util.CharsTrie.access$900 и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Iterator.stack_, com.ibm.icu.util.CharsTrie$Iterator.chars_, com.ibm.icu.util.CharsTrie$Iterator.str_, com.ibm.icu.util.CharsTrie$Iterator.pos_, com.ibm.icu.util.CharsTrie$Iterator.entry_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.CharsTrie$Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CharsTrie$Iterator(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, com.ibm.icu.util.CharsTrie$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.CharsTrie$Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
