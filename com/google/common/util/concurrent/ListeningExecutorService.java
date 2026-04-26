package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ListeningExecutorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ListeningExecutorService implements java.util.concurrent.ExecutorService {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.util.concurrent.ListenableFuture submit(java.util.concurrent.Callable arg0);

    public abstract com.google.common.util.concurrent.ListenableFuture submit(java.lang.Runnable arg0);

    public abstract com.google.common.util.concurrent.ListenableFuture submit(java.lang.Runnable arg0, java.lang.Object arg1);

    public abstract java.util.List invokeAll(java.util.Collection arg0) throws java.lang.InterruptedException;

    public abstract java.util.List invokeAll(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException;

    public java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ListeningExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ListeningExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ListeningExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
