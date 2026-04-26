package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/WrappingScheduledExecutorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class WrappingScheduledExecutorService extends com.google.common.util.concurrent.WrappingExecutorService implements java.util.concurrent.ScheduledExecutorService {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ScheduledExecutorService delegate;

    // ========== МЕТОДЫ ==========

    protected WrappingScheduledExecutorService(java.util.concurrent.ScheduledExecutorService arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.<init>
        // Доступ к полям: com.google.common.util.concurrent.WrappingScheduledExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.WrappingScheduledExecutorService.wrapTask, java.util.concurrent.ScheduledExecutorService.schedule
        // Доступ к полям: com.google.common.util.concurrent.WrappingScheduledExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.WrappingScheduledExecutorService.wrapTask, java.util.concurrent.ScheduledExecutorService.schedule
        // Доступ к полям: com.google.common.util.concurrent.WrappingScheduledExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.WrappingScheduledExecutorService.wrapTask, java.util.concurrent.ScheduledExecutorService.scheduleAtFixedRate
        // Доступ к полям: com.google.common.util.concurrent.WrappingScheduledExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.WrappingScheduledExecutorService.wrapTask, java.util.concurrent.ScheduledExecutorService.scheduleWithFixedDelay
        // Доступ к полям: com.google.common.util.concurrent.WrappingScheduledExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
