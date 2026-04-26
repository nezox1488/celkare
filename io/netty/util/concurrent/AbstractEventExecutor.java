package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/AbstractEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEventExecutor extends java.util.concurrent.AbstractExecutorService implements io.netty.util.concurrent.EventExecutor {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    static final long DEFAULT_SHUTDOWN_QUIET_PERIOD = 2;
    static final long DEFAULT_SHUTDOWN_TIMEOUT = 15;
    private final io.netty.util.concurrent.EventExecutorGroup parent;
    private final java.util.Collection selfCollection;

    // ========== МЕТОДЫ ==========

    protected AbstractEventExecutor() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractEventExecutor(io.netty.util.concurrent.EventExecutorGroup arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.AbstractExecutorService.<init>, java.util.Collections.singleton
        // Доступ к полям: io.netty.util.concurrent.AbstractEventExecutor.selfCollection, io.netty.util.concurrent.AbstractEventExecutor.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.EventExecutorGroup parent() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.AbstractEventExecutor.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean inEventLoop() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.concurrent.AbstractEventExecutor.inEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collection.iterator
        // Доступ к полям: io.netty.util.concurrent.AbstractEventExecutor.selfCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future shutdownGracefully() {
        // Байткод инструкций: 6
        // Числовые константы: 2, 15
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.shutdownGracefully
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void shutdown();

    public java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.shutdown, java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise newPromise() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ProgressivePromise newProgressivePromise() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultProgressivePromise.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future newSucceededFuture(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.SucceededFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future newFailedFuture(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.FailedFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.AbstractExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.AbstractExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.AbstractExecutorService.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.util.concurrent.RunnableFuture newTaskFor(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.util.concurrent.RunnableFuture newTaskFor(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void safeExecute(java.lang.Runnable arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "A task raised an exception. Ta..."
        // Вызовы методов: java.lang.Runnable.run, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.concurrent.AbstractEventExecutor.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
