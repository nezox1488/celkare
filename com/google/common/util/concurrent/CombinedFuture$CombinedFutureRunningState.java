package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CombinedFuture$CombinedFutureRunningState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CombinedFuture$CombinedFutureRunningState extends com.google.common.util.concurrent.AggregateFuture$RunningState {

    // ========== ПОЛЯ ==========
    private com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask task;
    final com.google.common.util.concurrent.CombinedFuture this$0;

    // ========== МЕТОДЫ ==========

    CombinedFuture$CombinedFutureRunningState(com.google.common.util.concurrent.CombinedFuture arg0, com.google.common.collect.ImmutableCollection arg1, boolean arg2, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.<init>
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureRunningState.this$0, com.google.common.util.concurrent.CombinedFuture$CombinedFutureRunningState.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void collectOneValue(boolean arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void handleAllCompleted() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.execute, com.google.common.util.concurrent.CombinedFuture.isDone, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureRunningState.task, com.google.common.util.concurrent.CombinedFuture$CombinedFutureRunningState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void releaseResourcesAfterFailure() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.releaseResourcesAfterFailure
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureRunningState.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void interruptTask() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.interruptTask
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureRunningState.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
