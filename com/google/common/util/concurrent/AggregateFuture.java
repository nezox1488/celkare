package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AggregateFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AggregateFuture extends com.google.common.util.concurrent.AbstractFuture$TrustedFuture {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private com.google.common.util.concurrent.AggregateFuture$RunningState runningState;

    // ========== МЕТОДЫ ==========

    AggregateFuture() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void afterDone() {
        // Байткод инструкций: 51
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.afterDone, com.google.common.util.concurrent.AggregateFuture$RunningState.access$000, com.google.common.util.concurrent.AggregateFuture.wasInterrupted, com.google.common.util.concurrent.AggregateFuture$RunningState.interruptTask, com.google.common.util.concurrent.AggregateFuture.isCancelled и другие...
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture.runningState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void init(com.google.common.util.concurrent.AggregateFuture$RunningState arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.access$100
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture.runningState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean addCausalChain(java.util.Set arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Set.add, java.lang.Throwable.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$400(java.util.Set arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture.addCausalChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.logging.Logger access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.AggregateFuture$RunningState access$602(com.google.common.util.concurrent.AggregateFuture arg0, com.google.common.util.concurrent.AggregateFuture$RunningState arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture.runningState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
