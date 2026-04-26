package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationIterator$CEBuffer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollationIterator$CEBuffer {

    // ========== ПОЛЯ ==========
    private static final int INITIAL_CAPACITY = 40;
    int length;
    private long[] buffer;

    // ========== МЕТОДЫ ==========

    CollationIterator$CEBuffer() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void append(long arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.ensureAppendCapacity
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendUnsafe(long arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void ensureAppendCapacity(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer, com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incLength() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.ensureAppendCapacity
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long set(int arg0, long arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long get(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long[] getCEs() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$CEBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
