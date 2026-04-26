package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractFuture$UnsafeAtomicHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractFuture$UnsafeAtomicHelper extends com.google.common.util.concurrent.AbstractFuture$AtomicHelper {

    // ========== ПОЛЯ ==========
    static final sun.misc.Unsafe UNSAFE;
    static final long LISTENERS_OFFSET;
    static final long WAITERS_OFFSET;
    static final long VALUE_OFFSET;
    static final long WAITER_THREAD_OFFSET;
    static final long WAITER_NEXT_OFFSET;

    // ========== МЕТОДЫ ==========

    private AbstractFuture$UnsafeAtomicHelper() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void putThread(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putObject
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.UNSAFE, com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.WAITER_THREAD_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void putNext(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putObject
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.UNSAFE, com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.WAITER_NEXT_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean casWaiters(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1, com.google.common.util.concurrent.AbstractFuture$Waiter arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapObject
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.UNSAFE, com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.WAITERS_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean casListeners(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Listener arg1, com.google.common.util.concurrent.AbstractFuture$Listener arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapObject
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.UNSAFE, com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.LISTENERS_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean casValue(com.google.common.util.concurrent.AbstractFuture arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapObject
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.UNSAFE, com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.VALUE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    AbstractFuture$UnsafeAtomicHelper(com.google.common.util.concurrent.AbstractFuture$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$UnsafeAtomicHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
