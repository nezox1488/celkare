package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/Striped64.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Striped64 extends java.lang.Number {

    // ========== ПОЛЯ ==========
    static final java.lang.ThreadLocal threadHashCode;
    static final java.util.Random rng;
    static final int NCPU;
    volatile transient com.google.common.cache.Striped64$Cell[] cells;
    volatile transient long base;
    volatile transient int busy;
    private static final sun.misc.Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;

    // ========== МЕТОДЫ ==========

    Striped64() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Number.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean casBase(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapLong
        // Доступ к полям: com.google.common.cache.Striped64.UNSAFE, com.google.common.cache.Striped64.baseOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean casBusy() {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapInt
        // Доступ к полям: com.google.common.cache.Striped64.UNSAFE, com.google.common.cache.Striped64.busyOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract long method8(long arg0, long arg1);

    final void retryUpdate(long arg0, int[] arg1, boolean arg2) {
        // Байткод инструкций: 301
        // Вызовы методов: java.lang.ThreadLocal.set, java.util.Random.nextInt, com.google.common.cache.Striped64$Cell.<init>, com.google.common.cache.Striped64.casBusy, com.google.common.cache.Striped64.fn и другие...
        // Доступ к полям: com.google.common.cache.Striped64.threadHashCode, com.google.common.cache.Striped64.rng, com.google.common.cache.Striped64.cells, com.google.common.cache.Striped64.busy, com.google.common.cache.Striped64$Cell.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void internalReset(long arg0) {
        // Байткод инструкций: 31
        // Доступ к полям: com.google.common.cache.Striped64.cells, com.google.common.cache.Striped64.base, com.google.common.cache.Striped64$Cell.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static sun.misc.Unsafe getUnsafe() {
        // Байткод инструкций: 23
        // Строковые константы: "Could not initialize intrinsic..."
        // Вызовы методов: sun.misc.Unsafe.getUnsafe, com.google.common.cache.Striped64$1.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static sun.misc.Unsafe access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.cache.Striped64.getUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
