package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/UnorderedThreadPoolEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UnorderedThreadPoolEventExecutor extends java.util.concurrent.ScheduledThreadPoolExecutor implements io.netty.util.concurrent.EventExecutor {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.util.concurrent.Promise terminationFuture;
    private final java.util.Set executorSet;

    // ========== МЕТОДЫ ==========

    public UnorderedThreadPoolEventExecutor(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnorderedThreadPoolEventExecutor(int arg0, java.util.concurrent.ThreadFactory arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.<init>, io.netty.util.concurrent.GlobalEventExecutor.newPromise, java.util.Collections.singleton
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.INSTANCE, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.terminationFuture, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.executorSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnorderedThreadPoolEventExecutor(int arg0, java.util.concurrent.RejectedExecutionHandler arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnorderedThreadPoolEventExecutor(int arg0, java.util.concurrent.ThreadFactory arg1, java.util.concurrent.RejectedExecutionHandler arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.<init>, io.netty.util.concurrent.GlobalEventExecutor.newPromise, java.util.Collections.singleton
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.INSTANCE, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.terminationFuture, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.executorSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutorGroup parent() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean inEventLoop() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean inEventLoop(java.lang.Thread arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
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

    public boolean isShuttingDown() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.isShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List shutdownNow() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.shutdownNow, io.netty.util.concurrent.Promise.trySuccess
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.shutdown, io.netty.util.concurrent.Promise.trySuccess
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future shutdownGracefully() {
        // Байткод инструкций: 6
        // Числовые константы: 2, 15
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.shutdownGracefully
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.shutdown, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.iterator
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.executorSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.RunnableScheduledFuture decorateTask(java.lang.Runnable arg0, java.util.concurrent.RunnableScheduledFuture arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.RunnableScheduledFuture decorateTask(java.util.concurrent.Callable arg0, java.util.concurrent.RunnableScheduledFuture arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$NonNotifyRunnable.<init>, java.util.concurrent.ScheduledThreadPoolExecutor.schedule
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
