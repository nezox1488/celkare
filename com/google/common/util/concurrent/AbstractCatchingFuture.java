package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractCatchingFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractCatchingFuture extends com.google.common.util.concurrent.AbstractFuture$TrustedFuture implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    com.google.common.util.concurrent.ListenableFuture inputFuture;
    java.lang.Class exceptionType;
    java.lang.Object fallback;

    // ========== МЕТОДЫ ==========

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.base.Function arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture$CatchingFuture.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.base.Function arg2, java.util.concurrent.Executor arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture$CatchingFuture.<init>, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.util.concurrent.AsyncFunction arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture$AsyncCatchingFuture.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, com.google.common.util.concurrent.AsyncFunction arg2, java.util.concurrent.Executor arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture$AsyncCatchingFuture.<init>, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    AbstractCatchingFuture(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Class arg1, java.lang.Object arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.AbstractCatchingFuture.inputFuture, com.google.common.util.concurrent.AbstractCatchingFuture.exceptionType, com.google.common.util.concurrent.AbstractCatchingFuture.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void run() {
        // Байткод инструкций: 110
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture.isCancelled, com.google.common.util.concurrent.Futures.getDone, java.util.concurrent.ExecutionException.getCause, com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AbstractCatchingFuture.set и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractCatchingFuture.inputFuture, com.google.common.util.concurrent.AbstractCatchingFuture.exceptionType, com.google.common.util.concurrent.AbstractCatchingFuture.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object doFallback(java.lang.Object arg0, java.lang.Throwable arg1) throws java.lang.Exception;

    abstract void setResult(java.lang.Object arg0);

    protected final void afterDone() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.util.concurrent.AbstractCatchingFuture.maybePropagateCancellation
        // Доступ к полям: com.google.common.util.concurrent.AbstractCatchingFuture.inputFuture, com.google.common.util.concurrent.AbstractCatchingFuture.exceptionType, com.google.common.util.concurrent.AbstractCatchingFuture.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
