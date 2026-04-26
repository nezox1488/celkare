package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AggregateFutureState$SafeAtomicHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AggregateFutureState$SafeAtomicHelper extends com.google.common.util.concurrent.AggregateFutureState$AtomicHelper {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater seenExceptionsUpdater;
    final java.util.concurrent.atomic.AtomicIntegerFieldUpdater remainingCountUpdater;

    // ========== МЕТОДЫ ==========

    AggregateFutureState$SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg0, java.util.concurrent.atomic.AtomicIntegerFieldUpdater arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.AggregateFutureState$AtomicHelper.<init>
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState$SafeAtomicHelper.seenExceptionsUpdater, com.google.common.util.concurrent.AggregateFutureState$SafeAtomicHelper.remainingCountUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void compareAndSetSeenExceptions(com.google.common.util.concurrent.AggregateFutureState arg0, java.util.Set arg1, java.util.Set arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState$SafeAtomicHelper.seenExceptionsUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int decrementAndGetRemainingCount(com.google.common.util.concurrent.AggregateFutureState arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.decrementAndGet
        // Доступ к полям: com.google.common.util.concurrent.AggregateFutureState$SafeAtomicHelper.remainingCountUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
