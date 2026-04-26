package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors$ListeningDecorator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MoreExecutors$ListeningDecorator extends com.google.common.util.concurrent.AbstractListeningExecutorService {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ExecutorService delegate;

    // ========== МЕТОДЫ ==========

    MoreExecutors$ListeningDecorator(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.AbstractListeningExecutorService.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ExecutorService.awaitTermination
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.isShutdown
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.isTerminated
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.shutdown
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.shutdownNow
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ExecutorService.execute
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ListeningDecorator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
