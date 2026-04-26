package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/AbstractScheduledEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractScheduledEventExecutor extends io.netty.util.concurrent.AbstractEventExecutor {

    // ========== ПОЛЯ ==========
    private static final java.util.Comparator SCHEDULED_FUTURE_TASK_COMPARATOR;
    io.netty.util.internal.PriorityQueue scheduledTaskQueue;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected AbstractScheduledEventExecutor() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractScheduledEventExecutor(io.netty.util.concurrent.EventExecutorGroup arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static long nanoTime() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    io.netty.util.internal.PriorityQueue scheduledTaskQueue() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.<init>
        // Доступ к полям: io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue, io.netty.util.concurrent.AbstractScheduledEventExecutor.SCHEDULED_FUTURE_TASK_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isNullOrEmpty(java.util.Queue arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Queue.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void cancelScheduledTasks() {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.AbstractScheduledEventExecutor.isNullOrEmpty, io.netty.util.internal.PriorityQueue.size, io.netty.util.internal.PriorityQueue.toArray
        // Доступ к полям: io.netty.util.concurrent.AbstractScheduledEventExecutor.$assertionsDisabled, io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.lang.Runnable pollScheduledTask() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.nanoTime, io.netty.util.concurrent.AbstractScheduledEventExecutor.pollScheduledTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.Runnable pollScheduledTask(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.util.Queue.peek, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, java.util.Queue.remove
        // Доступ к полям: io.netty.util.concurrent.AbstractScheduledEventExecutor.$assertionsDisabled, io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final long nextScheduledTaskNano() {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.util.Queue.peek, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.AbstractScheduledEventExecutor.nanoTime, java.lang.Math.max
        // Доступ к полям: io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final io.netty.util.concurrent.ScheduledFutureTask peekScheduledTask() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Queue.peek
        // Доступ к полям: io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean hasScheduledTasks() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Queue.peek, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.AbstractScheduledEventExecutor.nanoTime
        // Доступ к полям: io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "command", "unit"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.AbstractScheduledEventExecutor.validateScheduled, java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.ScheduledFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "callable", "unit"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.AbstractScheduledEventExecutor.validateScheduled, java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.ScheduledFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 69
        // Строковые константы: "command", "unit", "initialDelay: %d (expected: >=..." и еще 1
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Long.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, io.netty.util.concurrent.AbstractScheduledEventExecutor.validateScheduled и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 70
        // Строковые константы: "command", "unit", "initialDelay: %d (expected: >=..." и еще 1
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Long.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, io.netty.util.concurrent.AbstractScheduledEventExecutor.validateScheduled и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void validateScheduled(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.util.concurrent.ScheduledFuture schedule(io.netty.util.concurrent.ScheduledFutureTask arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.inEventLoop, io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue, io.netty.util.internal.PriorityQueue.add, io.netty.util.concurrent.AbstractScheduledEventExecutor$2.<init>, io.netty.util.concurrent.AbstractScheduledEventExecutor.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void removeScheduled(io.netty.util.concurrent.ScheduledFutureTask arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.inEventLoop, io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue, io.netty.util.internal.PriorityQueue.removeTyped, io.netty.util.concurrent.AbstractScheduledEventExecutor$3.<init>, io.netty.util.concurrent.AbstractScheduledEventExecutor.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
