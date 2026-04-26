package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/Striped64$Cell.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Striped64$Cell {

    // ========== ПОЛЯ ==========
    volatile long field17;
    volatile long field18;
    volatile long field19;
    volatile long field20;
    volatile long field21;
    volatile long field22;
    volatile long field23;
    volatile long value;
    volatile long field24;
    volatile long field25;
    volatile long field26;
    volatile long field27;
    volatile long field28;
    volatile long field29;
    volatile long field30;
    private static final sun.misc.Unsafe UNSAFE;
    private static final long valueOffset;

    // ========== МЕТОДЫ ==========

    Striped64$Cell(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.cache.Striped64$Cell.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean cas(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapLong
        // Доступ к полям: com.google.common.cache.Striped64$Cell.UNSAFE, com.google.common.cache.Striped64$Cell.valueOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
