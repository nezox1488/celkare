package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/TimeoutFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TimeoutFuture extends com.google.common.util.concurrent.AbstractFuture$TrustedFuture {

    // ========== ПОЛЯ ==========
    private com.google.common.util.concurrent.ListenableFuture delegateRef;
    private java.util.concurrent.Future timer;

    // ========== МЕТОДЫ ==========

    static com.google.common.util.concurrent.ListenableFuture create(com.google.common.util.concurrent.ListenableFuture arg0, long arg1, java.util.concurrent.TimeUnit arg2, java.util.concurrent.ScheduledExecutorService arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.TimeoutFuture.<init>, com.google.common.util.concurrent.TimeoutFuture$Fire.<init>, java.util.concurrent.ScheduledExecutorService.schedule, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // Доступ к полям: com.google.common.util.concurrent.TimeoutFuture.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TimeoutFuture(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.TimeoutFuture.delegateRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void afterDone() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.util.concurrent.TimeoutFuture.maybePropagateCancellation, java.util.concurrent.Future.cancel
        // Доступ к полям: com.google.common.util.concurrent.TimeoutFuture.delegateRef, com.google.common.util.concurrent.TimeoutFuture.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.util.concurrent.ListenableFuture access$000(com.google.common.util.concurrent.TimeoutFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.TimeoutFuture.delegateRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
