package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AggregateFutureState$AtomicHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AggregateFutureState$AtomicHelper {

    // ========== МЕТОДЫ ==========

    private AggregateFutureState$AtomicHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void compareAndSetSeenExceptions(com.google.common.util.concurrent.AggregateFutureState arg0, java.util.Set arg1, java.util.Set arg2);

    abstract int decrementAndGetRemainingCount(com.google.common.util.concurrent.AggregateFutureState arg0);

    AggregateFutureState$AtomicHelper(com.google.common.util.concurrent.AggregateFutureState$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AggregateFutureState$AtomicHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
