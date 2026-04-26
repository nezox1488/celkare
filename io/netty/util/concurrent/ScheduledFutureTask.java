package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/ScheduledFutureTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ScheduledFutureTask extends io.netty.util.concurrent.PromiseTask implements io.netty.util.concurrent.ScheduledFuture, io.netty.util.internal.PriorityQueueNode {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLong nextTaskId;
    private static final long START_TIME;
    private final long field4;
    private long deadlineNanos;
    private final long periodNanos;
    private int queueIndex;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static long nanoTime() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.System.nanoTime
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.START_TIME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long deadlineNanos(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    ScheduledFutureTask(io.netty.util.concurrent.AbstractScheduledEventExecutor arg0, java.lang.Runnable arg1, java.lang.Object arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.toCallable, io.netty.util.concurrent.ScheduledFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ScheduledFutureTask(io.netty.util.concurrent.AbstractScheduledEventExecutor arg0, java.util.concurrent.Callable arg1, long arg2, long arg3) {
        // Байткод инструкций: 28
        // Строковые константы: "period: 0 (expected: != 0)"
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.<init>, java.util.concurrent.atomic.AtomicLong.getAndIncrement, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.nextTaskId, io.netty.util.concurrent.ScheduledFutureTask.id, io.netty.util.concurrent.ScheduledFutureTask.queueIndex, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.ScheduledFutureTask.periodNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ScheduledFutureTask(io.netty.util.concurrent.AbstractScheduledEventExecutor arg0, java.util.concurrent.Callable arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.<init>, java.util.concurrent.atomic.AtomicLong.getAndIncrement
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.nextTaskId, io.netty.util.concurrent.ScheduledFutureTask.id, io.netty.util.concurrent.ScheduledFutureTask.queueIndex, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.ScheduledFutureTask.periodNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long deadlineNanos() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long delayNanos() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.ScheduledFutureTask.nanoTime, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long delayNanos(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, java.lang.Math.max
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.START_TIME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getDelay(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.delayNanos, java.util.concurrent.TimeUnit.convert
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int compareTo(java.util.concurrent.Delayed arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, java.lang.Error.<init> и другие...
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void run() {
        // Байткод инструкций: 92
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.ScheduledFutureTask.setUncancellableInternal, java.util.concurrent.Callable.call и другие...
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.$assertionsDisabled, io.netty.util.concurrent.ScheduledFutureTask.periodNanos, io.netty.util.concurrent.ScheduledFutureTask.task, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.AbstractScheduledEventExecutor.scheduledTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.cancel, io.netty.util.concurrent.ScheduledFutureTask.executor, io.netty.util.concurrent.AbstractScheduledEventExecutor.removeScheduled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean cancelWithoutRemove(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.StringBuilder toStringBuilder() {
        // Байткод инструкций: 29
        // Строковые константы: " id: ", ", deadline: ", ", period: "
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.toStringBuilder, java.lang.StringBuilder.length, java.lang.StringBuilder.setCharAt, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.id, io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos, io.netty.util.concurrent.ScheduledFutureTask.periodNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int priorityQueueIndex(io.netty.util.internal.DefaultPriorityQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.queueIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void priorityQueueIndex(io.netty.util.internal.DefaultPriorityQueue arg0, int arg1) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.concurrent.ScheduledFutureTask.queueIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
