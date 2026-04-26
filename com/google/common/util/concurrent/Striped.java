package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Striped.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Striped {

    // ========== ПОЛЯ ==========
    private static final int LARGE_LAZY_CUTOFF = 1024;
    private static final com.google.common.base.Supplier READ_WRITE_LOCK_SUPPLIER;
    private static final int ALL_SET = -1;

    // ========== МЕТОДЫ ==========

    private Striped() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object get(java.lang.Object arg0);

    public abstract java.lang.Object getAt(int arg0);

    abstract int indexFor(java.lang.Object arg0);

    public abstract int size();

    public java.lang.Iterable bulkGet(java.lang.Iterable arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: com.google.common.collect.Iterables.toArray, com.google.common.collect.ImmutableList.of, com.google.common.util.concurrent.Striped.indexFor, java.util.Arrays.sort, com.google.common.util.concurrent.Striped.getAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Striped lock(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.Striped$1.<init>, com.google.common.util.concurrent.Striped$CompactStriped.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Striped lazyWeakLock(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Striped$2.<init>, com.google.common.util.concurrent.Striped.lazy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.util.concurrent.Striped lazy(int arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.util.concurrent.Striped$SmallLazyStriped.<init>, com.google.common.util.concurrent.Striped$LargeLazyStriped.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Striped semaphore(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.Striped$3.<init>, com.google.common.util.concurrent.Striped$CompactStriped.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Striped lazyWeakSemaphore(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.Striped$4.<init>, com.google.common.util.concurrent.Striped.lazy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Striped readWriteLock(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.Striped$CompactStriped.<init>
        // Доступ к полям: com.google.common.util.concurrent.Striped.READ_WRITE_LOCK_SUPPLIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Striped lazyWeakReadWriteLock(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Striped.lazy
        // Доступ к полям: com.google.common.util.concurrent.Striped.READ_WRITE_LOCK_SUPPLIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int ceilToPowerOfTwo(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.IntMath.log2
        // Доступ к полям: java.math.RoundingMode.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int smear(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Striped(com.google.common.util.concurrent.Striped$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.Striped.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$200(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.Striped.ceilToPowerOfTwo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.Striped.smear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
