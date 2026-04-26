package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationKeys$SortKeyLevel.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollationKeys$SortKeyLevel {

    // ========== ПОЛЯ ==========
    private static final int INITIAL_CAPACITY = 40;
    byte[] buffer;
    int len;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationKeys$SortKeyLevel() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int length() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    byte getAt(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    byte[] data() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void appendByte(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.ensureCapacity
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendWeight16(int arg0) {
        // Байткод инструкций: 66
        // Числовые константы: 65535
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.$assertionsDisabled, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendWeight32(long arg0) {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.$assertionsDisabled, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendReverseWeight16(int arg0) {
        // Байткод инструкций: 77
        // Числовые константы: 65535
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.$assertionsDisabled, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendTo(com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.Append
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.$assertionsDisabled, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean ensureCapacity(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.buffer, com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
