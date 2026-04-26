package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask extends com.google.common.util.concurrent.AbstractFuture implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.lang.Runnable delegate;

    // ========== МЕТОДЫ ==========

    public MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Runnable.run, com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask.setException, com.google.common.base.Throwables.propagate
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$NeverSuccessfulListenableFutureTask.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
