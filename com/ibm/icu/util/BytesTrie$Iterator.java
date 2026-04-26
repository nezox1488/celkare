package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/BytesTrie$Iterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BytesTrie$Iterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private byte[] bytes_;
    private int pos_;
    private int initialPos_;
    private int remainingMatchLength_;
    private int initialRemainingMatchLength_;
    private int maxLength_;
    private com.ibm.icu.util.BytesTrie$Entry entry_;
    private java.util.ArrayList stack_;

    // ========== МЕТОДЫ ==========

    private BytesTrie$Iterator(byte[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.ibm.icu.util.BytesTrie$Entry.<init>, com.ibm.icu.util.BytesTrie$Entry.access$600 и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Iterator.stack_, com.ibm.icu.util.BytesTrie$Iterator.bytes_, com.ibm.icu.util.BytesTrie$Iterator.initialPos_, com.ibm.icu.util.BytesTrie$Iterator.pos_, com.ibm.icu.util.BytesTrie$Iterator.initialRemainingMatchLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.BytesTrie$Iterator reset() {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Entry.access$700, java.util.ArrayList.clear
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Iterator.initialPos_, com.ibm.icu.util.BytesTrie$Iterator.pos_, com.ibm.icu.util.BytesTrie$Iterator.initialRemainingMatchLength_, com.ibm.icu.util.BytesTrie$Iterator.remainingMatchLength_, com.ibm.icu.util.BytesTrie$Iterator.maxLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.ArrayList.isEmpty
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Iterator.pos_, com.ibm.icu.util.BytesTrie$Iterator.stack_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.BytesTrie$Entry next() {
        // Байткод инструкций: 217
        // Числовые константы: 65535
        // Вызовы методов: java.util.ArrayList.isEmpty, java.util.NoSuchElementException.<init>, java.util.ArrayList.size, java.util.ArrayList.remove, java.lang.Long.longValue и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Iterator.pos_, com.ibm.icu.util.BytesTrie$Iterator.stack_, com.ibm.icu.util.BytesTrie$Iterator.entry_, com.ibm.icu.util.BytesTrie$Iterator.bytes_, com.ibm.icu.util.BytesTrie$Iterator.remainingMatchLength_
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

    private com.ibm.icu.util.BytesTrie$Entry truncateAndStop() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Iterator.pos_, com.ibm.icu.util.BytesTrie$Iterator.entry_, com.ibm.icu.util.BytesTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int branchNext(int arg0, int arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: com.ibm.icu.util.BytesTrie.access$1200, com.ibm.icu.util.BytesTrie$Entry.access$1000, java.lang.Long.valueOf, java.util.ArrayList.add, com.ibm.icu.util.BytesTrie.access$1300 и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Iterator.stack_, com.ibm.icu.util.BytesTrie$Iterator.bytes_, com.ibm.icu.util.BytesTrie$Iterator.entry_, com.ibm.icu.util.BytesTrie$Iterator.pos_, com.ibm.icu.util.BytesTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    BytesTrie$Iterator(byte[] arg0, int arg1, int arg2, int arg3, com.ibm.icu.util.BytesTrie$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.BytesTrie$Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
