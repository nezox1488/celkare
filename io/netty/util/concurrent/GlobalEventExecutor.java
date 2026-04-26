package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/GlobalEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class GlobalEventExecutor extends io.netty.util.concurrent.AbstractScheduledEventExecutor {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final long SCHEDULE_QUIET_PERIOD_INTERVAL;
    public static final io.netty.util.concurrent.GlobalEventExecutor INSTANCE;
    final java.util.concurrent.BlockingQueue taskQueue;
    final io.netty.util.concurrent.ScheduledFutureTask quietPeriodTask;
    final java.util.concurrent.ThreadFactory threadFactory;
    private final io.netty.util.concurrent.GlobalEventExecutor$TaskRunner taskRunner;
    private final java.util.concurrent.atomic.AtomicBoolean started;
    volatile java.lang.Thread thread;
    private final io.netty.util.concurrent.Future terminationFuture;

    // ========== МЕТОДЫ ==========

    private GlobalEventExecutor() {
        // Байткод инструкций: 61
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.<init>, java.util.concurrent.LinkedBlockingQueue.<init>, io.netty.util.concurrent.GlobalEventExecutor$1.<init>, java.util.concurrent.Executors.callable, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos и другие...
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.taskQueue, io.netty.util.concurrent.GlobalEventExecutor.SCHEDULE_QUIET_PERIOD_INTERVAL, io.netty.util.concurrent.GlobalEventExecutor.quietPeriodTask, io.netty.util.concurrent.GlobalEventExecutor.threadFactory, io.netty.util.concurrent.GlobalEventExecutor.taskRunner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Runnable takeTask() {
        // Байткод инструкций: 65
        // Вызовы методов: io.netty.util.concurrent.GlobalEventExecutor.peekScheduledTask, java.util.concurrent.BlockingQueue.take, io.netty.util.concurrent.ScheduledFutureTask.delayNanos, java.util.concurrent.BlockingQueue.poll, io.netty.util.concurrent.GlobalEventExecutor.fetchFromScheduledTaskQueue и другие...
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.taskQueue, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fetchFromScheduledTaskQueue() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.nanoTime, io.netty.util.concurrent.GlobalEventExecutor.pollScheduledTask, java.util.concurrent.BlockingQueue.add
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int pendingTasks() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.BlockingQueue.size
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "task"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.BlockingQueue.add
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean inEventLoop(java.lang.Thread arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.GlobalEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitInactivity(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 33
        // Строковые константы: "unit", "thread was not started"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalStateException.<init>, java.util.concurrent.TimeUnit.toMillis, java.lang.Thread.join, java.lang.Thread.isAlive
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "task"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.concurrent.GlobalEventExecutor.addTask, io.netty.util.concurrent.GlobalEventExecutor.inEventLoop, io.netty.util.concurrent.GlobalEventExecutor.startThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void startThread() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.compareAndSet, java.util.concurrent.ThreadFactory.newThread, io.netty.util.concurrent.GlobalEventExecutor$2.<init>, java.security.AccessController.doPrivileged, java.lang.Thread.start
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.started, io.netty.util.concurrent.GlobalEventExecutor.threadFactory, io.netty.util.concurrent.GlobalEventExecutor.taskRunner, io.netty.util.concurrent.GlobalEventExecutor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.atomic.AtomicBoolean access$100(io.netty.util.concurrent.GlobalEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.started
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
