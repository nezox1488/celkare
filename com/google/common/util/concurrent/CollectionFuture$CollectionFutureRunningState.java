package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CollectionFuture$CollectionFutureRunningState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class CollectionFuture$CollectionFutureRunningState extends com.google.common.util.concurrent.AggregateFuture$RunningState {

    // ========== ПОЛЯ ==========
    private java.util.List values;
    final com.google.common.util.concurrent.CollectionFuture this$0;

    // ========== МЕТОДЫ ==========

    CollectionFuture$CollectionFutureRunningState(com.google.common.util.concurrent.CollectionFuture arg0, com.google.common.collect.ImmutableCollection arg1, boolean arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.<init>, com.google.common.collect.ImmutableCollection.isEmpty, com.google.common.collect.ImmutableList.of, com.google.common.collect.ImmutableCollection.size, com.google.common.collect.Lists.newArrayListWithCapacity
        // Доступ к полям: com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.this$0, com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void collectOneValue(boolean arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "Future was done before all dep..."
        // Вызовы методов: com.google.common.base.Optional.fromNullable, java.util.List.set, com.google.common.util.concurrent.CollectionFuture.isCancelled, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.values, com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void handleAllCompleted() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.combine, com.google.common.util.concurrent.CollectionFuture.set, com.google.common.util.concurrent.CollectionFuture.isDone, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.values, com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void releaseResourcesAfterFailure() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AggregateFuture$RunningState.releaseResourcesAfterFailure
        // Доступ к полям: com.google.common.util.concurrent.CollectionFuture$CollectionFutureRunningState.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object combine(java.util.List arg0);

}
