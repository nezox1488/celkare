package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors$Application.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MoreExecutors$Application {

    // ========== МЕТОДЫ ==========

    MoreExecutors$Application() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.util.concurrent.ExecutorService getExitingExecutorService(java.util.concurrent.ThreadPoolExecutor arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.access$000, java.util.concurrent.Executors.unconfigurableExecutorService, com.google.common.util.concurrent.MoreExecutors$Application.addDelayedShutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.concurrent.ScheduledExecutorService getExitingScheduledExecutorService(java.util.concurrent.ScheduledThreadPoolExecutor arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.access$000, java.util.concurrent.Executors.unconfigurableScheduledExecutorService, com.google.common.util.concurrent.MoreExecutors$Application.addDelayedShutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void addDelayedShutdownHook(java.util.concurrent.ExecutorService arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "DelayedShutdownHook-for-"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.util.concurrent.MoreExecutors$Application$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.util.concurrent.ExecutorService getExitingExecutorService(java.util.concurrent.ThreadPoolExecutor arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 120
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.getExitingExecutorService
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.concurrent.ScheduledExecutorService getExitingScheduledExecutorService(java.util.concurrent.ScheduledThreadPoolExecutor arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 120
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$Application.getExitingScheduledExecutorService
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addShutdownHook(java.lang.Thread arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.addShutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
