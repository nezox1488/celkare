package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CalendarCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CalendarCache {

    // ========== ПОЛЯ ==========
    private static final int[] primes;
    private int pIndex;
    private int size;
    private int arraySize;
    private int threshold;
    private long[] keys;
    private long[] values;
    public static long EMPTY;

    // ========== МЕТОДЫ ==========

    public CalendarCache() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.CalendarCache.makeArrays
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.pIndex, com.ibm.icu.impl.CalendarCache.size, com.ibm.icu.impl.CalendarCache.primes, com.ibm.icu.impl.CalendarCache.arraySize, com.ibm.icu.impl.CalendarCache.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void makeArrays(int arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 0.75
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.keys, com.ibm.icu.impl.CalendarCache.values, com.ibm.icu.impl.CalendarCache.EMPTY, com.ibm.icu.impl.CalendarCache.arraySize, com.ibm.icu.impl.CalendarCache.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized long get(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.findIndex
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void put(long arg0, long arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.rehash, com.ibm.icu.impl.CalendarCache.findIndex
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.size, com.ibm.icu.impl.CalendarCache.threshold, com.ibm.icu.impl.CalendarCache.keys, com.ibm.icu.impl.CalendarCache.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final int findIndex(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.hash, com.ibm.icu.impl.CalendarCache.hash2
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.values, com.ibm.icu.impl.CalendarCache.EMPTY, com.ibm.icu.impl.CalendarCache.keys, com.ibm.icu.impl.CalendarCache.arraySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void rehash() {
        // Байткод инструкций: 70
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.makeArrays, com.ibm.icu.impl.CalendarCache.put и другие...
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.arraySize, com.ibm.icu.impl.CalendarCache.keys, com.ibm.icu.impl.CalendarCache.values, com.ibm.icu.impl.CalendarCache.pIndex, com.ibm.icu.impl.CalendarCache.primes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final int hash(long arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 15821
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.arraySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int hash2(long arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.impl.CalendarCache.arraySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
