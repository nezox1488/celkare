package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor extends io.netty.util.concurrent.AbstractEventExecutor implements java.lang.Runnable, io.netty.util.concurrent.OrderedEventExecutor {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.EventExecutor executor;
    private final java.util.Queue tasks;
    private static final int NONE = 0;
    private static final int SUBMITTED = 1;
    private static final int RUNNING = 2;
    private final java.util.concurrent.atomic.AtomicInteger state;
    private final int maxTaskExecutePerRun;

    // ========== МЕТОДЫ ==========

    NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor(io.netty.util.concurrent.EventExecutor arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.<init>, io.netty.util.internal.PlatformDependent.newMpscQueue, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.tasks, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.state, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.maxTaskExecutePerRun
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 92
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.compareAndSet, java.util.Queue.poll, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.safeExecute, java.util.concurrent.atomic.AtomicInteger.set, io.netty.util.concurrent.EventExecutor.execute и другие...
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.state, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.maxTaskExecutePerRun, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.tasks, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean inEventLoop(java.lang.Thread arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean inEventLoop() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.isShutdown
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.shutdownGracefully
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.terminationFuture
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.shutdown
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.isShutdown
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.isTerminated
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.awaitTermination
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.Queue.offer, java.util.concurrent.RejectedExecutionException.<init>, java.util.concurrent.atomic.AtomicInteger.compareAndSet, io.netty.util.concurrent.EventExecutor.execute, java.util.Queue.remove
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.tasks, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.state, io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
