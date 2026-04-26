package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ForwardingExecutorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingExecutorService extends com.google.common.collect.ForwardingObject implements java.util.concurrent.ExecutorService {

    // ========== МЕТОДЫ ==========

    protected ForwardingExecutorService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.concurrent.ExecutorService delegate();

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.awaitTermination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List invokeAll(java.util.Collection arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.invokeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List invokeAll(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.invokeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.invokeAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.invokeAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.isShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.isTerminated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.shutdownNow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate, java.util.concurrent.ExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
