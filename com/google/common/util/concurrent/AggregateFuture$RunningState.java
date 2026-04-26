package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AggregateFuture$RunningState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AggregateFuture$RunningState extends com.google.common.util.concurrent.AggregateFutureState implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private com.google.common.collect.ImmutableCollection futures;
    private final boolean allMustSucceed;
    private final boolean collectsValues;
    final com.google.common.util.concurrent.AggregateFuture this$0;

    // ========== МЕТОДЫ ==========

    AggregateFuture$RunningState(com.google.common.util.concurrent.AggregateFuture arg0, com.google.common.collect.ImmutableCollection arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.ImmutableCollection.size, com.google.common.util.concurrent.AggregateFutureState.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.this$0, com.google.common.util.concurrent.AggregateFuture$RunningState.futures, com.google.common.util.concurrent.AggregateFuture$RunningState.allMustSucceed, com.google.common.util.concurrent.AggregateFuture$RunningState.collectsValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void run() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.decrementCountAndMaybeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init() {
        // Байткод инструкций: 60
        // Вызовы методов: com.google.common.collect.ImmutableCollection.isEmpty, com.google.common.util.concurrent.AggregateFuture$RunningState.handleAllCompleted, com.google.common.collect.ImmutableCollection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.futures, com.google.common.util.concurrent.AggregateFuture$RunningState.allMustSucceed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleException(java.lang.Throwable arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "Input Future failed with Error", "Got more than one input Future..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AggregateFuture.setException, com.google.common.util.concurrent.AggregateFuture$RunningState.releaseResourcesAfterFailure, com.google.common.util.concurrent.AggregateFuture$RunningState.getOrInitSeenExceptions, com.google.common.util.concurrent.AggregateFuture.access$400 и другие...
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.allMustSucceed, com.google.common.util.concurrent.AggregateFuture$RunningState.this$0, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addInitialException(java.util.Set arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture.isCancelled, com.google.common.util.concurrent.AggregateFuture.trustedGetException, com.google.common.util.concurrent.AggregateFuture.access$400
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleOneInputDone(int arg0, java.util.concurrent.Future arg1) {
        // Байткод инструкций: 86
        // Строковые константы: "Future was done before all dep...", "Tried to set value from future..."
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture.isDone, com.google.common.util.concurrent.AggregateFuture.isCancelled, com.google.common.base.Preconditions.checkState, java.util.concurrent.Future.isDone, java.util.concurrent.Future.isCancelled и другие...
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.allMustSucceed, com.google.common.util.concurrent.AggregateFuture$RunningState.this$0, com.google.common.util.concurrent.AggregateFuture$RunningState.collectsValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decrementCountAndMaybeComplete() {
        // Байткод инструкций: 18
        // Строковые константы: "Less than 0 remaining futures"
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.decrementRemainingAndGet, com.google.common.base.Preconditions.checkState, com.google.common.util.concurrent.AggregateFuture$RunningState.processCompleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processCompleted() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.ImmutableCollection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.util.concurrent.AggregateFuture$RunningState.handleOneInputDone, com.google.common.util.concurrent.AggregateFuture$RunningState.handleAllCompleted
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.collectsValues, com.google.common.util.concurrent.AggregateFuture$RunningState.allMustSucceed, com.google.common.util.concurrent.AggregateFuture$RunningState.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void releaseResourcesAfterFailure() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void collectOneValue(boolean arg0, int arg1, java.lang.Object arg2);

    abstract void handleAllCompleted();

    void interruptTask() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.ImmutableCollection access$000(com.google.common.util.concurrent.AggregateFuture$RunningState arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AggregateFuture$RunningState.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(com.google.common.util.concurrent.AggregateFuture$RunningState arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(com.google.common.util.concurrent.AggregateFuture$RunningState arg0, int arg1, java.util.concurrent.Future arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.handleOneInputDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(com.google.common.util.concurrent.AggregateFuture$RunningState arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.decrementCountAndMaybeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
