package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractTransformFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractTransformFuture extends com.google.common.util.concurrent.AbstractFuture$TrustedFuture implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    com.google.common.util.concurrent.ListenableFuture inputFuture;
    java.lang.Object function;

    // ========== МЕТОДЫ ==========

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.util.concurrent.AsyncFunction arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture$AsyncTransformFuture.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.util.concurrent.AsyncFunction arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AbstractTransformFuture$AsyncTransformFuture.<init>, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AbstractTransformFuture$TransformFuture.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.base.Function arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AbstractTransformFuture$TransformFuture.<init>, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    AbstractTransformFuture(com.google.common.util.concurrent.ListenableFuture arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.AbstractTransformFuture.inputFuture, com.google.common.util.concurrent.AbstractTransformFuture.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void run() {
        // Байткод инструкций: 96
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture.isCancelled, com.google.common.util.concurrent.Futures.getDone, com.google.common.util.concurrent.AbstractTransformFuture.cancel, java.util.concurrent.ExecutionException.getCause, com.google.common.util.concurrent.AbstractTransformFuture.setException и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractTransformFuture.inputFuture, com.google.common.util.concurrent.AbstractTransformFuture.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object doTransform(java.lang.Object arg0, java.lang.Object arg1) throws java.lang.Exception;

    abstract void setResult(java.lang.Object arg0);

    protected final void afterDone() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.util.concurrent.AbstractTransformFuture.maybePropagateCancellation
        // Доступ к полям: com.google.common.util.concurrent.AbstractTransformFuture.inputFuture, com.google.common.util.concurrent.AbstractTransformFuture.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
