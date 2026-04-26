package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/WrappingExecutorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class WrappingExecutorService implements java.util.concurrent.ExecutorService {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ExecutorService delegate;

    // ========== МЕТОДЫ ==========

    protected WrappingExecutorService(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.concurrent.Callable wrapTask(java.util.concurrent.Callable arg0);

    protected java.lang.Runnable wrapTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.Executors.callable, com.google.common.util.concurrent.WrappingExecutorService.wrapTask, com.google.common.util.concurrent.WrappingExecutorService$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final com.google.common.collect.ImmutableList wrapTasks(java.util.Collection arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ImmutableList.builder, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.util.concurrent.WrappingExecutorService.wrapTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTask, java.util.concurrent.ExecutorService.execute
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.WrappingExecutorService.wrapTask, java.util.concurrent.ExecutorService.submit
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTask, java.util.concurrent.ExecutorService.submit
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTask, java.util.concurrent.ExecutorService.submit
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List invokeAll(java.util.Collection arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTasks, java.util.concurrent.ExecutorService.invokeAll
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List invokeAll(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTasks, java.util.concurrent.ExecutorService.invokeAll
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object invokeAny(java.util.Collection arg0) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTasks, java.util.concurrent.ExecutorService.invokeAny
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object invokeAny(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.WrappingExecutorService.wrapTasks, java.util.concurrent.ExecutorService.invokeAny
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.shutdown
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.shutdownNow
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.isShutdown
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ExecutorService.isTerminated
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ExecutorService.awaitTermination
        // Доступ к полям: com.google.common.util.concurrent.WrappingExecutorService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
