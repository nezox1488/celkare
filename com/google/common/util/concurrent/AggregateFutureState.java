package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AggregateFutureState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AggregateFutureState {

    // ========== ПОЛЯ ==========
    private volatile java.util.Set seenExceptions;
    private volatile int remaining;
    private static final com.google.common.util.concurrent.AggregateFutureState$AtomicHelper ATOMIC_HELPER;
    private static final java.util.logging.Logger log;

    // ========== МЕТОДЫ ==========

    AggregateFutureState(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.seenExceptions, com.google.common.util.concurrent.AggregateFutureState.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.util.Set getOrInitSeenExceptions() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Sets.newConcurrentHashSet, com.google.common.util.concurrent.AggregateFutureState.addInitialException, com.google.common.util.concurrent.AggregateFutureState$AtomicHelper.compareAndSetSeenExceptions
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.seenExceptions, com.google.common.util.concurrent.AggregateFutureState.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void addInitialException(java.util.Set arg0);

    final int decrementRemainingAndGet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AggregateFutureState$AtomicHelper.decrementAndGetRemainingCount
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Set access$200(com.google.common.util.concurrent.AggregateFutureState arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.seenExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$202(com.google.common.util.concurrent.AggregateFutureState arg0, java.util.Set arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.seenExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$310(com.google.common.util.concurrent.AggregateFutureState arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.google.common.util.concurrent.AggregateFutureState arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
